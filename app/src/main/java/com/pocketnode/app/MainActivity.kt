package com.pocketnode.app

import android.Manifest
import android.app.ActivityManager
import android.content.Intent
import android.content.IntentFilter
import android.net.Uri
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.core.view.WindowCompat
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class MainActivity : ComponentActivity() {
    private var exempt by mutableStateOf(false)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        exempt = batteryExempt(this)
        setContent { PocketNode(exempt, window) }
    }
    override fun onResume() { super.onResume(); exempt = batteryExempt(this) }
}

private enum class Page(val label: String, val icon: ImageVector) {
    HOME("Home", Icons.Filled.Home), SERVERS("Servers", Icons.Filled.Dns), AI("AI", Icons.Filled.Psychology), NETWORK("Network", Icons.Filled.Wifi), FILES("Files", Icons.Filled.Folder), SETTINGS("Settings", Icons.Filled.Settings)
}
private data class Health(val memory: String = "—", val temperature: String = "—", val free: String = "—", val uptime: String = "—")
private fun readHealth(context: android.content.Context, startedAt: Long): Health {
    val info = ActivityManager.MemoryInfo().also { requireNotNull(context.getSystemService(ActivityManager::class.java)).getMemoryInfo(it) }
    val battery = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
    val temp = battery?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, Int.MIN_VALUE)
    val free = runCatching { Workspace.root(context).usableSpace }.getOrNull()
    val seconds = if (startedAt > 0) ((SystemClock.elapsedRealtime() - startedAt) / 1000).coerceAtLeast(0) else 0
    return Health("${(info.totalMem - info.availMem) * 100 / info.totalMem}%", if (temp == null || temp == Int.MIN_VALUE) "—" else "${temp / 10.0} °C", free?.let { "%.1f GiB".format(it / 1073741824.0) } ?: "—", if (startedAt > 0) "%02d:%02d:%02d".format(seconds / 3600, seconds / 60 % 60, seconds % 60) else "—")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PocketNode(exempt: Boolean, window: android.view.Window) {
    val context = LocalContext.current
    val preferences = remember { context.getSharedPreferences("ui", 0) }
    var theme by remember { mutableStateOf(preferences.getString("theme", "System") ?: "System") }
    var dynamic by remember { mutableStateOf(preferences.getBoolean("dynamic", true)) }
    val dark = theme == "Dark" || (theme == "System" && isSystemInDarkTheme())
    SideEffect {
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = !dark
            isAppearanceLightNavigationBars = !dark
        }
    }
    val colors = if (dynamic && Build.VERSION.SDK_INT >= 31) {
        if (dark) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else if (dark) darkColorScheme(primary = Color(0xFF94D5BD), primaryContainer = Color(0xFF234C3E))
    else lightColorScheme(primary = Color(0xFF246A52), primaryContainer = Color(0xFFCCEBDC))
    MaterialTheme(colorScheme = colors) {
        var page by remember { mutableStateOf(Page.HOME) }
        var initialized by remember { mutableStateOf(false) }
        var initError by remember { mutableStateOf<String?>(null) }
        var retry by remember { mutableIntStateOf(0) }
        val status by NodeState.status.collectAsStateWithLifecycle()
        var port by rememberSaveable { mutableStateOf(preferences.getInt("port", 1999).toString()) }
        var health by remember { mutableStateOf(Health()) }
        val snack = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()
        val lifecycle = LocalLifecycleOwner.current.lifecycle
        var refresh by remember { mutableIntStateOf(0) }
        var selectedFolder by remember { mutableStateOf("projects/www") }
        var confirmStop by remember { mutableStateOf(false) }
        var importBusy by remember { mutableStateOf(false) }
        val notifications = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
        val importer = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) scope.launch {
                importBusy = true
                val result = withContext(Dispatchers.IO) { runCatching { Workspace.importWebsiteFile(context, uri) } }
                importBusy = false
                refresh++
                snack.showSnackbar(result.fold({ "Imported $it" }, { it.message ?: "Import failed" }))
            }
        }
        LaunchedEffect(retry) {
            val result = withContext(Dispatchers.IO) { runCatching { Workspace.initialize(context) } }
            initialized = result.isSuccess
            initError = result.exceptionOrNull()?.message
        }
        LaunchedEffect(page, status.startedAt, initialized, lifecycle) {
            if (page == Page.HOME && initialized) lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                while (true) {
                    health = withContext(Dispatchers.IO) { readHealth(context, status.startedAt) }
                    delay(3000)
                }
            }
        }
        val start = {
            val value = port.toIntOrNull()
            if (value != null && value in 1024..65535 && exempt) {
                preferences.edit().putInt("port", value).apply()
                runCatching { NodeService.start(context, value) }.onFailure { scope.launch { snack.showSnackbar(it.message ?: "Unable to start service") } }
            }
            Unit
        }
        val stop = { confirmStop = true }
        val requestExemption = {
            runCatching { context.startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS, Uri.parse("package:${context.packageName}"))) }
                .onFailure { runCatching { context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)) } }
            Unit
        }
        if (confirmStop) AlertDialog(onDismissRequest = { confirmStop = false }, title = { Text("Stop server?") }, text = { Text("Local clients will be disconnected.") }, confirmButton = { TextButton(onClick = { confirmStop = false; NodeService.stop(context) }) { Text("Stop") } }, dismissButton = { TextButton(onClick = { confirmStop = false }) { Text("Cancel") } })
        BackHandler(page != Page.HOME) { page = Page.HOME }
        if (!exempt || !initialized) {
            Scaffold(topBar = { TopAppBar(title = { Text("Set up PocketNode") }) }, snackbarHost = { SnackbarHost(snack) }) { padding ->
                LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    item { Text("Your phone. Your server. Your AI.", style = MaterialTheme.typography.headlineMedium) }
                    item { Text("Android ${Build.VERSION.RELEASE} · ${Build.SUPPORTED_ABIS.firstOrNull() ?: "Unknown architecture"}") }
                    item { Card { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { Text("Isolated storage", style = MaterialTheme.typography.titleMedium); Text(if (initialized) "Workspace ready" else initError ?: "Initializing…"); if (initError != null) Button(onClick = { retry++ }) { Text("Retry") } } } }
                    item { Card { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { Text("Battery optimization exemption", style = MaterialTheme.typography.titleMedium); Text("Required to use PocketNode. Android may still stop hosting; this exemption can increase battery use."); Button(onClick = requestExemption, enabled = !exempt) { Text(if (exempt) "Granted" else "Grant exemption") } } } }
                    item { Text("Localhost only by default. No root, Termux or Shizuku required.") }
                }
            }
        } else BoxWithConstraints(Modifier.fillMaxSize()) {
            val expanded = maxWidth >= 600.dp
            val tabs = Page.entries.filter { it != Page.SETTINGS }
            Scaffold(topBar = { TopAppBar(title = { Text(if (page == Page.HOME) "PocketNode" else page.label) }, navigationIcon = { if (page == Page.SETTINGS) IconButton(onClick = { page = Page.HOME }) { Icon(Icons.Filled.ArrowBack, "Back") } }, actions = { if (page != Page.SETTINGS) IconButton(onClick = { page = Page.SETTINGS }) { Icon(Icons.Filled.Settings, "Settings") } }) }, bottomBar = {
                if (!expanded) NavigationBar { tabs.forEach { tab -> NavigationBarItem(selected = page == tab, onClick = { page = tab }, icon = { Icon(tab.icon, null) }, label = { Text(tab.label) }) } }
            }, snackbarHost = { SnackbarHost(snack) }) { padding ->
                Row(Modifier.fillMaxSize().padding(padding)) {
                    if (expanded) NavigationRail { tabs.forEach { tab -> NavigationRailItem(selected = page == tab, onClick = { page = tab }, icon = { Icon(tab.icon, null) }, label = { Text(tab.label) }) } }
                    LazyColumn(Modifier.weight(1f).fillMaxHeight(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        when (page) {
                            Page.HOME -> {
                                item { ElevatedCard(colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) { Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("LOCAL NODE", style = MaterialTheme.typography.labelMedium)
                                    Text("Node ${status.phase.lowercase()}", style = MaterialTheme.typography.headlineMedium)
                                    Text("${if (status.running) 1 else 0} active services · Uptime ${health.uptime}")
                                    Button(onClick = if (status.running) stop else start, enabled = !status.busy && (status.running || (port.toIntOrNull() ?: 0) in 1024..65535), modifier = Modifier.fillMaxWidth()) { Text(if (status.running) "Stop server" else "Start node") }
                                    Text(status.message, style = MaterialTheme.typography.bodySmall)
                                } } }
                                item { Text("Device health", style = MaterialTheme.typography.titleLarge) }
                                item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { Metric("System RAM used", health.memory, Modifier.weight(1f)); Metric("Battery temperature", health.temperature, Modifier.weight(1f)) } }
                                item { Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { Metric("Storage free", health.free, Modifier.weight(1f)); Metric("Uptime", health.uptime, Modifier.weight(1f)) } }
                                item { Text("Quick services", style = MaterialTheme.typography.titleLarge) }
                                item { ListItem(headlineContent = { Text("Python HTTP") }, supportingContent = { Text("${status.phase} · Port ${status.port}") }, leadingContent = { Icon(Icons.Filled.Dns, null) }, trailingContent = { TextButton(onClick = { page = Page.SERVERS }) { Text("Manage") } }) }
                                item { ListItem(headlineContent = { Text("Battery exemption granted") }, supportingContent = { Text("Persistent hosting configured; uptime is not guaranteed") }, leadingContent = { Icon(Icons.Filled.BatteryChargingFull, null) }) }
                            }
                            Page.SERVERS -> {
                                item { Text("Python HTTP server", style = MaterialTheme.typography.titleLarge) }
                                item { Text("Embedded CPython · Static websites · ${status.phase}") }
                                item { OutlinedTextField(value = port, onValueChange = { port = it.filter(Char::isDigit).take(5) }, label = { Text("Listening port") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), enabled = !status.running && !status.busy, isError = (port.toIntOrNull() ?: 0) !in 1024..65535, singleLine = true, modifier = Modifier.fillMaxWidth()) }
                                item { Button(onClick = if (status.running) stop else start, enabled = !status.busy && (status.running || (port.toIntOrNull() ?: 0) in 1024..65535), modifier = Modifier.fillMaxWidth()) { Text(if (status.running) "Stop server" else "Start server") } }
                                item { TextButton(onClick = { page = Page.FILES }) { Text("Manage website files") } }
                                item { Card { Column(Modifier.padding(16.dp)) { Text("Runtime status", style = MaterialTheme.typography.titleMedium); Text(status.message); Text("127.0.0.1:${status.port}") } } }
                                items(listOf("NGINX", "Caddy")) { name -> ListItem(headlineContent = { Text(name) }, supportingContent = { Text("Planned · Native engine not bundled") }, leadingContent = { Icon(Icons.Filled.Dns, null) }) }
                            }
                            Page.AI -> {
                                item { Text("Local AI node", style = MaterialTheme.typography.headlineSmall) }
                                item { Text("AI inference is not yet implemented. This screen reserves the location for llama.cpp, model imports and an OpenAI-compatible API.") }
                                items(listOf("Inference engine", "Model library", "Computing cluster")) { label -> ListItem(headlineContent = { Text(label) }, supportingContent = { Text("Planned") }, leadingContent = { Icon(Icons.Filled.Psychology, null) }) }
                            }
                            Page.NETWORK -> {
                                item { Text("Local access", style = MaterialTheme.typography.titleLarge) }
                                item { Card { Column(Modifier.fillMaxWidth().padding(16.dp)) { Text("Loopback only"); Text("http://127.0.0.1:${status.port}", style = MaterialTheme.typography.titleMedium); Text(if (status.running) "Listening" else "Server offline") } } }
                                item { Button(onClick = { runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("http://127.0.0.1:${status.port}/"))) }.onFailure { scope.launch { snack.showSnackbar("No browser available") } } }, enabled = status.running) { Text("Open website") } }
                                items(listOf("LAN access", "Cloudflare Tunnel", "Remote authentication")) { label -> ListItem(headlineContent = { Text(label) }, supportingContent = { Text("Planned · Not enabled") }) }
                                item { Text("Android security patch: ${Build.VERSION.SECURITY_PATCH}. Avoid exposing unsupported devices to the public internet.") }
                            }
                            Page.FILES -> {
                                item { Text("App-specific storage", style = MaterialTheme.typography.titleLarge); Text(runCatching { Workspace.root(context).absolutePath }.getOrDefault("Unavailable"), style = MaterialTheme.typography.bodySmall) }
                                item { Button(onClick = { importer.launch(arrayOf("*/*")) }, enabled = !importBusy, modifier = Modifier.fillMaxWidth()) { Text(if (importBusy) "Importing…" else "Import / replace website file") }; Text("Files are imported into projects/www. Existing files with the same name are replaced.", style = MaterialTheme.typography.bodySmall) }
                                items(Workspace.folders) { name -> ListItem(headlineContent = { Text(name) }, leadingContent = { Icon(Icons.Filled.Folder, null) }, trailingContent = { TextButton(onClick = { selectedFolder = if (name == "projects") "projects/www" else name }) { Text("Open") } }) }
                                item { Text(selectedFolder, style = MaterialTheme.typography.titleMedium) }
                                item { val entries by produceState(emptyList<File>(), selectedFolder, refresh) { value = withContext(Dispatchers.IO) { runCatching { File(Workspace.root(context), selectedFolder).listFiles()?.sortedBy { it.name }.orEmpty() }.getOrDefault(emptyList()) } }; if (entries.isEmpty()) Text("Empty folder") else Column { entries.forEach { file -> ListItem(headlineContent = { Text(file.name) }, supportingContent = { Text(if (file.isDirectory) "Folder" else "${file.length()} bytes") }, leadingContent = { Icon(if (file.isDirectory) Icons.Filled.Folder else Icons.Filled.Description, null) }) } } }
                            }
                            Page.SETTINGS -> {
                                item { Text("Power and persistence", style = MaterialTheme.typography.titleLarge) }
                                item { ListItem(headlineContent = { Text("Battery optimization") }, supportingContent = { Text("Exemption granted") }, trailingContent = { TextButton(onClick = { context.startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)) }) { Text("System") } }) }
                                if (Build.VERSION.SDK_INT >= 33) item { TextButton(onClick = { notifications.launch(Manifest.permission.POST_NOTIFICATIONS) }) { Text("Request notification permission") } }
                                item { Text("A partial wake lock is held only while hosting. Boot recovery and thermal limits are planned.") }
                                item { HorizontalDivider(); Text("Appearance", style = MaterialTheme.typography.titleLarge) }
                                items(listOf("System", "Light", "Dark")) { option -> Row(verticalAlignment = Alignment.CenterVertically) { RadioButton(selected = theme == option, onClick = { theme = option; preferences.edit().putString("theme", option).apply() }); Text(option) } }
                                if (Build.VERSION.SDK_INT >= 31) item { ListItem(headlineContent = { Text("Dynamic colors") }, trailingContent = { Switch(checked = dynamic, onCheckedChange = { dynamic = it; preferences.edit().putBoolean("dynamic", it).apply() }) }) }
                                item { HorizontalDivider(); Text("About", style = MaterialTheme.typography.titleLarge); Text("PocketNode 0.1.0-alpha01\nAndroid 9–16 · ARM64 / x86_64\nGitHub Releases distribution planned.") }
                            }
                        }
                    }
                }
            }
        }
    }
}
@Composable private fun Metric(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier) { Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) { Text(label, style = MaterialTheme.typography.bodySmall); Text(value, style = MaterialTheme.typography.titleLarge) } }
}
