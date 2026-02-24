package com.sunflow.reignited.aperture.features.awakening.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.awakening.contract.AwakeningEvent
import com.sunflow.reignited.aperture.features.awakening.contract.AwakeningSheet
import com.sunflow.reignited.aperture.features.awakening.courses.generic.CourseHubScreen
import com.sunflow.reignited.aperture.features.awakening.courses.generic.CourseRouter
import com.sunflow.reignited.aperture.features.awakening.courses.generic.GenericCourseScreen
import com.sunflow.reignited.aperture.features.awakening.viewmodel.AwakeningViewModel

@Composable
fun AwakeningScreen(viewModel: AwakeningViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val profile = state.profile
    val level = profile.currentLevel
    var showCourseHub by remember { mutableStateOf(false) }
    var activeCourseId by remember { mutableStateOf<String?>(null) }

    if (showCourseHub) { CourseHubScreen(onBack = { showCourseHub = false }); return }
    activeCourseId?.let { id -> CourseRouter.getCourse(id)?.let { GenericCourseScreen(it, onBack = { activeCourseId = null }); return } }

    LaunchedEffect(Unit) { viewModel.onEvent(AwakeningEvent.ViewDidLoad) }

    CosmicBackground {
        LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { Spacer(Modifier.height(12.dp)) }
            item { Text("Awakening", style = ApertureTypography.headlineLarge.merge(TextStyle(brush = ApertureGradients.titleGradient)), textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) }

            // Level Card
            item {
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp)).background(level.color.copy(alpha = .08f)).border(1.dp, level.color.copy(alpha = .25f), RoundedCornerShape(20.dp)).padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size(80.dp).clip(CircleShape).background(level.color.copy(alpha = .15f)), contentAlignment = Alignment.Center) { Text(level.icon, fontSize = 36.sp) }
                    Spacer(Modifier.height(12.dp))
                    Text(level.title, style = ApertureTypography.headlineMedium, color = level.color)
                    Text(level.subtitle, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                    if (level != com.sunflow.reignited.aperture.features.awakening.entity.AwakeningLevel.GOD_MODE) {
                        Spacer(Modifier.height(12.dp))
                        LinearProgressIndicator(progress = { profile.progressToNextLevel }, modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)), color = level.color, trackColor = ApertureColors.TextPrimary.copy(alpha = .1f), strokeCap = StrokeCap.Round)
                        Spacer(Modifier.height(4.dp))
                        Row(Modifier.fillMaxWidth()) {
                            Text("Score: ${profile.currentScore}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                            Spacer(Modifier.weight(1f))
                            val next = com.sunflow.reignited.aperture.features.awakening.entity.AwakeningLevel.entries.getOrNull(level.ordinal + 1)
                            if (next != null) Text("Next: ${next.requiredScore}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                        }
                    } else { Spacer(Modifier.height(8.dp)); Text("\u2600\uFE0F FULLY AWAKENED \u2600\uFE0F", style = ApertureTypography.labelMedium, color = ApertureColors.Gold) }
                }
            }

            // Course Hub Card
            item {
                FeatureCard(icon = "\uD83D\uDCDA", title = "COURSE HUB", subtitle = "Consciousness Courses", description = "${CourseRouter.allCourseIds.size} interactive courses with lessons and quizzes", stat = "11 courses available", color = ApertureColors.Gold) { showCourseHub = true }
            }

            // Featured Course Quick Links
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(Triple("we_are_god", "\u2728", ApertureColors.Gold), Triple("the_144k", "\uD83D\uDD22", ApertureColors.Gold), Triple("demiurge", "\uD83C\uDFAD", ApertureColors.Red)).forEach { (id, icon, color) ->
                        val c = CourseRouter.getCourse(id)
                        Box(Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(color.copy(alpha = .08f)).border(.5.dp, color.copy(alpha = .2f), RoundedCornerShape(12.dp)).clickable { activeCourseId = id }.padding(12.dp), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) { Text(icon, fontSize = 24.sp); Text(c?.title ?: id, style = ApertureTypography.labelSmall, color = color, textAlign = TextAlign.Center) }
                        }
                    }
                }
            }

            // Daily Check-In
            item { FeatureCard(icon = "\u2600\uFE0F", title = "TODAY'S CHECK-IN", subtitle = "Where did I go unconscious today?", description = "Log a moment when you lost awareness", stat = "${profile.checkIns.size} total", color = ApertureColors.Gold) { viewModel.onEvent(AwakeningEvent.ToggleSheet(AwakeningSheet.DAILY_CHECK_IN)) } }

            // Feature Rows
            item { FeatureRow(icon = "\uD83E\uDDE0", title = "Cognitive Dissonance", subtitle = "Log when reality \u2260 what you were taught", stat = "${profile.dissonanceLog.size} entries", color = ApertureColors.Violet) { viewModel.onEvent(AwakeningEvent.ToggleSheet(AwakeningSheet.DISSONANCE_LOG)) } }
            item { FeatureRow(icon = "\uD83D\uDCCB", title = "Reality Audit", subtitle = "Inventory and examine your beliefs", stat = "${profile.auditEntries.count { it.status == com.sunflow.reignited.aperture.features.awakening.entity.BeliefStatus.INTEGRATED || it.status == com.sunflow.reignited.aperture.features.awakening.entity.BeliefStatus.DISCARDED }}/${profile.auditEntries.size} examined", color = ApertureColors.Cyan) { viewModel.onEvent(AwakeningEvent.ToggleSheet(AwakeningSheet.REALITY_AUDIT)) } }
            item { FeatureRow(icon = "\u2753", title = "Question Bank", subtitle = "Socratic questions to challenge assumptions", stat = "${profile.questionHistory.count { it.reflection != null }} answered", color = ApertureColors.Orange) { viewModel.onEvent(AwakeningEvent.ToggleSheet(AwakeningSheet.QUESTION_BANK)) } }
            item { FeatureRow(icon = "\uD83D\uDC9C", title = "Emotional Processing", subtitle = "Guides for grief, anger, and betrayal", stat = "Dark Night Tools", color = Color(0xFFFF00FF)) { viewModel.onEvent(AwakeningEvent.ToggleSheet(AwakeningSheet.EMOTIONAL_PROCESSING)) } }

            // Guide Message
            item {
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(ApertureColors.Gold.copy(alpha = .08f)).border(1.dp, ApertureColors.Gold.copy(alpha = .2f), RoundedCornerShape(14.dp)).padding(16.dp), verticalAlignment = Alignment.Top) {
                    Text("\u23F0", modifier = Modifier.size(24.dp)); Spacer(Modifier.width(10.dp)); Text(level.guideMessage, style = ApertureTypography.bodyMedium, color = ApertureColors.Gold)
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun FeatureCard(icon: String, title: String, subtitle: String, description: String, stat: String, color: Color, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(color.copy(alpha = .08f)).border(1.dp, color.copy(alpha = .25f), RoundedCornerShape(16.dp)).clickable(onClick = onClick).padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) { Text(icon, fontSize = 24.sp); Spacer(Modifier.width(8.dp)); Text(title, style = ApertureTypography.labelMedium, color = color, letterSpacing = 2.sp) }
        Spacer(Modifier.height(8.dp)); Text(subtitle, style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary); Text(description, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
        Spacer(Modifier.height(6.dp)); Text(stat, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
    }
}

@Composable
private fun FeatureRow(icon: String, title: String, subtitle: String, stat: String, color: Color, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(ApertureColors.TextPrimary.copy(alpha = .04f)).border(.5.dp, color.copy(alpha = .15f), RoundedCornerShape(14.dp)).clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(44.dp).clip(CircleShape).background(color.copy(alpha = .15f)), contentAlignment = Alignment.Center) { Text(icon, fontSize = 20.sp) }
        Spacer(Modifier.width(12.dp)); Column(Modifier.weight(1f)) { Text(title, style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary); Text(subtitle, style = ApertureTypography.labelSmall, color = ApertureColors.TextSecondary) }
        Text(stat, style = ApertureTypography.labelSmall, color = color)
    }
}
