package com.example.firesafety

import android.content.Intent
import android.os.Bundle
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.HandlerCompat
import androidx.core.view.WindowCompat

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splash_screen)

        // ✅ Modern way to hide status bar (full screen)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Enable full screen immersive mode
        enableEdgeToEdge()

        // ✅ Use HandlerCompat with main Looper instead of deprecated Handler()
        val handler = HandlerCompat.createAsync(Looper.getMainLooper())

        handler.postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 3000)
    }
}
