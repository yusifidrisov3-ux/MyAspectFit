package com.myaspectfit

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import rikka.shizuku.Shizuku

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val statusView = TextView(this).apply {
            textSize = 18f
            setPadding(48, 96, 48, 96)
            text = if (Shizuku.pingBinder()) {
                "MyAspectFit hazır — Shizuku bağlı"
            } else {
                "MyAspectFit hazır — Shizuku bekleniyor"
            }
        }
        setContentView(statusView)
    }
}
