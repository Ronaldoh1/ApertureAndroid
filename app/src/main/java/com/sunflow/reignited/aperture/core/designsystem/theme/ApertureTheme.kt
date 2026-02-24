package com.sunflow.reignited.aperture.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ApertureDarkScheme = darkColorScheme(
    primary = ApertureColors.Cyan,
    secondary = ApertureColors.Violet,
    tertiary = ApertureColors.Gold,
    background = ApertureColors.GradientStart,
    surface = ApertureColors.GradientStart,
    onPrimary = Color.Black,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    error = ApertureColors.Red,
)

/** Aperture is always dark-themed (cosmic UI). */
@Composable
fun ApertureTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ApertureDarkScheme,
        content = content
    )
}
