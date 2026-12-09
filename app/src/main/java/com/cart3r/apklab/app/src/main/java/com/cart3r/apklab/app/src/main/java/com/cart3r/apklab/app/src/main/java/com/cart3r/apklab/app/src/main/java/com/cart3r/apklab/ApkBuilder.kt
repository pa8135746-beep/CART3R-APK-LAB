
package com.cart3r.apklab

import java.io.File
import java.util.zip.ZipFile

data class ApkValidation(
    val valid: Boolean,
    val message: String
)

object ApkBuilder {

    fun validateApk(apkFile: File): ApkValidation {
        if (!apkFile.exists()) {
            return ApkValidation(false, "APK file not found.")
        }

        if (!apkFile.isFile || apkFile.length() == 0L) {
            return ApkValidation(false, "Invalid or empty file.")
        }

        return try {
            ZipFile(apkFile).use { zip ->

                val manifest = zip.getEntry("AndroidManifest.xml")
                val hasDex = zip.entries().asSequence()
                    .any { it.name.matches(
                        Regex("classes(\\d*)\\.dex")
                    ) }

                if (manifest == null) {
                    return ApkValidation(
                        false,
                        "AndroidManifest.xml missing."
                    )
                }

                if (!hasDex) {
                    return ApkValidation(
                        false,
                        "No DEX files found."
                    )
                }

                ApkValidation(
                    true,
                    "APK archive structure looks valid."
                )
            }
        } catch (e: Exception) {
            ApkValidation(
                false,
                "APK validation failed: ${e.message}"
            )
        }
    }
}
