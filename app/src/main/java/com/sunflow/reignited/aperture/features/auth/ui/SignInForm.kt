package com.sunflow.reignited.aperture.features.auth.ui

import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicSecureField
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicTextField
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Sign-in form — mirrors iOS SignInView.
 */
@Composable
fun SignInForm(
    email: String,
    password: String,
    showPassword: Boolean,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onTogglePassword: () -> Unit,
    onForgotPassword: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CosmicTextField(
            value = email,
            onValueChange = onEmailChanged,
            placeholder = "Email",
            icon = Icons.Filled.Email,
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next,
            modifier = Modifier.cosmicFormWidth()
        )

        CosmicSecureField(
            value = password,
            onValueChange = onPasswordChanged,
            placeholder = "Password",
            icon = Icons.Filled.Lock,
            showPassword = showPassword,
            onToggleVisibility = onTogglePassword,
            imeAction = ImeAction.Go,
            modifier = Modifier.cosmicFormWidth()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = ApertureDimens.FormMaxWidth)
                .cosmicFormWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onForgotPassword) {
                Text(
                    text = "Forgot password?",
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.Cyan.copy(alpha = 0.95f),
                )
            }
        }
    }
}
