package com.sunflow.reignited.aperture.core.onboarding

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * User Journey Type — mirrors iOS UserJourneyType.
 * Determines personalized path: ground_me, show_patterns, teach_practice, give_sources.
 */
enum class UserJourneyType(
    val key: String,
    val title: String,
    val subtitle: String,
    val icon: String,
    val primaryModule: String,
    val primaryTabIndex: Int,
    val recommendedContent: String,
    val welcomeMessage: String,
) {
    GROUND_ME(
        key = "ground_me",
        title = "Ground me",
        subtitle = "I need stability and peace",
        icon = "\uD83C\uDF19",
        primaryModule = "Awakening",
        primaryTabIndex = 3,
        recommendedContent = "Start with grounding practices to find your center.",
        welcomeMessage = "You\'re seeking peace. Let\'s find solid ground together."
    ),
    SHOW_PATTERNS(
        key = "show_patterns",
        title = "Show me patterns",
        subtitle = "I want to understand what\'s really happening",
        icon = "\uD83D\uDD0D",
        primaryModule = "Timeline",
        primaryTabIndex = 1,
        recommendedContent = "Explore hidden history and cosmic patterns.",
        welcomeMessage = "A seeker of truth! Learn to see what others miss."
    ),
    TEACH_PRACTICE(
        key = "teach_practice",
        title = "Teach me practice",
        subtitle = "I want methods to transform",
        icon = "\uD83E\uDDD8",
        primaryModule = "Awakening",
        primaryTabIndex = 3,
        recommendedContent = "Begin your awakening with guided courses.",
        welcomeMessage = "Ready to transform? Follow the practices that work."
    ),
    GIVE_SOURCES(
        key = "give_sources",
        title = "Give me sources",
        subtitle = "I want primary texts and evidence",
        icon = "\uD83D\uDCDA",
        primaryModule = "Alexandria",
        primaryTabIndex = 4,
        recommendedContent = "Access primary texts and sacred sources.",
        welcomeMessage = "A scholar\'s heart! Explore the original sources."
    );

    companion object {
        fun fromKey(key: String): UserJourneyType? = entries.find { it.key == key }
    }
}

/**
 * UserJourneyStore — mirrors iOS UserJourneyStore.
 * Persists user journey selection across sessions via SharedPreferences.
 */
class UserJourneyStore(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_journey", Context.MODE_PRIVATE)
    
    private val _selectedJourney = MutableStateFlow<UserJourneyType?>(null)
    val selectedJourney: StateFlow<UserJourneyType?> = _selectedJourney
    
    val hasSelectedJourney: Boolean get() = _selectedJourney.value != null

    init {
        val saved = prefs.getString("journey_type", null)
        _selectedJourney.value = saved?.let { UserJourneyType.fromKey(it) }
    }

    fun selectJourney(journey: UserJourneyType) {
        _selectedJourney.value = journey
        prefs.edit().putString("journey_type", journey.key).apply()
    }

    fun clearJourney() {
        _selectedJourney.value = null
        prefs.edit().remove("journey_type").apply()
    }
}
