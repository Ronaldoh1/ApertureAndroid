package com.sunflow.reignited.aperture.features.launch

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import kotlinx.coroutines.delay

/**
 * Launch animation screen — pixel-matched to iOS LaunchAnimationView.swift.
 *
 * Phases:
 *   1. Logo fades in + scales (0→0.6s)
 *   2. Rings appear + start rotating (0.3s)
 *   3. Text fades in (0.6s)
 *   4. Glow intensifies + particles (0.8s)
 *   5. Complete + callback (1.8s)
 */
@Composable
fun LaunchAnimationScreen(
    onComplete: () -> Unit,
) {
    // Animatable state for phased entrance
    val logoScale = remember { Animatable(0.6f) }
    val logoAlpha = remember { Animatable(0f) }
    val ringScale = remember { Animatable(0.8f) }
    val ringAlpha = remember { Animatable(0f) }
    val textAlpha = remember { Animatable(0f) }
    val glowIntensity = remember { Animatable(0f) }
    val particlesAlpha = remember { Animatable(0f) }

    // Continuous ring rotation
    val infiniteTransition = rememberInfiniteTransition(label = "launchRings")
    val outerRingRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "outerRing"
    )
    val innerRingRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "innerRing"
    )

    // Stable random positions
    val stars = remember { List(30) { StarParticle() } }
    val particles = remember { List(15) { LaunchParticle() } }

    // Color references
    val gold = ApertureColors.Gold
    val cyan = ApertureColors.Cyan
    val violet = ApertureColors.Violet
    val bgDark = Color(0xFF0A0A1A)
    val bgMid = Color(0xFF0D0D24)

    // Phase sequencing
    LaunchedEffect(Unit) {
        // Phase 1: Logo
        logoAlpha.animateTo(1f, tween(600))
        logoScale.animateTo(1f, tween(600))
    }
    LaunchedEffect(Unit) {
        delay(300)
        // Phase 2: Rings
        ringAlpha.animateTo(1f, tween(500))
        ringScale.animateTo(1f, tween(500))
    }
    LaunchedEffect(Unit) {
        delay(600)
        // Phase 3: Text
        textAlpha.animateTo(1f, tween(500))
    }
    LaunchedEffect(Unit) {
        delay(800)
        // Phase 4: Glow + particles
        glowIntensity.animateTo(1f, tween(600))
        particlesAlpha.animateTo(1f, tween(600))
    }
    LaunchedEffect(Unit) {
        delay(2100)
        // Phase 5: Complete
        onComplete()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Background: dark cosmic gradient + star field
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Gradient background
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(bgDark, bgMid, bgDark)
                )
            )
            // Star field
            stars.forEach { s ->
                drawCircle(
                    color = Color.White.copy(alpha = s.alpha),
                    radius = s.radius,
                    center = Offset(s.xFraction * size.width, s.yFraction * size.height)
                )
            }
        }

        // Floating particles
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .alpha(particlesAlpha.value)
        ) {
            particles.forEachIndexed { i, p ->
                val color = if (i % 2 == 0) gold.copy(alpha = 0.4f) else cyan.copy(alpha = 0.3f)
                drawCircle(
                    color = color,
                    radius = p.radius,
                    center = Offset(
                        size.width / 2f + p.offsetX,
                        size.height / 2f + p.offsetY
                    )
                )
            }
        }

        // Main content
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.weight(1f))

            // Animated logo assembly
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(300.dp)
            ) {
                // Outer glow
                Canvas(
                    modifier = Modifier
                        .size(300.dp)
                        .alpha(glowIntensity.value)
                ) {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                gold.copy(alpha = 0.4f * glowIntensity.value),
                                cyan.copy(alpha = 0.2f * glowIntensity.value),
                                Color.Transparent
                            ),
                            center = center,
                            radius = size.minDimension / 2f
                        ),
                        radius = size.minDimension / 2f
                    )
                }

                // Outer rotating ring
                Canvas(
                    modifier = Modifier
                        .size(140.dp)
                        .scale(ringScale.value)
                        .alpha(ringAlpha.value)
                        .rotate(outerRingRotation)
                ) {
                    drawCircle(
                        brush = Brush.sweepGradient(
                            colors = listOf(
                                cyan.copy(alpha = 0.6f),
                                violet.copy(alpha = 0.4f),
                                gold.copy(alpha = 0.6f),
                                cyan.copy(alpha = 0.6f)
                            )
                        ),
                        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
                        radius = size.minDimension / 2f
                    )
                }

                // Inner rotating ring
                Canvas(
                    modifier = Modifier
                        .size(100.dp)
                        .scale(ringScale.value)
                        .alpha(ringAlpha.value)
                        .rotate(innerRingRotation)
                ) {
                    drawCircle(
                        brush = Brush.sweepGradient(
                            colors = listOf(
                                gold.copy(alpha = 0.8f),
                                cyan.copy(alpha = 0.5f),
                                gold.copy(alpha = 0.8f)
                            )
                        ),
                        style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round),
                        radius = size.minDimension / 2f
                    )
                }

                // Center iris circle
                Canvas(
                    modifier = Modifier
                        .size(70.dp)
                        .scale(logoScale.value)
                        .alpha(logoAlpha.value)
                ) {
                    // Black iris fill
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(Color.Black, bgDark)
                        ),
                        radius = size.minDimension / 2f
                    )
                    // Gold→Cyan border
                    drawCircle(
                        brush = Brush.linearGradient(
                            colors = listOf(gold, cyan),
                            start = Offset.Zero,
                            end = Offset(size.width, size.height)
                        ),
                        style = Stroke(width = 2.dp.toPx()),
                        radius = size.minDimension / 2f
                    )
                }

                // Eye icon
                Icon(
                    imageVector = Icons.Filled.RemoveRedEye,
                    contentDescription = "Aperture Eye",
                    tint = Color.Transparent, // Tint won't gradient, use foreground trick
                    modifier = Modifier
                        .size(28.dp)
                        .scale(logoScale.value)
                        .alpha(logoAlpha.value)
                )
                // Gradient eye overlay via Canvas
                Canvas(
                    modifier = Modifier
                        .size(28.dp)
                        .scale(logoScale.value)
                        .alpha(logoAlpha.value)
                ) {
                    // Simple eye approximation with gradient
                    drawCircle(
                        brush = Brush.linearGradient(
                            colors = listOf(gold, cyan),
                            start = Offset.Zero,
                            end = Offset(size.width, size.height)
                        ),
                        radius = size.minDimension / 3f
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // App name
            Text(
                text = "APERTURE",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 8.sp,
                color = Color.White,
                modifier = Modifier.alpha(textAlpha.value)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "See Beyond the Veil",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
                color = cyan.copy(alpha = 0.8f),
                modifier = Modifier.alpha(textAlpha.value)
            )

            Spacer(modifier = Modifier.weight(2f))
        }
    }
}

private data class StarParticle(
    val xFraction: Float = Math.random().toFloat(),
    val yFraction: Float = Math.random().toFloat(),
    val radius: Float = 0.5f + Math.random().toFloat() * 1.5f,
    val alpha: Float = 0.1f + Math.random().toFloat() * 0.3f,
)

private data class LaunchParticle(
    val offsetX: Float = (-100f + Math.random().toFloat() * 200f),
    val offsetY: Float = (-150f + Math.random().toFloat() * 300f),
    val radius: Float = 2f + Math.random().toFloat() * 3f,
)
