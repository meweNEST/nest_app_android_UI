package com.nesthamburg.app.ui.schedule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nesthamburg.app.R
import com.nesthamburg.app.data.model.Desk
import com.nesthamburg.app.data.model.DeskCategory
import com.nesthamburg.app.data.model.DeskFeature
import java.text.SimpleDateFormat
import java.util.*

class ScheduleFragment : Fragment() {

    private lateinit var monthYearText: TextView
    private lateinit var calendarContainer: CardView
    private lateinit var expandArrow: ImageView
    private lateinit var upcomingList: RecyclerView
    private lateinit var calendarGrid: RecyclerView
    
    private val calendar = Calendar.getInstance()
    private var isCalendarExpanded = true
    private lateinit var calendarAdapter: CalendarAdapter
    private lateinit var deskAdapter: DeskAdapter
    private var selectedDate: Date? = null
    private var allDays: List<CalendarDay> = emptyList()
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_schedule, container, false)
        
        monthYearText = view.findViewById(R.id.scheduleMonthYear)
        calendarContainer = view.findViewById(R.id.calendarContainer)
        expandArrow = view.findViewById(R.id.calendarExpandArrow)
        upcomingList = view.findViewById(R.id.scheduleUpcomingList)
        calendarGrid = view.findViewById(R.id.calendarGrid)
        
        setupCalendar()
        setupExpandCollapse()
        setupDeskList()
        
        return view
    }
    
    private fun setupCalendar() {
        calendarGrid.layoutManager = GridLayoutManager(requireContext(), 7)
        calendarAdapter = CalendarAdapter(emptyList()) { day ->
            // Handle day click
            selectedDate = day.date
            // Refresh desk list for selected date
            loadDesksForDate(day.date)
        }
        calendarGrid.adapter = calendarAdapter
        
        updateMonthYear()
        renderCalendar()
    }
    
    private fun updateMonthYear() {
        val format = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
        monthYearText.text = format.format(calendar.time)
    }
    
    private fun renderCalendar() {
        val tempCalendar = calendar.clone() as Calendar
        tempCalendar.set(Calendar.DAY_OF_MONTH, 1)
        
        val firstDayOfWeek = tempCalendar.get(Calendar.DAY_OF_WEEK)
        val daysInMonth = tempCalendar.getActualMaximum(Calendar.DAY_OF_MONTH)
        
        val startOffset = if (firstDayOfWeek == Calendar.SUNDAY) 6 else firstDayOfWeek - 2
        
        val days = mutableListOf<CalendarDay>()
        
        // Add empty days before month starts
        for (i in 0 until startOffset) {
            days.add(CalendarDay(date = null, isToday = false, availability = 0))
        }
        
        // Add actual days
        val today = Calendar.getInstance()
        for (day in 1..daysInMonth) {
            val dayCalendar = calendar.clone() as Calendar
            dayCalendar.set(Calendar.DAY_OF_MONTH, day)
            
            val isToday = calendar.get(Calendar.YEAR) == today.get(Calendar.YEAR) &&
                    calendar.get(Calendar.MONTH) == today.get(Calendar.MONTH) &&
                    day == today.get(Calendar.DAY_OF_MONTH)
            
            // Random availability for demo (0-100)
            val availability = (0..100).random()
            
            days.add(CalendarDay(
                date = dayCalendar.time,
                isToday = isToday,
                availability = availability
            ))
        }
        
        // Store all days
        allDays = days
        
        // Show appropriate days based on expanded state
        updateCalendarView()
    }
    
    private fun updateCalendarView() {
        if (isCalendarExpanded) {
            // Show all days
            calendarAdapter.updateDays(allDays)
        } else {
            // Show only current week (7 days including offset)
            val today = Calendar.getInstance()
            val currentDay = today.get(Calendar.DAY_OF_MONTH)
            
            // Find today's position in the list
            val todayIndex = allDays.indexOfFirst { day ->
                day.date?.let {
                    val cal = Calendar.getInstance()
                    cal.time = it
                    cal.get(Calendar.DAY_OF_MONTH) == currentDay
                } ?: false
            }
            
            if (todayIndex >= 0) {
                // Calculate week start (should be a multiple of 7)
                val weekStart = (todayIndex / 7) * 7
                val weekEnd = minOf(weekStart + 7, allDays.size)
                val currentWeek = allDays.subList(weekStart, weekEnd)
                calendarAdapter.updateDays(currentWeek)
            } else {
                // Fallback: show first week
                val firstWeek = allDays.take(7)
                calendarAdapter.updateDays(firstWeek)
            }
        }
    }
    
    private fun setupExpandCollapse() {
        expandArrow.setOnClickListener {
            isCalendarExpanded = !isCalendarExpanded
            
            // Rotate arrow
            expandArrow.animate()
                .rotation(if (isCalendarExpanded) 180f else 0f)
                .setDuration(300)
                .start()
            
            // Update calendar view
            updateCalendarView()
        }
    }
    
    private fun setupDeskList() {
        upcomingList.layoutManager = LinearLayoutManager(requireContext())
        
        deskAdapter = DeskAdapter(emptyList()) { desk ->
            // Show booking dialog when Book button is clicked
            showBookingDialog(desk)
        }
        upcomingList.adapter = deskAdapter
        
        // Load initial desks
        loadDesksForDate(null)
    }
    
    private fun loadDesksForDate(date: Date?) {
        // Sample desk data - in real app, this would come from API/database
        val today = Date()
        val sampleDesks = listOf(
            Desk(
                id = "1",
                name = "Sunny Corner Desk",
                category = DeskCategory.HOT_DESK,
                features = listOf(DeskFeature.WIFI, DeskFeature.OPEN_SPACE),
                pricePerDay = 25.0,
                availableSlots = 3,
                totalSlots = 5,
                availableDates = listOf(today)
            ),
            Desk(
                id = "2",
                name = "Private Office",
                category = DeskCategory.PRIVATE_OFFICE,
                features = listOf(DeskFeature.WIFI, DeskFeature.SILENT),
                pricePerDay = 75.0,
                availableSlots = 1,
                totalSlots = 2,
                availableDates = listOf(today)
            ),
            Desk(
                id = "3",
                name = "Baby-Friendly Workspace",
                category = DeskCategory.OWN_DESK,
                features = listOf(DeskFeature.BABY_FRIENDLY, DeskFeature.WIFI),
                pricePerDay = 50.0,
                availableSlots = 2,
                totalSlots = 3,
                availableDates = listOf(today)
            )
        )
        
        deskAdapter.updateDesks(sampleDesks)
    }
    
    private fun showBookingDialog(desk: Desk) {
        val dialog = BookingDialogFragment.newInstance(desk, selectedDate)
        dialog.show(parentFragmentManager, "BookingDialog")
    }
}
