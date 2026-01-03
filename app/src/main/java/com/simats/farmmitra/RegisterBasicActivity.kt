package com.simats.farmmitra

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class RegisterBasicActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_basic)

        val etName = findViewById<EditText>(R.id.etName)
        val etMobile = findViewById<EditText>(R.id.etMobile)
        val btnContinue = findViewById<Button>(R.id.btnContinue)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnContinue.setOnClickListener {
            val name = etName.text.toString().trim()
            val mobile = etMobile.text.toString().trim()

            if (name.isEmpty()) {
                etName.error = getString(R.string.error_name)
                return@setOnClickListener
            }

            if (mobile.length != 10) {
                etMobile.error = getString(R.string.error_mobile)
                return@setOnClickListener
            }

            startActivity(Intent(this, RegisterSecurityActivity::class.java))
        }
    }
}
