package com.simats.farmmitra

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

open class BaseActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {

        val prefs = newBase.getSharedPreferences("farm_mitra_prefs", MODE_PRIVATE)
        val selectedLanguage = prefs.getString("language", "English") ?: "English"

        val localeCode = when (selectedLanguage) {

            "English" -> "en"
            "Hindi (हिंदी)" -> "hi"
            "Tamil (தமிழ்)" -> "ta"
            "Telugu (తెలుగు)" -> "te"
            "Kannada (ಕನ್ನಡ)" -> "kn"
            "Malayalam (മലയാളം)" -> "ml"
            "Marathi (मराठी)" -> "mr"
            "Gujarati (ગુજરાતી)" -> "gu"
            "Punjabi (ਪੰਜਾਬੀ)" -> "pa"
            "Bengali (বাংলা)" -> "bn"
            "Odia (ଓଡ଼ିଆ)" -> "or"
            "Urdu (اردو)" -> "ur"

            else -> "en"
        }

        val locale = Locale(localeCode)
        Locale.setDefault(locale)

        val config = newBase.resources.configuration
        config.setLocale(locale)

        super.attachBaseContext(newBase.createConfigurationContext(config))
    }
}
