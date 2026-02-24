package com.sunflow.reignited.aperture.features.awakening.entity

import androidx.compose.ui.graphics.Color
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors

enum class AwakeningLevel(
    val title: String, val subtitle: String, val icon: String,
    val color: Color, val guideMessage: String, val requiredScore: Int,
) {
    NPC("NPC Mode", "Running default programming", "❓", Color.Gray,
        "You're still running their programs. That's okay — awareness is the first step.", 0),
    GLITCH("Glitch in the Matrix", "First cognitive dissonance detected", "⚠️", Color.Yellow,
        "You felt it. Something doesn't add up. Trust that feeling.", 10),
    PATTERN_RECOGNITION("Pattern Recognition", "Spotting manipulation in real-time", "👁️", ApertureColors.Cyan,
        "Now you're seeing it everywhere. The patterns. The manipulation. The loops.", 30),
    DECONDITIONING("Deconditioning", "Actively shedding programming", "🔄", ApertureColors.Violet,
        "Shedding skin is uncomfortable. The old you is dying. Let it.", 60),
    SYSTEM_OVERRIDE("System Override", "Operating from internal authority", "🛡️", ApertureColors.Orange,
        "You no longer need external validation. You ARE the authority.", 100),
    GOD_MODE("GOD MODE", "Complete integration. Welcome home.", "☀️", ApertureColors.Gold,
        "Welcome home. You were never separate. Now go help others remember.", 150),
}

enum class UnconsciousnessCategory(val label: String, val icon: String, val color: Color) {
    REACTIVITY("Reactivity", "🔥", ApertureColors.Red),
    AUTOPILOT("Autopilot", "🔄", ApertureColors.Orange),
    DISTRACTION("Distraction", "📺", ApertureColors.Cyan),
    PEOPLE_PLEASING("People-Pleasing", "👥", ApertureColors.Violet),
    AVOIDANCE("Avoidance", "🙈", Color.Gray),
    COMPARISON("Comparison", "⚖️", ApertureColors.Blue),
    CONSUMPTION("Consumption", "🛒", Color.Green),
    JUDGMENT("Judgment", "☝️", ApertureColors.Gold),
}

data class DailyCheckIn(
    val id: String, val date: Long, val unconsciousnessMoment: String,
    val emotionalIntensity: Int, val category: UnconsciousnessCategory, val insight: String? = null,
)

enum class DissonanceDomain(val label: String, val icon: String, val color: Color) {
    EDUCATION("Education", "🎓", ApertureColors.Blue),
    FINANCE("Finance", "💰", Color.Green),
    HEALTH("Health", "❤️", ApertureColors.Red),
    POLITICS("Politics", "🏛️", ApertureColors.Orange),
    RELIGION("Religion", "📖", ApertureColors.Violet),
    RELATIONSHIPS("Relationships", "💕", Color.Magenta),
    CAREER("Career", "💼", ApertureColors.Cyan),
    MEDIA("Media", "📰", Color.Gray),
    SCIENCE("Science", "⚛️", ApertureColors.Cyan),
    HISTORY("History", "🕐", ApertureColors.Gold),
}

data class CognitiveDissonanceEntry(
    val id: String, val date: Long, val trigger: String,
    val whatIWasTaught: String, val whatIObserved: String,
    val emotionalIntensity: Int, val domain: DissonanceDomain,
    val resolved: Boolean = false, val resolution: String? = null,
)

enum class AuditDomain(val label: String, val icon: String, val color: Color) {
    MONEY("Money & Success", "💰", Color.Green),
    AUTHORITY("Authority & Government", "🏛️", ApertureColors.Orange),
    EDUCATION("Education & Learning", "🎓", ApertureColors.Blue),
    RELATIONSHIPS("Relationships", "💕", Color.Magenta),
    HEALTH("Health & Body", "❤️", ApertureColors.Red),
    SPIRITUALITY("Spirituality", "✨", ApertureColors.Violet),
    CAREER("Career & Purpose", "💼", ApertureColors.Cyan),
    IDENTITY("Identity & Self", "🪞", ApertureColors.Gold),
}

enum class BeliefStatus(val label: String, val icon: String, val color: Color) {
    INHERITED("Inherited", "⬇️", ApertureColors.Red),
    EXAMINING("Examining", "🔍", ApertureColors.Orange),
    INTEGRATED("Integrated", "✅", Color.Green),
    DISCARDED("Discarded", "❌", ApertureColors.Violet),
}

data class RealityAuditEntry(
    val id: String, val domain: AuditDomain, val belief: String,
    val status: BeliefStatus, val origin: String? = null,
    val evidence: String? = null, val notes: String? = null,
)

enum class QuestionCategory(val label: String, val icon: String, val color: Color) {
    FUNDAMENTALS("Fundamental Beliefs", "🏛️", ApertureColors.Orange),
    AUTHORITY("Authority & Power", "👑", ApertureColors.Red),
    IDENTITY("Identity & Self", "🪞", ApertureColors.Violet),
    PURPOSE("Purpose & Meaning", "⭐", ApertureColors.Gold),
    RELATIONSHIPS("Relationships", "💕", Color.Magenta),
    REALITY("Nature of Reality", "🌍", ApertureColors.Cyan),
}

data class QuestionEntry(
    val id: String, val question: String, val category: QuestionCategory,
    val reflection: String? = null, val askedDate: Long = System.currentTimeMillis(),
)

data class AwakeningProfile(
    val currentLevel: AwakeningLevel = AwakeningLevel.NPC,
    val checkIns: List<DailyCheckIn> = emptyList(),
    val dissonanceLog: List<CognitiveDissonanceEntry> = emptyList(),
    val auditEntries: List<RealityAuditEntry> = emptyList(),
    val questionHistory: List<QuestionEntry> = emptyList(),
    val startDate: Long = System.currentTimeMillis(),
) {
    val currentScore: Int get() {
        var s = 0
        s += checkIns.size.coerceAtMost(50)
        s += (dissonanceLog.size * 2).coerceAtMost(40)
        s += dissonanceLog.count { it.resolved }.coerceAtMost(20)
        s += (auditEntries.count { it.status == BeliefStatus.INTEGRATED || it.status == BeliefStatus.DISCARDED } * 3).coerceAtMost(60)
        s += (questionHistory.count { it.reflection != null } * 2).coerceAtMost(40)
        return s
    }
    val progressToNextLevel: Float get() {
        val next = AwakeningLevel.entries.getOrNull(currentLevel.ordinal + 1) ?: return 1f
        val curr = currentLevel.requiredScore
        val score = currentScore
        if (score >= next.requiredScore) return 1f
        if (score <= curr) return 0f
        return (score - curr).toFloat() / (next.requiredScore - curr).toFloat()
    }
}
