package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * MoreMenuCard — mirrors iOS MoreMenuCard.
 * Emoji icon + title/subtitle + optional badge + chevron.
 */
@Composable
fun MoreMenuCard(
    icon: String,
    title: String,
    subtitle: String,
    color: Color,
    badge: String? = null,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(16.dp)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().clip(shape)
            .background(color.copy(alpha = 0.04f))
            .border(1.dp, color.copy(alpha = 0.15f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Emoji icon
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(10.dp))
                .background(color.copy(alpha = 0.12f))
        ) {
            Text(icon, fontSize = 20.sp)
        }

        Spacer(Modifier.width(14.dp))

        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
                if (badge != null) {
                    Spacer(Modifier.width(8.dp))
                    Text(badge, fontSize = 11.sp, color = color)
                }
            }
            Spacer(Modifier.height(2.dp))
            Text(subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, maxLines = 2)
        }

        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null,
            tint = ApertureColors.TextMuted, modifier = Modifier.size(14.dp))
    }
}
