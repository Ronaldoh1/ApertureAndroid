package com.sunflow.reignited.aperture.core.onboarding

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * IntroductionManager — mirrors iOS IntroductionManager.
 * Manages first-launch introduction display and versioning.
 */
class IntroductionManager private constructor(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences("aperture_intro", Context.MODE_PRIVATE)
    
    private val _shouldShowIntroduction = MutableStateFlow(false)
    val shouldShowIntroduction: StateFlow<Boolean> = _shouldShowIntroduction
    
    val hasSeenIntroduction: Boolean
        get() = prefs.getBoolean(HAS_SEEN_KEY, false)
    
    init {
        checkIfShouldShow()
    }

    fun checkIfShouldShow() {
        val hasSeen = prefs.getBoolean(HAS_SEEN_KEY, false)
        val seenVersion = prefs.getInt(VERSION_KEY, 0)
        if (!hasSeen || seenVersion < CURRENT_VERSION) {
            _shouldShowIntroduction.value = true
        }
    }

    fun markAsSeen() {
        prefs.edit()
            .putBoolean(HAS_SEEN_KEY, true)
            .putInt(VERSION_KEY, CURRENT_VERSION)
            .apply()
        _shouldShowIntroduction.value = false
    }

    fun showIntroduction() {
        _shouldShowIntroduction.value = true
    }

    fun reset() {
        prefs.edit()
            .remove(HAS_SEEN_KEY)
            .remove(VERSION_KEY)
            .apply()
        _shouldShowIntroduction.value = true
    }

    companion object {
        private const val HAS_SEEN_KEY = "hasSeenApertureIntroduction"
        private const val VERSION_KEY = "apertureIntroductionVersion"
        private const val CURRENT_VERSION = 1

        @Volatile private var instance: IntroductionManager? = null
        fun getInstance(context: Context): IntroductionManager =
            instance ?: synchronized(this) {
                instance ?: IntroductionManager(context.applicationContext).also { instance = it }
            }
    }
}
