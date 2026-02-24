package com.sunflow.reignited.aperture.core.extensions
import androidx.compose.ui.graphics.Color
fun String.toColor(): Color { val h = removePrefix("#"); return Color(("FF" + h).toLong(16)) }