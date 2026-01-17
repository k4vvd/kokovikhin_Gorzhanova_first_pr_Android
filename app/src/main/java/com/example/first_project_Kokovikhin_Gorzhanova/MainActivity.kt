package com.example.first_project_Kokovikhin_Gorzhanova

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)


        val textView = findViewById<TextView>(R.id.textView2)
        val button = findViewById<Button>(R.id.button2)


        button.setOnClickListener {

// Случайное число от 1 до 6
            val randomNumber = Random.nextInt(1, 7)

            textView.text = "Выпало число: $randomNumber"
        }
    }
}
