package com.sunflow.reignited.aperture.core.sacredgeometry

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

/** The lemniscate — infinite consciousness loop */
@Composable
fun InfinitySymbol(modifier: Modifier = Modifier.size(200.dp), color: Color = Color(0xFFFFD700)) {
    Canvas(modifier) {
        val r = size.minDimension / 4
        val cx = size.width / 2; val cy = size.height / 2
        for (i in 0 until 6) {
            val angle = i * (Math.PI / 3)
            val x = cx + (r * cos(angle)).toFloat()
            val y = cy + (r * sin(angle)).toFloat()
            drawCircle(color = color, radius = r, center = Offset(x, y), style = Stroke(width = 1.5f))
        }
        drawCircle(color = color, radius = r, center = Offset(cx, cy), style = Stroke(width = 1.5f))
    }
}
