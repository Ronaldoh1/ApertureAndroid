package com.sunflow.reignited.aperture.core.auth

import com.sunflow.reignited.aperture.core.entity.User

/**
 * Auth service interface — mirrors iOS AuthServiceType.
 */
interface AuthService {
    suspend fun signIn(email: String, password: String): User
    suspend fun signUp(email: String, password: String): User
    suspend fun signOut()
    suspend fun resetPassword(email: String)
    suspend fun getCurrentUser(): User?
    suspend fun refreshToken(): String
}

// ─────────────────────────────────────────────────────────────
// AuthServiceImpl (Firebase) — UNCOMMENT when google-services.json is added.
// Also uncomment Firebase deps in app/build.gradle.kts.
// ─────────────────────────────────────────────────────────────
//
// import com.google.firebase.auth.FirebaseAuth
// import kotlinx.coroutines.tasks.await
//
// class AuthServiceImpl(
//     private val firebaseAuth: FirebaseAuth,
// ) : AuthService {
//     override suspend fun signIn(email: String, password: String): User {
//         val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
//         val fbUser = result.user ?: throw IllegalStateException("Firebase returned null user")
//         return fbUser.toUser(email)
//     }
//     override suspend fun signUp(email: String, password: String): User {
//         val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
//         val fbUser = result.user ?: throw IllegalStateException("Firebase returned null user")
//         return fbUser.toUser(email)
//     }
//     override suspend fun signOut() { firebaseAuth.signOut() }
//     override suspend fun resetPassword(email: String) {
//         firebaseAuth.sendPasswordResetEmail(email).await()
//     }
//     override suspend fun getCurrentUser(): User? = firebaseAuth.currentUser?.toUser()
//     override suspend fun refreshToken(): String {
//         val user = firebaseAuth.currentUser ?: throw IllegalStateException("No authenticated user")
//         val tokenResult = user.getIdToken(true).await()
//         return tokenResult.token ?: throw IllegalStateException("Token was null")
//     }
//     private fun com.google.firebase.auth.FirebaseUser.toUser(
//         fallbackEmail: String = "",
//     ): User = User(id = uid, email = email ?: fallbackEmail, displayName = displayName ?: "",
//         profileImageURL = photoUrl?.toString(),
//         createdAt = System.currentTimeMillis(), lastLoginAt = System.currentTimeMillis())
// }
