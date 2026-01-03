package com.simats.farmmitra

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.util.Locale

class FarmLocationActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var etAddress: EditText
    private val locationPermissionRequestCode = 1002

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_farm_location)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        etAddress = findViewById(R.id.etFarmAddress)
        val etArea = findViewById<EditText>(R.id.etFarmArea)
        val btnLocate = findViewById<ImageButton>(R.id.btnLocate)

        btnLocate.setOnClickListener {
            checkPermissionAndFetchLocation()
        }

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            val address = etAddress.text.toString().trim()
            val areaStr = etArea.text.toString().trim()

            if (address.isEmpty()) {
                etAddress.error = getString(R.string.error_farm_address)
                return@setOnClickListener
            }

            val area = areaStr.toDoubleOrNull()
            if (area == null || area <= 0) {
                etArea.error = getString(R.string.error_farm_area)
                return@setOnClickListener
            }

            Toast.makeText(this, getString(R.string.msg_registration_completed), Toast.LENGTH_LONG).show()
            
            // Navigate to Onboarding pages
            val intent = Intent(this, OnboardingActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    private fun checkPermissionAndFetchLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION),
                locationPermissionRequestCode
            )
        } else {
            fetchCurrentLocation()
        }
    }

    private fun fetchCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) return

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                try {
                    val geocoder = Geocoder(this, Locale.getDefault())
                    val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    if (!addresses.isNullOrEmpty()) {
                        val addressLine = addresses[0].getAddressLine(0)
                        etAddress.setText(addressLine)
                        Toast.makeText(this, getString(R.string.msg_location_fetched), Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(this, getString(R.string.error_location_fetch), Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, getString(R.string.error_location_fetch), Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == locationPermissionRequestCode && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchCurrentLocation()
        } else {
            Toast.makeText(this, getString(R.string.error_location_permission), Toast.LENGTH_SHORT).show()
        }
    }
}
