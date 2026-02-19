package com.sunflow.reignited.aperture.features.auth.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicTextField
import com.sunflow.reignited.aperture.core.designsystem.components.cosmicFormWidth
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Forgot password form — mirrors iOS ForgotPasswordView.
 */
@Composable
fun ForgotPasswordForm(
    email: String,
    isLoading: Boolean,
    onEmailChanged: (String) -> Unit,
    onResetPassword: () -> Unit,
    onBack: () -> Unit,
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
            imeAction = ImeAction.Go,
            onImeAction = onResetPassword,
            modifier = Modifier.cosmicFormWidth()
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = ApertureDimens.FormMaxWidth)
                .cosmicFormWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            TextButton(onClick = onBack) {
                Text(
                    text = "Back",
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.TextSecondary,
                )
            }
            TextButton(
                onClick = onResetPassword,
                enabled = !isLoading && email.contains("@")
            ) {
                Text(
                    text = if (isLoading) "Sending…" else "Send",
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.Cyan.copy(alpha = 0.95f),
                )
            }
        }
    }
}
