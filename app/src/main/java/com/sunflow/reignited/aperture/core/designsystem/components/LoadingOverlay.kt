package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Full-screen loading overlay — mirrors iOS LoadingOverlay.
 * Shown during app bootstrap ("Opening the aperture…").
 */
@Composable
fun LoadingOverlay(
    message: String = "Opening the aperture…",
    modifier: Modifier = Modifier,
) {
    CosmicBackground(modifier = modifier) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            SessionStatusPill(message = message)
        }
    }
}
