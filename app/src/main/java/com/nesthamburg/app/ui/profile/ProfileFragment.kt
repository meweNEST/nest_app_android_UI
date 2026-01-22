package com.nesthamburg.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.switchmaterial.SwitchMaterial
import com.nesthamburg.app.R

class ProfileFragment : Fragment() {

    // User data (in real app, this would come from a database or API)
    private var userName = "Melanie Schmidt"
    private var userEmail = "melanie@example.com"
    private var memberSince = "January 2026"
    private var membershipType = "Basic"
    private var totalBookings = 25
    private var favoriteDesk = "Sunny Corner Desk"
    private var favoriteDeskShort = "A3"
    
    // Booking data
    private var nextBookingDate = "Tomorrow at 9:00 AM"
    private var nextBookingDetails = "Desk A3 • Full Day"
    private var upcomingBookingsCount = 2
    private var pastBookingsCount = 22
    
    // Preferences
    private var spokenLanguage = "English"
    private var workspaceType = "Hot Desk"
    private var silentZonesPreferred = false
    private var windowSeatPreferred = false
    private var bookingReminderEnabled = true
    private var reminderTime = "1 hour before"
    private var standingDeskPreferred = false
    private var noiseSensitivity = "Medium"

    private lateinit var reminderTimeRow: LinearLayout

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Initialize profile header views
        val profilePhotoCircle = view.findViewById<TextView>(R.id.profilePhotoCircle)
        val profileName = view.findViewById<TextView>(R.id.profileName)
        val profileEmail = view.findViewById<TextView>(R.id.profileEmail)
        val profileMemberSince = view.findViewById<TextView>(R.id.profileMemberSince)
        val profileMembership = view.findViewById<TextView>(R.id.profileMembership)
        val profileLanguageRow = view.findViewById<LinearLayout>(R.id.profileLanguageRow)
        val profileLanguageValue = view.findViewById<TextView>(R.id.profileLanguageValue)
        
        // Booking views
        val nextBookingDateView = view.findViewById<TextView>(R.id.nextBookingDate)
        val nextBookingDetailsView = view.findViewById<TextView>(R.id.nextBookingDetails)
        val upcomingBookingsCountView = view.findViewById<TextView>(R.id.upcomingBookingsCount)
        val pastBookingsCountView = view.findViewById<TextView>(R.id.pastBookingsCount)
        val viewAllBookingsButton = view.findViewById<MaterialButton>(R.id.viewAllBookingsButton)
        
        // Stats views
        val statBookingsCount = view.findViewById<TextView>(R.id.statBookingsCount)
        val statFavoriteDesk = view.findViewById<TextView>(R.id.statFavoriteDesk)
        
        // Preference views
        val workspaceTypeRow = view.findViewById<LinearLayout>(R.id.workspaceTypeRow)
        val workspaceTypeValue = view.findViewById<TextView>(R.id.workspaceTypeValue)
        val silentZonesSwitch = view.findViewById<SwitchMaterial>(R.id.silentZonesSwitch)
        val windowSeatSwitch = view.findViewById<SwitchMaterial>(R.id.windowSeatSwitch)
        
        val bookingReminderSwitch = view.findViewById<SwitchMaterial>(R.id.bookingReminderSwitch)
        reminderTimeRow = view.findViewById(R.id.reminderTimeRow)
        val reminderTimeValue = view.findViewById<TextView>(R.id.reminderTimeValue)
        
        val standingDeskSwitch = view.findViewById<SwitchMaterial>(R.id.standingDeskSwitch)
        val noiseSensitivityRow = view.findViewById<LinearLayout>(R.id.noiseSensitivityRow)
        val noiseSensitivityValue = view.findViewById<TextView>(R.id.noiseSensitivityValue)
        
        val editProfileButton = view.findViewById<MaterialButton>(R.id.editProfileButton)
        val logoutButton = view.findViewById<MaterialButton>(R.id.logoutButton)
        
        // Set initial values - Profile Header
        val initials = userName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.joinToString("")
        profilePhotoCircle.text = initials
        profileName.text = userName
        profileEmail.text = userEmail
        profileMemberSince.text = "Member since $memberSince"
        profileMembership.text = "Membership: $membershipType"
        profileLanguageValue.text = spokenLanguage
        
        // Set booking values
        nextBookingDateView.text = nextBookingDate
        nextBookingDetailsView.text = nextBookingDetails
        upcomingBookingsCountView.text = upcomingBookingsCount.toString()
        pastBookingsCountView.text = pastBookingsCount.toString()
        
        // Set stats values
        statBookingsCount.text = totalBookings.toString()
        statFavoriteDesk.text = favoriteDeskShort
        
        // Set preference initial values
        workspaceTypeValue.text = workspaceType
        silentZonesSwitch.isChecked = silentZonesPreferred
        windowSeatSwitch.isChecked = windowSeatPreferred
        bookingReminderSwitch.isChecked = bookingReminderEnabled
        reminderTimeValue.text = reminderTime
        standingDeskSwitch.isChecked = standingDeskPreferred
        noiseSensitivityValue.text = noiseSensitivity
        
        // Apply custom colors to switches
        applyCustomSwitchColors(silentZonesSwitch)
        applyCustomSwitchColors(windowSeatSwitch)
        applyCustomSwitchColors(bookingReminderSwitch)
        applyCustomSwitchColors(standingDeskSwitch)
        
        // Update reminder time row visibility
        updateReminderTimeVisibility()
        
        // Edit Profile button
        editProfileButton.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Profile - Coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        // Language row in profile header
        profileLanguageRow.setOnClickListener {
            showSpokenLanguageDialog(profileLanguageValue)
        }
        
        // View All Bookings button
        viewAllBookingsButton.setOnClickListener {
            Toast.makeText(requireContext(), "View All Bookings - Coming soon!", Toast.LENGTH_SHORT).show()
        }
        
        // WORKSPACE PREFERENCES
        workspaceTypeRow.setOnClickListener {
            showWorkspaceTypeDialog(workspaceTypeValue)
        }
        
        silentZonesSwitch.setOnCheckedChangeListener { _, isChecked ->
            silentZonesPreferred = isChecked
            Toast.makeText(requireContext(), 
                "Silent zones ${if (isChecked) "enabled" else "disabled"}", 
                Toast.LENGTH_SHORT).show()
        }
        
        windowSeatSwitch.setOnCheckedChangeListener { _, isChecked ->
            windowSeatPreferred = isChecked
            Toast.makeText(requireContext(), 
                "Window seat preference ${if (isChecked) "enabled" else "disabled"}", 
                Toast.LENGTH_SHORT).show()
        }
        
        // NOTIFICATIONS
        bookingReminderSwitch.setOnCheckedChangeListener { _, isChecked ->
            bookingReminderEnabled = isChecked
            updateReminderTimeVisibility()
            Toast.makeText(requireContext(), 
                "Booking reminders ${if (isChecked) "enabled" else "disabled"}", 
                Toast.LENGTH_SHORT).show()
        }
        
        reminderTimeRow.setOnClickListener {
            showReminderTimeDialog(reminderTimeValue)
        }
        
        // ACCESSIBILITY & COMFORT
        standingDeskSwitch.setOnCheckedChangeListener { _, isChecked ->
            standingDeskPreferred = isChecked
            Toast.makeText(requireContext(), 
                "Standing desk preference ${if (isChecked) "enabled" else "disabled"}", 
                Toast.LENGTH_SHORT).show()
        }
        
        noiseSensitivityRow.setOnClickListener {
            showNoiseSensitivityDialog(noiseSensitivityValue)
        }
        
        // Logout button
        logoutButton.setOnClickListener {
            showLogoutDialog()
        }
    }
    
    private fun applyCustomSwitchColors(switch: SwitchMaterial) {
        switch.thumbTintList = resources.getColorStateList(R.color.switch_thumb_color, null)
        switch.trackTintList = resources.getColorStateList(R.color.switch_track_color, null)
    }
    
    private fun updateReminderTimeVisibility() {
        reminderTimeRow.visibility = if (bookingReminderEnabled) View.VISIBLE else View.GONE
    }
    
    private fun showSpokenLanguageDialog(languageValue: TextView) {
        val languages = arrayOf("English", "Spanish", "German", "Hebrew")
        
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Select Spoken Language")
            .setItems(languages) { dialog, which ->
                spokenLanguage = languages[which]
                languageValue.text = spokenLanguage
                Toast.makeText(requireContext(), "Language changed to $spokenLanguage", Toast.LENGTH_SHORT).show()
            }
            .show()
    }
    
    private fun showWorkspaceTypeDialog(workspaceTypeValue: TextView) {
        val types = arrayOf("Hot Desk", "Own Desk", "Private Office")
        
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Select Preferred Workspace Type")
            .setItems(types) { dialog, which ->
                workspaceType = types[which]
                workspaceTypeValue.text = workspaceType
                Toast.makeText(requireContext(), "Workspace type set to $workspaceType", Toast.LENGTH_SHORT).show()
            }
            .show()
    }
    
    private fun showReminderTimeDialog(reminderTimeValue: TextView) {
        val times = arrayOf("30 minutes before", "1 hour before", "2 hours before", "1 day before")
        
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Select Reminder Time")
            .setItems(times) { dialog, which ->
                reminderTime = times[which]
                reminderTimeValue.text = reminderTime
                Toast.makeText(requireContext(), "Reminder time set to $reminderTime", Toast.LENGTH_SHORT).show()
            }
            .show()
    }
    
    private fun showNoiseSensitivityDialog(noiseSensitivityValue: TextView) {
        val levels = arrayOf("High", "Medium", "Low")
        
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Select Noise Sensitivity")
            .setItems(levels) { dialog, which ->
                noiseSensitivity = levels[which]
                noiseSensitivityValue.text = noiseSensitivity
                Toast.makeText(requireContext(), "Noise sensitivity set to $noiseSensitivity", Toast.LENGTH_SHORT).show()
            }
            .show()
    }
    
    private fun showLogoutDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Log Out")
            .setMessage("Are you sure you want to log out?")
            .setPositiveButton("Log Out") { dialog, which ->
                Toast.makeText(requireContext(), "Logged out successfully", Toast.LENGTH_SHORT).show()
                // In a real app, you would navigate to login screen here
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
