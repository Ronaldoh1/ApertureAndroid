package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.geometry.FlowerOfLife
import com.sunflow.reignited.aperture.core.designsystem.geometry.StarTetrahedron
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

enum class CosmicButtonStyle { Primary, Secondary }

/**
 * Cosmic button — pixel-matched to iOS CosmicButton.
 * Capsule shape, gradient fill, glass sheen, sacred geometry overlay, shadow.
 */
@Composable
fun CosmicButton(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: CosmicButtonStyle = CosmicButtonStyle.Primary,
    icon: ImageVector? = null,
    isDisabled: Boolean = false,
) {
    val shape = RoundedCornerShape(percent = 50) // Capsule
    val isPrimary = style == CosmicButtonStyle.Primary
    val height = if (isPrimary) ApertureDimens.ButtonPrimaryHeight else ApertureDimens.ButtonSecondaryHeight
    val fg = if (isPrimary) Color.Black else ApertureColors.TextPrimary
    val bg = if (isPrimary) ApertureGradients.primaryButton else ApertureGradients.secondaryButton
    val shadowColor = if (isPrimary) ApertureColors.Cyan.copy(alpha = 0.16f)
        else Color.Black.copy(alpha = 0.30f)

    // iOS: conditional primary/secondary stroke opacity
    val borderBrush = Brush.linearGradient(
        colors = listOf(
            ApertureColors.ButtonPrimaryStroke.copy(alpha = if (isPrimary) 1.0f else 0.0f),
            ApertureColors.ButtonSecondaryStroke.copy(alpha = if (isPrimary) 0.0f else 1.0f),
            ApertureColors.Cyan.copy(alpha = 0.16f),
            ApertureColors.Violet.copy(alpha = 0.12f)
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = ApertureDimens.FormMaxWidth)
            .padding(horizontal = ApertureDimens.ScreenHorizontalPadding)
            .height(height)
            .shadow(elevation = 16.dp, shape = shape, ambientColor = shadowColor, spotColor = shadowColor)
            .clip(shape)
            .background(bg)
            .border(width = 1.dp, brush = borderBrush, shape = shape)
            .alpha(if (isDisabled) 0.55f else 1f)
            .then(
                if (isDisabled) Modifier
                else Modifier.clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onClick
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Glass sheen overlay
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(shape)
                .background(ApertureGradients.glassSheen)
        )

        // Sacred geometry overlay — matches iOS geometryOverlay
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(shape),
            contentAlignment = Alignment.Center
        ) {
            if (isPrimary) {
                StarTetrahedron(
                    color = Color.White.copy(alpha = 0.18f),
                    strokeWidth = 1f,
                    alpha = 0.14f,
                    modifier = Modifier.fillMaxSize(0.88f)
                )
            } else {
                FlowerOfLife(
                    color = Color.White.copy(alpha = 0.10f),
                    strokeWidth = 1f,
                    alpha = 0.10f,
                    modifier = Modifier.fillMaxSize(0.86f)
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = ApertureTypography.bodyLarge,
                color = fg,
                maxLines = 1,
            )
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier
                        .padding(start = 10.dp)
                        .size(15.dp)
                )
            }
        }
    }
}
