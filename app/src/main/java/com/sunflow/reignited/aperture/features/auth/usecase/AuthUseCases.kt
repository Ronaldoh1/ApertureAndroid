package com.sunflow.reignited.aperture.features.auth.usecase

import com.sunflow.reignited.aperture.core.auth.AuthService
import com.sunflow.reignited.aperture.core.auth.CurrentUser
import com.sunflow.reignited.aperture.core.entity.User
import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.features.auth.contract.CheckAuthUseCase
import com.sunflow.reignited.aperture.features.auth.contract.GoogleSignInUseCase
import com.sunflow.reignited.aperture.features.auth.contract.ResetPasswordUseCase
import com.sunflow.reignited.aperture.features.auth.contract.SignInUseCase
import com.sunflow.reignited.aperture.features.auth.contract.SignUpUseCase
import javax.inject.Inject

/**
 * Sign in — mirrors iOS AuthInteractor.signIn().
 * Authenticates via Firebase, saves user locally.
 */
class SignInUseCaseImpl @Inject constructor(
    private val authService: AuthService,
    private val currentUser: CurrentUser,
) : SignInUseCase {
    override suspend fun invoke(email: String, password: String): Result<User> {
        return try {
            val user = authService.signIn(email, password)
            currentUser.saveUser(user)
            Result.success(user)
        } catch (e: Exception) {
            AppLogger.error(e, "Sign in failed", category = "Auth")
            Result.failure(e)
        }
    }
}

/**
 * Sign up — mirrors iOS AuthInteractor.signUp().
 */
class SignUpUseCaseImpl @Inject constructor(
    private val authService: AuthService,
    private val currentUser: CurrentUser,
) : SignUpUseCase {
    override suspend fun invoke(email: String, password: String): Result<User> {
        return try {
            AppLogger.info("Starting sign up", category = "Auth")
            val user = authService.signUp(email, password)
            currentUser.saveUser(user)
            AppLogger.info("Sign up succeeded: ${user.id}", category = "Auth")
            Result.success(user)
        } catch (e: Exception) {
            AppLogger.error(e, "Sign up failed", category = "Auth")
            Result.failure(e)
        }
    }
}

/**
 * Reset password — mirrors iOS AuthInteractor.resetPassword().
 */
class ResetPasswordUseCaseImpl @Inject constructor(
    private val authService: AuthService,
) : ResetPasswordUseCase {
    override suspend fun invoke(email: String): Result<Unit> {
        return try {
            authService.resetPassword(email)
            Result.success(Unit)
        } catch (e: Exception) {
            AppLogger.error(e, "Reset password failed", category = "Auth")
            Result.failure(e)
        }
    }
}

/**
 * Check auth status — mirrors iOS AuthInteractor.checkAuthStatus().
 */
class CheckAuthUseCaseImpl @Inject constructor(
    private val currentUser: CurrentUser,
) : CheckAuthUseCase {
    override suspend fun invoke(): User? = currentUser.getCurrentUser()
}

/**
 * Google Sign-In — mirrors iOS AuthInteractor.signInWithGoogle().
 * TODO: Wire to Firebase Google Auth when google-services.json is added.
 */
class GoogleSignInUseCaseImpl @Inject constructor(
    private val currentUser: CurrentUser,
) : GoogleSignInUseCase {
    override suspend fun invoke(): Result<User> {
        return try {
            // TODO: Replace with actual Google Sign-In SDK call
            // val account = GoogleSignIn.getLastSignedInAccount(context)
            // val credential = GoogleAuthProvider.getCredential(account.idToken, null)
            // val result = FirebaseAuth.getInstance().signInWithCredential(credential).await()
            AppLogger.info("Google Sign-In initiated", category = "Auth")
            Result.failure(UnsupportedOperationException("Google Sign-In requires google-services.json configuration"))
        } catch (e: Exception) {
            AppLogger.error(e, "Google Sign-In failed", category = "Auth")
            Result.failure(e)
        }
    }
}
