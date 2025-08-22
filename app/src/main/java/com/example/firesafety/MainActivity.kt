package com.example.firesafety

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<AppCompatButton>(R.id.btnTriangle).setOnClickListener {
            startActivity(Intent(this, FireTriangleActivity::class.java))
        }

        findViewById<AppCompatButton>(R.id.btnClass).setOnClickListener {
            startActivity(Intent(this, FireClassActivity::class.java))
        }

        findViewById<AppCompatButton>(R.id.btnExtinguisher).setOnClickListener {
            startActivity(Intent(this, ExtinguisherActivity::class.java))
        }

        findViewById<AppCompatButton>(R.id.btnAlarm).setOnClickListener {
            startActivity(Intent(this, AlarmActivity::class.java))
        }

        findViewById<AppCompatButton>(R.id.btnEvacuation).setOnClickListener {
            startActivity(Intent(this, EvacuationActivity::class.java))
        }

        findViewById<AppCompatButton>(R.id.btnEmergency).setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:101")
            startActivity(intent)
        }

        findViewById<AppCompatButton>(R.id.btnAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

    }
}