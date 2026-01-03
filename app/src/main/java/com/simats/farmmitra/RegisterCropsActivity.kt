package com.simats.farmmitra

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterCropsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_crops)

        val cbWheat = findViewById<CheckBox>(R.id.cbWheat)
        val cbRice = findViewById<CheckBox>(R.id.cbRice)
        val cbCotton = findViewById<CheckBox>(R.id.cbCotton)
        val cbSugarcane = findViewById<CheckBox>(R.id.cbSugarcane)
        val cbVeg = findViewById<CheckBox>(R.id.cbVeg)
        val cbFruits = findViewById<CheckBox>(R.id.cbFruits)
        val cbPulses = findViewById<CheckBox>(R.id.cbPulses)
        val cbOilseeds = findViewById<CheckBox>(R.id.cbOilseeds)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        findViewById<Button>(R.id.btnComplete).setOnClickListener {
            val isAnyChecked = cbWheat.isChecked || cbRice.isChecked || cbCotton.isChecked || 
                               cbSugarcane.isChecked || cbVeg.isChecked || cbFruits.isChecked || 
                               cbPulses.isChecked || cbOilseeds.isChecked

            if (!isAnyChecked) {
                Toast.makeText(this, getString(R.string.error_select_crop), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Navigate to FarmLocationActivity as the next step
            val intent = Intent(this, FarmLocationActivity::class.java)
            startActivity(intent)
        }
    }
}
