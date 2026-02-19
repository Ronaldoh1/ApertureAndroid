package com.sunflow.reignited.aperture.core.designsystem.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object ApertureGradients {

    val cosmicBackground = Brush.linearGradient(
        colors = listOf(
            ApertureColors.GradientStart,
            ApertureColors.GradientMid,
            ApertureColors.GradientEnd
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    val auroraGlow = Brush.linearGradient(
        colors = listOf(
            ApertureColors.Cyan.copy(alpha = 0.35f),
            ApertureColors.Violet.copy(alpha = 0.25f),
            ApertureColors.Gold.copy(alpha = 0.18f)
        ),
        start = Offset(0f, 0f),
        end = Offset(0f, Float.POSITIVE_INFINITY)
    )

    val primaryButton = Brush.linearGradient(
        colors = listOf(ApertureColors.Gold, ApertureColors.Cyan),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    val secondaryButton = Brush.linearGradient(
        colors = listOf(
            ApertureColors.ButtonSecondaryFill,
            ApertureColors.ButtonSecondaryFill.copy(alpha = 0.65f)
        ),
        start = Offset(0f, 0f),
        end = Offset(0f, Float.POSITIVE_INFINITY)
    )

    val fieldStrokeGradient = Brush.linearGradient(
        colors = listOf(
            ApertureColors.FieldStroke,
            ApertureColors.Cyan.copy(alpha = 0.25f),
            ApertureColors.Violet.copy(alpha = 0.20f)
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    val glassSheen = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.18f),
            Color.White.copy(alpha = 0.03f),
            Color.Transparent
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    val titleGradient = Brush.verticalGradient(
        colors = listOf(
            ApertureColors.TextPrimary,
            ApertureColors.Cyan.copy(alpha = 0.75f)
        )
    )

    val iconGradient = Brush.linearGradient(
        colors = listOf(
            ApertureColors.Cyan,
            ApertureColors.Violet.copy(alpha = 0.85f)
        ),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )
}
