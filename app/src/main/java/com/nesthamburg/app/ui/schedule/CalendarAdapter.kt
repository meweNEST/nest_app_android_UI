package com.nesthamburg.app.ui.schedule

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.nesthamburg.app.R
import java.text.SimpleDateFormat
import java.util.*

class CalendarAdapter(
    private var days: List<CalendarDay>,
    private val onDayClick: (CalendarDay) -> Unit
) : RecyclerView.Adapter<CalendarAdapter.DayViewHolder>() {

    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_calendar_day, parent, false)
        return DayViewHolder(view)
    }

    override fun onBindViewHolder(holder: DayViewHolder, position: Int) {
        val day = days[position]
        holder.bind(day, position == selectedPosition)
    }

    override fun getItemCount() = days.size

    fun updateDays(newDays: List<CalendarDay>) {
        days = newDays
        // Find today's position to set as initial selection
        selectedPosition = days.indexOfFirst { it.isToday }
        notifyDataSetChanged()
    }

    inner class DayViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val dayNumber: TextView = itemView.findViewById(R.id.dayNumber)
        private val container: View = itemView.findViewById(R.id.dayContainer)
        private val availabilityIndicator: View = itemView.findViewById(R.id.availabilityIndicator)

        fun bind(day: CalendarDay, isSelected: Boolean) {
            if (day.date != null) {
                val calendar = Calendar.getInstance()
                calendar.time = day.date
                dayNumber.text = calendar.get(Calendar.DAY_OF_MONTH).toString()
                
                // Remove background color - keep transparent
                container.setBackgroundColor(Color.TRANSPARENT)
                
                // Set text color - darker for selected, normal otherwise
                if (isSelected) {
                    dayNumber.setTextColor(ContextCompat.getColor(itemView.context, R.color.sage_green))
                    dayNumber.textSize = 18f
                } else if (day.isToday) {
                    dayNumber.setTextColor(ContextCompat.getColor(itemView.context, R.color.sage_green))
                } else {
                    dayNumber.setTextColor(ContextCompat.getColor(itemView.context, R.color.dark_text))
                }
                
                // Show availability indicator dot with color based on availability
                availabilityIndicator.visibility = View.VISIBLE
                val indicatorColor = getAvailabilityColor(day.availability)
                availabilityIndicator.setBackgroundResource(R.drawable.circle_indicator)
                availabilityIndicator.background.setTint(indicatorColor)
                
                container.alpha = 1f
                
                // Handle click
                itemView.setOnClickListener {
                    val oldPosition = selectedPosition
                    selectedPosition = adapterPosition
                    notifyItemChanged(oldPosition)
                    notifyItemChanged(selectedPosition)
                    onDayClick(day)
                }
            } else {
                // Empty cell
                dayNumber.text = ""
                container.setBackgroundColor(Color.TRANSPARENT)
                availabilityIndicator.visibility = View.GONE
                container.alpha = 0f
                itemView.setOnClickListener(null)
            }
        }

        private fun getAvailabilityColor(availability: Int): Int {
            return when {
                availability >= 70 -> ContextCompat.getColor(itemView.context, R.color.day_available) // Green
                availability >= 30 -> ContextCompat.getColor(itemView.context, R.color.day_limited) // Orange
                else -> ContextCompat.getColor(itemView.context, R.color.day_full) // Red
            }
        }
    }
}

data class CalendarDay(
    val date: Date?,
    val isToday: Boolean = false,
    val availability: Int = 0
)
