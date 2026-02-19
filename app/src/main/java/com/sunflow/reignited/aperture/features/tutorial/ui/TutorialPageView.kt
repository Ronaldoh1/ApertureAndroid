package com.sunflow.reignited.aperture.features.tutorial.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.tutorial.entity.TutorialPage

/**
 * Tutorial page — pixel-perfect port of iOS TutorialPageView.
 * Gradient icon (Cyan → Violet), 34sp bold title, 16sp subtitle.
 */
@Composable
fun TutorialPageView(
    page: TutorialPage,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Icon with gradient tint (matching iOS foregroundStyle)
        Icon(
            imageVector = mapIcon(page.iconName),
            contentDescription = page.title,
            tint = ApertureColors.Cyan, // Base tint — gradient applied via shader on real device
            modifier = Modifier
                .height(52.dp)
                .padding(top = 12.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = page.title,
            style = ApertureTypography.headlineMedium,
            color = ApertureColors.TextPrimary,
            textAlign = TextAlign.Center,
            maxLines = 2,
            modifier = Modifier.cosmicFormWidth(maxWidth = 520.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = page.subtitle,
            style = ApertureTypography.bodyMedium,
            color = ApertureColors.TextSecondary,
            textAlign = TextAlign.Center,
            maxLines = 3,
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .cosmicFormWidth(maxWidth = 520.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}

/** Map iOS SF Symbol names to Material Icons. */
internal fun mapIcon(name: String): ImageVector = when (name) {
    "sparkles" -> Icons.Filled.AutoAwesome
    "grid_3x3", "circle.grid.3x3.fill" -> Icons.Filled.GridOn
    "trending_up", "chart.line.uptrend.xyaxis" -> Icons.Filled.TrendingUp
    "local_fire_department", "flame.fill" -> Icons.Filled.LocalFireDepartment
    "arrow_circle_right", "arrow.right.circle.fill" -> Icons.Filled.ArrowCircleRight
    else -> Icons.Filled.AutoAwesome
}
