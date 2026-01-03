package com.simats.farmmitra

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.floatingactionbutton.FloatingActionButton

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var btnNext: Button
    private lateinit var tvSkip: TextView
    private lateinit var dot1: View
    private lateinit var dot2: View
    private lateinit var dot3: View
    private lateinit var dot4: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)
        btnNext = findViewById(R.id.btnNext)
        tvSkip = findViewById(R.id.tvSkip)
        dot1 = findViewById(R.id.dot1)
        dot2 = findViewById(R.id.dot2)
        dot3 = findViewById(R.id.dot3)
        dot4 = findViewById(R.id.dot4)

        val items = listOf(
            OnboardingItem(
                R.drawable.ic_weather,
                R.string.onb_weather_title,
                R.string.onb_weather_desc
            ),
            OnboardingItem(
                R.drawable.ic_pest,
                R.string.onb_pest_title,
                R.string.onb_pest_desc
            ),
            OnboardingItem(
                R.drawable.ic_market,
                R.string.onb_market_title,
                R.string.onb_market_desc
            ),
            OnboardingItem(
                R.drawable.ic_irrigation,
                R.string.onb_irrigation_title,
                R.string.onb_irrigation_desc
            )
        )

        viewPager.adapter = OnboardingAdapter(items)

        btnNext.setOnClickListener {
            if (viewPager.currentItem < items.size - 1) {
                viewPager.currentItem += 1
            } else {
                startDashboard()
            }
        }

        tvSkip.setOnClickListener {
            startDashboard()
        }

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateIndicators(position)
                btnNext.text = if (position == items.size - 1) {
                    getString(R.string.btn_start)
                } else {
                    getString(R.string.btn_next) + "  >"
                }
            }
        })

        findViewById<FloatingActionButton>(R.id.btnSpeaker).setOnClickListener {
            // TTS Logic
        }

        findViewById<FloatingActionButton>(R.id.btnMic).setOnClickListener {
            // Voice Input Logic
        }
    }

    private fun updateIndicators(position: Int) {
        val dots = listOf(dot1, dot2, dot3, dot4)
        dots.forEachIndexed { index, view ->
            if (index == position) {
                view.setBackgroundResource(R.drawable.dot_active)
                val params = view.layoutParams
                params.width = (24 * resources.displayMetrics.density).toInt()
                view.layoutParams = params
            } else {
                view.setBackgroundResource(R.drawable.dot_inactive)
                val params = view.layoutParams
                params.width = (8 * resources.displayMetrics.density).toInt()
                view.layoutParams = params
            }
        }
    }

    private fun startDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
