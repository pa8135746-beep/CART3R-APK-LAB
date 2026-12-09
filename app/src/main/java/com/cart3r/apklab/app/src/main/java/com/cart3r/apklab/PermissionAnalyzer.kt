
package com.cart3r.apklab

object PermissionAnalyzer {

    private val dangerousPermissions = setOf(
        "android.permission.CAMERA",
        "android.permission.RECORD_AUDIO",
        "android.permission.ACCESS_FINE_LOCATION",
        "android.permission.ACCESS_COARSE_LOCATION",
        "android.permission.READ_CONTACTS",
        "android.permission.READ_SMS",
        "android.permission.SEND_SMS",
        "android.permission.CALL_PHONE",
        "android.permission.READ_CALL_LOG",
        "android.permission.READ_EXTERNAL_STORAGE"
    )

    fun analyze(permissions: List<String>): String {
        if (permissions.isEmpty()) {
            return "No permissions declared."
        }

        return buildString {
            appendLine("PERMISSION REPORT")
            appendLine("Total: ${permissions.size}")
            appendLine()

            permissions.forEach { permission ->
                val status = if (
                    permission in dangerousPermissions
                ) {
                    "REVIEW REQUIRED"
                } else {
                    "NORMAL"
                }

                appendLine("$status")
                appendLine(permission)
                appendLine()
            }
        }
    }
}
