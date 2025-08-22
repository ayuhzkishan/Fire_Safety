package com.example.firesafety

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView


class ExtinguisherActivity : AppCompatActivity() {

    private lateinit var flameAnimation: LottieAnimationView
    private lateinit var statusText: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var btnReset: Button
    private lateinit var btnHint: Button
    private lateinit var tvScore: TextView
    private lateinit var firee: LinearLayout

    private var flameStrength = 100
    private var correctExtinguisher = "A"
    private var selectedExtinguisher: String? = null
    private var score = 0

    // Fire scenarios
    private val fireScenarios = listOf(
        "Wood, paper, cloth 🔥" to ("A" to "Use Class A for common combustibles."),
        "Flammable liquids (Petrol, Paint) 🛢️" to ("B" to "Use Class B for flammable liquids."),
        "Electrical fire ⚡" to ("C" to "Use Class C for electrical fires."),
        "Metal fire (Magnesium, Sodium) ⚙️" to ("D" to "Use Class D for burning metals."),
        "Cooking oil / Kitchen fire 🍳" to ("K" to "Use Class K for kitchen/grease fires.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_extinguisher)

        flameAnimation = findViewById(R.id.fireAnimation)
        statusText = findViewById(R.id.statusText)
        progressBar = findViewById(R.id.fireProgress)
        btnReset = findViewById(R.id.btnReset)
        btnHint = findViewById(R.id.btnHint)
        firee = findViewById(R.id.firee)

        tvScore = TextView(this).apply {
            text = "Score: 0"
            textSize = 16f
            setTextColor(resources.getColor(android.R.color.white))
        }

        progressBar.max = 100
        startNewScenario()

        firee.setOnClickListener { handleTap() }

        findViewById<Button>(R.id.btnA).setOnClickListener { checkExtinguisher("A") }
        findViewById<Button>(R.id.btnB).setOnClickListener { checkExtinguisher("B") }
        findViewById<Button>(R.id.btnC).setOnClickListener { checkExtinguisher("C") }
        findViewById<Button>(R.id.btnD).setOnClickListener { checkExtinguisher("D") }
        findViewById<Button>(R.id.btnK).setOnClickListener { checkExtinguisher("K") }

        btnReset.setOnClickListener { startNewScenario() }
        btnHint.setOnClickListener { showHint() }
    }

    private fun checkExtinguisher(choice: String) {
        selectedExtinguisher = choice
        Toast.makeText(this, "🧯 Selected Extinguisher: $choice", Toast.LENGTH_SHORT).show()
    }

    private fun handleTap() {
        if (selectedExtinguisher == null) {
            Toast.makeText(this, "❗ Select an extinguisher first!", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedExtinguisher == correctExtinguisher) {
            flameStrength -= 10
            statusText.text = "✅ Good hit! Fire down to $flameStrength%"
        } else {
            flameStrength += 5
            statusText.text = "❌ Wrong extinguisher! Fire up to $flameStrength%"
        }

        if (flameStrength < 0) flameStrength = 0
        if (flameStrength > 150) flameStrength = 150
        progressBar.progress = flameStrength

        val scale = flameStrength / 100f
        flameAnimation.scaleX = scale.coerceAtLeast(0.3f)
        flameAnimation.scaleY = scale.coerceAtLeast(0.3f)

        when {
            flameStrength <= 0 -> {
                score += 10
                statusText.text = "🎉 Fire Extinguished! (+10 points)"
                flameAnimation.pauseAnimation()
                flameAnimation.visibility = View.INVISIBLE
                Toast.makeText(this, "Current Score: $score", Toast.LENGTH_SHORT).show()
                flameAnimation.postDelayed({ startNewScenario() }, 2000)
            }
            flameStrength >= 150 -> {
                score -= 5
                statusText.text = "💀 Fire out of control! (-5 points)"
                flameAnimation.pauseAnimation()
                flameAnimation.visibility = View.INVISIBLE
                Toast.makeText(this, "Current Score: $score", Toast.LENGTH_SHORT).show()
                flameAnimation.postDelayed({ startNewScenario() }, 2000)
            }
        }
    }

    private fun startNewScenario() {
        flameStrength = 100
        progressBar.progress = flameStrength
        selectedExtinguisher = null
        flameAnimation.visibility = View.VISIBLE
        flameAnimation.setAnimation(R.raw.fire_animation)
        flameAnimation.playAnimation()
        flameAnimation.scaleX = 1f
        flameAnimation.scaleY = 1f

        val (scenario, data) = fireScenarios.random()
        correctExtinguisher = data.first
        currentHint = data.second
        statusText.text = "🔥 Fire Type: $scenario\n👉 Select extinguisher & tap fire!"
    }

    private var currentHint = ""

    private fun showHint() {
        Toast.makeText(this, "💡 Hint: $currentHint", Toast.LENGTH_LONG).show()
    }
}
