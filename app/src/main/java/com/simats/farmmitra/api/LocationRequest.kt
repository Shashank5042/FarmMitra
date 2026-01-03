package com.simats.farmmitra.api

data class LocationRequest(
    val village: String,
    val district: String,
    val state: String,
    val pincode: String,
    val latitude: String,
    val longitude: String
)
