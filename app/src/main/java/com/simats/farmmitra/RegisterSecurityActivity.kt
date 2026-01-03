package com.simats.farmmitra

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class RegisterSecurityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_security)

        val etPass = findViewById<EditText>(R.id.etPass)
        val etConfirm = findViewById<EditText>(R.id.etConfirm)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnNext.setOnClickListener {
            val pass = etPass.text.toString()
            val confirm = etConfirm.text.toString()

            if (pass.length < 6) {
                etPass.error = getString(R.string.error_password_short)
                return@setOnClickListener
            }

            if (pass != confirm) {
                etConfirm.error = getString(R.string.error_password_mismatch)
                return@setOnClickListener
            }

            startActivity(Intent(this, RegisterLocationActivity::class.java))
        }
    }
}
