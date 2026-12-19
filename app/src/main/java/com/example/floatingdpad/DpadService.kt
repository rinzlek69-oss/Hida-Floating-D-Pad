package com.example.floatingdpad

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import rikka.shizuku.Shizuku
import java.util.concurrent.Executors

class DpadService : Service() {
    private lateinit var wm: WindowManager
    private var root: LinearLayout? = null
    private var lp: WindowManager.LayoutParams? = null
    private val exec = Executors.newSingleThreadExecutor()

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        startAsForeground()
    }

    // Dipanggil setiap tombol "Tampilkan D-pad" ditekan, jadi selalu memunculkan ulang
    // D-pad di posisi awal walaupun service sudah berjalan.
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        showOverlay()
        return START_STICKY
    }

    private fun startAsForeground() {
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel("dpad", "D-pad", NotificationManager.IMPORTANCE_LOW))
        val n = Notification.Builder(this, "dpad")
            .setContentTitle("Floating D-pad aktif")
            .setSmallIcon(android.R.drawable.ic_menu_compass)
            .build()
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
        } else startForeground(1, n)
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun removeOverlay() {
        root?.let { runCatching { wm.removeView(it) } }
        root = null
    }

    private fun showOverlay() {
        removeOverlay()

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = dp(24); y = dp(300)
        }

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = GradientDrawable().apply {
                setColor(Color.argb(150, 20, 20, 20)); cornerRadius = dp(16).toFloat()
            }
            setPadding(dp(6), dp(6), dp(6), dp(6))
        }

        val handle = TextView(this).apply {
            text = "≡  Geser  ≡"
            setTextColor(Color.WHITE); gravity = Gravity.CENTER
            setPadding(0, dp(4), 0, dp(8))
            var sx = 0; var sy = 0; var tx = 0f; var ty = 0f
            setOnTouchListener { _, e ->
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> { sx = params.x; sy = params.y; tx = e.rawX; ty = e.rawY }
                    MotionEvent.ACTION_MOVE -> {
                        params.x = sx + (e.rawX - tx).toInt()
                        params.y = sy + (e.rawY - ty).toInt()
                        wm.updateViewLayout(container, params)
                    }
                }
                true
            }
        }
        container.addView(handle)

        fun key(label: String, code: Int?): Button = Button(this).apply {
            text = label
            alpha = 0.9f
            isAllCaps = false
            textSize = 13f
            maxLines = 1
            includeFontPadding = false
            minWidth = 0; minimumWidth = 0; minHeight = 0; minimumHeight = 0
            setPadding(0, 0, 0, 0)
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(dp(64), dp(52)).apply {
                setMargins(dp(3), dp(3), dp(3), dp(3))
            }
            setOnClickListener { if (code != null) sendKey(code) else stopSelf() }
        }
        fun row(vararg b: Button) = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            b.forEach { addView(it) }
        }

        container.addView(row(key("Back", 4), key("▲", 19), key("Home", 3)))
        container.addView(row(key("◀", 21), key("OK", 23), key("▶", 22)))
        container.addView(row(key("Menu", 82), key("▼", 20), key("✕", null)))

        root = container
        lp = params
        runCatching { wm.addView(container, params) }
    }

    private fun sendKey(code: Int) {
        exec.execute {
            try {
                if (!Shizuku.pingBinder()) return@execute
                val m = Shizuku::class.java.getDeclaredMethod(
                    "newProcess", Array<String>::class.java, Array<String>::class.java, String::class.java
                ).apply { isAccessible = true }
                val p = m.invoke(null, arrayOf("sh", "-c", "input keyevent $code"), null, null) as Process
                p.waitFor()
            } catch (_: Throwable) { }
        }
    }

    override fun onDestroy() {
        removeOverlay()
        exec.shutdown()
        super.onDestroy()
    }
}
