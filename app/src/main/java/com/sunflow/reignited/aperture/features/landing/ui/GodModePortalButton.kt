package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * GodModePortalButton — mirrors iOS godModePortalButton in LandingView.
 * Pulsing gold CTA that appears after GodMode is unlocked.
 */
@Composable
fun GodModePortalButton(
    monadLevel: Int,
    monadLevelName: String,
    onClick: () -> Unit,
) {
    val gold = Color(0xFFFFD700)
    val purple = Color(0xFF9B59B6)
    val infiniteTransition = rememberInfiniteTransition(label = "godPortal")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 20f, targetValue = 25f,
        animationSpec = infiniteRepeatable(tween(2000, easing = EaseInOut), RepeatMode.Reverse),
        label = "pulseRadius"
    )

    val shape = RoundedCornerShape(16.dp)
    val borderGradient = Brush.linearGradient(listOf(gold.copy(alpha = 0.6f), purple.copy(alpha = 0.3f), gold.copy(alpha = 0.4f)))

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
            .clip(shape)
            .background(Color.Black.copy(alpha = 0.6f))
            .border(1.5.dp, borderGradient, shape)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        // Pulsing spark
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(50.dp).drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(gold.copy(alpha = 0.4f), Color.Transparent),
                        radius = pulseRadius
                    )
                )
            }
        ) {
            Text("\u2728", fontSize = 20.sp)
        }

        Spacer(Modifier.width(12.dp))

        Column(Modifier.weight(1f)) {
            Text("GODMODE", style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Black, letterSpacing = 3.sp),
                color = gold)
            Spacer(Modifier.height(2.dp))
            Text("Reality Operating System", style = ApertureTypography.labelSmall.copy(fontSize = 10.sp), color = Color.White.copy(alpha = 0.6f))
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("L$monadLevel", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Black), color = gold)
            Text(monadLevelName, style = ApertureTypography.labelSmall.copy(fontSize = 8.sp), color = Color.White.copy(alpha = 0.5f), maxLines = 1)
        }

        Spacer(Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = gold.copy(alpha = 0.7f), modifier = Modifier.size(14.dp))
    }
}
