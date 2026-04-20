package com.example.weatherapp

import android.app.Application
import com.example.weatherapp.storage.CityStorage
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class WeatherApp : Application() {
    override fun onCreate() {
        super.onCreate()
        CityStorage.init(this)
    }
}