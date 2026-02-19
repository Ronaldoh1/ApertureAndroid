package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Session status pill — pixel-perfect port of iOS SessionStatusPill.
 * 13sp semibold, black 0.35 fill, white 0.12 stroke, 0.95 progress tint.
 */
@Composable
fun SessionStatusPill(
    message: String,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(ApertureDimens.PillCornerRadius)

    Row(
        modifier = modifier
            .shadow(elevation = 18.dp, shape = shape, ambientColor = Color.Black.copy(alpha = 0.35f))
            .clip(shape)
            .background(Color.Black.copy(alpha = 0.35f))
            .border(1.dp, Color.White.copy(alpha = 0.12f), shape)
            .padding(
                horizontal = ApertureDimens.PillHorizontalPadding,
                vertical = ApertureDimens.PillVerticalPadding
            ),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CircularProgressIndicator(
            color = Color.White.copy(alpha = 0.9f),
            strokeWidth = 2.dp,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = message,
            style = ApertureTypography.labelSmall, // 13sp — matching iOS
            color = Color.White.copy(alpha = 0.95f),
            maxLines = 1,
        )
    }
}
