package com.example.acledaapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        findViewById<android.widget.ImageView>(R.id.btn_qr_scan)?.setOnClickListener {
            val intent = android.content.Intent(this, QRActivity::class.java)
            startActivity(intent)
        }

        findViewById<android.view.View>(R.id.btn_cards)?.setOnClickListener {
            val intent = android.content.Intent(this, AccountActivity::class.java)
            startActivity(intent)
        }

        findViewById<android.view.View>(R.id.btn_transfer)?.setOnClickListener {
            val intent = android.content.Intent(this, TransferActivity::class.java)
            startActivity(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            // Apply padding to content layout so it doesn't overlap with system bars
            // But keep the root padding 0 so the background image can be full screen
            findViewById<android.view.View>(R.id.content_layout)?.setPadding(
                0, 
                systemBars.top, 
                0, 
                0
            )
            // Bottom navigation already handles its own insets usually, 
            // but we can add padding to the scrollview container if needed.
            insets
        }
    }
}