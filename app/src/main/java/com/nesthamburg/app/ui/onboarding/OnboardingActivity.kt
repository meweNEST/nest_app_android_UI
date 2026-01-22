package com.nesthamburg.app.ui.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import android.widget.TextView
import com.nesthamburg.app.R
import com.nesthamburg.app.ui.login.LoginActivity
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout
    private lateinit var skipButton: TextView
    private lateinit var topLogo: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)
        tabLayout = findViewById(R.id.tabLayout)
        skipButton = findViewById(R.id.skipButton)
        topLogo = findViewById(R.id.topLogo)

        // Set up ViewPager with adapter
        val adapter = OnboardingAdapter(this)
        viewPager.adapter = adapter

        // Connect TabLayout with ViewPager for dots indicator
        TabLayoutMediator(tabLayout, viewPager) { _, _ -> }.attach()

        // Skip button click listener
        skipButton.setOnClickListener {
            finishOnboarding()
        }

        // Handle page changes
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                
                when (position) {
                    0 -> {
                        // First slide - hide top logo
                        topLogo.visibility = View.GONE
                        skipButton.visibility = View.VISIBLE
                        tabLayout.visibility = View.VISIBLE
                    }
                    4 -> {
                        // Last slide - show logo, hide skip and dots
                        topLogo.visibility = View.VISIBLE
                        skipButton.visibility = View.GONE
                        tabLayout.visibility = View.GONE
                        
                        // Auto-navigate to login after 1.5 seconds
                        viewPager.postDelayed({
                            finishOnboarding()
                        }, 1500)
                    }
                    else -> {
                        // Slides 2-4 - show logo, skip, and dots
                        topLogo.visibility = View.VISIBLE
                        skipButton.visibility = View.VISIBLE
                        tabLayout.visibility = View.VISIBLE
                    }
                }
            }
        })
    }

    private fun finishOnboarding() {
        // Navigate to Login
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }
}
