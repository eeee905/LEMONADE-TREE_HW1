package com.example.hw1_b11330103

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var textInstruction: TextView
    private lateinit var imageLemon: ImageView
    private lateinit var textCount: TextView

    private var currentStep = 1
    private var squeezeCount = 0
    private var squeezeTarget = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textInstruction = findViewById(R.id.textInstruction)
        imageLemon = findViewById(R.id.imageLemon)
        textCount = findViewById(R.id.textCount)

        updateSqueezeCount()

        imageLemon.setOnClickListener {
            when (currentStep) {
                1 -> {
                    currentStep = 2
                    squeezeCount = 0
                    squeezeTarget = (2..4).random()
                    textInstruction.text = getString(R.string.squeeze_lemon)
                    imageLemon.setImageResource(R.drawable.lemon_squeeze)
                    updateSqueezeCount()
                }

                2 -> {
                    squeezeCount++
                    updateSqueezeCount()

                    if (squeezeCount >= squeezeTarget) {
                        currentStep = 3
                        textInstruction.text = getString(R.string.drink_lemonade)
                        imageLemon.setImageResource(R.drawable.lemon_drink)
                        updateSqueezeCount()
                    }
                }

                3 -> {
                    currentStep = 4
                    textInstruction.text = getString(R.string.restart)
                    imageLemon.setImageResource(R.drawable.lemon_restart)
                    updateSqueezeCount()
                }

                4 -> {
                    currentStep = 1
                    textInstruction.text = getString(R.string.tap_tree)
                    imageLemon.setImageResource(R.drawable.lemon_tree)
                    updateSqueezeCount()
                }
            }
        }
    }

    private fun updateSqueezeCount() {
        val remaining = squeezeTarget - squeezeCount

        if (currentStep == 2 && remaining > 0) {
            textCount.visibility = View.VISIBLE
            textCount.text = remaining.toString()
        } else {
            textCount.visibility = View.GONE
        }
    }
}