package com.example.weatherapp.screens.cities

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.ui.components.ClearCitiesButton
import com.example.weatherapp.ui.components.SearchCityButton
import com.example.weatherapp.ui.components.TopBar
import com.example.weatherapp.ui.theme.WeatherBackgroundBrush

@Composable
fun CitiesScreen(
    onAddClick: () -> Unit,
    onCityClick: (String) -> Unit,
    viewModel: CitiesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WeatherBackgroundBrush)
            .systemBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier.weight(1f)
                ) {
                    TopBar(
                        title = stringResource(R.string.title_cities),
                        subtitle = stringResource(R.string.subtitle_cities)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                SearchCityButton(
                    onClick = onAddClick
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (uiState.cities.isNotEmpty()) {
                ClearCitiesButton(
                    onClick = viewModel::clearCities,
                    modifier = Modifier.align(Alignment.End)
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            when {
                uiState.isLoading && uiState.cities.isEmpty() -> {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.onBackground)
                }

                uiState.isError && uiState.cities.isEmpty() -> {
                    Text(
                        text = stringResource(R.string.error_loading_weather),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                uiState.cities.isEmpty() -> {
                    Text(
                        text = stringResource(R.string.empty_cities),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        contentPadding = PaddingValues(bottom = 28.dp)
                    ) {
                        items(
                            items = uiState.cities,
                            key = { it.id }
                        ) { city ->
                            CityCard(
                                city = city,
                                onClick = {
                                    onCityClick(city.id)
                                },
                                onDeleteClick = {
                                    viewModel.removeCity(city.id)
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}