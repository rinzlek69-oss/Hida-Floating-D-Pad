package com.example.floatingdpad

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import rikka.shizuku.Shizuku

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (24 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 2, pad, pad)
        }
        status = TextView(this).apply { textSize = 16f }
        root.addView(status)

        fun btn(text: String, action: () -> Unit) = Button(this).apply {
            this.text = text
            setOnClickListener { action() }
            root.addView(this)
        }

        btn("1. Izinkan tampil di atas aplikasi lain") {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            }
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
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        val overlay = Settings.canDrawOverlays(this)
        val running = Shizuku.pingBinder()
        val granted = running && Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
        status.text = "Overlay: ${if (overlay) "OK" else "belum"}\n" +
            "Shizuku berjalan: ${if (running) "ya" else "tidak"}\n" +
            "Izin Shizuku: ${if (granted) "OK" else "belum"}\n"
    }

    private fun toast(s: String) = Toast.makeText(this, s, Toast.LENGTH_LONG).show()
}
