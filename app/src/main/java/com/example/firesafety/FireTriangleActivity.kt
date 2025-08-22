package com.example.firesafety

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FireTriangleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fire_triangle)

        val fireImage = findViewById<ImageView>(R.id.fireImage)
        val explanationText = findViewById<TextView>(R.id.explanationText)
        val removeFuel = findViewById<Button>(R.id.removeFuel)
        val removeHeat = findViewById<Button>(R.id.removeHeat)
        val removeOxygen = findViewById<Button>(R.id.removeOxygen)

        val flicker = AnimationUtils.loadAnimation(this, R.anim.fire_flicker)
        fireImage.startAnimation(flicker)


        removeFuel.setOnClickListener {
            fireImage.setImageResource(R.drawable.ic_no_fire) // replace with extinguished fire image
            explanationText.text = "Without Fuel, the fire cannot continue!"
        }

        removeHeat.setOnClickListener {
            fireImage.setImageResource(R.drawable.ic_no_fire)
            explanationText.text = "Without Heat, the fire goes out!"
        }

        removeOxygen.setOnClickListener {
            fireImage.setImageResource(R.drawable.ic_no_fire)
            explanationText.text = "Without Oxygen, the fire suffocates!"
        }

        val resetFire = findViewById<Button>(R.id.resetFire)

        resetFire.setOnClickListener {
            fireImage.setImageResource(R.drawable.ic_fire)
            explanationText.text = "Fire needs Fuel, Heat, and Oxygen to burn."
        }

    }
}