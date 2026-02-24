package com.sunflow.reignited.aperture.features.alexandria.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.alexandria.entity.ForbiddenGospel

@Composable
fun ForbiddenGospelCard(
    gospel: ForbiddenGospel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(14.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(gospel.color.copy(alpha = 0.06f))
            .border(1.dp, gospel.color.copy(alpha = 0.20f), shape)
            .clickable(onClick = onClick)
            .padding(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = gospel.icon, modifier = Modifier.size(28.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = gospel.name, style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary)
                Text(text = gospel.dateWritten, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            }
            Text(
                text = "FORBIDDEN",
                style = ApertureTypography.labelSmall,
                color = ApertureColors.Red,
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(ApertureColors.Red.copy(alpha = 0.12f))
                    .padding(horizontal = 8.dp, vertical = 3.dp),
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "\"${gospel.keyQuote}\"",
            style = ApertureTypography.bodyMedium,
            color = ApertureColors.TextSecondary.copy(alpha = 0.8f),
            maxLines = 3, overflow = TextOverflow.Ellipsis,
        )
    }
}
