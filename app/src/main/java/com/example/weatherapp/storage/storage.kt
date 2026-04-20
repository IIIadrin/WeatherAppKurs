package com.example.weatherapp.storage

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.weatherapp.data.model.CityDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object CityStorage {

    private const val PREFS_NAME = "weather_prefs"
    private const val KEY_SAVED_CITIES = "saved_cities"

    private lateinit var prefs: SharedPreferences
    private val gson = Gson()

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun saveCities(cities: List<CityDto>) {
        val json = gson.toJson(cities)
        prefs.edit {
            putString(KEY_SAVED_CITIES, json)
        }
    }

    fun getCities(): List<CityDto> {
        val json = prefs.getString(KEY_SAVED_CITIES, null) ?: return emptyList()
        val type = object : TypeToken<List<CityDto>>() {}.type
        return gson.fromJson(json, type) ?: emptyList()
    }

    fun clearCities() {
        prefs.edit {
            remove(KEY_SAVED_CITIES)
        }
    }
}