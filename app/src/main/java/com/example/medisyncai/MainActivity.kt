package com.example.medisyncai

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.ImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val imageView: ImageView = findViewById(R.id.imageView)

        // Set an OnClickListener on the TextView
        imageView.setOnClickListener {
            // Create an Intent to navigate to the next page
            val intent = Intent(this, onborad1::class.java) // Replace with your next activity
            startActivity(intent)
        }
    }
}