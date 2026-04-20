package com.example.weatherapp.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.WeatherRepository
import com.example.weatherapp.data.model.WeatherDetails
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DetailsUiState(
    val isLoading: Boolean = true,
    val details: WeatherDetails? = null,
    val isError: Boolean = false
)

class DetailsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    fun load(cityId: String) {
        viewModelScope.launch {
            _uiState.value = DetailsUiState(isLoading = true)

            runCatching {
                WeatherRepository.getWeatherDetails(cityId)
            }.onSuccess { details ->
                _uiState.value = DetailsUiState(
                    isLoading = false,
                    details = details,
                    isError = details == null
                )
            }.onFailure {
                _uiState.value = DetailsUiState(
                    isLoading = false,
                    details = null,
                    isError = true
                )
            }
        }
    }
}