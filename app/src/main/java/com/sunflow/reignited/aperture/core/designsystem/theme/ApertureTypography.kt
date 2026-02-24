package com.sunflow.reignited.aperture.core.designsystem.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Inter font family — closest match to iOS .system(.rounded).
 *
 * Currently using system default (SansSerif).
 * TODO: Bundle Inter font files in res/font/ for exact parity:
 *   inter_regular.ttf, inter_medium.ttf, inter_semibold.ttf, inter_bold.ttf
 *
 * Once bundled, uncomment:
 *   val InterFontFamily = FontFamily(
 *       Font(R.font.inter_regular, FontWeight.Normal),
 *       Font(R.font.inter_medium, FontWeight.Medium),
 *       Font(R.font.inter_semibold, FontWeight.SemiBold),
 *       Font(R.font.inter_bold, FontWeight.Bold),
 *   )
 */
val InterFontFamily = FontFamily.SansSerif

object ApertureTypography {

    private val base = TextStyle(fontFamily = InterFontFamily)

    /** 40sp Bold — Auth title */
    val headlineLarge = base.copy(fontSize = 40.sp, fontWeight = FontWeight.Bold)

    /** 34sp Bold — Tutorial page title */
    val headlineMedium = base.copy(fontSize = 34.sp, fontWeight = FontWeight.Bold)

    /** 18sp SemiBold — Section headers */
    val titleMedium = base.copy(fontSize = 18.sp, fontWeight = FontWeight.SemiBold)

    /** 17sp SemiBold — Button text */
    val bodyLarge = base.copy(fontSize = 17.sp, fontWeight = FontWeight.SemiBold)

    /** 16sp Medium — Input fields, subtitles */
    val bodyMedium = base.copy(fontSize = 16.sp, fontWeight = FontWeight.Medium)

    /** 15sp SemiBold — Toggle text */
    val bodySmall = base.copy(fontSize = 15.sp, fontWeight = FontWeight.SemiBold)

    /** 14sp SemiBold — Small links */
    val labelMedium = base.copy(fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

    /** 13sp SemiBold — Pill text */
    val labelSmall = base.copy(fontSize = 13.sp, fontWeight = FontWeight.SemiBold)

    /** 24sp Bold — Sub-section headlines */
    val headlineSmall = base.copy(fontSize = 24.sp, fontWeight = FontWeight.Bold)

    /** 16sp SemiBold — Card titles, tool names */
    val titleSmall = base.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
}
