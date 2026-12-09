
package com.cart3r.apklab

import android.content.Context
import android.net.Uri
import java.util.zip.ZipFile

object ManifestViewer {

    fun readManifest(context: Context, uri: Uri): String {
        val tempFile = context.cacheDir.resolve("manifest.apk")

        return try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            } ?: return "Unable to open APK."

            ZipFile(tempFile).use { zip ->
                val entry = zip.getEntry("AndroidManifest.xml")
                    ?: return "AndroidManifest.xml not found."

                val bytes = zip.getInputStream(entry).use {
                    it.readBytes()
                }

                val content = bytes.toString(Charsets.UTF_8)

                if (content.trimStart().startsWith("<")) {
                    content
                } else {
                    "Binary AndroidManifest.xml detected.\n" +
                    "This version can detect the manifest but " +
                    "cannot decode binary XML yet.\n" +
                    "File size: ${bytes.size} bytes"
                }
            }
        } catch (e: Exception) {
            "Manifest error: ${e.message}"
        } finally {
            tempFile.delete()
        }
    }
}
