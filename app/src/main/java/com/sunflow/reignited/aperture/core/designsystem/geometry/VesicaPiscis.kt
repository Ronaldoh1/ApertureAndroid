package com.sunflow.reignited.aperture.core.designsystem.geometry

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.min

/**
 * Vesica Piscis — two overlapping circles whose centers lie on each other's circumference.
 * Porting iOS VesicaPiscis Shape.
 */
@Composable
fun VesicaPiscis(
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    strokeWidth: Float = 1f,
    alpha: Float = 1f,
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = min(size.width, size.height) / 3f
        val offset = r / 2f

        drawCircle(
            color = color,
            radius = r,
            center = Offset(cx - offset, cy),
            style = Stroke(width = strokeWidth),
            alpha = alpha
        )

        drawCircle(
            color = color,
            radius = r,
            center = Offset(cx + offset, cy),
            style = Stroke(width = strokeWidth),
            alpha = alpha
        )
    }
}
