package com.nesthamburg.app

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.nesthamburg.app.ui.onboarding.OnboardingActivity

class SplashActivity : AppCompatActivity() {
    
    private lateinit var logoImage: ImageView
    private lateinit var sloganText: TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        
        logoImage = findViewById(R.id.splashLogo)
        sloganText = findViewById(R.id.splashSlogan)
        
        // Fade in animation
        logoImage.alpha = 0f
        sloganText.alpha = 0f
        
        logoImage.animate()
            .alpha(1f)
            .setDuration(800)
            .setInterpolator(DecelerateInterpolator())
            .start()
        
        sloganText.animate()
            .alpha(1f)
            .setDuration(800)
            .setStartDelay(400)
            .setInterpolator(DecelerateInterpolator())
            .start()
        
        // Navigate to OnboardingActivity after 2 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, OnboardingActivity::class.java)
            startActivity(intent)
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 2000)
    }
}
