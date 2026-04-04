package com.example.weatherapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weatherapp.ui.theme.CardBorder
import com.example.weatherapp.ui.theme.CardOverlay

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .background(
                color = CardOverlay,
                shape = RoundedCornerShape(24.dp)
            )
            .border(
                BorderStroke(1.dp, CardBorder),
                RoundedCornerShape(24.dp)
            )
    ) {
        content()
    }
}