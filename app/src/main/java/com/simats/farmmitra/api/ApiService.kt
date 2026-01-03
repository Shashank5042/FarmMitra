package com.simats.farmmitra.api

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("save-location/")
    fun saveLocation(
        @Body request: LocationRequest
    ): Call<ApiResponse>
}
