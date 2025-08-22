package com.example.firesafety

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class FireClassActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fire_class)

        val cardA: CardView = findViewById(R.id.cardClassA)
        val cardB: CardView = findViewById(R.id.cardClassB)
        val cardC: CardView = findViewById(R.id.cardClassC)
        val cardD: CardView = findViewById(R.id.cardClassD)
        val cardK: CardView = findViewById(R.id.cardClassK)

        // Set click listeners
        cardA.setOnClickListener {
            showDialog(
                "🔥 CLASS A – ORDINARY COMBUSTIBLES",
                """
        🏠 COMMON MATERIALS:
        • Wood, paper, cardboard
        • Cloth, fabric, upholstery
        • Trash, leaves, brush
        • Most plastics and rubber
        
        🧯 RECOMMENDED EXTINGUISHERS:
        ✅ Water (most effective)
        ✅ Foam (AFFF)
        ✅ Wet Chemical (where applicable)
        
        💡 PRO TIP:
        Water cools the burning material below its ignition temperature. These fires leave ash residue.
        """.trimIndent()
            )
        }

        cardB.setOnClickListener {
            showDialog(
                "🛢️ CLASS B – FLAMMABLE LIQUIDS & GASES",
                """
        ⛽ COMMON MATERIALS:
        • Petrol, diesel, kerosene
        • Oil-based paints & solvents
        • LPG, propane, butane
        • Alcohols and acetone
        
        🧯 RECOMMENDED EXTINGUISHERS:
        ✅ Foam (AFFF) - creates barrier
        ✅ CO₂ - displaces oxygen
        ✅ Dry Powder - interrupts reaction
        
        ⚠️ CRITICAL WARNING:
        ❌ NEVER use water jets - spreads fire!
        ❌ Water may cause explosive spattering
        
        💡 PRO TIP:
        These fires burn on the surface and don't leave ash. Turn off fuel source if safely possible.
        """.trimIndent()
            )
        }

        cardC.setOnClickListener {
            showDialog(
                "💨 CLASS C – FLAMMABLE GASES",
                """
        🔥 COMMON MATERIALS:
        • Propane, butane cylinders
        • Methane, natural gas
        • Hydrogen, acetylene
        • LPG installations
        
        🧯 RECOMMENDED EXTINGUISHERS:
        ✅ Dry Powder (specialized for gas)
        ✅ CO₂ (in enclosed spaces)
        
        🚨 SAFETY PROTOCOL:
        1️⃣ First priority: ISOLATE gas supply
        2️⃣ Evacuate immediate area
        3️⃣ Only fight fire if source controlled
        
        ⚠️ DANGER:
        Never extinguish gas fire unless you can stop the gas flow - creates explosion risk!
        """.trimIndent()
            )
        }

        cardD.setOnClickListener {
            showDialog(
                "🔩 CLASS D – COMBUSTIBLE METALS",
                """
        ⚗️ COMMON MATERIALS:
        • Magnesium, titanium
        • Sodium, potassium
        • Aluminum powder/shavings
        • Lithium, zirconium
        
        🧯 SPECIALIZED EXTINGUISHER:
        ✅ Class D Dry Powder ONLY
        (Copper powder, sodium chloride based)
        
        ☠️ EXTREME DANGER:
        ❌ NEVER use water - explosive reaction!
        ❌ NEVER use foam - violent reaction!
        ❌ NEVER use CO₂ - ineffective
        
        💡 PRO TIP:
        These fires burn extremely hot (2000°F+). Metal fires are rare but extremely dangerous. Call professionals immediately.
        """.trimIndent()
            )
        }

        cardK.setOnClickListener {
            showDialog(
                "🍳 CLASS K – COOKING OILS & FATS",
                """
        🔥 COMMON SOURCES:
        • Deep fryers, cooking oil
        • Vegetable oils, animal fats
        • Commercial kitchen equipment
        • Grease fires on stovetops
        
        🧯 SPECIALIZED EXTINGUISHER:
        ✅ Wet Chemical (K-Class) ONLY
        (Creates soap-like foam barrier)
        
        💥 EXTREME DANGER:
        ❌ NEVER use water - explosive spattering!
        ❌ Oil temperature can reach 700°F+
        ❌ Can cause severe burns from splashing
        
        🚨 EMERGENCY STEPS:
        1️⃣ Turn off heat source
        2️⃣ Cover with lid if safely possible
        3️⃣ Use wet chemical extinguisher
        4️⃣ Never move burning pan
        
        💡 PRO TIP:
        Most common kitchen fire. Oil fires reignite easily - monitor after extinguishing.
        """.trimIndent()
            )
        }
    }
        private fun showDialog(title: String, message: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}
