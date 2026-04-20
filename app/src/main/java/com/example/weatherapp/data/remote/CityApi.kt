package com.example.weatherapp.data.remote

import com.example.weatherapp.data.model.CityDto
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface CityApi {

    @GET("v1/city")
    suspend fun searchCity(
        @Query("name") name: String,
        @Header("X-Api-Key") apiKey: String
    ): List<CityDto>
}