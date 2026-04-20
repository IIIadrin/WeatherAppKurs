package com.example.weatherapp.screens.cities

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.WeatherRepository
import com.example.weatherapp.data.model.CityWeather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CitiesUiState(
    val isLoading: Boolean = false,
    val cities: List<CityWeather> = emptyList(),
    val isError: Boolean = false
)

class CitiesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CitiesUiState())
    val uiState: StateFlow<CitiesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            WeatherRepository.citiesWeather.collect { cities ->
                _uiState.value = _uiState.value.copy(
                    cities = cities,
                    isLoading = false,
                    isError = false
                )
            }
        }
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, isError = false)
            runCatching {
                WeatherRepository.refreshCitiesWeather()
            }.onSuccess {
                _uiState.value = _uiState.value.copy(isLoading = false)
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isError = true
                )
            }
        }
    }

    fun removeCity(cityId: String) {
        viewModelScope.launch {
            runCatching {
                WeatherRepository.removeCity(cityId)
            }.onFailure {
                _uiState.value = _uiState.value.copy(isError = true)
            }
        }
    }

    fun clearCities() {
        viewModelScope.launch {
            runCatching {
                WeatherRepository.clearCities()
            }.onFailure {
                _uiState.value = _uiState.value.copy(isError = true)
            }
        }
    }
}