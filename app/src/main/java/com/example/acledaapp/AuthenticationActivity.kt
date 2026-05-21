package com.example.acledaapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.view.View
import android.widget.TextView
import android.widget.ImageView
import android.widget.Toast

class AuthenticationActivity : AppCompatActivity() {
    private var enteredPin = ""
    private val maxPinLength = 6
    private lateinit var dots: List<View>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_authentication)

        dots = listOf(
            findViewById(R.id.dot1),
            findViewById(R.id.dot2),
            findViewById(R.id.dot3),
            findViewById(R.id.dot4),
            findViewById(R.id.dot5),
            findViewById(R.id.dot6)
        )

        setupKeypad()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.auth_main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupKeypad() {
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<TextView>(id)?.setOnClickListener { btn ->
                val digit = (btn as TextView).text.toString()
                onDigitPressed(digit)
            }
        }

        findViewById<TextView>(R.id.btn_clear)?.setOnClickListener {
            clearPin()
        }

        findViewById<ImageView>(R.id.btn_delete)?.setOnClickListener {
            onDeletePressed()
        }
    }

    private fun onDigitPressed(digit: String) {
        if (enteredPin.length < maxPinLength) {
            enteredPin += digit
            updateDots()
            
            if (enteredPin.length == maxPinLength) {
                // For this demo, let's accept any 6 digits
                // Or you can check: if (enteredPin == "123456")
                login()
            }
        }
    }

    private fun onDeletePressed() {
        if (enteredPin.isNotEmpty()) {
            enteredPin = enteredPin.substring(0, enteredPin.length - 1)
            updateDots()
        }
    }

    private fun clearPin() {
        enteredPin = ""
        updateDots()
    }

    private fun updateDots() {
        for (i in dots.indices) {
            if (i < enteredPin.length) {
                dots[i].alpha = 1.0f
            } else {
                dots[i].alpha = 0.3f
            }
        }
    }

    private fun login() {
        // Add a small delay for better feel
        findViewById<View>(android.R.id.content).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }, 200)
    }
}