package com.sunflow.reignited.aperture.features.alexandria.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.alexandria.entity.SacredText
import com.sunflow.reignited.aperture.features.alexandria.entity.TextTradition

@Composable
fun TraditionCard(
    tradition: TextTradition,
    isExpanded: Boolean,
    onTap: () -> Unit,
    onTextTap: (SacredText) -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .clip(shape)
            .background(tradition.color.copy(alpha = 0.06f))
            .border(1.dp, tradition.color.copy(alpha = 0.18f), shape)
            .clickable(onClick = onTap)
            .padding(16.dp),
    ) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = tradition.icon, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = tradition.name, style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary)
                Text(text = tradition.subtitle, style = ApertureTypography.labelMedium, color = ApertureColors.TextSecondary)
            }
            // Text count badge
            Text(
                text = "${tradition.texts.size} texts",
                style = ApertureTypography.labelSmall,
                color = tradition.color,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(tradition.color.copy(alpha = 0.12f))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = null, tint = ApertureColors.TextMuted,
            )
        }

        // Period
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = tradition.period, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)

        // Expanded content
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut(),
        ) {
            Column(modifier = Modifier.padding(top = 14.dp)) {
                Text(text = tradition.description, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)

                Spacer(modifier = Modifier.height(10.dp))
                Text(text = tradition.significance, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary.copy(alpha = 0.8f))

                // Dragon comment
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(ApertureColors.Gold.copy(alpha = 0.06f))
                        .border(0.5.dp, ApertureColors.Gold.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    Text(text = "📜", modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = tradition.guideComment, style = ApertureTypography.labelMedium, color = ApertureColors.Gold)
                }

                // Text list
                Spacer(modifier = Modifier.height(14.dp))
                Text(text = "SACRED TEXTS", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                Spacer(modifier = Modifier.height(6.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    tradition.texts.forEach { text ->
                        SacredTextRow(text = text, onClick = { onTextTap(text) })
                    }
                }
            }
        }
    }
}

@Composable
private fun SacredTextRow(
    text: SacredText,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(text.color.copy(alpha = 0.04f))
            .border(0.5.dp, text.color.copy(alpha = 0.10f), RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = text.icon, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = text.name, style = ApertureTypography.labelMedium, color = ApertureColors.TextPrimary)
            Text(text = text.period, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
        }
        // Importance badge
        Text(
            text = text.importance.label,
            style = ApertureTypography.labelSmall,
            color = text.importance.color,
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .background(text.importance.color.copy(alpha = 0.12f))
                .padding(horizontal = 6.dp, vertical = 2.dp),
        )
    }
}
