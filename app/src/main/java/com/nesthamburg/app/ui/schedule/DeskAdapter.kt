package com.nesthamburg.app.ui.schedule

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.nesthamburg.app.R
import com.nesthamburg.app.data.model.Desk

class DeskAdapter(
    private var desks: List<Desk>,
    private val onBookClick: (Desk) -> Unit
) : RecyclerView.Adapter<DeskAdapter.DeskViewHolder>() {

    fun updateDesks(newDesks: List<Desk>) {
        desks = newDesks
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_desk, parent, false)
        return DeskViewHolder(view)
    }

    override fun onBindViewHolder(holder: DeskViewHolder, position: Int) {
        holder.bind(desks[position])
    }

    override fun getItemCount() = desks.size

    inner class DeskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val deskName: TextView = itemView.findViewById(R.id.deskName)
        private val deskCategory: TextView = itemView.findViewById(R.id.deskCategory)
        private val availabilityText: TextView = itemView.findViewById(R.id.availabilityText)
        private val priceText: TextView = itemView.findViewById(R.id.priceText)
        private val featuresContainer: LinearLayout = itemView.findViewById(R.id.featuresContainer)
        private val bookButton: MaterialButton = itemView.findViewById(R.id.bookButton)

        fun bind(desk: Desk) {
            deskName.text = desk.name
            deskCategory.text = desk.category.displayName
            priceText.text = "€${desk.pricePerDay}/day"
            
            // Set availability text with color
            val availabilityRatio = desk.availableSlots.toFloat() / desk.totalSlots
            when {
                availabilityRatio >= 0.5 -> {
                    availabilityText.text = "${desk.availableSlots} spots available"
                    availabilityText.setTextColor(ContextCompat.getColor(itemView.context, R.color.day_available))
                }
                availabilityRatio > 0 -> {
                    availabilityText.text = "Only ${desk.availableSlots} spots left"
                    availabilityText.setTextColor(ContextCompat.getColor(itemView.context, R.color.day_limited))
                }
                else -> {
                    availabilityText.text = "Fully booked"
                    availabilityText.setTextColor(ContextCompat.getColor(itemView.context, R.color.day_full))
                }
            }
            
            // Enable/disable book button based on availability
            bookButton.isEnabled = desk.availableSlots > 0
            if (desk.availableSlots == 0) {
                bookButton.text = "Fully Booked"
                bookButton.alpha = 0.5f
            } else {
                bookButton.text = "Book"
                bookButton.alpha = 1f
            }
            
            // Add feature icons on the right
            featuresContainer.removeAllViews()
            desk.features.forEach { feature ->
                val iconView = ImageView(itemView.context).apply {
                    setImageResource(feature.iconRes)
                    layoutParams = LinearLayout.LayoutParams(
                        48, // width in dp (will be converted)
                        48  // height in dp
                    ).apply {
                        marginEnd = 8
                    }
                    contentDescription = feature.displayName
                }
                featuresContainer.addView(iconView)
            }
            
            // Handle book button click
            bookButton.setOnClickListener {
                if (desk.availableSlots > 0) {
                    onBookClick(desk)
                }
            }
        }
    }
}
