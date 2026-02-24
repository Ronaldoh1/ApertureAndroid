package com.sunflow.reignited.aperture.features.landing.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * GrowthFeaturesSection — mirrors iOS GrowthFeaturesSection.
 * "Your Journey" section: achievements + spark-a-friend.
 */
@Composable
fun GrowthFeaturesSection(
    totalXP: Int = 0,
    totalUnlocked: Int = 0,
    totalAchievements: Int = 24,
    currentLevel: Int = 1,
    friendsAwakened: Int = 0,
    onAchievementsTap: () -> Unit = {},
    onSparkTap: () -> Unit = {},
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Your Journey", style = ApertureTypography.labelSmall.copy(letterSpacing = 2.sp), color = ApertureColors.TextMuted)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            // Achievements card
            AchievementsQuickCard(
                totalXP = totalXP, totalUnlocked = totalUnlocked,
                totalAchievements = totalAchievements, currentLevel = currentLevel,
                onClick = onAchievementsTap,
                modifier = Modifier.weight(1f)
            )
            // Spark a Friend card
            SparkAFriendQuickCard(
                friendsAwakened = friendsAwakened, onClick = onSparkTap,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun AchievementsQuickCard(
    totalXP: Int,
    totalUnlocked: Int,
    totalAchievements: Int,
    currentLevel: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val gold = Color(0xFFFFD700)
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier.clip(shape)
            .background(Brush.verticalGradient(listOf(gold.copy(alpha = 0.08f), gold.copy(alpha = 0.03f))))
            .border(1.dp, gold.copy(alpha = 0.25f), shape)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = gold, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text("Achievements", style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
        }
        Spacer(Modifier.height(8.dp))
        Row {
            Text("$totalUnlocked/$totalAchievements", style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary)
            Text(" \u2022 ", color = ApertureColors.TextMuted)
            Text("Level $currentLevel", style = ApertureTypography.labelSmall, color = gold)
        }
        Spacer(Modifier.height(8.dp))
        // XP display
        Row(verticalAlignment = Alignment.Bottom) {
            Text("$totalXP", style = ApertureTypography.headlineMedium.copy(fontWeight = FontWeight.Black), color = gold)
            Spacer(Modifier.width(4.dp))
            Text("XP", style = ApertureTypography.labelSmall, color = gold.copy(alpha = 0.7f), modifier = Modifier.padding(bottom = 4.dp))
        }
    }
}

@Composable
fun SparkAFriendQuickCard(
    friendsAwakened: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cyan = ApertureColors.Cyan
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier.clip(shape)
            .background(Brush.verticalGradient(listOf(cyan.copy(alpha = 0.08f), cyan.copy(alpha = 0.03f))))
            .border(1.dp, cyan.copy(alpha = 0.25f), shape)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Share, contentDescription = null, tint = cyan, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text("Spark a Friend", style = ApertureTypography.labelSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
        }
        Spacer(Modifier.height(8.dp))
        Text("Help others awaken", style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary)
        Spacer(Modifier.height(8.dp))
        Text("$friendsAwakened friend${if (friendsAwakened == 1) "" else "s"} awakened", style = ApertureTypography.labelSmall, color = cyan)
    }
}
