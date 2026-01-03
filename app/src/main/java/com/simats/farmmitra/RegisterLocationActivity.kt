package com.simats.farmmitra

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterLocationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_location)

        val etVillage = findViewById<EditText>(R.id.etVillage)
        val etDistrict = findViewById<EditText>(R.id.etDistrict)
        val etState = findViewById<EditText>(R.id.etState)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnNext.setOnClickListener {
            val village = etVillage.text.toString().trim()
            val district = etDistrict.text.toString().trim()
            val state = etState.text.toString().trim()

            if (village.isEmpty() || district.isEmpty() || state.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            startActivity(Intent(this, RegisterCropsActivity::class.java))
        }
    }
}
