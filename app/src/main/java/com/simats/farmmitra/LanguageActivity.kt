package com.simats.farmmitra

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.material.floatingactionbutton.FloatingActionButton

class LanguageActivity : AppCompatActivity() {

    private lateinit var spinnerLang: Spinner
    private lateinit var btnStart: Button
    private lateinit var tvLogin: TextView
    private lateinit var fabSpeaker: FloatingActionButton
    private lateinit var fabMic: FloatingActionButton
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    private val locationPermissionRequestCode = 1001

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_language)

        // Initialize Views
        spinnerLang = findViewById(R.id.spinnerLang)
        btnStart = findViewById(R.id.btnStart)
        tvLogin = findViewById(R.id.tvLogin)
        fabSpeaker = findViewById(R.id.fabSpeaker)
        fabMic = findViewById(R.id.fabMic)

        // Initialize Location Client
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        // Ask Location Permission on App Open
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION),
                locationPermissionRequestCode
            )
        } else {
            fetchLocation()
        }

        // Language Spinner using strings.xml resource
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.languages_array,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerLang.adapter = adapter

        btnStart.setOnClickListener {
            validateAndProceed()
        }

        // REDIRECT TO LOGIN PAGE
        tvLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        fabSpeaker.setOnClickListener {
            Toast.makeText(this, "Voice assistance activated", Toast.LENGTH_SHORT).show()
        }

        fabMic.setOnClickListener {
            Toast.makeText(this, "Listening for voice command...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateAndProceed() {
        val selectedLanguage = spinnerLang.selectedItem.toString()
        val prompt = getString(R.string.select_language)

        if (selectedLanguage == prompt || selectedLanguage.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_select_language), Toast.LENGTH_SHORT).show()
            return
        }

        val prefs = getSharedPreferences("farm_mitra_prefs", MODE_PRIVATE)
        prefs.edit().putString("selected_language", selectedLanguage).apply()

        startActivity(Intent(this, RegisterBasicActivity::class.java))
        finish()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == locationPermissionRequestCode &&
            grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            fetchLocation()
        }
    }

    private fun fetchLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
            != PackageManager.PERMISSION_GRANTED && 
            ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) 
            != PackageManager.PERMISSION_GRANTED) {
            return
        }
        
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                LocationManager(this).saveLocation(location)
            }
        }
    }
}
