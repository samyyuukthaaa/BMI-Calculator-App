package com.example.bmicalculator2

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val weight = findViewById<EditText>(R.id.weight)
        val height = findViewById<EditText>(R.id.height)
        val button = findViewById<Button>(R.id.calcBtn)
        val result = findViewById<TextView>(R.id.result)

        button.setOnClickListener {

            val w = weight.text.toString()
            val h = height.text.toString()

            if (w.isEmpty() || h.isEmpty()) {
                result.text = "Please enter both values"
                return@setOnClickListener
            }

            val weightValue = w.toFloat()
            val heightValue = h.toFloat()

            val bmi = weightValue / (heightValue * heightValue)

            val category = when {
                bmi < 18.5 -> "Underweight"
                bmi < 24.9 -> "Normal"
                bmi < 29.9 -> "Overweight"
                else -> "Obese"
            }

            result.text = "BMI: %.2f\nCategory: %s".format(bmi, category)
        }
    }
}