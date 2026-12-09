package com.pocketnode.app

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import java.io.File
import java.nio.file.Files
import java.nio.file.FileAlreadyExistsException
import java.nio.file.StandardOpenOption
import java.nio.file.StandardCopyOption
import java.nio.file.AtomicMoveNotSupportedException

object Workspace {
    val folders = listOf("projects", "models", "config", "databases", "logs", "backups", "temp")
    fun root(context: Context): File = requireNotNull(context.getExternalFilesDir(null)) { "App-specific storage unavailable" }
    fun website(context: Context) = File(root(context), "projects/www")
    fun initialize(context: Context) {
        val root = root(context)
        (folders + "projects/www").forEach { name ->
            val dir = File(root, name)
            Files.createDirectories(dir.toPath())
        }
        val index = File(website(context), "index.html")
        try {
            Files.newBufferedWriter(index.toPath(), StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE).use {
                it.write("""<!doctype html><html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>PocketNode</title><h1>PocketNode is online</h1><p>Your local Python HTTP server is ready.</p></html>""")
            }
        } catch (_: FileAlreadyExistsException) {
            check(index.isFile) { "Website index is not a file" }
        }
    }
    fun importWebsiteFile(context: Context, uri: Uri): String {
        val resolver = context.contentResolver
        val name = resolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
            if (it.moveToFirst()) it.getString(0) else null
        } ?: error("File name unavailable")
        require(name.length in 1..200 && !name.startsWith('.') && name.none { it == '/' || it == '\\' || it.isISOControl() }) { "Invalid file name" }
        val dest = File(website(context), name)
        val temp = File.createTempFile("import-", ".tmp", File(root(context), "temp"))
        try {
            val source = resolver.openInputStream(uri) ?: error("Cannot open file")
            source.use { input -> temp.outputStream().use { output ->
                val buffer = ByteArray(65536)
                var total = 0L
                while (true) {
                    val n = input.read(buffer)
                    if (n < 0) break
                    total += n
                    require(total <= 100L * 1024 * 1024) { "File exceeds 100 MiB limit" }
                    output.write(buffer, 0, n)
                }
            } }
            try { Files.move(temp.toPath(), dest.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING) }
            catch (_: AtomicMoveNotSupportedException) { Files.move(temp.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING) }
            return name
        } finally { temp.delete() }
    }
}
