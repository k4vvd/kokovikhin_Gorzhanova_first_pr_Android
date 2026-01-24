package com.example.first_project_Kokovikhin_Gorzhanova

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random
import com.example.first_project_Kokovikhin_Gorzhanova.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("MainActivity", "onCreate called")

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Log.d("MainActivity", "button2: ${binding.button2?.text}")
        Log.d("MainActivity", "textView: ${binding.textView?.text}")
        Log.d("MainActivity", "textView2: ${binding.textView2?.text}")

        binding.button2.setOnClickListener {
            Log.d("MainActivity", "Button clicked")

            val randomNumber = Random.nextInt(1, 7)
            Log.d("MainActivity", "Random number: $randomNumber")

            binding.textView2.text = randomNumber.toString()

            Log.d("MainActivity", "textView2 text is now: ${binding.textView2.text}")
        }
    }
}