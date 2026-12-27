package com.vro.chessbubble

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val overlayRequest = 701

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 56, 40, 32)
        }
        layout.addView(TextView(this).apply {
            text = "VRO Chess Bubble 0.1"
            textSize = 24f
        })
        layout.addView(TextView(this).apply {
            text = "Floating bubble prototype. This build does not capture the screen, read hidden game data, or recommend moves during live online games."
            textSize = 16f
            setPadding(0, 20, 0, 24)
        })
        layout.addView(Button(this).apply {
            text = "Grant overlay permission"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivityForResult(intent, overlayRequest)
                } else {
                    startBubble()
                }
            }
        })
        layout.addView(Button(this).apply {
            text = "Start floating bubble"
            setOnClickListener { startBubble() }
        })
        layout.addView(Button(this).apply {
            text = "Stop floating bubble"
            setOnClickListener {
                stopService(Intent(this@MainActivity, FloatingBubbleService::class.java))
            }
        })
        setContentView(layout)
    }

    @Deprecated("Deprecated in Android API; retained for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == overlayRequest && Settings.canDrawOverlays(this)) startBubble()
    }

    private fun startBubble() {
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "Grant overlay permission first.", Toast.LENGTH_SHORT).show()
            return
        }
        val intent = Intent(this, FloatingBubbleService::class.java)
        startForegroundService(intent)
        Toast.makeText(this, "Floating bubble started.", Toast.LENGTH_SHORT).show()
    }
}
