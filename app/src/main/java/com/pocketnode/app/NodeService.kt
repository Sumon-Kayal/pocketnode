package com.pocketnode.app

import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.concurrent.Executors

object NodeState {
    data class Status(val phase: String = "Stopped", val port: Int = 1999, val message: String = "Ready", val startedAt: Long = 0) {
        val busy get() = phase == "Starting" || phase == "Stopping"
        val running get() = phase == "Running"
    }
    internal val mutable = MutableStateFlow(Status())
    val status = mutable.asStateFlow()
}
fun batteryExempt(context: Context): Boolean = requireNotNull(context.getSystemService(PowerManager::class.java)).isIgnoringBatteryOptimizations(context.packageName)

class NodeService : Service() {
    companion object {
        private const val START = "com.pocketnode.app.START"
        private const val STOP = "com.pocketnode.app.STOP"
        private const val CHANNEL = "hosting"
        private const val ID = 100
        private val executor = Executors.newSingleThreadExecutor()
        // Accessed only on the main thread; prevents stale completions overwriting a new instance.
        private var activeInstance: NodeService? = null
        fun start(context: Context, port: Int) = ContextCompat.startForegroundService(context, Intent(context, NodeService::class.java).setAction(START).putExtra("port", port))
        fun stop(context: Context) { context.startService(Intent(context, NodeService::class.java).setAction(STOP)) }
    }
    private val main = Handler(Looper.getMainLooper())
    private var wake: PowerManager.WakeLock? = null
    @Volatile private var stopping = false
    @Volatile private var destroyed = false
    private var started = false
    private var port = 1999
    private val checkExemption = object : Runnable {
        override fun run() {
            if (destroyed || stopping) return
            if (!batteryExempt(this@NodeService)) { requestStop("Battery exemption was revoked"); return }
            main.postDelayed(this, 30_000)
        }
    }
    override fun onBind(intent: Intent?): IBinder? = null
    override fun onCreate() {
        super.onCreate()
        activeInstance = this
        requireNotNull(getSystemService(NotificationManager::class.java)).createNotificationChannel(NotificationChannel(CHANNEL, "Server hosting", NotificationManager.IMPORTANCE_LOW))
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == STOP) { requestStop("Stopped by user"); return START_NOT_STICKY }
        if (intent?.action != START) {
            if (!started && !stopping) stopSelf()
            return START_NOT_STICKY
        }
        // Every START delivered by startForegroundService must promote the service.
        // Do not interrupt an in-flight shutdown or initialize a second runtime.
        val message = when {
            stopping -> "Stopping Python server"
            started && NodeState.status.value.running -> "Python · 127.0.0.1:$port"
            else -> "Starting Python server"
        }
        val notification = notification(message)
        if (Build.VERSION.SDK_INT >= 34) startForeground(ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        else startForeground(ID, notification)
        if (started || stopping) return START_NOT_STICKY
        started = true
        port = intent.getIntExtra("port", 1999)
        if (!batteryExempt(this) || port !in 1024..65535) { requestStop("Battery exemption or valid port required"); return START_NOT_STICKY }
        NodeState.mutable.value = NodeState.Status("Starting", port, "Initializing Python")
        wake = requireNotNull(getSystemService(PowerManager::class.java)).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "PocketNode:Hosting").apply { setReferenceCounted(false); acquire() }
        main.postDelayed(checkExemption, 30_000)
        executor.execute {
            try {
                if (stopping || destroyed) return@execute
                Workspace.initialize(this)
                if (!Python.isStarted()) Python.start(AndroidPlatform(this))
                Python.getInstance().getModule("node_server").callAttr("start", Workspace.website(this).absolutePath, port)
                main.post {
                    if (!stopping && !destroyed) {
                        NodeState.mutable.value = NodeState.Status("Running", port, "Listening on localhost", android.os.SystemClock.elapsedRealtime())
                        requireNotNull(getSystemService(NotificationManager::class.java)).notify(ID, notification("Python · 127.0.0.1:$port"))
                    }
                }
            } catch (e: Exception) { main.post { if (!stopping && !destroyed) requestStop("Start failed: ${e.message ?: e.javaClass.simpleName}", true) } }
        }
        return START_NOT_STICKY
    }
    private fun requestStop(reason: String, failed: Boolean = false) {
        if (stopping || destroyed) return
        stopping = true
        NodeState.mutable.value = NodeState.Status("Stopping", port, reason)
        main.removeCallbacks(checkExemption)
        finishStop(reason, failed)
    }
    private fun finishStop(reason: String, failed: Boolean = false) {
        executor.execute {
            val result = runCatching { if (Python.isStarted()) Python.getInstance().getModule("node_server").callAttr("stop") }
            main.post {
                if (activeInstance === this) {
                    NodeState.mutable.value = NodeState.Status(if (failed || result.isFailure) "Error" else "Stopped", port, result.exceptionOrNull()?.message ?: reason)
                    if (destroyed) activeInstance = null
                }
                if (!destroyed) {
                    stopForeground(STOP_FOREGROUND_REMOVE)
                    stopSelf()
                }
            }
        }
    }
    private fun notification(message: String): Notification {
        val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        val stop = PendingIntent.getService(this, 1, Intent(this, NodeService::class.java).setAction(STOP), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        return NotificationCompat.Builder(this, CHANNEL).setSmallIcon(R.drawable.ic_notification).setContentTitle("PocketNode").setContentText(message).setOngoing(true).setOnlyAlertOnce(true).setContentIntent(open).addAction(R.drawable.ic_notification, "Stop", stop).build()
    }
    override fun onDestroy() {
        destroyed = true
        // Keep queued stop completion so it can publish a terminal state.
        main.removeCallbacks(checkExemption)
        if (wake?.isHeld == true) wake?.release()
        wake = null
        if (!stopping) {
            stopping = true
            if (activeInstance === this) {
                NodeState.mutable.value = NodeState.Status("Stopping", port, "Service ended")
            }
            finishStop("Service ended")
        } else if (!NodeState.status.value.busy && activeInstance === this) {
            activeInstance = null
        }
        super.onDestroy()
    }
}
