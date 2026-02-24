package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * MoreHeaderSection — mirrors iOS MoreHeaderSection.
 */
@Composable
fun MoreHeaderSection() {
    Column(Modifier.fillMaxWidth().padding(vertical = 12.dp)) {
        Text("\u2600\uFE0F APERTURE", style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 3.sp), color = Color(0xFFFFD700))
        Spacer(Modifier.height(4.dp))
        Text("Your consciousness toolkit", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
    }
}
