package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * AlexandriaCallToActionCard — mirrors iOS AlexandriaCallToActionCard.
 * Animated pulsing CTA card that appears in the navigation grid.
 */
@Composable
fun AlexandriaCallToActionCard(
    onTap: () -> Unit,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "alexCTA")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.2f, targetValue = 0.5f,
        animationSpec = infiniteRepeatable(tween(2000, easing = EaseInOut), RepeatMode.Reverse),
        label = "glow"
    )
    val borderScale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.02f,
        animationSpec = infiniteRepeatable(tween(1500, easing = EaseInOut), RepeatMode.Reverse),
        label = "borderPulse"
    )

    val gold = Color(0xFFFFD700)
    val shape = RoundedCornerShape(16.dp)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .scale(borderScale)
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(gold.copy(alpha = 0.08f), gold.copy(alpha = 0.04f))
                )
            )
            .border(
                1.dp,
                Brush.horizontalGradient(
                    colors = listOf(
                        gold.copy(alpha = glowAlpha),
                        Color(0xFFFF8C00).copy(alpha = glowAlpha * 0.6f),
                        gold.copy(alpha = glowAlpha),
                    )
                ),
                shape
            )
            .clickable(onClick = onTap)
            .padding(vertical = 24.dp)
    ) {
        Text("\uD83D\uDCDA", fontSize = 32.sp)
        Spacer(Modifier.height(12.dp))
        Text("Alexandria", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
        Spacer(Modifier.height(4.dp))
        Text("Sacred Library", style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
    }
}
