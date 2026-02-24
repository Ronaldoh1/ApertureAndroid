package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * LandingDragonSection — mirrors iOS LandingDragonSection.
 * Random dragon quote + Chronokeeper CTA.
 */
@Composable
fun LandingDragonSection(
    onTabSelected: (Int) -> Unit,
) {
    val quotes = listOf(
        "The truth was never hidden. You just weren\'t looking.",
        "Every institution that tells you not to question is hiding something.",
        "They didn\'t burn the Library of Alexandria because the books were worthless.",
        "The matrix isn\'t a simulation. It\'s a perspective you chose to forget.",
        "When they say \'trust the experts,\' ask who trained the experts.",
        "Your ancestors knew things that would terrify your professors.",
        "The greatest prison is the one you don\'t know you\'re in.",
    )
    val quote by remember { mutableStateOf(quotes.random()) }
    val gold = Color(0xFFFFD700)

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "\uD83D\uDC09 DRAGON\'S WISDOM",
            style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold),
            color = gold
        )

        // Quote card
        val shape = RoundedCornerShape(16.dp)
        Box(
            Modifier.fillMaxWidth().clip(shape)
                .background(Color.White.copy(alpha = 0.03f))
                .border(1.dp, gold.copy(alpha = 0.3f), shape)
                .padding(20.dp)
        ) {
            Text(
                quote,
                style = ApertureTypography.bodyMedium.copy(fontStyle = FontStyle.Italic, lineHeight = 24.sp),
                color = ApertureColors.TextPrimary
            )
        }

        // Chronokeeper CTA
        val ctaShape = RoundedCornerShape(14.dp)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().clip(ctaShape)
                .background(ApertureColors.Cyan.copy(alpha = 0.07f))
                .border(1.dp, ApertureColors.Cyan.copy(alpha = 0.2f), ctaShape)
                .clickable { onTabSelected(5) }
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, tint = ApertureColors.Cyan, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text("Ask Chronokeeper", style = ApertureTypography.labelMedium.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
                Text("Your AI guide to all knowledge", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = ApertureColors.TextMuted, modifier = Modifier.size(12.dp))
        }
    }
}
