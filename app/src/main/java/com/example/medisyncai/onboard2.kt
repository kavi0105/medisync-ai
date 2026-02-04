package com.example.medisyncai

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class onboard2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboard2)
        val buttonView: Button = findViewById(R.id.button)

        // Set an OnClickListener on the TextView
        buttonView.setOnClickListener {
            // Create an Intent to navigate to the next page
            val intent = Intent(this, onboard3::class.java) // Replace with your next activity
            startActivity(intent)
        }
    }

}