package com.sunflow.reignited.aperture.core.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

/**
 * OnboardingView — mirrors iOS OnboardingView.swift.
 * 5-screen flow: Logo Awe → Motivation Quiz → Path Reveal → Sacred Geometry → First Micro Win
 */
@Composable
fun OnboardingView(
    onComplete: () -> Unit,
) {
    var currentPage by remember { mutableIntStateOf(0) }
    var selectedJourney by remember { mutableStateOf<UserJourneyType?>(null) }
    val gold = Color(0xFFFFD700)

    CosmicBackground {
        Column(
            Modifier.fillMaxSize().padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Skip
            Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Spacer(Modifier.width(48.dp))
                // Page indicators
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(5) { i ->
                        Box(Modifier.size(if (i == currentPage) 10.dp else 8.dp).clip(CircleShape)
                            .background(if (i == currentPage) gold else Color.White.copy(alpha = 0.3f)))
                    }
                }
                TextButton(onClick = onComplete) { Text("Skip", color = ApertureColors.TextMuted) }
            }

            AnimatedContent(
                targetState = currentPage,
                transitionSpec = { (fadeIn() + slideInHorizontally { it / 3 }) togetherWith (fadeOut() + slideOutHorizontally { -it / 3 }) },
                label = "onboarding",
                modifier = Modifier.weight(1f)
            ) { page ->
                Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    when (page) {
                        0 -> LogoAwePage()
                        1 -> MotivationQuizPage(selectedJourney) { selectedJourney = it }
                        2 -> PathRevealPage(selectedJourney)
                        3 -> SacredGeometryPage()
                        4 -> FirstMicroWinPage(selectedJourney)
                    }
                }
            }

            // Continue button
            Button(
                onClick = {
                    if (currentPage == 4) onComplete()
                    else if (currentPage == 1 && selectedJourney == null) { /* must select */ }
                    else currentPage++
                },
                enabled = currentPage != 1 || selectedJourney != null,
                colors = ButtonDefaults.buttonColors(containerColor = gold, disabledContainerColor = gold.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(54.dp).padding(bottom = 4.dp)
            ) {
                Text(
                    when (currentPage) {
                        0 -> "Begin"
                        4 -> "Enter Aperture"
                        else -> "Continue"
                    },
                    color = Color.Black, fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable private fun LogoAwePage() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(40.dp))
        Text("\u2600\uFE0F", fontSize = 80.sp)
        Spacer(Modifier.height(16.dp))
        Text("APERTURE", style = ApertureTypography.headlineLarge.copy(letterSpacing = 6.sp), color = Color(0xFFFFD700))
        Spacer(Modifier.height(8.dp))
        Text("Open Your Eyes", style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
        Spacer(Modifier.height(24.dp))
        Text("A consciousness expansion platform\nfor those ready to question everything.", style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary.copy(alpha = 0.7f), textAlign = TextAlign.Center, lineHeight = 22.sp)
    }
}

@Composable private fun MotivationQuizPage(selected: UserJourneyType?, onSelect: (UserJourneyType) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("What brought you here?", style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text("Choose what resonates most", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
        Spacer(Modifier.height(24.dp))
        UserJourneyType.entries.forEach { journey ->
            val isSelected = selected == journey
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable { onSelect(journey) },
                colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFFFFD700).copy(alpha = 0.12f) else Color.White.copy(alpha = 0.04f)),
                border = if (isSelected) BorderStroke(2.dp, Color(0xFFFFD700)) else null,
                shape = RoundedCornerShape(14.dp)
            ) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(journey.icon, fontSize = 28.sp)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(journey.title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                        Text(journey.subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                    }
                }
            }
        }
    }
}

@Composable private fun PathRevealPage(journey: UserJourneyType?) {
    val j = journey ?: UserJourneyType.SHOW_PATTERNS
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("\u2728", fontSize = 60.sp)
        Spacer(Modifier.height(12.dp))
        Text("YOUR PATH", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp), color = Color(0xFFFFD700))
        Spacer(Modifier.height(8.dp))
        Text(j.primaryModule.uppercase(), style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
        Spacer(Modifier.height(16.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD700).copy(alpha = 0.08f)),
            shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(j.welcomeMessage, style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary)
                Spacer(Modifier.height(8.dp))
                Text(j.recommendedContent, style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
            }
        }
    }
}

@Composable private fun SacredGeometryPage() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("\uD83D\uDD2E", fontSize = 60.sp)
        Spacer(Modifier.height(12.dp))
        Text("SACRED GEOMETRY", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp), color = Color(0xFF9B59B6))
        Spacer(Modifier.height(8.dp))
        Text("The Language of Creation", style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
        Spacer(Modifier.height(16.dp))
        Text("Throughout Aperture, you\'ll see sacred geometry patterns — the Flower of Life, Star Tetrahedron, Vesica Piscis. These aren\'t decoration. They\'re the mathematical blueprint underlying all of reality.",
            style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary.copy(alpha = 0.8f), textAlign = TextAlign.Center, lineHeight = 22.sp)
        Spacer(Modifier.height(16.dp))
        Text("Watch for them. They\'ll become familiar friends on your journey.", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
    }
}

@Composable private fun FirstMicroWinPage(journey: UserJourneyType?) {
    val j = journey ?: UserJourneyType.SHOW_PATTERNS
    val insight = when (j) {
        UserJourneyType.GROUND_ME -> "Your awareness is the most powerful tool you have. No one can take it from you."
        UserJourneyType.SHOW_PATTERNS -> "The word \'government\' comes from the Latin \'gubernare\' (to control) and \'mens\' (mind). Government = mind control. That\'s not conspiracy — it\'s etymology."
        UserJourneyType.TEACH_PRACTICE -> "Meditation literally rewires your brain. fMRI scans show 8 weeks of practice changes the amygdala\'s structure. This isn\'t belief — it\'s neuroscience."
        UserJourneyType.GIVE_SOURCES -> "The Nag Hammadi library, discovered in 1945, contains gospels that were systematically destroyed by the early Church. They survived 1,600 years buried in the Egyptian desert."
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("\uD83C\uDF1F", fontSize = 60.sp)
        Spacer(Modifier.height(12.dp))
        Text("YOUR FIRST INSIGHT", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp), color = Color(0xFFFFD700))
        Spacer(Modifier.height(16.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD700).copy(alpha = 0.08f)),
            shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()
        ) {
            Text(insight, style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary, modifier = Modifier.padding(20.dp), lineHeight = 24.sp, textAlign = TextAlign.Center)
        }
        Spacer(Modifier.height(20.dp))
        Text("This is just the beginning.", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
    }
}
