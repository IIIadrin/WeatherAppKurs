package com.example.weatherapp.screens.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.data.model.DailyForecast
import com.example.weatherapp.data.model.HourlyForecast
import com.example.weatherapp.data.model.WeatherDetails
import com.example.weatherapp.ui.components.BackButton
import com.example.weatherapp.ui.components.GlassCard
import com.example.weatherapp.ui.components.TopBar
import com.example.weatherapp.ui.theme.WhiteSecondary
import com.example.weatherapp.ui.theme.WeatherBackgroundBrush
import com.example.weatherapp.ui.weatherCodeToEmoji
import com.example.weatherapp.ui.weatherCodeToTextRes

@Composable
fun DetailsScreen(
    cityId: String,
    onBack: () -> Unit,
    viewModel: DetailsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val details = uiState.details

    LaunchedEffect(cityId) {
        viewModel.load(cityId)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WeatherBackgroundBrush)
            .systemBarsPadding()
    ) {
        when {
            uiState.isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            uiState.isError || details == null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {
                    BackButton(onClick = onBack)
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = stringResource(R.string.error_loading_details),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            else -> {
                DetailsContent(
                    details = details,
                    onBack = onBack
                )
            }
        }
    }
}

@Composable
private fun DetailsContent(
    details: WeatherDetails,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    TopBar(
                        title = details.cityName,
                        subtitle = details.country
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                BackButton(onClick = onBack)
            }
        }

        item {
            GlassCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "${weatherCodeToEmoji(details.currentWeatherCode)} ${stringResource(weatherCodeToTextRes(details.currentWeatherCode))}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Text(
                        text = stringResource(R.string.temperature_value, details.currentTemperature),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Text(
                        text = stringResource(
                            R.string.coordinates_value,
                            details.latitude,
                            details.longitude
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WhiteSecondary
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(R.string.humidity_value, details.currentHumidity),
                            style = MaterialTheme.typography.bodyMedium,
                            color = WhiteSecondary
                        )
                        Text(
                            text = stringResource(R.string.wind_value, details.currentWindSpeed),
                            style = MaterialTheme.typography.bodyMedium,
                            color = WhiteSecondary
                        )
                    }
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.hourly_forecast_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(details.hourly) { item ->
                    HourlyForecastCard(item = item)
                }
            }
        }

        item {
            Text(
                text = stringResource(R.string.weekly_forecast_title),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        items(details.daily) { item ->
            DailyForecastRow(item = item)
        }
    }
}

@Composable
private fun HourlyForecastCard(
    item: HourlyForecast
) {
    GlassCard(
        modifier = Modifier.widthIn(min = 92.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = item.time,
                style = MaterialTheme.typography.bodyMedium,
                color = WhiteSecondary
            )
            Text(
                text = weatherCodeToEmoji(item.weatherCode),
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = stringResource(R.string.temperature_value, item.temperature),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = stringResource(R.string.wind_short_value, item.windSpeed),
                style = MaterialTheme.typography.bodyMedium,
                color = WhiteSecondary
            )
        }
    }
}

@Composable
private fun DailyForecastRow(
    item: DailyForecast
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.day,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${weatherCodeToEmoji(item.weatherCode)} ${stringResource(weatherCodeToTextRes(item.weatherCode))}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WhiteSecondary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = stringResource(
                        R.string.temperature_range,
                        item.maxTemperature,
                        item.minTemperature
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.wind_value, item.windSpeed),
                    style = MaterialTheme.typography.bodyMedium,
                    color = WhiteSecondary
                )
            }
        }
    }
}