package com.example.medisyncai

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        val imageView: ImageView = findViewById(R.id.navProfile)

        // Set an OnClickListener on the TextView
        imageView.setOnClickListener {
            // Create an Intent to navigate to the next page
            val intent = Intent(this, Profile::class.java) // Replace with your next activity
            startActivity(intent)
        }
    }
}