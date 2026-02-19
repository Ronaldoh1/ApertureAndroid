package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * Cosmic text field — pixel-perfect port of iOS CosmicTextField.
 * Simple glassmorphic field: fill + single stroke (no gradient border).
 */
@Composable
fun CosmicTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: (() -> Unit)? = null,
    enabled: Boolean = true,
) {
    val focusManager = LocalFocusManager.current
    val shape = RoundedCornerShape(ApertureDimens.FieldCornerRadius)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = ApertureDimens.FormMaxWidth)
            .height(ApertureDimens.FieldHeight)
            .clip(shape)
            .background(ApertureColors.FieldFill)
            .border(1.dp, ApertureColors.FieldStroke, shape)
            .padding(horizontal = ApertureDimens.FieldHorizontalPadding),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = ApertureColors.Cyan.copy(alpha = 0.85f),
            modifier = Modifier
                .width(22.dp)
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
                keyboardOptions = KeyboardOptions(
                    keyboardType = keyboardType,
                    imeAction = imeAction,
                ),
                keyboardActions = KeyboardActions(
                    onNext = { focusManager.moveFocus(FocusDirection.Down) },
                    onDone = { onImeAction?.invoke() ?: focusManager.clearFocus() },
                    onGo = { onImeAction?.invoke() ?: focusManager.clearFocus() },
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
