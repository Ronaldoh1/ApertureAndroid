package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.core.onboarding.UserJourneyType
import java.util.Calendar

/**
 * PersonalizedLandingView — mirrors iOS PersonalizedLandingView.swift.
 * Post-onboarding landing: greeting, continue section, path, quick access, explore.
 */
@Composable
fun PersonalizedLandingScreen(
    journey: UserJourneyType,
    userName: String? = null,
    onTabSelected: (Int) -> Unit,
    onSearch: () -> Unit = {},
) {
    val gold = Color(0xFFFFD700)
    val greeting = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
        in 5..11 -> "Good morning"
        in 12..16 -> "Good afternoon"
        in 17..20 -> "Good evening"
        else -> "Welcome back"
    }

    CosmicBackground {
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
        ) {
            // Search bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .clickable(onClick = onSearch)
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Icon(Icons.Filled.Search, contentDescription = null, tint = ApertureColors.TextMuted, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(10.dp))
                Text("Search Aperture...", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
            }

            Spacer(Modifier.height(24.dp))

            // Greeting
            Text(
                "$greeting${userName?.let { ", $it" } ?: ""}",
                style = ApertureTypography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = ApertureColors.TextPrimary
            )
            Spacer(Modifier.height(4.dp))
            Text("APERTURE", style = ApertureTypography.labelSmall.copy(letterSpacing = 4.sp), color = gold)
            Spacer(Modifier.height(4.dp))
            Text("Your path: ${journey.title}", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)

            Spacer(Modifier.height(28.dp))

            // Continue section
            Text("CONTINUE", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = ApertureColors.TextMuted)
            Spacer(Modifier.height(12.dp))
            ContinueCard("\u25B6\uFE0F", "Resume Course", "Continue where you left off", ApertureColors.Cyan) { onTabSelected(3) }
            Spacer(Modifier.height(8.dp))
            ContinueCard("\uD83E\uDDD8", "Resume Practice", "Your last session", Color(0xFF9B59B6)) { onTabSelected(3) }

            Spacer(Modifier.height(28.dp))

            // Your Path
            Text("YOUR PATH", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = gold)
            Spacer(Modifier.height(12.dp))
            // Primary module card
            val primaryTab = when (journey) {
                UserJourneyType.GROUND_ME, UserJourneyType.TEACH_PRACTICE -> 3
                UserJourneyType.SHOW_PATTERNS -> 1
                UserJourneyType.GIVE_SOURCES -> 4
            }
            QuickActionRow(
                icon = Icons.Filled.Star,
                title = journey.primaryModule,
                subtitle = journey.recommendedContent,
                color = gold,
                onClick = { onTabSelected(primaryTab) }
            )

            Spacer(Modifier.height(28.dp))

            // Explore
            Text("EXPLORE", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = ApertureColors.TextMuted)
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1f)) { NavigationCard(Icons.Filled.History, "Timeline", "Hidden History", Color(0xFF9B59B6)) { onTabSelected(1) } }
                Box(Modifier.weight(1f)) { NavigationCard(Icons.Filled.Public, "Cosmos", "Gnostic Realms", ApertureColors.Cyan) { onTabSelected(2) } }
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1f)) { NavigationCard(Icons.Filled.WbSunny, "Awakening", "13 Traditions", gold) { onTabSelected(3) } }
                Box(Modifier.weight(1f)) { AlexandriaCallToActionCard { onTabSelected(4) } }
            }

            Spacer(Modifier.height(100.dp))
        }
    }
}

@Composable
private fun ContinueCard(emoji: String, title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    val shape = RoundedCornerShape(14.dp)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().clip(shape)
            .background(color.copy(alpha = 0.06f))
            .border(1.dp, color.copy(alpha = 0.2f), shape)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(emoji, fontSize = 24.sp)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
            Text(subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
        }
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = ApertureColors.TextMuted, modifier = Modifier.size(14.dp))
    }
}
