package com.sunflow.reignited.aperture.features.placeholder

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Placeholder screens for tabs not yet built.
 * Each mirrors the cosmic aesthetic so the user never sees a blank white screen.
 */
@Composable
private fun PlaceholderTab(title: String, subtitle: String) {
    CosmicBackground {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = title,
                    style = ApertureTypography.headlineMedium.merge(
                        TextStyle(brush = ApertureGradients.titleGradient)
                    ),
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = subtitle,
                    style = ApertureTypography.bodyMedium,
                    color = ApertureColors.TextSecondary,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
fun TimelinePlaceholder() = PlaceholderTab(
    title = "Timeline",
    subtitle = "The hidden history of consciousness"
)

@Composable
fun CosmosPlaceholder() = PlaceholderTab(
    title = "Cosmos",
    subtitle = "Map the unseen realms"
)

@Composable
fun AlexandriaPlaceholder() = PlaceholderTab(
    title = "Alexandria",
    subtitle = "The library of awakened knowledge"
)

@Composable
fun MorePlaceholder() = PlaceholderTab(
    title = "More",
    subtitle = "Awakening tools & profile"
)
