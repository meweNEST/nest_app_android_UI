package com.nesthamburg.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var consentCheckbox: CheckBox
    private lateinit var consentError: TextView
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        consentCheckbox = findViewById(R.id.consentCheckbox)
        consentError = findViewById(R.id.consentError)
        loginButton = findViewById(R.id.loginButton)

        // Hide error initially
        consentError.visibility = TextView.GONE

        loginButton.setOnClickListener {
            if (consentCheckbox.isChecked) {
                // Consent given, proceed to main activity
                consentError.visibility = TextView.GONE
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                // Show error message
                consentError.visibility = TextView.VISIBLE
            }
        }

        // Hide error when checkbox is checked
        consentCheckbox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                consentError.visibility = TextView.GONE
            }
        }
    }
}
