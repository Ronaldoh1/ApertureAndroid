package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * LandingNavigationSection — mirrors iOS LandingNavigationSection.
 * 2×2 grid: Timeline, Cosmos, Awakening, Alexandria.
 */
@Composable
fun LandingNavigationSection(
    onTabSelected: (Int) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            "EXPLORE",
            style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp),
            color = ApertureColors.TextMuted
        )

        // 2×2 grid
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.weight(1f)) {
                NavigationCard(
                    icon = Icons.Filled.History,
                    title = "Timeline",
                    subtitle = "Hidden History",
                    color = Color(0xFF9B59B6),
                    onClick = { onTabSelected(1) }
                )
            }
            Box(Modifier.weight(1f)) {
                NavigationCard(
                    icon = Icons.Filled.Public,
                    title = "Cosmos",
                    subtitle = "Gnostic Realms",
                    color = ApertureColors.Cyan,
                    onClick = { onTabSelected(2) }
                )
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.weight(1f)) {
                NavigationCard(
                    icon = Icons.Filled.WbSunny,
                    title = "Awakening",
                    subtitle = "13 Traditions",
                    color = Color(0xFFFFD700),
                    onClick = { onTabSelected(3) }
                )
            }
            Box(Modifier.weight(1f)) {
                AlexandriaCallToActionCard(
                    onTap = { onTabSelected(4) }
                )
            }
        }
    }
}
