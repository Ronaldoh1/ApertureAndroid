package com.sunflow.reignited.aperture.core.auth

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.sunflow.reignited.aperture.core.entity.User
import com.sunflow.reignited.aperture.core.error.AppError
import com.sunflow.reignited.aperture.core.logging.AppLogger
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.authStore: DataStore<Preferences>
    by preferencesDataStore(name = "aperture_auth")

/**
 * Mock auth service with DataStore persistence.
 * Session survives app kill — exactly like iOS Keychain + UserDefaults.
 *
 * When Firebase is configured, swap to AuthServiceImpl.
 */
class MockAuthService(private val context: Context) : AuthService {

    private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }
    private val accountsKey = stringPreferencesKey("mock_accounts")
    private val currentUserKey = stringPreferencesKey("mock_current_user")

    private val _authState = MutableStateFlow(false)
    val authState: StateFlow<Boolean> = _authState.asStateFlow()

    @Serializable
    private data class AccountStore(val accounts: Map<String, String> = emptyMap())

    /**
     * Bootstrap — called once on app start. Checks if user was signed in before.
     * This is what makes session persist across app kills.
     */
    suspend fun bootstrap() {
        val stored = loadCurrentUser()
        if (stored != null) {
            AppLogger.info("MockAuth: Restored session for ${stored.email}", category = "Auth")
            _authState.value = true
        } else {
            AppLogger.info("MockAuth: No stored session", category = "Auth")
            _authState.value = false
        }
    }

    override suspend fun signIn(email: String, password: String): User {
        AppLogger.info("MockAuth: signIn($email)", category = "Auth")
        delay(1200)

        val accounts = loadAccounts()
        val stored = accounts[email]
        if (stored == null) throw AppError.UserNotFound
        if (stored != password) throw AppError.InvalidCredentials

        val user = makeMockUser(email)
        saveCurrentUser(user)
        _authState.value = true
        return user
    }

    override suspend fun signUp(email: String, password: String): User {
        AppLogger.info("MockAuth: signUp($email)", category = "Auth")
        delay(1500)

        if (!email.contains("@") || !email.contains(".")) throw AppError.InvalidEmail
        if (password.length < 8) throw AppError.WeakPassword

        val accounts = loadAccounts()
        if (accounts.containsKey(email)) throw AppError.EmailAlreadyExists

        saveAccounts(accounts + (email to password))
        val user = makeMockUser(email)
        saveCurrentUser(user)
        _authState.value = true
        AppLogger.info("MockAuth: Account created for $email", category = "Auth")
        return user
    }

    override suspend fun signOut() {
        AppLogger.info("MockAuth: signOut", category = "Auth")
        clearCurrentUser()
        _authState.value = false
    }

    override suspend fun resetPassword(email: String) {
        AppLogger.info("MockAuth: resetPassword($email)", category = "Auth")
        delay(800)
        if (!email.contains("@")) throw AppError.InvalidEmail
    }

    override suspend fun getCurrentUser(): User? = loadCurrentUser()

    override suspend fun refreshToken(): String = "mock-token-${System.currentTimeMillis()}"

    private fun makeMockUser(email: String) = User(
        id = "mock-${email.hashCode()}",
        email = email,
        displayName = email.substringBefore("@").replaceFirstChar { it.uppercase() },
    )

    // ── DataStore persistence ───────────────────────────────

    private suspend fun loadAccounts(): Map<String, String> {
        return try {
            context.authStore.data.map { prefs ->
                prefs[accountsKey]?.let { json.decodeFromString<AccountStore>(it).accounts }
                    ?: emptyMap()
            }.first()
        } catch (e: Exception) { emptyMap() }
    }

    private suspend fun saveAccounts(accounts: Map<String, String>) {
        context.authStore.edit { prefs ->
            prefs[accountsKey] = json.encodeToString(AccountStore(accounts))
        }
    }

    private suspend fun loadCurrentUser(): User? {
        return try {
            context.authStore.data.map { prefs ->
                prefs[currentUserKey]?.let { json.decodeFromString<User>(it) }
            }.first()
        } catch (e: Exception) { null }
    }

    private suspend fun saveCurrentUser(user: User) {
        context.authStore.edit { prefs ->
            prefs[currentUserKey] = json.encodeToString(user)
        }
    }

    private suspend fun clearCurrentUser() {
        context.authStore.edit { prefs ->
            prefs.remove(currentUserKey)
        }
    }
}
