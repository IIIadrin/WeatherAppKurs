package com.example.weatherapp.data.model

import com.google.gson.annotations.SerializedName

data class WeatherDto(
    val current: CurrentWeatherDto,
    val hourly: HourlyWeatherDto?,
    val daily: DailyWeatherDto
)

data class CurrentWeatherDto(
    @SerializedName("temperature_2m")
    val temperature2m: Double,

    @SerializedName("weather_code")
    val weatherCode: Int,

    @SerializedName("relative_humidity_2m")
    val relativeHumidity2m: Int,

    @SerializedName("wind_speed_10m")
    val windSpeed10m: Double
)

data class HourlyWeatherDto(
    val time: List<String>,

    @SerializedName("temperature_2m")
    val temperature2m: List<Double>,

    @SerializedName("weather_code")
    val weatherCode: List<Int>,

    @SerializedName("wind_speed_10m")
    val windSpeed10m: List<Double>
)

data class DailyWeatherDto(
    val time: List<String>,

    @SerializedName("weather_code")
    val weatherCode: List<Int>,

    @SerializedName("temperature_2m_max")
    val temperatureMax: List<Double>,

    @SerializedName("temperature_2m_min")
    val temperatureMin: List<Double>,

    @SerializedName("wind_speed_10m_max")
    val windSpeedMax: List<Double>
)