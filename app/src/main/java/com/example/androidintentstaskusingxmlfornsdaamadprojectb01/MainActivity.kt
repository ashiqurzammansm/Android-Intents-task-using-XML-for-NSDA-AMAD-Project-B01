package com.example.androidintentstaskusingxmlfornsdaamadprojectb01

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.androidintentstaskusingxmlfornsdaamadprojectb01.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    // MainActivity is the first screen of the app

    private lateinit var binding: ActivityMainBinding
    // Declare ViewBinding variable (will connect XML views safely)

    override fun onCreate(savedInstanceState: Bundle?) {
        // This function runs when the screen is created

        super.onCreate(savedInstanceState)
        // Call parent Activity setup

        binding = ActivityMainBinding.inflate(layoutInflater)
        // Inflate (connect) XML layout using ViewBinding

        setContentView(binding.root)
        // Set the connected layout on the screen

        binding.btnNext.setOnClickListener {
            // Set click listener on the button

//            val intent = Intent(this, SecondActivity::class.java)
            val intent = Intent(this, SecondActivity::class.java)
            // Create Intent:
            // this = current screen
            // SecondActivity = destination screen

            startActivity(intent)
            // Start (open) SecondActivity
        }
    }
}
