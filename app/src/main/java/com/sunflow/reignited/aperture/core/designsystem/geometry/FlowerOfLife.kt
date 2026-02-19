package com.sunflow.reignited.aperture.core.designsystem.geometry

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Flower of Life — porting iOS FlowerOfLife Shape.
 * Two rings: center (1+6) + outer (6) = 19 circles total.
 */
@Composable
fun FlowerOfLife(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    strokeWidth: Float = 1f,
    alpha: Float = 1f,
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val s = min(size.width, size.height)
        val r = s / 6f

        fun circle(x: Float, y: Float) {
            drawCircle(
                color = color,
                radius = r,
                center = Offset(x, y),
                style = Stroke(width = strokeWidth),
                alpha = alpha
            )
        }

        // Center circle
        circle(cx, cy)

        // Inner ring (6 circles at radius r)
        for (i in 0 until 6) {
            val angle = Math.toRadians(60.0 * i).toFloat()
            circle(cx + r * cos(angle), cy + r * sin(angle))
        }

        // Outer ring (6 circles at radius 2r)
        for (i in 0 until 6) {
            val angle = Math.toRadians(60.0 * i).toFloat()
            circle(cx + r * 2f * cos(angle), cy + r * 2f * sin(angle))
        }
    }
}
