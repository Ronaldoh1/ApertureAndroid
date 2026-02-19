package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AllInclusive
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.landing.entity.LandingCard

/**
 * Cosmic card — pixel-matched to iOS cosmicCard().
 * Icon in cyan circle + title/description.
 */
@Composable
fun CosmicCard(
    card: LandingCard,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(16.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(ApertureColors.FieldFill)
            .border(1.dp, ApertureColors.FieldStroke, shape)
            .clickable(onClick = onClick)
            .padding(20.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Icon circle — iOS: 48×48 circle with 0.15 cyan fill
        Icon(
            imageVector = mapCardIcon(card.icon),
            contentDescription = card.title,
            tint = ApertureColors.Cyan,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(ApertureColors.Cyan.copy(alpha = 0.15f))
                .padding(10.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = card.title,
                style = ApertureTypography.titleMedium, // 18sp Bold
                color = ApertureColors.TextPrimary,
            )
            Text(
                text = card.description,
                style = ApertureTypography.labelMedium, // 14sp Medium
                color = ApertureColors.TextSecondary,
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

/** Map card icon names to Material Icons. */
private fun mapCardIcon(name: String): ImageVector = when (name) {
    "sparkles" -> Icons.Filled.AutoAwesome
    "waveform", "waveform.path.ecg" -> Icons.Filled.GraphicEq
    "infinity" -> Icons.Filled.AllInclusive
    else -> Icons.Filled.AutoAwesome
}
