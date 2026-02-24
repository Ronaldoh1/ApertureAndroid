package com.sunflow.reignited.aperture.features.alexandria.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

/**
 * How important is this text to the awakening journey.
 */
enum class TextImportance(val label: String, val color: Color) {
    ESSENTIAL("ESSENTIAL", ApertureColors.Gold),
    IMPORTANT("IMPORTANT", ApertureColors.Orange),
    RECOMMENDED("RECOMMENDED", ApertureColors.Cyan),
    SUPPLEMENTARY("SUPPLEMENTARY", ApertureColors.TextMuted),
}

/**
 * A sacred text — gospel, codex, treatise, scroll.
 * Mirrors iOS SacredText.
 */
data class SacredText(
    val id: String,
    val name: String,
    val alternateNames: List<String> = emptyList(),
    val period: String,
    val icon: String,
    val color: Color,
    val summary: String,
    val keyTeachings: List<String>,
    val whatTheyBuried: String,
    val fullTextPreview: String,
    val importance: TextImportance,
    val guideComment: String,
    val textUrl: String? = null,
)

/**
 * A tradition — a collection/school of texts.
 * Mirrors iOS TextTradition.
 */
data class TextTradition(
    val id: String,
    val name: String,
    val subtitle: String,
    val icon: String,
    val color: Color,
    val period: String,
    val description: String,
    val texts: List<SacredText>,
    val significance: String,
    val guideComment: String,
)

/**
 * A forbidden gospel — deeper dive with teaching, why hidden, key quote.
 */
data class ForbiddenGospel(
    val id: String,
    val name: String,
    val icon: String,
    val color: Color,
    val dateWritten: String,
    val dateRemoved: String,
    val removedBy: String,
    val keyQuote: String,
    val teaching: String,
    val whyHidden: String,
    val modernRelevance: String,
    val guideComment: String,
    val textUrl: String? = null,
)
