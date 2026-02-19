package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Cosmic secure field — pixel-matched to iOS CosmicSecureField.
 * Gradient fill (fieldFill → fieldFill*0.92), gradient border, shadow, toggle.
 */
@Composable
fun CosmicSecureField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    showPassword: Boolean,
    onToggleVisibility: () -> Unit,
    modifier: Modifier = Modifier,
    imeAction: ImeAction = ImeAction.Go,
    onImeAction: (() -> Unit)? = null,
    enabled: Boolean = true,
) {
    val shape = RoundedCornerShape(ApertureDimens.FieldCornerRadius)

    // iOS: gradient fill top→bottom — fieldFill → fieldFill.opacity(0.92)
    val gradientFill = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.08f),       // Palette.surface.fieldFill
            Color.White.copy(alpha = 0.08f * 0.92f) // fieldFill.opacity(0.92)
        )
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = ApertureDimens.FormMaxWidth)
            .height(ApertureDimens.FieldHeight)
            .shadow(
                elevation = 10.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.35f),
                spotColor = Color.Black.copy(alpha = 0.35f)
            )
            .clip(shape)
            .background(gradientFill)
            .border(1.dp, ApertureGradients.fieldStrokeGradient, shape)
            .padding(horizontal = ApertureDimens.FieldHorizontalPadding),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = ApertureColors.Cyan.copy(alpha = 0.85f),
                modifier = Modifier.size(ApertureDimens.FieldIconSize)
            )
            Spacer(modifier = Modifier.width(12.dp))

            Box(modifier = Modifier.weight(1f)) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = ApertureTypography.bodyMedium,
                        color = ApertureColors.TextSecondary.copy(alpha = 0.35f),
                    )
                }
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    singleLine = true,
                    enabled = enabled,
                    textStyle = ApertureTypography.bodyMedium.copy(color = ApertureColors.TextPrimary),
                    cursorBrush = SolidColor(ApertureColors.Cyan),
                    visualTransformation = if (showPassword) VisualTransformation.None
                        else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = imeAction,
                    ),
                    keyboardActions = KeyboardActions(
                        onGo = { onImeAction?.invoke() },
                        onDone = { onImeAction?.invoke() },
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                imageVector = if (showPassword) Icons.Filled.VisibilityOff
                    else Icons.Filled.Visibility,
                contentDescription = if (showPassword) "Hide password" else "Show password",
                tint = ApertureColors.TextSecondary.copy(alpha = 0.85f),
                modifier = Modifier
                    .size(28.dp)
                    .clickable(onClick = onToggleVisibility)
            )
        }
    }
}
