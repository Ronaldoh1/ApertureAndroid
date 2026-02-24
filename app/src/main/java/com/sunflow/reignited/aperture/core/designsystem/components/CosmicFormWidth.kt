package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureDimens

/**
 * Mirrors iOS .cosmicFormWidth() — max width with centered alignment
 * and horizontal screen padding.
 */
fun Modifier.cosmicFormWidth(
    maxWidth: Dp = ApertureDimens.FormMaxWidth,
): Modifier = this
    .fillMaxWidth()
    .widthIn(max = maxWidth)
    .padding(horizontal = ApertureDimens.ScreenHorizontalPadding)
