package com.nesthamburg.app.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.nesthamburg.app.MainActivity
import com.nesthamburg.app.R

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val consentCheckbox = findViewById<CheckBox>(R.id.consentCheckbox)
        val consentError = findViewById<TextView>(R.id.consentError)

        loginButton.setOnClickListener {
            if (consentCheckbox.isChecked) {
                // Consent given, show house rules then proceed
                consentError.visibility = TextView.GONE
                showHouseRulesDialog()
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

        // Sign up link (optional)
        findViewById<TextView>(R.id.signUpLink)?.setOnClickListener {
            // Handle sign up navigation
        }
    }

    private fun showHouseRulesDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_house_rules, null)
        
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()
        
        // Make dialog background transparent to show rounded corners
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        
        dialogView.findViewById<Button>(R.id.gotItButton).setOnClickListener {
            dialog.dismiss()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
        
        dialog.show()
        
        // Set dialog width to 80% of screen width (20% smaller)
        val displayMetrics = resources.displayMetrics
        val width = (displayMetrics.widthPixels * 0.8).toInt()
        dialog.window?.setLayout(width, ViewGroup.LayoutParams.WRAP_CONTENT)
    }
}
