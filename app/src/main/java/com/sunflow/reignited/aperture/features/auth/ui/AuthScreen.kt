package com.sunflow.reignited.aperture.features.auth.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicButton
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicButtonStyle
import com.sunflow.reignited.aperture.core.designsystem.components.GoogleSignInButton
import com.sunflow.reignited.aperture.core.designsystem.components.SessionStatusPill
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.auth.contract.AuthMode
import com.sunflow.reignited.aperture.features.auth.contract.AuthRoute
import com.sunflow.reignited.aperture.features.auth.viewmodel.AuthViewModel

/**
 * Auth screen — mirrors iOS AuthView.
 * Handles sign in, sign up, forgot password with mode transitions.
 */
@Composable
fun AuthScreen(
    onRoute: (AuthRoute) -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Collect route events
    LaunchedEffect(Unit) {
        viewModel.routes.collect { route -> onRoute(route) }
    }

    // Trigger viewDidLoad
    LaunchedEffect(Unit) {
        viewModel.onViewDidLoad()
    }

    // Derived state
    val isSignUp = state.mode == AuthMode.SignUp
    val titleText = when {
        state.showingForgotPassword -> "Reset Password"
        isSignUp -> "Begin Your Journey"
        else -> "Welcome Back"
    }
    val subtitleText = when {
        state.showingForgotPassword -> "We will send you a reset link."
        isSignUp -> "Awaken your consciousness"
        else -> "Continue your path"
    }
    val isFormValid = state.email.contains("@") && state.email.contains(".")
            && state.password.length >= 8

    Box(modifier = Modifier.fillMaxSize()) {
        CosmicBackground {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = ApertureDimens.SpacingXXL),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(modifier = Modifier.height(ApertureDimens.SpacingTop))

                // ── Header ──────────────────────────────────
                Text(
                    text = titleText,
                    style = ApertureTypography.headlineLarge.merge(
                        TextStyle(brush = ApertureGradients.titleGradient)
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    modifier = Modifier.cosmicFormWidth()
                )

                Spacer(modifier = Modifier.height(ApertureDimens.SpacingS))

                Text(
                    text = subtitleText,
                    style = ApertureTypography.bodyMedium,
                    color = ApertureColors.TextSecondary,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    modifier = Modifier.cosmicFormWidth()
                )

                Spacer(modifier = Modifier.height(ApertureDimens.SpacingXXXL))

                // ── Form Section (animated transition) ──────
                AnimatedContent(
                    targetState = Triple(isSignUp, state.showingForgotPassword, state.mode),
                    transitionSpec = {
                        val springSpec = spring<IntOffset>(
                            dampingRatio = 0.75f,
                            stiffness = Spring.StiffnessMediumLow
                        )
                        (fadeIn() + slideInHorizontally(springSpec) { it / 4 }) togetherWith
                                (fadeOut() + slideOutHorizontally(springSpec) { -it / 4 })
                    },
                    label = "authFormTransition"
                ) { (signUp, forgotPw, _) ->
                    when {
                        forgotPw -> ForgotPasswordForm(
                            email = state.email,
                            isLoading = state.isLoading,
                            onEmailChanged = viewModel::onEmailChanged,
                            onResetPassword = viewModel::onTapResetPassword,
                            onBack = viewModel::onHideForgotPassword,
                        )
                        signUp -> SignUpForm(
                            email = state.email,
                            password = state.password,
                            showPassword = state.showPassword,
                            isLoading = state.isLoading,
                            onEmailChanged = viewModel::onEmailChanged,
                            onPasswordChanged = viewModel::onPasswordChanged,
                            onTogglePassword = viewModel::onTogglePassword,
                            onSignUp = viewModel::onTapSignUp,
                        )
                        else -> SignInForm(
                            email = state.email,
                            password = state.password,
                            showPassword = state.showPassword,
                            onEmailChanged = viewModel::onEmailChanged,
                            onPasswordChanged = viewModel::onPasswordChanged,
                            onTogglePassword = viewModel::onTogglePassword,
                            onForgotPassword = viewModel::onShowForgotPassword,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(ApertureDimens.SpacingXXXL))

                // ── Action Buttons ──────────────────────────
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (state.showingForgotPassword) {
                        CosmicButton(
                            title = "Send Reset Link",
                            icon = Icons.AutoMirrored.Filled.Send,
                            style = CosmicButtonStyle.Primary,
                            isDisabled = state.isLoading || !state.email.contains("@"),
                            onClick = viewModel::onTapResetPassword,
                        )
                    } else {
                        CosmicButton(
                            title = if (isSignUp) "Create Account" else "Sign In",
                            icon = Icons.AutoMirrored.Filled.ArrowForward,
                            style = CosmicButtonStyle.Primary,
                            isDisabled = state.isLoading || !isFormValid,
                            onClick = {
                                if (isSignUp) viewModel.onTapSignUp()
                                else viewModel.onTapSignIn()
                            },
                        )

                        // ── Social Auth Divider (mirrors iOS) ──
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.cosmicFormWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(1.dp)
                                    .background(Color.White.copy(alpha = 0.06f))
                            )
                            Text(
                                text = "or",
                                style = ApertureTypography.labelSmall,
                                color = Color.White.copy(alpha = 0.25f),
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(1.dp)
                                    .background(Color.White.copy(alpha = 0.06f))
                            )
                        }

                        // ── Google Sign-In (mirrors iOS) ──
                        GoogleSignInButton(
                            onClick = { viewModel.onTapGoogleSignIn() },
                            modifier = Modifier.cosmicFormWidth()
                        )
                    }
                }

                // ── Toggle Mode Button ──────────────────────
                TextButton(
                    onClick = viewModel::onToggleMode,
                    modifier = Modifier.padding(top = 6.dp),
                ) {
                    Text(
                        text = if (isSignUp) "Already have an account? " else "Don't have an account? ",
                        style = ApertureTypography.bodySmall,
                        color = ApertureColors.TextSecondary,
                    )
                    Text(
                        text = if (isSignUp) "Sign In" else "Sign Up",
                        style = ApertureTypography.bodySmall.copy(
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        ),
                        color = ApertureColors.Cyan.copy(alpha = 0.9f),
                    )
                }

                Spacer(modifier = Modifier.height(ApertureDimens.SpacingHuge))
            }
        }

        // ── Session Badge (loading pill) ────────────────────
        if (state.isLoading) {
            SessionStatusPill(
                message = state.loadingMessage.ifEmpty { "Loading" },
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = ApertureDimens.SpacingXL)
            )
        }
    }

    // ── Error Alert ─────────────────────────────────────────
    state.error?.let { error ->
        AlertDialog(
            onDismissRequest = viewModel::onDismissError,
            title = { Text("Error") },
            text = { Text(error.message) },
            confirmButton = {
                TextButton(onClick = viewModel::onDismissError) {
                    Text("OK")
                }
            }
        )
    }
}
