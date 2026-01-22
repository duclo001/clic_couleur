package com.example.projetgroupe5pourexamen

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var colorSquare: View
    private lateinit var toFirstActivityButton: Button

    private val colors = intArrayOf(Color.RED, Color.GREEN, Color.BLUE)
    private var currentColorIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        colorSquare = findViewById(R.id.color_square)
        toFirstActivityButton = findViewById(R.id.to_first_activity_button)

        if (savedInstanceState != null) {
            currentColorIndex = savedInstanceState.getInt("currentColorIndex", 0)
        }

        colorSquare.setBackgroundColor(colors[currentColorIndex])

        colorSquare.setOnClickListener {
            currentColorIndex = (currentColorIndex + 1) % colors.size
            colorSquare.setBackgroundColor(colors[currentColorIndex])
        }

        toFirstActivityButton.setOnClickListener {
            finish()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("currentColorIndex", currentColorIndex)
    }
}
