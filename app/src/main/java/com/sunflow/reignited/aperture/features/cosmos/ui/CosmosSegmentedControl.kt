package com.sunflow.reignited.aperture.features.cosmos.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmosSegment

@Composable
fun CosmosSegmentedControl(
    selectedSegment: CosmosSegment,
    onSegmentSelected: (CosmosSegment) -> Unit,
    modifier: Modifier = Modifier,
) {
    val outerShape = RoundedCornerShape(12.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(outerShape)
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.10f), outerShape)
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        CosmosSegment.entries.forEach { segment ->
            val isSelected = segment == selectedSegment
            val bgColor by animateColorAsState(
                targetValue = if (isSelected) ApertureColors.Cyan.copy(alpha = 0.18f) else Color.Transparent,
                label = "segBg"
            )
            val textColor by animateColorAsState(
                targetValue = if (isSelected) ApertureColors.Cyan else ApertureColors.TextMuted,
                label = "segText"
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(bgColor)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) { onSegmentSelected(segment) }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = segment.label,
                    style = ApertureTypography.labelMedium,
                    color = textColor,
                )
            }
        }
    }
}
