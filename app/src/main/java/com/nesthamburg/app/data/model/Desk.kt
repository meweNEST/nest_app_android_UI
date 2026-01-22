package com.nesthamburg.app.data.model

import java.util.Date

data class Desk(
    val id: String,
    val name: String,
    val category: DeskCategory,
    val features: List<DeskFeature>,
    val availableSlots: Int,
    val totalSlots: Int,
    val pricePerDay: Double,
    val availableDates: List<Date>
)

enum class DeskCategory(val displayName: String) {
    HOT_DESK("Hot Desk"),
    PRIVATE_OFFICE("Private Office Room"),
    OWN_DESK("Own Desk")
}

enum class DeskFeature(val displayName: String, val iconRes: Int) {
    BABY_FRIENDLY("Baby-Friendly", android.R.drawable.ic_menu_info_details), // TODO: Replace with custom icon
    WIFI("Super Fast WiFi", android.R.drawable.ic_menu_info_details), // TODO: Replace with custom icon
    SILENT("Quiet Area", android.R.drawable.ic_menu_info_details), // TODO: Replace with custom icon
    OPEN_SPACE("Open Space", android.R.drawable.ic_menu_info_details) // TODO: Replace with custom icon
}
