
package com.cart3r.apklab

import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build

data class ApkInfo(
    val packageName: String,
    val versionName: String,
    val versionCode: Long,
    val permissions: List<String>
)

object ApkScanner {

    fun scan(context: Context, uri: Uri): ApkInfo? {
        val tempFile = context.cacheDir.resolve("scan.apk")

        return try {
            context.contentResolver.openInputStream(uri)?.use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            } ?: return null

            val flags = PackageManager.GET_PERMISSIONS

            @Suppress("DEPRECATION")
            val info = context.packageManager
                .getPackageArchiveInfo(tempFile.absolutePath, flags)
                ?: return null

            ApkInfo(
                packageName = info.packageName,
                versionName = info.versionName ?: "Unknown",
                versionCode = if (Build.VERSION.SDK_INT >= 28) {
                    info.longVersionCode
                } else {
                    @Suppress("DEPRECATION")
                    info.versionCode.toLong()
                },
                permissions = info.requestedPermissions?.toList() ?: emptyList()
            )
        } catch (e: Exception) {
            null
        } finally {
            tempFile.delete()
        }
    }
}
