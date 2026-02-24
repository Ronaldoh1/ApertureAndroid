package com.sunflow.reignited.aperture.features.auth.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sunflow.reignited.aperture.features.auth.contract.AuthRoute
import com.sunflow.reignited.aperture.features.auth.contract.AuthRouterType
import com.sunflow.reignited.aperture.features.auth.presenter.AuthPresenter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Auth ViewModel (PresenterBox equivalent).
 *
 * Lifecycle-aware thin wrapper that:
 * 1. Provides viewModelScope to Presenter
 * 2. Wires Router (closure-based, like iOS EntryView)
 * 3. Exposes Presenter's StateFlow + route events to Compose
 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    val presenter: AuthPresenter,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    /** Direct access to presenter UI state. */
    val uiState = presenter.uiState

    /** Route events for the parent NavGraph to collect. */
    private val _routes = MutableSharedFlow<AuthRoute>(extraBufferCapacity = 1)
    val routes: SharedFlow<AuthRoute> = _routes.asSharedFlow()

    /** Whether to start in sign-up mode (passed from Tutorial). */
    val startInSignUp: Boolean = savedStateHandle["startInSignUp"] ?: false

    init {
        // Wire scope (like iOS EntryView init)
        presenter.scope = viewModelScope

        // Wire router (like iOS AuthRouter(onRoute:))
        presenter.router = object : AuthRouterType {
            override fun navigate(to: AuthRoute) {
                viewModelScope.launch { _routes.emit(to) }
            }
        }

        // Set initial mode if coming from tutorial
        if (startInSignUp) {
            presenter.onToggleMode() // Switch to SignUp
        }
    }

    // ── Delegate all actions to presenter ────────────────────
    fun onViewDidLoad() = presenter.onViewDidLoad()
    fun onEmailChanged(email: String) = presenter.onEmailChanged(email)
    fun onPasswordChanged(password: String) = presenter.onPasswordChanged(password)
    fun onTogglePassword() = presenter.onTogglePassword()
    fun onTapSignIn() = presenter.onTapSignIn()
    fun onTapSignUp() = presenter.onTapSignUp()
    fun onTapResetPassword() = presenter.onTapResetPassword()
    fun onToggleMode() = presenter.onToggleMode()
    fun onShowForgotPassword() = presenter.onShowForgotPassword()
    fun onHideForgotPassword() = presenter.onHideForgotPassword()
    fun onDismissError() = presenter.onDismissError()
    fun onTapGoogleSignIn() = presenter.onTapGoogleSignIn()
}
