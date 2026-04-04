package com.example.weatherapp.data.model

data class WeatherDetails(
    val cityId: String,
    val cityName: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    val currentTemperature: Int,
    val currentWeatherCode: Int,
    val currentHumidity: Int,
    val currentWindSpeed: Int,
    val hourly: List<HourlyForecast>,
    val daily: List<DailyForecast>
)

data class HourlyForecast(
    val time: String,
    val temperature: Int,
    val weatherCode: Int,
    val windSpeed: Int
)

data class DailyForecast(
    val day: String,
    val weatherCode: Int,
    val maxTemperature: Int,
    val minTemperature: Int,
    val windSpeed: Int
)