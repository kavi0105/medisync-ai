package com.example.medisyncai

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class onborad1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onborad1)
        val buttonView: Button = findViewById(R.id.button1)

        // Set an OnClickListener on the TextView
        buttonView.setOnClickListener {
            // Create an Intent to navigate to the next page
            val intent = Intent(this, onboard2::class.java) // Replace with your next activity
            startActivity(intent)
        }
    }
}