package com.example.androidintentstaskusingxmlfornsdaamadprojectb01

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.androidintentstaskusingxmlfornsdaamadprojectb01.databinding.ActivitySecondBinding
class SecondActivity : AppCompatActivity() {
    // SecondActivity represents the second screen

    private lateinit var binding: ActivitySecondBinding
    // Declare ViewBinding variable for second screen

    override fun onCreate(savedInstanceState: Bundle?) {
        // Runs when second screen opens

        super.onCreate(savedInstanceState)
        // Call parent setup

        binding = ActivitySecondBinding.inflate(layoutInflater)
        // Connect XML layout with Kotlin using ViewBinding

        setContentView(binding.root)
        // Display second screen layout
    }
}
