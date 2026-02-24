package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import kotlinx.coroutines.delay

/**
 * LandingHeaderSection mirrors iOS LandingHeaderSection.swift.
 * Eye icon with secret triple tap for GodMode plus APERTURE title.
 */
@Composable
fun LandingHeaderSection(
    isGodModeUnlocked: Boolean = false,
    godModeTapCount: Int = 0,
    onSecretTap: () -> Unit = {}
) {
    val infiniteTransition = rememberInfiniteTransition(label = "eyePulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.2f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )

    var tapScale by remember { mutableFloatStateOf(1f) }
    val animatedScale by animateFloatAsState(
        targetValue = tapScale,
        animationSpec = spring(dampingRatio = 0.5f),
        label = "tapScale"
    )

    LaunchedEffect(tapScale) {
        if (tapScale < 1f) {
            delay(100)
            tapScale = 1f
        }
    }

    val gold = Color(0xFFFFD700)
    val cyan = ApertureColors.Cyan

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {

            // Standard glow
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .drawBehind {
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    (if (isGodModeUnlocked) gold else cyan).copy(alpha = 0.3f),
                                    Color.Transparent
                                )
                            )
                        )
                    }
            )

            // GodMode glow
            if (isGodModeUnlocked || godModeTapCount > 0) {
                Box(
                    modifier = Modifier
                        .size(160.dp)
                        .drawBehind {
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        gold.copy(alpha = pulseAlpha),
                                        Color.Transparent
                                    )
                                )
                            )
                        }
                )
            }

            Icon(
                imageVector = Icons.Filled.RemoveRedEye,
                contentDescription = "Aperture Eye",
                tint = if (isGodModeUnlocked) gold else cyan,
                modifier = Modifier
                    .size(60.dp)
                    .scale(animatedScale)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        onSecretTap()
                        tapScale = 0.9f
                    }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "APERTURE",
            style = ApertureTypography.headlineLarge.copy(
                fontWeight = FontWeight.Black,
                letterSpacing = 4.sp
            ),
            color = if (isGodModeUnlocked) gold else ApertureColors.TextPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isGodModeUnlocked) "The Monad Awakens" else "Open Your Eyes",
            style = ApertureTypography.bodySmall.copy(letterSpacing = 2.sp),
            color = if (isGodModeUnlocked) gold.copy(alpha = 0.8f) else ApertureColors.TextSecondary
        )

        // Secret tap progress dots
        if (godModeTapCount in 1..2 && !isGodModeUnlocked) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(3) { i ->
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .drawBehind {
                                drawCircle(
                                    color = if (i < godModeTapCount) gold else Color.White.copy(alpha = 0.2f)
                                )
                            }
                    )
                }
            }
        }
    }
}