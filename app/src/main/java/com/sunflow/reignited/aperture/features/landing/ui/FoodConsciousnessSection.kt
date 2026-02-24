package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * FoodConsciousnessLandingSection — mirrors iOS FoodConsciousnessLandingSection.
 * Body consciousness CTA with food scanner, fast food exposed, drinks exposed cards.
 */
@Composable
fun FoodConsciousnessLandingSection(
    onFoodScannerTap: () -> Unit = {},
    onFastFoodTap: () -> Unit = {},
    onDrinksTap: () -> Unit = {},
    onHydrationTap: () -> Unit = {},
) {
    val green = Color(0xFF2ECC71)

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Body Consciousness", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp, fontWeight = FontWeight.Bold), color = green)

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 2.dp)
        ) {
            item {
                FoodCard("\uD83D\uDD0D", "Food Scanner", "Expose toxic ingredients", green, onFoodScannerTap)
            }
            item {
                FoodCard("\uD83C\uDF54", "Fast Food Exposed", "What\'s really in your meal", Color(0xFFE74C3C), onFastFoodTap)
            }
            item {
                FoodCard("\uD83E\uDD64", "Drinks Exposed", "Sugar & chemical dangers", Color(0xFF3498DB), onDrinksTap)
            }
            item {
                FoodCard("\uD83D\uDCA7", "Stay Hydrated", "Your body is 60% water", Color(0xFF00BCD4), onHydrationTap)
            }
        }
    }
}

@Composable
private fun FoodCard(
    emoji: String,
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit,
) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(140.dp)
            .clip(shape)
            .background(color.copy(alpha = 0.08f))
            .border(1.dp, color.copy(alpha = 0.25f), shape)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(emoji, fontSize = 32.sp)
        Spacer(Modifier.height(10.dp))
        Text(title, style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary, textAlign = TextAlign.Center, maxLines = 1)
        Spacer(Modifier.height(4.dp))
        Text(subtitle, style = ApertureTypography.labelSmall.copy(fontSize = 11.sp), color = ApertureColors.TextMuted, textAlign = TextAlign.Center, maxLines = 2)
    }
}
