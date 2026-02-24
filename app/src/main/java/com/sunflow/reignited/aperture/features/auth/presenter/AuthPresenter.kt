package com.sunflow.reignited.aperture.features.auth.presenter

import com.sunflow.reignited.aperture.core.entity.User
import com.sunflow.reignited.aperture.core.error.PresenterError
import com.sunflow.reignited.aperture.core.logging.AppLogger
import com.sunflow.reignited.aperture.features.auth.contract.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Auth presenter — mirrors iOS AuthPresenter + AuthInteractorOutputType.
 * NOT lifecycle-aware; receives scope from ViewModel (PresenterBox pattern).
 */
class AuthPresenter @Inject constructor(
    private val signInUseCase: SignInUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val resetPasswordUseCase: ResetPasswordUseCase,
    private val checkAuthUseCase: CheckAuthUseCase,
    private val googleSignInUseCase: GoogleSignInUseCase,
) : AuthPresenterType, AuthInteractorOutput {

    /** Injected by ViewModel — provides lifecycle-safe coroutine scope. */
    var scope: CoroutineScope? = null

    /** Injected by ViewModel — closure-based router (iOS pattern). */
    var router: AuthRouterType? = null

    private val _uiState = MutableStateFlow(AuthUiState())
    override val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _routes = MutableSharedFlow<AuthRoute>(extraBufferCapacity = 1)
    override val routes: SharedFlow<AuthRoute> = _routes.asSharedFlow()

    // ── Presenter actions (called by ViewModel/Screen) ──────

    override fun onViewDidLoad() {
        scope?.launch {
            val user = checkAuthUseCase()
            didCheckAuth(user)
        }
    }

    override fun onEmailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    override fun onPasswordChanged(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    override fun onTogglePassword() {
        _uiState.update { it.copy(showPassword = !it.showPassword) }
    }

    override fun onTapSignIn() {
        val state = _uiState.value
        AppLogger.info("Starting sign in for ${state.email}", category = "Auth")
        _uiState.update { it.copy(isLoading = true, loadingMessage = "Signing in", error = null) }
        scope?.launch {
            signInUseCase(state.email, state.password)
                .onSuccess { didSignIn(it) }
                .onFailure { didFail(it) }
        }
    }

    override fun onTapSignUp() {
        val state = _uiState.value
        AppLogger.info("Starting sign up for ${state.email}", category = "Auth")
        _uiState.update { it.copy(isLoading = true, loadingMessage = "Creating account", error = null) }
        scope?.launch {
            signUpUseCase(state.email, state.password)
                .onSuccess { didSignUp(it) }
                .onFailure { didFail(it) }
        }
    }

    override fun onTapResetPassword() {
        val state = _uiState.value
        _uiState.update { it.copy(isLoading = true, loadingMessage = "Sending reset email", error = null) }
        scope?.launch {
            resetPasswordUseCase(state.email)
                .onSuccess { didSendPasswordReset() }
                .onFailure { didFail(it) }
        }
    }

    override fun onToggleMode() {
        _uiState.update {
            val newMode = if (it.mode == AuthMode.SignIn) AuthMode.SignUp else AuthMode.SignIn
            it.copy(
                mode = newMode,
                email = "",
                password = "",
                showingForgotPassword = false,
                error = null,
            )
        }
    }

    override fun onShowForgotPassword() {
        _uiState.update { it.copy(showingForgotPassword = true) }
    }

    override fun onHideForgotPassword() {
        _uiState.update { it.copy(showingForgotPassword = false) }
    }

    override fun onDismissError() {
        _uiState.update { it.copy(error = null) }
    }

    override fun onTapGoogleSignIn() {
        AppLogger.info("Starting Google Sign-In", category = "Auth")
        _uiState.update { it.copy(isLoading = true, loadingMessage = "Signing in with Google", error = null) }
        scope?.launch {
            googleSignInUseCase()
                .onSuccess { didSignIn(it) }
                .onFailure { didFail(it) }
        }
    }

    // ── Interactor output (callback pattern from iOS) ───────

    override fun didSignIn(user: User) {
        AppLogger.info("Sign in succeeded: ${user.id}", category = "Auth")
        _uiState.update { it.copy(isLoading = false, loadingMessage = "") }
        router?.navigate(AuthRoute.Landing)
    }

    override fun didSignUp(user: User) {
        AppLogger.info("Sign up succeeded: ${user.id}", category = "Auth")
        _uiState.update { it.copy(isLoading = false, loadingMessage = "") }
        router?.navigate(AuthRoute.Landing)
    }

    override fun didSendPasswordReset() {
        _uiState.update { it.copy(isLoading = false, loadingMessage = "") }
    }

    override fun didCheckAuth(user: User?) {
        if (user != null) {
            router?.navigate(AuthRoute.Landing)
        }
    }

    override fun didFail(error: Throwable) {
        AppLogger.error(error, "Auth error", category = "Auth")
        _uiState.update {
            it.copy(
                isLoading = false,
                loadingMessage = "",
                error = PresenterError(error)
            )
        }
    }
}
