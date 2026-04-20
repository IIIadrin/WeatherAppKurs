package com.example.weatherapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val WeatherColorScheme = darkColorScheme(
    primary = SkyBlue,
    secondary = MintGreen,
    tertiary = SunYellow,
    background = SoftBackgroundDark,
    surface = SoftSurface,
    onPrimary = WhitePrimary,
    onSecondary = WhitePrimary,
    onTertiary = NightBlue,
    onBackground = WhitePrimary,
    onSurface = WhitePrimary
)

@Composable
fun WeatherAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = WeatherColorScheme,
        typography = WeatherTypography,
        content = content
    )
}