package com.example.firesafety

import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView
import kotlin.random.Random

class AlarmActivity : AppCompatActivity() {

    private lateinit var smokeLevelText: TextView
    private lateinit var statusText: TextView
    private lateinit var alarmAnimation: LottieAnimationView
    private lateinit var generatorButton: Button
    private var alarmSound: MediaPlayer? = null
    private lateinit var placeholderIcon: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alarm)

        smokeLevelText = findViewById(R.id.smokeLevelText)
        statusText = findViewById(R.id.statusText)
        alarmAnimation = findViewById(R.id.alarmAnimation)
        generatorButton = findViewById(R.id.generatorButton)
        placeholderIcon = findViewById(R.id.placeholderIcon)

        // Prepare siren sound
        alarmSound = MediaPlayer.create(this, R.raw.siren) // put siren.mp3 in res/raw

        generatorButton.setOnClickListener {
            simulateSmokeDetector()
        }
    }

    private fun simulateSmokeDetector() {
        val smokeLevel = Random.nextInt(0, 101)
        smokeLevelText.text = "Smoke Level: $smokeLevel"

        if (smokeLevel > 70) {
            statusText.text = "🚨 Fire Alarm Triggered! Smoke detected!"
            placeholderIcon.visibility = View.GONE

            // Restart animation properly
            alarmAnimation.visibility = View.VISIBLE
            alarmAnimation.cancelAnimation()
            alarmAnimation.progress = 0f
            alarmAnimation.playAnimation()

            // Restart sound properly
            alarmSound?.stop()
            alarmSound?.prepare()
            alarmSound?.start()

            // Auto-stop after 5s
            alarmAnimation.postDelayed({
                alarmAnimation.cancelAnimation()
                alarmAnimation.visibility = View.GONE
                alarmSound?.stop()
                alarmSound?.prepare()
                statusText.text = "System reset. Press Generator again."
                placeholderIcon.visibility = View.VISIBLE
            }, 8000)

        } else {
            statusText.text = "✅ Safe: No smoke detected."
            placeholderIcon.visibility = View.VISIBLE
            alarmAnimation.cancelAnimation()
            alarmAnimation.visibility = View.GONE
            alarmSound?.stop()
            alarmSound?.prepare()
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        alarmSound?.release()
    }
}
