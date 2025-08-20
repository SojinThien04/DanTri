package com.example.appdantri

import android.content.Intent
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val webView = findViewById<WebView>(R.id.webView)
        val btnHome = findViewById<ImageView>(R.id.btnHome)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnSettings = findViewById<ImageView>(R.id.btnSettings)

        webView.webViewClient = WebViewClient()
        webView.settings.javaScriptEnabled = true
        webView.loadUrl("https://dantri.com.vn")

        btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnSettings.setOnClickListener {
            val intent = Intent(this, setting::class.java)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finishAffinity() // đóng toàn bộ activity, thoát app
        }
    }
}
