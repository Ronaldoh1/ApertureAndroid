package com.sunflow.reignited.aperture.features.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicSecureField
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicTextField
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens

/**
 * Sign-up form — mirrors iOS SignUpView.
 */
@Composable
fun SignUpForm(
    email: String,
    password: String,
    showPassword: Boolean,
    isLoading: Boolean,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onTogglePassword: () -> Unit,
    onSignUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(ApertureDimens.SpacingL),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CosmicTextField(
            value = email,
            onValueChange = onEmailChanged,
            placeholder = "Email",
            icon = Icons.Filled.Email,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
            enabled = !isLoading,
            modifier = Modifier.cosmicFormWidth()
        )

        CosmicSecureField(
            value = password,
            onValueChange = onPasswordChanged,
            placeholder = "Password (min 8 characters)",
            icon = Icons.Filled.Lock,
            showPassword = showPassword,
            onToggleVisibility = onTogglePassword,
            imeAction = ImeAction.Go,
            onImeAction = onSignUp,
            enabled = !isLoading,
            modifier = Modifier.cosmicFormWidth()
        )
    }
}
