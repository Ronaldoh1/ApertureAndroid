package com.sunflow.reignited.aperture.core.legal

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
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
import java.util.Calendar
import java.util.Date
import javax.inject.Inject
import javax.inject.Singleton

private val Context.legalStore: DataStore<Preferences>
    by preferencesDataStore(name = "aperture_legal_consent")

/**
 * Legal gate manager — mirrors iOS LegalGateManager.
 * Manages age verification, terms acceptance, privacy policy, and content disclaimer.
 */
@Singleton
class LegalGateManager @Inject constructor(
    private val context: Context,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    companion object {
        const val CURRENT_TERMS_VERSION = "1.0.0"
        const val CURRENT_PRIVACY_VERSION = "1.0.0"
        const val MINIMUM_AGE = 18
    }

    // DataStore keys
    private object Keys {
        val ageVerified = booleanPreferencesKey("age_verified")
        val dateOfBirthMs = longPreferencesKey("date_of_birth_ms")
        val termsAccepted = booleanPreferencesKey("terms_accepted")
        val termsVersion = stringPreferencesKey("terms_version")
        val privacyAccepted = booleanPreferencesKey("privacy_accepted")
        val privacyVersion = stringPreferencesKey("privacy_version")
        val consentComplete = booleanPreferencesKey("consent_complete")
        val consentTimestampMs = longPreferencesKey("consent_timestamp_ms")
    }

    private val _showLegalGate = MutableStateFlow(true)
    val showLegalGate: StateFlow<Boolean> = _showLegalGate.asStateFlow()

    private val _isBootstrapping = MutableStateFlow(true)
    val isBootstrapping: StateFlow<Boolean> = _isBootstrapping.asStateFlow()

    init {
        scope.launch {
            loadConsent()
            _isBootstrapping.value = false
        }
    }

    private suspend fun loadConsent() {
        val prefs = context.legalStore.data.first()
        val ageOk = prefs[Keys.ageVerified] ?: false
        val termsOk = prefs[Keys.termsAccepted] ?: false
        val privacyOk = prefs[Keys.privacyAccepted] ?: false
        val complete = prefs[Keys.consentComplete] ?: false

        // Check version matches
        val termsVer = prefs[Keys.termsVersion] ?: ""
        val privacyVer = prefs[Keys.privacyVersion] ?: ""
        val termsValid = termsOk && termsVer == CURRENT_TERMS_VERSION
        val privacyValid = privacyOk && privacyVer == CURRENT_PRIVACY_VERSION

        val shouldShow = !(ageOk && termsValid && privacyValid && complete)
        _showLegalGate.value = shouldShow
        AppLogger.info("LegalGateManager: show=$shouldShow (age=$ageOk terms=$termsValid privacy=$privacyValid)", category = "Legal")
    }

    /** Returns true if age >= 18. */
    fun verifyAge(dateOfBirthMs: Long): Boolean {
        val cal = Calendar.getInstance()
        val now = cal.timeInMillis
        cal.timeInMillis = dateOfBirthMs
        val birthYear = cal.get(Calendar.YEAR)
        val birthMonth = cal.get(Calendar.MONTH)
        val birthDay = cal.get(Calendar.DAY_OF_MONTH)

        val nowCal = Calendar.getInstance()
        var age = nowCal.get(Calendar.YEAR) - birthYear
        if (nowCal.get(Calendar.MONTH) < birthMonth ||
            (nowCal.get(Calendar.MONTH) == birthMonth && nowCal.get(Calendar.DAY_OF_MONTH) < birthDay)
        ) {
            age--
        }

        val valid = age >= MINIMUM_AGE
        if (valid) {
            scope.launch {
                context.legalStore.edit { prefs ->
                    prefs[Keys.ageVerified] = true
                    prefs[Keys.dateOfBirthMs] = dateOfBirthMs
                }
            }
        }
        return valid
    }

    fun acceptTerms() {
        scope.launch {
            context.legalStore.edit { prefs ->
                prefs[Keys.termsAccepted] = true
                prefs[Keys.termsVersion] = CURRENT_TERMS_VERSION
            }
        }
    }

    fun acceptPrivacy() {
        scope.launch {
            context.legalStore.edit { prefs ->
                prefs[Keys.privacyAccepted] = true
                prefs[Keys.privacyVersion] = CURRENT_PRIVACY_VERSION
            }
        }
    }

    fun completeConsent() {
        scope.launch {
            context.legalStore.edit { prefs ->
                prefs[Keys.consentComplete] = true
                prefs[Keys.consentTimestampMs] = System.currentTimeMillis()
            }
            _showLegalGate.value = false
        }
    }

    fun resetConsent() {
        scope.launch {
            context.legalStore.edit { it.clear() }
            _showLegalGate.value = true
        }
    }
}
