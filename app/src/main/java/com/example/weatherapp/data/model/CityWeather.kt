package com.example.weatherapp.data.model

data class CityWeather(
    val id: String,
    val cityName: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val temperature: Int,
    val weatherCode: Int,
    val minTemperature: Int,
    val maxTemperature: Int,
    val humidity: Int,
    val windSpeed: Int
)