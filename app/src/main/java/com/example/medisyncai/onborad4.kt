package com.example.medisyncai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class onborad4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onborad4)
        val button1: Button = findViewById(R.id.button4)
        val button2: Button = findViewById(R.id.button3)

        // Set an OnClickListener for Button 1 to go to MainActivity
        button1.setOnClickListener {
            val intent = Intent(this, login::class.java)
            startActivity(intent)
        }

        // Set an OnClickListener for Button 2 to go to AnotherActivity
        button2.setOnClickListener {
            val intent = Intent(this, Signup::class.java)
            startActivity(intent)
        }
    }
}