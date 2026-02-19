package com.sunflow.reignited.aperture.core.auth

import com.sunflow.reignited.aperture.core.entity.User
import com.sunflow.reignited.aperture.core.error.AppError
import com.sunflow.reignited.aperture.core.logging.AppLogger
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Mock auth service — drop-in for Firebase AuthService.
 * Works without google-services.json. Swap back when Firebase is configured.
 *
 * Simulates network delay, stores accounts in memory,
 * and exposes auth state via StateFlow for SessionManager.
 */
class MockAuthService : AuthService {

    private val accounts = mutableMapOf<String, String>() // email → password
    private var currentMockUser: User? = null

    private val _authState = MutableStateFlow(false)
    val authState: StateFlow<Boolean> = _authState.asStateFlow()

    override suspend fun signIn(email: String, password: String): User {
        AppLogger.info("MockAuth: signIn($email)", category = "Auth")
        delay(1200) // Simulate network

        val stored = accounts[email]
        if (stored == null) throw AppError.UserNotFound
        if (stored != password) throw AppError.InvalidCredentials

        val user = makeMockUser(email)
        currentMockUser = user
        _authState.value = true
        return user
    }

    override suspend fun signUp(email: String, password: String): User {
        AppLogger.info("MockAuth: signUp($email)", category = "Auth")
        delay(1500) // Simulate network

        if (!email.contains("@") || !email.contains(".")) throw AppError.InvalidEmail
        if (password.length < 8) throw AppError.WeakPassword
        if (accounts.containsKey(email)) throw AppError.EmailAlreadyExists

        accounts[email] = password
        val user = makeMockUser(email)
        currentMockUser = user
        _authState.value = true
        AppLogger.info("MockAuth: Account created for $email", category = "Auth")
        return user
    }

    override suspend fun signOut() {
        AppLogger.info("MockAuth: signOut", category = "Auth")
        currentMockUser = null
        _authState.value = false
    }

    override suspend fun resetPassword(email: String) {
        AppLogger.info("MockAuth: resetPassword($email)", category = "Auth")
        delay(800)
        if (!email.contains("@")) throw AppError.InvalidEmail
        // Success — no-op in mock
    }

    override suspend fun getCurrentUser(): User? = currentMockUser

    override suspend fun refreshToken(): String {
        return "mock-token-${System.currentTimeMillis()}"
    }

    private fun makeMockUser(email: String) = User(
        id = "mock-${email.hashCode()}",
        email = email,
        displayName = email.substringBefore("@").replaceFirstChar { it.uppercase() },
    )
}
