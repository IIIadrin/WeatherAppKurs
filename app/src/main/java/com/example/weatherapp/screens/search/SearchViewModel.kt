package com.example.weatherapp.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.WeatherRepository
import com.example.weatherapp.data.model.CityDto
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SearchUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val cities: List<CityDto> = emptyList(),
    val isError: Boolean = false
)

class SearchViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(
            query = query,
            isError = false
        )

        searchJob?.cancel()

        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(
                cities = emptyList(),
                isLoading = false
            )
            return
        }

        searchJob = viewModelScope.launch {
            delay(400)
            _uiState.value = _uiState.value.copy(isLoading = true)
            runCatching {
                WeatherRepository.searchCities(query)
            }.onSuccess { result ->
                _uiState.value = _uiState.value.copy(
                    cities = result,
                    isLoading = false,
                    isError = false
                )
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    cities = emptyList(),
                    isLoading = false,
                    isError = true
                )
            }
        }
    }

    fun addCity(city: CityDto, onDone: () -> Unit) {
        viewModelScope.launch {
            runCatching {
                WeatherRepository.addCity(city)
            }.onSuccess {
                onDone()
            }
        }
    }
}