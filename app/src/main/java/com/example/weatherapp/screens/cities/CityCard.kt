package com.example.weatherapp.screens.cities

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.weatherapp.R
import com.example.weatherapp.data.model.CityWeather
import com.example.weatherapp.ui.components.GlassCard
import com.example.weatherapp.ui.theme.CardOverlay
import com.example.weatherapp.ui.theme.SunYellow
import com.example.weatherapp.ui.theme.WhiteSecondary
import com.example.weatherapp.ui.weatherCodeToEmoji
import com.example.weatherapp.ui.weatherCodeToTextRes

@Composable
fun CityCard(
    city: CityWeather,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = city.cityName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = stringResource(R.string.city_country_value, city.country),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WhiteSecondary
                    )
                    Text(
                        text = stringResource(
                            R.string.coordinates_value,
                            city.latitude,
                            city.longitude
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WhiteSecondary
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "${weatherCodeToEmoji(city.weatherCode)} ${stringResource(weatherCodeToTextRes(city.weatherCode))}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .background(
                            color = SunYellow.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(18.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            Text(
                text = stringResource(R.string.temperature_value, city.temperature),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = stringResource(
                    R.string.temperature_range,
                    city.maxTemperature,
                    city.minTemperature
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = WhiteSecondary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.humidity_value, city.humidity),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WhiteSecondary
                    )
                    Text(
                        text = stringResource(R.string.wind_value, city.windSpeed),
                        style = MaterialTheme.typography.bodyMedium,
                        color = WhiteSecondary
                    )
                }

                Text(
                    text = stringResource(R.string.delete_city),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .background(
                            color = CardOverlay,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable(onClick = onDeleteClick)
                        .padding(horizontal = 14.dp, vertical = 10.dp)
                )
            }
        }
    }
}