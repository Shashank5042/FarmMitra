package com.simats.farmmitra

import android.content.Context
import android.location.Geocoder
import android.location.Location
import java.util.Locale

class LocationManager(private val context: Context) {

    fun saveLocation(location: Location) {
        val geocoder = Geocoder(context, Locale.getDefault())
        try {
            val addresses = geocoder.getFromLocation(
                location.latitude,
                location.longitude,
                1
            )

            if (!addresses.isNullOrEmpty()) {
                val address = addresses[0]

                val prefs = context.getSharedPreferences("farm_mitra_prefs", Context.MODE_PRIVATE)
                prefs.edit()
                    .putString("village", address.subLocality ?: address.locality ?: "")
                    .putString("district", address.subAdminArea ?: "")
                    .putString("state", address.adminArea ?: "")
                    .putString("pincode", address.postalCode ?: "")
                    .putString("latitude", location.latitude.toString())
                    .putString("longitude", location.longitude.toString())
                    .apply()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
