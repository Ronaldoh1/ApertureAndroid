package com.sunflow.reignited.aperture.core.onboarding

import android.content.Context
import android.content.SharedPreferences
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/**
 * Module Tutorial data — mirrors iOS TutorialStep.
 */
@Serializable
data class TutorialStep(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val highlightArea: String? = null
)

/**
 * Module Tutorial definitions — mirrors iOS moduleTutorials dictionary.
 */
object ModuleTutorials {
    val tutorials: Map<String, List<TutorialStep>> = mapOf(
        "awakening" to listOf(
            TutorialStep("aw1", "Welcome to Awakening", "This is your consciousness expansion hub. Start with any course that calls to you.", "\u2728"),
            TutorialStep("aw2", "Course Progress", "Your progress is saved automatically. Pick up where you left off anytime.", "\uD83D\uDCCA"),
            TutorialStep("aw3", "Bite-Sized or Deep Dive", "Some courses are quick bites (5 min), others are deep dives (30+ min).", "\uD83C\uDF0A")
        ),
        "timeline" to listOf(
            TutorialStep("tl1", "Hidden History", "Swipe through events that didn\'t make the textbooks.", "\uD83D\uDCDC"),
            TutorialStep("tl2", "Connect the Dots", "Each event links to related topics. Follow the threads.", "\uD83D\uDD17")
        ),
        "alexandria" to listOf(
            TutorialStep("al1", "The Sacred Library", "Primary texts from every tradition — Gnostic, Hermetic, Vedic, and more.", "\uD83D\uDCDA"),
            TutorialStep("al2", "Save & Highlight", "Bookmark passages that resonate. Build your personal collection.", "\uD83D\uDD16")
        ),
        "cosmos" to listOf(
            TutorialStep("co1", "Your Cosmic Blueprint", "Explore astrology, numerology, and sacred geometry.", "\u2728"),
            TutorialStep("co2", "Daily Insights", "Check your daily cosmic alignment and energy forecast.", "\uD83C\uDF1F")
        ),
        "godmode" to listOf(
            TutorialStep("gm1", "Advanced Practices", "GodMode unlocks the deepest consciousness tools.", "\u26A1"),
            TutorialStep("gm2", "Sacred Geometry Meditation", "Interactive geometry visualizations for deep meditation.", "\uD83D\uDD2E")
        )
    )
}

/**
 * ModuleTutorialManager — mirrors iOS ModuleTutorialManager.
 * Tracks which module tutorials have been seen.
 */
class ModuleTutorialManager private constructor(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("module_tutorials", Context.MODE_PRIVATE)
    
    private fun getSeenSet(): MutableSet<String> {
        val json = prefs.getString("seen_tutorials", null) ?: return mutableSetOf()
        return try {
            Json.decodeFromString<MutableSet<String>>(json)
        } catch (e: Exception) {
            mutableSetOf()
        }
    }

    private fun saveSeenSet(set: Set<String>) {
        prefs.edit().putString("seen_tutorials", Json.encodeToString(set)).apply()
    }

    fun hasSeenTutorial(moduleId: String): Boolean = moduleId in getSeenSet()

    fun markTutorialSeen(moduleId: String) {
        val set = getSeenSet()
        set.add(moduleId)
        saveSeenSet(set)
    }

    fun getTutorialSteps(moduleId: String): List<TutorialStep> {
        return ModuleTutorials.tutorials[moduleId] ?: emptyList()
    }

    fun resetAll() {
        prefs.edit().remove("seen_tutorials").apply()
    }

    companion object {
        @Volatile private var instance: ModuleTutorialManager? = null
        fun getInstance(context: Context): ModuleTutorialManager =
            instance ?: synchronized(this) {
                instance ?: ModuleTutorialManager(context.applicationContext).also { instance = it }
            }
    }
}
