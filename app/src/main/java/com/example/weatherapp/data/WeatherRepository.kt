package com.example.weatherapp.data

import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.model.CityDto
import com.example.weatherapp.data.model.CityWeather
import com.example.weatherapp.data.model.DailyForecast
import com.example.weatherapp.data.model.HourlyForecast
import com.example.weatherapp.data.model.WeatherDetails
import com.example.weatherapp.data.remote.ApiFactory
import com.example.weatherapp.storage.CityStorage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

object WeatherRepository {

    private val savedCities = mutableListOf<CityDto>()

    private val _citiesWeather = MutableStateFlow<List<CityWeather>>(emptyList())
    val citiesWeather: StateFlow<List<CityWeather>> = _citiesWeather.asStateFlow()

    init {
        savedCities.clear()
        savedCities.addAll(CityStorage.getCities())
    }

    suspend fun searchCities(query: String): List<CityDto> = withContext(Dispatchers.IO) {
        if (query.isBlank()) {
            emptyList()
        } else {
            ApiFactory.cityApi.searchCity(
                name = query,
                apiKey = BuildConfig.API_NINJAS_KEY
            )
        }
    }

    suspend fun addCity(city: CityDto) = withContext(Dispatchers.IO) {
        val exists = savedCities.any {
            it.name.equals(city.name, ignoreCase = true) &&
                    it.country.equals(city.country, ignoreCase = true)
        }

        if (!exists) {
            savedCities.add(city)
            CityStorage.saveCities(savedCities)
        }

        refreshCitiesWeather()
    }

    suspend fun removeCity(cityId: String) = withContext(Dispatchers.IO) {
        savedCities.removeAll { city ->
            "${city.name}_${city.country}" == cityId
        }

        CityStorage.saveCities(savedCities)
        refreshCitiesWeather()
    }

    suspend fun clearCities() = withContext(Dispatchers.IO) {
        savedCities.clear()
        CityStorage.clearCities()
        _citiesWeather.value = emptyList()
    }

    suspend fun refreshCitiesWeather() = withContext(Dispatchers.IO) {
        if (savedCities.isEmpty()) {
            _citiesWeather.value = emptyList()
            return@withContext
        }

        val updated = savedCities.map { city ->
            val weather = ApiFactory.weatherApi.getWeather(
                latitude = city.latitude,
                longitude = city.longitude,
                daily = "temperature_2m_max,temperature_2m_min",
                forecastDays = 1
            )

            CityWeather(
                id = "${city.name}_${city.country}",
                cityName = city.name,
                country = city.country,
                latitude = city.latitude,
                longitude = city.longitude,
                temperature = weather.current.temperature2m.roundToInt(),
                weatherCode = weather.current.weatherCode,
                minTemperature = weather.daily.temperatureMin.firstOrNull()?.roundToInt() ?: 0,
                maxTemperature = weather.daily.temperatureMax.firstOrNull()?.roundToInt() ?: 0,
                humidity = weather.current.relativeHumidity2m,
                windSpeed = weather.current.windSpeed10m.roundToInt()
            )
        }

        _citiesWeather.value = updated
    }

    suspend fun getWeatherDetails(cityId: String): WeatherDetails? = withContext(Dispatchers.IO) {
        val city = savedCities.firstOrNull { "${it.name}_${it.country}" == cityId } ?: return@withContext null

        val weather = ApiFactory.weatherApi.getWeather(
            latitude = city.latitude,
            longitude = city.longitude,
            hourly = "temperature_2m,weather_code,wind_speed_10m",
            daily = "weather_code,temperature_2m_max,temperature_2m_min,wind_speed_10m_max",
            forecastDays = 7
        )

        val ruLocale = Locale.forLanguageTag("ru")
        val now = LocalDateTime.now().withMinute(0).withSecond(0).withNano(0)
        val hourlyFormatter = DateTimeFormatter.ofPattern("HH:mm", ruLocale)
        val dailyFormatter = DateTimeFormatter.ofPattern("EEE, d MMM", ruLocale)

        val hourlyItems = weather.hourly?.time?.indices
            ?.mapNotNull { index ->
                val parsedTime = runCatching { LocalDateTime.parse(weather.hourly.time[index]) }.getOrNull()
                    ?: return@mapNotNull null

                if (parsedTime.isBefore(now)) return@mapNotNull null

                HourlyForecast(
                    time = parsedTime.format(hourlyFormatter),
                    temperature = weather.hourly.temperature2m.getOrNull(index)?.roundToInt() ?: 0,
                    weatherCode = weather.hourly.weatherCode.getOrNull(index) ?: 0,
                    windSpeed = weather.hourly.windSpeed10m.getOrNull(index)?.roundToInt() ?: 0
                )
            }
            ?.take(24)
            ?: emptyList()

        val dailyItems = weather.daily.time.indices.map { index ->
            val parsedDate = runCatching { LocalDate.parse(weather.daily.time[index]) }.getOrNull()
            val label = when (parsedDate) {
                LocalDate.now() -> "Сегодня"
                LocalDate.now().plusDays(1) -> "Завтра"
                else -> parsedDate?.format(dailyFormatter)?.replaceFirstChar {
                    if (it.isLowerCase()) it.titlecase(ruLocale) else it.toString()
                } ?: weather.daily.time[index]
            }

            DailyForecast(
                day = label,
                weatherCode = weather.daily.weatherCode.getOrNull(index) ?: 0,
                maxTemperature = weather.daily.temperatureMax.getOrNull(index)?.roundToInt() ?: 0,
                minTemperature = weather.daily.temperatureMin.getOrNull(index)?.roundToInt() ?: 0,
                windSpeed = weather.daily.windSpeedMax.getOrNull(index)?.roundToInt() ?: 0
            )
        }

        WeatherDetails(
            cityId = cityId,
            cityName = city.name,
            country = city.country,
            latitude = city.latitude,
            longitude = city.longitude,
            currentTemperature = weather.current.temperature2m.roundToInt(),
            currentWeatherCode = weather.current.weatherCode,
            currentHumidity = weather.current.relativeHumidity2m,
            currentWindSpeed = weather.current.windSpeed10m.roundToInt(),
            hourly = hourlyItems,
            daily = dailyItems
        )
    }
}