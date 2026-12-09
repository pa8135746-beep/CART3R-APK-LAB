
package com.cart3r.apklab

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(13, 17, 27))
        }

        val title = TextView(this).apply {
            text = "CART3R APK LAB"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "PREMIUM APK ANALYZER"
            textSize = 14f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        layout.addView(subtitle)

        val features = listOf(
            "APK Scanner",
            "Permission Analyzer",
            "Manifest Viewer",
            "DEX Explorer",
            "APK Builder"
        )

        features.forEach { feature ->
            val button = Button(this).apply {
                text = feature
                setOnClickListener {
                    Toast.makeText(
                        this@MainActivity,
                        "$feature - Coming Soon",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            layout.addView(button)
        }

        setContentView(layout)
    }
}
