package com.example.holotrainingoverlay

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var panel: LinearLayout? = null
    private var reticle: ReticleView? = null
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (panel == null) showHud()
        return START_NOT_STICKY
    }

    private fun params(w: Int, h: Int) = WindowManager.LayoutParams(
        w, h, WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
        PixelFormat.TRANSLUCENT
    )

    private fun showHud() {
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 10, 14, 10)
            setBackgroundColor(0xDD071426.toInt())
        }
        box.addView(TextView(this).apply {
            text = "HOLO HUD  •  PRACTICE"
            textSize = 13f
            setTextColor(0xFF42E8FF.toInt())
        })
        val toggle = Button(this).apply { text = "AIM ASSIST: OFF (RETICLE ONLY)" }
        box.addView(toggle)
        box.addView(Button(this).apply {
            text = "CLOSE HUD"
            setOnClickListener { stopSelf() }
        })
        panel = box
        wm.addView(box, params(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.TOP or Gravity.END
            x = 18; y = 100
        })
        val r = ReticleView(this)
        reticle = r
        wm.addView(r, params(180, 180).apply { gravity = Gravity.CENTER })
        r.visibility = android.view.View.GONE
        toggle.setOnClickListener {
            val enabled = r.visibility != android.view.View.VISIBLE
            r.visibility = if (enabled) android.view.View.VISIBLE else android.view.View.GONE
            toggle.text = if (enabled) "AIM ASSIST: ON (RETICLE ONLY)" else "AIM ASSIST: OFF (RETICLE ONLY)"
        }
    }

    override fun onDestroy() {
        try { panel?.let { wm.removeView(it) }; reticle?.let { wm.removeView(it) } } catch (_: Exception) {}
        panel = null; reticle = null
        super.onDestroy()
    }
}