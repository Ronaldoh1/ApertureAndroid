package com.sunflow.reignited.aperture.features.auth.contract

import com.sunflow.reignited.aperture.core.entity.User
import com.sunflow.reignited.aperture.core.error.PresenterError

// ── Routes (mirrors iOS AuthRoute) ─────────────────────────
sealed class AuthRoute {
    data object Landing : AuthRoute()
    data object Tutorial : AuthRoute()
}

// ── Auth Mode (mirrors iOS AuthMode) ────────────────────────
enum class AuthMode { SignIn, SignUp, ForgotPassword }

// ── UI State (replaces PresenterBox @Published properties) ──
data class AuthUiState(
    val mode: AuthMode = AuthMode.SignIn,
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val loadingMessage: String = "",
    val error: PresenterError? = null,
    val showPassword: Boolean = false,
    val showingForgotPassword: Boolean = false,
)

// ── Presenter contract (mirrors iOS AuthPresenterType) ──────
interface AuthPresenterType {
    val uiState: kotlinx.coroutines.flow.StateFlow<AuthUiState>
    val routes: kotlinx.coroutines.flow.SharedFlow<AuthRoute>

    fun onViewDidLoad()
    fun onEmailChanged(email: String)
    fun onPasswordChanged(password: String)
    fun onTogglePassword()
    fun onTapSignIn()
    fun onTapSignUp()
    fun onTapResetPassword()
    fun onToggleMode()
    fun onShowForgotPassword()
    fun onHideForgotPassword()
    fun onDismissError()
    fun onTapGoogleSignIn()
}

// ── Interactor Output (mirrors iOS AuthInteractorOutputType) ─
interface AuthInteractorOutput {
    fun didSignIn(user: User)
    fun didSignUp(user: User)
    fun didSendPasswordReset()
    fun didCheckAuth(user: User?)
    fun didFail(error: Throwable)
}

// ── Router contract (mirrors iOS AuthRouterType) ────────────
interface AuthRouterType {
    fun navigate(to: AuthRoute)
}

// ── UseCase contracts (mirrors iOS AuthInteractorType) ──────
interface SignInUseCase {
    suspend operator fun invoke(email: String, password: String): Result<User>
}

interface SignUpUseCase {
    suspend operator fun invoke(email: String, password: String): Result<User>
}

interface ResetPasswordUseCase {
    suspend operator fun invoke(email: String): Result<Unit>
}

interface CheckAuthUseCase {
    suspend operator fun invoke(): User?
}

interface GoogleSignInUseCase {
    suspend operator fun invoke(): Result<User>
}
