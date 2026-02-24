package com.sunflow.reignited.aperture.core.colors
import androidx.compose.ui.graphics.Color
fun Color.Companion.fromHex(hex: String): Color { val h = hex.removePrefix("#"); return Color(h.toLong(16) or 0xFF000000) }