package com.sunflow.reignited.aperture.features.timeline.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import java.util.UUID

// ── PARITY_v2 types (used by TimelineContract, TimelineDataSource, TimelineScreen) ──

data class TimelineEvent(
    val id: String,
    val year: String,
    val title: String,
    val description: String,
    val category: TimelineCategory,
    val significance: String,
)

enum class TimelineCategory(val label: String, val icon: String, val color: Color) {
    RELIGION("Religion", "⛪", ApertureColors.Violet),
    POLITICS("Politics", "\uD83C\uDFDB\uFE0F", ApertureColors.Orange),
    FINANCE("Finance", "\uD83D\uDCB0", ApertureColors.Gold),
    SCIENCE("Science", "\uD83D\uDD2C", ApertureColors.Cyan),
    CONSCIOUSNESS("Consciousness", "\uD83E\uDDE0", ApertureColors.Blue),
    SUPPRESSION("Suppression", "\uD83D\uDD12", ApertureColors.Red),
    AWAKENING("Awakening", "☀\uFE0F", ApertureColors.Gold),
}

// ── M3 types (used by TimelineEraData, EraNavigator, etc.) ──

data class TimelineEra(
    val id: String = UUID.randomUUID().toString(),
    val year: Int,
    val yearDisplay: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val institutionalRot: List<InstitutionalControl> = emptyList(),
    val icon: String,
    val gradientColors: List<Color> = listOf(ApertureColors.Cyan, Color(0xFF9B59B6)),
    val category: EraCategory,
    val isRevealed: Boolean = false,
    val region: String? = null,
    val dragonComment: String = "",
)

data class InstitutionalControl(
    val id: String = UUID.randomUUID().toString(),
    val institution: ControlInstitution,
    val mechanism: String,
    val truth: String,
)

enum class ControlInstitution(val displayName: String, val color: Color) {
    EDUCATION("\uD83C\uDF93 Education", Color(0xFF3498DB)),
    MEDIA("\uD83D\uDCFA Media", Color(0xFF9B59B6)),
    FINANCE("\uD83D\uDCB0 Finance", Color(0xFFFFD700)),
    RELIGION("\u26EA Religion", Color(0xFFE74C3C)),
    MEDICINE("\uD83D\uDC8A Medicine", ApertureColors.Cyan),
    GOVERNMENT("\uD83C\uDFDB\uFE0F Government", Color(0xFFE67E22)),
    SCIENCE("\uD83D\uDD2C Science", Color(0xFF2ECC71)),
    FOOD("\uD83C\uDF54 Food", Color(0xFF8B4513)),
    TECHNOLOGY("\uD83D\uDCF1 Technology", Color(0xFF1ABC9C)),
    MILITARY("\u2694\uFE0F Military", Color(0xFF7F8C8D)),
}

enum class EraCategory(val displayName: String, val color: Color) {
    MODERN("Modern Control", Color(0xFFE74C3C)),
    TWENTIETH("20th Century", Color(0xFFE67E22)),
    INDUSTRIAL("Industrial Age", Color(0xFF8B4513)),
    COLONIAL("Colonial Era", Color(0xFFD35400)),
    RELIGIOUS_SUPPRESSION("Religious Suppression", Color(0xFF9B59B6)),
    SUN_GOD_ERASURE("\u2600\uFE0F Sun God Erasure", Color(0xFFFFD700)),
    ROMAN("Roman Empire", Color(0xFFE74C3C)),
    ANCIENT("Ancient Truth", Color(0xFF2ECC71)),
    GNOSTIC("\uD83D\uDD25 Gnostic Truth", Color(0xFFFF6B35)),
    HIDDEN_HISTORY("\uD83D\uDDFF Hidden History", Color(0xFF7F8C8D)),
    GOVERNMENT_DECEPTION("\uD83C\uDFDB\uFE0F Government Deception", Color(0xFF34495E)),
}
