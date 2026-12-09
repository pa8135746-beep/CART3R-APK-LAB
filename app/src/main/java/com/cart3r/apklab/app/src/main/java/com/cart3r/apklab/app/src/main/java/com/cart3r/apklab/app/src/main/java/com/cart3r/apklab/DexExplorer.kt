
package com.cart3r.apklab

import android.content.Context
import android.net.Uri
import java.util.zip.ZipFile

data class DexFileInfo(
    val name: String,
    val size: Long
)

object DexExplorer {

    fun inspect(context: Context, uri: Uri): List<DexFileInfo> {
        val tempFile = context.cacheDir.resolve("dex-explorer.apk")

        return try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            } ?: return emptyList()

            ZipFile(tempFile).use { zip ->
                val entries = zip.entries()
                val results = mutableListOf<DexFileInfo>()

                while (entries.hasMoreElements()) {
                    val entry = entries.nextElement()

                    if (entry.name.matches(Regex("classes(\\d*)\\.dex"))) {
                        results.add(
                            DexFileInfo(
                                name = entry.name,
                                size = entry.size
                            )
                        )
                    }
                }

                results
            }
        } catch (e: Exception) {
            emptyList()
        } finally {
            tempFile.delete()
        }
    }
}
