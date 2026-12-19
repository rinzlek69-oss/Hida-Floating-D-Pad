package com.example.floatingdpad

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import rikka.shizuku.Shizuku

class MainActivity : Activity() {
    private lateinit var status: TextView

    private val bg = Color.parseColor("#0A1628")
    private val card = Color.parseColor("#12233F")
    private val orange = Color.parseColor("#F57C1F")
    private val softText = Color.parseColor("#9FB3D1")

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 2)
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(40), dp(24), dp(24))
        }

        root.addView(ImageView(this).apply {
            setImageResource(R.drawable.hida_logo)
            adjustViewBounds = true
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(8) }
        })

        root.addView(TextView(this).apply {
            text = "Dibuat oleh RevelationWH"
            textSize = 14f
            setTextColor(softText)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, dp(20))
        })

        status = TextView(this).apply {
            textSize = 15f
            setTextColor(Color.WHITE)
            setLineSpacing(0f, 1.2f)
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = GradientDrawable().apply {
                setColor(card); cornerRadius = dp(14).toFloat()
            }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(8) }
        }
        root.addView(status)

        fun btn(text: String, action: () -> Unit) {
            root.addView(Button(this).apply {
                this.text = text
                isAllCaps = false
                textSize = 15f
                setTypeface(typeface, android.graphics.Typeface.BOLD)
                setTextColor(bg)
                stateListAnimator = null
                val shape = GradientDrawable().apply {
                    setColor(orange); cornerRadius = dp(14).toFloat()
                }
                background = RippleDrawable(ColorStateList.valueOf(Color.argb(60, 255, 255, 255)), shape, null)
                setOnClickListener { action() }
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(52)
                ).apply { topMargin = dp(10) }
            })
        }

        btn("1. Izinkan tampil di atas aplikasi lain") {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            } else toast("Izin overlay sudah diberikan")
        }
        btn("2. Beri izin Shizuku") {
            when {
                !Shizuku.pingBinder() -> toast("Shizuku belum berjalan. Buka aplikasi Shizuku dan start dulu.")
                Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED -> toast("Izin sudah diberikan")
                else -> Shizuku.requestPermission(1)
            }
        }
        btn("3. Tampilkan D-pad") {
            if (!Settings.canDrawOverlays(this)) { toast("Izin overlay belum diberikan"); return@btn }
            val i = Intent(this, DpadService::class.java)
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i) else startService(i)
        }
        btn("Sembunyikan D-pad") { stopService(Intent(this, DpadService::class.java)) }

        setContentView(ScrollView(this).apply {
            setBackgroundColor(bg)
            isFillViewport = true
            addView(root)
        })
    }

    override fun onResume() {
        super.onResume()
        val overlay = Settings.canDrawOverlays(this)
        val running = Shizuku.pingBinder()
        val granted = running && Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
        fun m(ok: Boolean) = if (ok) "✓" else "✕"
        status.text = "${m(overlay)}  Izin overlay\n" +
            "${m(running)}  Shizuku berjalan\n" +
            "${m(granted)}  Izin Shizuku"
    }

    private fun toast(s: String) = Toast.makeText(this, s, Toast.LENGTH_LONG).show()
}
