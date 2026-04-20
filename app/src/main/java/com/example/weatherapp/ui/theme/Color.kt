package com.example.weatherapp.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val SkyBlue = Color(0xFF4A90E2)
val MintGreen = Color(0xFF34C8B3)
val SunYellow = Color(0xFFFFD166)
val NightBlue = Color(0xFF1A1A2E)
val DeepNight = Color(0xFF16213E)

val WhitePrimary = Color(0xFFFFFFFF)
val WhiteSecondary = Color(0xFFF2F7FF)
val CardOverlay = Color(0x33FFFFFF)
val CardBorder = Color(0x66FFFFFF)
val SoftBackgroundDark = Color(0xFF0F1A2B)
val SoftSurface = Color(0x26FFFFFF)

val WeatherBackgroundBrush = Brush.verticalGradient(
    colors = listOf(
        Color(0xFF4D8FDE),
        Color(0xFF4A9FE1),
        Color(0xFF49B6D1),
        Color(0xFF3FC6BC)
    )
)