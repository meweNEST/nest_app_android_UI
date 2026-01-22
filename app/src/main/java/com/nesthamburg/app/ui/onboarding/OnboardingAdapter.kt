package com.nesthamburg.app.ui.onboarding

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nesthamburg.app.R

class OnboardingAdapter(private val activity: OnboardingActivity) : 
    RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    private val slides = listOf(
        OnboardingSlide(
            R.drawable.onboarding_1,
            "Welcome",
            "Your flexible childcare community in one place. Book care, connect with other parents, and manage your schedule—all from your phone."
        ),
        OnboardingSlide(
            R.drawable.onboarding_2,
            "Book care in seconds",
            "See real-time availability and reserve your spot with just a few taps. No phone calls, no waiting—just simple, instant booking."
        ),
        OnboardingSlide(
            R.drawable.onboarding_3,
            "Manage everything in one place",
            "View your bookings, check availability, and plan ahead. Your childcare schedule, simplified."
        ),
        OnboardingSlide(
            R.drawable.onboarding_4,
            "Connect & grow together",
            "Meet other parents, attend events, and build lasting friendships. NEST is more than childcare—it's a family."
        ),
        OnboardingSlide(
            R.drawable.onboarding_5,
            "Safe, reliable care you can trust",
            "Your child's safety is our priority. With experienced staff, transparent communication, and a caring environment, you can have peace of mind every day."
        )
    )

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_onboarding_slide, parent, false)
        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(slides[position])
    }

    override fun getItemCount(): Int = slides.size

    class OnboardingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.slideImage)
        private val titleText: TextView = itemView.findViewById(R.id.slideTitle)
        private val descriptionText: TextView = itemView.findViewById(R.id.slideDescription)

        fun bind(slide: OnboardingSlide) {
            imageView.setImageResource(slide.imageRes)
            titleText.text = slide.title
            descriptionText.text = slide.description
        }
    }

    data class OnboardingSlide(
        val imageRes: Int,
        val title: String,
        val description: String
    )
}
