package com.sunflow.reignited.aperture.core.designsystem.theme

import androidx.compose.ui.graphics.Color

object ApertureColors {

    // Primary
    val Red = Color(0xFFFF3B30)
    val Orange = Color(0xFFFF9500)
    val Gold = Color(0xFFFFD700)
    val Cyan = Color(0xFF00D9FF)
    val Blue = Color(0xFF0A84FF)
    val Violet = Color(0xFF7C5CFF)

    // Text
    val TextPrimary = Color.White
    val TextSecondary = Color.White.copy(alpha = 0.70f)
    val TextMuted = Color.White.copy(alpha = 0.45f)

    // Surface
    val FieldFill = Color.White.copy(alpha = 0.08f)
    val FieldStroke = Color.White.copy(alpha = 0.16f)
    val ButtonSecondaryFill = Color.White.copy(alpha = 0.10f)
    val ButtonPrimaryStroke = Color.White.copy(alpha = 0.18f)
    val ButtonSecondaryStroke = Color.White.copy(alpha = 0.16f)
    val PillFill = Color.White.copy(alpha = 0.10f)
    val PillStroke = Color.White.copy(alpha = 0.20f)

    // Background gradient stops
    val GradientStart = Color(0xFF070B1D)
    val GradientMid = Color(0xFF0A1B3D)
    val GradientEnd = Color(0xFF060712)

    // Realm colors
    val RealmPhysical = Color(0xFFCC6633)
    val RealmMental = Color(0xFF3399FF)
    val RealmSpiritual = Color(0xFF9933CC)
    val Green = Color(0xFF00E676)
    val CardBackground = Color(0xFF0D0E18)
}
