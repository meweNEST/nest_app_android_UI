package com.nesthamburg.app.ui.schedule

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.DialogFragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nesthamburg.app.R
import com.nesthamburg.app.data.model.Desk
import java.text.SimpleDateFormat
import java.util.*

class BookingDialogFragment : DialogFragment() {

    private lateinit var desk: Desk
    private var selectedDate: Date = Date()
    
    private lateinit var countdownTimer: TextView
    private lateinit var workspaceName: TextView
    private lateinit var workspaceFeatures: LinearLayout
    private lateinit var bookingDate: TextView
    private lateinit var bookingTime: TextView
    private lateinit var basePrice: TextView
    private lateinit var totalCost: TextView
    
    private lateinit var extraMonitor: CheckBox
    private lateinit var extraKeyboard: CheckBox
    private lateinit var extraLocker: CheckBox
    private lateinit var extraCoffee: CheckBox
    private lateinit var extraChildcare: CheckBox
    
    private lateinit var bookingConsentCheckbox: CheckBox
    private lateinit var bookingConsentError: TextView
    
    private lateinit var confirmButton: MaterialButton
    private lateinit var cancelButton: MaterialButton
    
    private var timer: CountDownTimer? = null
    
    private val extraPrices = mapOf(
        "monitor" to 5.0,
        "keyboard" to 3.0,
        "locker" to 2.0,
        "coffee" to 7.0,
        "childcare" to 40.0
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_booking, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Initialize views
        countdownTimer = view.findViewById(R.id.countdownTimer)
        workspaceName = view.findViewById(R.id.workspaceName)
        workspaceFeatures = view.findViewById(R.id.workspaceFeatures)
        bookingDate = view.findViewById(R.id.bookingDate)
        bookingTime = view.findViewById(R.id.bookingTime)
        basePrice = view.findViewById(R.id.basePrice)
        totalCost = view.findViewById(R.id.totalCost)
        
        extraMonitor = view.findViewById(R.id.extraMonitor)
        extraKeyboard = view.findViewById(R.id.extraKeyboard)
        extraLocker = view.findViewById(R.id.extraLocker)
        extraCoffee = view.findViewById(R.id.extraCoffee)
        extraChildcare = view.findViewById(R.id.extraChildcare)
        
        bookingConsentCheckbox = view.findViewById(R.id.bookingConsentCheckbox)
        bookingConsentError = view.findViewById(R.id.bookingConsentError)
        
        confirmButton = view.findViewById(R.id.confirmBookingButton)
        cancelButton = view.findViewById(R.id.cancelBookingButton)
        
        // Hide error initially
        bookingConsentError.visibility = View.GONE
        
        // Start countdown timer (5 minutes = 300000 milliseconds)
        startCountdownTimer()
        
        // Set desk information
        workspaceName.text = desk.name
        
        // Add workspace features dynamically
        workspaceFeatures.removeAllViews()
        desk.features.forEach { feature ->
            val featureText = TextView(requireContext()).apply {
                text = "✓ ${feature.displayName}"
                textSize = 14f
                setTextColor(resources.getColor(R.color.dark_text, null))
                setPadding(0, 8, 0, 8)
            }
            workspaceFeatures.addView(featureText)
        }
        
        val dateFormat = SimpleDateFormat("EEEE, MMMM d, yyyy", Locale.getDefault())
        bookingDate.text = dateFormat.format(selectedDate)
        
        bookingTime.text = "9:00 AM - 5:00 PM"
        
        basePrice.text = "${desk.pricePerDay.toInt()}€"
        
        updateTotalCost()
        
        // Setup checkbox listeners
        extraMonitor.setOnCheckedChangeListener { _, _ -> updateTotalCost() }
        extraKeyboard.setOnCheckedChangeListener { _, _ -> updateTotalCost() }
        extraLocker.setOnCheckedChangeListener { _, _ -> updateTotalCost() }
        extraCoffee.setOnCheckedChangeListener { _, _ -> updateTotalCost() }
        extraChildcare.setOnCheckedChangeListener { _, _ -> updateTotalCost() }
        
        // Hide error when consent checkbox is checked
        bookingConsentCheckbox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                bookingConsentError.visibility = View.GONE
            }
        }
        
        // Confirm button
        confirmButton.setOnClickListener {
            if (bookingConsentCheckbox.isChecked) {
                // Consent given, proceed with booking
                bookingConsentError.visibility = View.GONE
                timer?.cancel()
                showConfirmationDialog()
            } else {
                // Show error message
                bookingConsentError.visibility = View.VISIBLE
            }
        }
        
        // Cancel button
        cancelButton.setOnClickListener {
            timer?.cancel()
            dismiss()
        }
    }
    
    private fun startCountdownTimer() {
        timer = object : CountDownTimer(300000, 1000) { // 5 minutes
            override fun onTick(millisUntilFinished: Long) {
                val minutes = (millisUntilFinished / 1000) / 60
                val seconds = (millisUntilFinished / 1000) % 60
                countdownTimer.text = String.format("%d:%02d", minutes, seconds)
            }

            override fun onFinish() {
                countdownTimer.text = "0:00"
                MaterialAlertDialogBuilder(requireContext())
                    .setTitle("Reservation Expired")
                    .setMessage("Your reservation has expired. Please start a new booking.")
                    .setPositiveButton("OK") { _, _ ->
                        dismiss()
                    }
                    .setCancelable(false)
                    .show()
            }
        }.start()
    }
    
    private fun updateTotalCost() {
        var total = desk.pricePerDay
        
        if (extraMonitor.isChecked) total += extraPrices["monitor"] ?: 0.0
        if (extraKeyboard.isChecked) total += extraPrices["keyboard"] ?: 0.0
        if (extraLocker.isChecked) total += extraPrices["locker"] ?: 0.0
        if (extraCoffee.isChecked) total += extraPrices["coffee"] ?: 0.0
        if (extraChildcare.isChecked) total += extraPrices["childcare"] ?: 0.0
        
        totalCost.text = "${total.toInt()}€"
    }
    
    private fun showConfirmationDialog() {
        val confirmationView = layoutInflater.inflate(R.layout.dialog_booking_confirmation, null)
        
        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setView(confirmationView)
            .setCancelable(false)
            .create()
        
        val sendEmailButton = confirmationView.findViewById<MaterialButton>(R.id.sendEmailButton)
        val closeButton = confirmationView.findViewById<MaterialButton>(R.id.closeButton)
        
        sendEmailButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:sam@nest-hamburg.com")
                putExtra(Intent.EXTRA_SUBJECT, "Special Request for Booking - ${desk.name}")
                putExtra(Intent.EXTRA_TEXT, "Hi Sam,\n\nI have a special request for my upcoming booking:\n\n")
            }
            startActivity(Intent.createChooser(intent, "Send Email"))
        }
        
        closeButton.setOnClickListener {
            dialog.dismiss()
            dismiss()
        }
        
        dialog.show()
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        timer?.cancel()
    }
    
    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
    
    companion object {
        fun newInstance(desk: Desk, selectedDate: Date?): BookingDialogFragment {
            return BookingDialogFragment().apply {
                this.desk = desk
                this.selectedDate = selectedDate ?: Date()
            }
        }
    }
}
