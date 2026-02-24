package com.sunflow.reignited.aperture.core.designsystem.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Full cosmic background matching iOS AuthView + TutorialBackgroundView.
 * Includes: gradient background, sacred geometry (rotating), starfield particles.
 */
@Composable
fun CosmicBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit = {},
) {
    val infiniteTransition = rememberInfiniteTransition(label = "cosmic")

    val geometryRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 70_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "geometryRotation"
    )

    val particleAlpha by infiniteTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.65f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4_000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "particleAlpha"
    )

    // Pre-compute stable random star positions
    val stars = remember { List(90) { StarData() } }

    Box(modifier = modifier.fillMaxSize()) {

        // Layer 1: Gradient
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ApertureGradients.cosmicBackground)
        )

        // Layer 2: Flower of Life
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .rotate(geometryRotation * 0.12f)
                .blur(0.8.dp)
        ) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val r = 780f / 4f
            val color = ApertureColors.TextPrimary.copy(alpha = 0.08f)
            drawCircle(color, r, Offset(cx, cy), style = Stroke(1f), blendMode = BlendMode.Screen)
            for (i in 0 until 6) {
                val angle = Math.toRadians(60.0 * i).toFloat()
                drawCircle(color, r, Offset(cx + r * cos(angle), cy + r * sin(angle)), style = Stroke(1f), blendMode = BlendMode.Screen)
            }
        }

        // Layer 3: Star Tetrahedron
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .rotate(-geometryRotation * 0.18f)
                .blur(0.6.dp)
        ) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val r = min(size.width, size.height) / 2.5f
            val color = ApertureColors.Cyan.copy(alpha = 0.10f)
            fun tri(startDeg: Double): androidx.compose.ui.graphics.Path {
                val p = androidx.compose.ui.graphics.Path()
                for (i in 0..3) {
                    val a = Math.toRadians(startDeg + 120.0 * i).toFloat()
                    val px = cx + r * cos(a); val py = cy + r * sin(a)
                    if (i == 0) p.moveTo(px, py) else p.lineTo(px, py)
                }
                p.close(); return p
            }
            drawPath(tri(-90.0), color, style = Stroke(1f), blendMode = BlendMode.Screen)
            drawPath(tri(90.0), color, style = Stroke(1f), blendMode = BlendMode.Screen)
        }

        // Layer 4: Vesica Piscis
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .rotate(geometryRotation * 0.08f)
                .blur(0.6.dp)
        ) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val r = min(size.width, size.height) / 3.5f
            val off = r / 2f
            val color = ApertureColors.Violet.copy(alpha = 0.10f)
            drawCircle(color, r, Offset(cx - off, cy), style = Stroke(1f), blendMode = BlendMode.Screen)
            drawCircle(color, r, Offset(cx + off, cy), style = Stroke(1f), blendMode = BlendMode.Screen)
        }

        // Layer 5: Starfield particles
        Canvas(modifier = Modifier.fillMaxSize()) {
            stars.forEach { star ->
                val px = star.xFraction * size.width
                val py = star.yFraction * size.height
                val alpha = particleAlpha * star.brightnessFraction
                drawCircle(
                    color = Color.White,
                    radius = star.radius,
                    center = Offset(px, py),
                    alpha = alpha
                )
            }
        }

        // Content overlay
        content()
    }
}

private data class StarData(
    val xFraction: Float = Math.random().toFloat(),
    val yFraction: Float = Math.random().toFloat(),
    val radius: Float = (1f + Math.random().toFloat() * 1.4f), // 1..2.4
    val brightnessFraction: Float = (0.2f + Math.random().toFloat() * 0.8f), // 0.2..1.0
)
