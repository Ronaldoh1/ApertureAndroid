package com.sunflow.reignited.aperture.features.cosmos.ui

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosItem

@Composable
fun CosmosItemCard(
    item: CosmosItem,
    modifier: Modifier = Modifier,
) {
    val color = Color(item.color)
    val shape = RoundedCornerShape(14.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(shape)
            .background(color.copy(alpha = 0.06f))
            .border(0.5.dp, color.copy(alpha = 0.18f), shape)
            .padding(14.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = item.icon,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.12f))
                .padding(8.dp),
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = item.title,
                style = ApertureTypography.titleMedium,
                color = color,
            )
            Text(
                text = item.subtitle,
                style = ApertureTypography.labelSmall,
                color = ApertureColors.TextMuted,
            )
            Text(
                text = item.description,
                style = ApertureTypography.bodyMedium,
                color = ApertureColors.TextSecondary,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}
