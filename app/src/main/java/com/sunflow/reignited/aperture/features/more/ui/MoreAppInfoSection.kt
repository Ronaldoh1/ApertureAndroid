package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * MoreAppInfoSection — mirrors iOS MoreAppInfoSection.
 */
@Composable
fun MoreAppInfoSection() {
    Column(Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("\u2600\uFE0F SunFlow: Reignited", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
        Text("Version 1.0.0 · Built with awakened intention", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted.copy(alpha = 0.5f), textAlign = TextAlign.Center)
    }
}
