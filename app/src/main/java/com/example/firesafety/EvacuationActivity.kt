package com.example.firesafety

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EvacuationActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvScenario: TextView
    private lateinit var btnOption1: Button
    private lateinit var btnOption2: Button
    private lateinit var btnOption3: Button
    private lateinit var tvStatus: TextView
    private lateinit var tvScore: TextView
    private lateinit var btnRestart: Button
    private lateinit var btnHint: Button

    private var score = 0
    private var currentNodeId = "start"

    // --- Adventure Map ---
    private val storyMap: Map<String, StoryNode> = mapOf(
        "start" to StoryNode(
            "You hear the fire alarm. What do you do?",
            listOf("Run to the elevator", "Use the staircase", "Ignore and continue working"),
            listOf("elevator", "stairs", "ignore"),
            hint = "⚠️ Never use elevators during a fire!"
        ),
        "elevator" to StoryNode(
            "The elevator stops working due to the fire! You're trapped.",
            emptyList(), emptyList(),
            ending = true, scoreChange = -5
        ),
        "stairs" to StoryNode(
            "Smoke fills the staircase. Do you crawl low or run fast?",
            listOf("Crawl low under the smoke", "Run quickly upward"),
            listOf("crawl", "run"),
            hint = "🔥 Smoke rises, stay low to survive."
        ),
        "ignore" to StoryNode(
            "The fire spreads quickly. You're trapped in your office.",
            emptyList(), emptyList(),
            ending = true, scoreChange = -5
        ),
        "crawl" to StoryNode(
            "You safely crawl under the smoke. At the exit door, what do you do?",
            listOf("Open it immediately", "Check with back of hand"),
            listOf("open", "check"),
            hint = "🚪 Always check if doors are hot before opening.",
            scoreChange = +10
        ),
        "run" to StoryNode(
            "You inhaled too much smoke while running... you collapsed.",
            emptyList(), emptyList(),
            ending = true, scoreChange = -5
        ),
        "open" to StoryNode(
            "The door was burning hot! You get severe burns.",
            emptyList(), emptyList(),
            ending = true, scoreChange = -5
        ),
        "check" to StoryNode(
            "The door is safe to open. You exit, but the hallway is blocked by fire. What next?",
            listOf("Look for another exit", "Break a window and signal for help"),
            listOf("altExit", "windowSignal"),
            scoreChange = +10
        ),
        "altExit" to StoryNode(
            "You find a fire escape route. Do you take it?",
            listOf("Yes, use fire escape", "No, return back"),
            listOf("escapeSafe", "returnRoom"),
            scoreChange = +10
        ),
        "windowSignal" to StoryNode(
            "You break the window and wave for help. Firefighters see you!",
            emptyList(), emptyList(),
            ending = true, safeEnding = true, scoreChange = +5
        ),
        "escapeSafe" to StoryNode(
            "You use the fire escape and safely reach outside. 🎉",
            emptyList(), emptyList(),
            ending = true, safeEnding = true, scoreChange = +15
        ),
        "returnRoom" to StoryNode(
            "You return to a room and block the smoke by covering gaps. Firefighters rescue you later.",
            emptyList(), emptyList(),
            ending = true, safeEnding = true, scoreChange = +5
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_evacuation)

        // Initialize Views
        tvTitle = findViewById(R.id.tvTitle)
        tvScenario = findViewById(R.id.tvScenario)
        btnOption1 = findViewById(R.id.btnOption1)
        btnOption2 = findViewById(R.id.btnOption2)
        btnOption3 = findViewById(R.id.btnOption3)
        tvStatus = findViewById(R.id.tvStatus)
        tvScore = findViewById(R.id.tvScore)
        btnRestart = findViewById(R.id.btnRestart)
        btnHint = findViewById(R.id.btnHint)

        loadNode("start")

        btnOption1.setOnClickListener { onChoiceSelected(0) }
        btnOption2.setOnClickListener { onChoiceSelected(1) }
        btnOption3.setOnClickListener { onChoiceSelected(2) }

        btnRestart.setOnClickListener {
            score = 0
            tvScore.text = "Score: $score"
            loadNode("start")
            btnRestart.visibility = View.GONE
        }

        btnHint.setOnClickListener {
            val node = storyMap[currentNodeId]
            tvStatus.text = node?.hint ?: "No hints here!"
        }
    }

    private fun loadNode(nodeId: String) {
        currentNodeId = nodeId
        val node = storyMap[nodeId] ?: return

        tvScenario.text = node.text
        tvStatus.text = "Make your choice."

        // Apply score update
        if (node.scoreChange != 0) {
            score += node.scoreChange
            if (score < 0) score = 0
            tvScore.text = "Score: $score"
        }

        if (node.ending) {
            btnOption1.visibility = View.GONE
            btnOption2.visibility = View.GONE
            btnOption3.visibility = View.GONE

            if (node.safeEnding) {
                tvStatus.text = "✅ Safe Outcome!"
            } else {
                tvStatus.text = "❌ Bad Outcome!"
            }
            btnRestart.visibility = View.VISIBLE
        } else {
            // Show options
            val opts = node.options
            val ids = listOf(btnOption1, btnOption2, btnOption3)

            for (i in ids.indices) {
                if (i < opts.size) {
                    ids[i].text = opts[i]
                    ids[i].visibility = View.VISIBLE
                } else {
                    ids[i].visibility = View.GONE
                }
            }
        }
    }

    private fun onChoiceSelected(choiceIndex: Int) {
        val node = storyMap[currentNodeId] ?: return
        if (choiceIndex < node.next.size) {
            val nextId = node.next[choiceIndex]
            loadNode(nextId)
        }
    }

    data class StoryNode(
        val text: String,
        val options: List<String>,
        val next: List<String>,
        val ending: Boolean = false,
        val safeEnding: Boolean = false,
        val hint: String? = null,
        val scoreChange: Int = 0
    )
}
