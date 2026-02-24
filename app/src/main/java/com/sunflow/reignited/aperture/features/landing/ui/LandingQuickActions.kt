package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * LandingQuickActionsSection — mirrors iOS LandingQuickActionsSection.
 * Three quick-start rows: Continue Learning, Daily Question, Explore Traditions.
 */
@Composable
fun LandingQuickActionsSection(
    onTabSelected: (Int) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            "QUICK START",
            style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp),
            color = ApertureColors.TextMuted
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickActionRow(
                icon = Icons.Filled.PlayCircle,
                title = "Continue Learning",
                subtitle = "Resume your last course",
                color = ApertureColors.Cyan,
                onClick = { onTabSelected(3) }
            )
            QuickActionRow(
                icon = Icons.Filled.QuestionMark,
                title = "Daily Question",
                subtitle = "Challenge your programming",
                color = Color(0xFF9B59B6),
                onClick = { onTabSelected(3) }
            )
            QuickActionRow(
                icon = Icons.Filled.Explore,
                title = "Explore Alternative Traditions",
                subtitle = "Canonical vs. suppressed texts",
                color = Color(0xFFE74C3C),
                onClick = { onTabSelected(2) }
            )
        }
    }
}
