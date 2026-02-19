package com.sunflow.reignited.aperture.session

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.sunflow.reignited.aperture.core.logging.AppLogger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

private val Context.onboardingStore: DataStore<Preferences>
    by preferencesDataStore(name = "aperture_onboarding")

/**
 * Onboarding manager — mirrors iOS TutorialStateStore.
 * Tracks whether user has completed the tutorial.
 */
@Singleton
class OnboardingManager @Inject constructor(
    private val context: Context,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val key = booleanPreferencesKey("aperture.hasSeenTutorial.v1")

    private val _hasSeenTutorial = MutableStateFlow(false)
    val hasSeenTutorial: StateFlow<Boolean> = _hasSeenTutorial.asStateFlow()

    private val _isBootstrapping = MutableStateFlow(true)
    val isBootstrapping: StateFlow<Boolean> = _isBootstrapping.asStateFlow()

    init {
        scope.launch {
            val stored = context.onboardingStore.data.map { prefs -> prefs[key] ?: false }.first()
            _hasSeenTutorial.value = stored
            _isBootstrapping.value = false
            AppLogger.info("OnboardingManager: hasSeenTutorial = $stored", category = "Onboarding")
        }
    }

    fun markSeen() {
        _hasSeenTutorial.value = true
        scope.launch {
            context.onboardingStore.edit { prefs -> prefs[key] = true }
        }
    }

    /** Debug only — reset tutorial state. */
    fun resetForDebug() {
        _hasSeenTutorial.value = false
        scope.launch {
            context.onboardingStore.edit { prefs -> prefs[key] = false }
        }
    }
}
