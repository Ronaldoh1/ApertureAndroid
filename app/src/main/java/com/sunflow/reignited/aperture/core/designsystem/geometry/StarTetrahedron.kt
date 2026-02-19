package com.sunflow.reignited.aperture.core.designsystem.geometry

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Star Tetrahedron (Merkaba) — two overlapping equilateral triangles.
 * Porting iOS StarTetrahedron Shape.
 */
@Composable
fun StarTetrahedron(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    strokeWidth: Float = 1f,
    alpha: Float = 1f,
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = min(size.width, size.height) / 2.2f

        fun trianglePath(startAngle: Double): Path {
            val path = Path()
            for (i in 0..3) {
                val angle = Math.toRadians(startAngle + 120.0 * i).toFloat()
                val px = cx + r * cos(angle)
                val py = cy + r * sin(angle)
                if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
            }
            path.close()
            return path
        }

        // Upward triangle (starts at -90°)
        drawPath(
            path = trianglePath(-90.0),
            color = color,
            style = Stroke(width = strokeWidth),
            alpha = alpha
        )

        // Downward triangle (starts at 90°)
        drawPath(
            path = trianglePath(90.0),
            color = color,
            style = Stroke(width = strokeWidth),
            alpha = alpha
        )
    }
}
