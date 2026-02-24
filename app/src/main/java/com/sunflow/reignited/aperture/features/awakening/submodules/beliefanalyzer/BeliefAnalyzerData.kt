package com.sunflow.reignited.aperture.features.awakening.submodules.beliefanalyzer
data class BeliefCategory(val id: String, val name: String, val emoji: String, val prompts: List<String>)
data class BeliefAnalysis(val belief: String, val source: String, val emotionalCharge: Int, val examined: Boolean)
object BeliefAnalyzerData {
    val categories = listOf(
        BeliefCategory("institutional", "Institutional", "\uD83C\uDFDB\uFE0F", listOf("Government always acts in citizens\' best interest", "The education system teaches critical thinking", "History books present objective truth", "The justice system is fair and equal")),
        BeliefCategory("religious", "Religious", "\u26EA", listOf("Only one religion has the truth", "God is separate from you", "Questioning faith is dangerous", "Spiritual authority requires intermediaries")),
        BeliefCategory("financial", "Financial", "\uD83D\uDCB0", listOf("Money is the root of all evil", "You have to work hard to succeed", "The economy is too complex for regular people", "Debt is normal and unavoidable")),
        BeliefCategory("self", "Self-Identity", "\uD83D\uDCAD", listOf("I\'m not smart enough", "I\'m not spiritual enough", "I can\'t change the world", "My voice doesn\'t matter"))
    )
}