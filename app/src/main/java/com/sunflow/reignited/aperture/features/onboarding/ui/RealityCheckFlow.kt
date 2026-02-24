package com.sunflow.reignited.aperture.features.onboarding.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import kotlinx.coroutines.delay

// ── Data ────────────────────────────────────────────────────
data class RealityCheckQuestion(val question: String, val icon: String, val description: String)
data class AwakeningFeature(val title: String, val description: String, val icon: String, val color: Color)

object RealityCheckData {
    val questions = listOf(
        RealityCheckQuestion("Do you feel like something is OFF but can\'t explain it?", "\u2753", "A persistent feeling that the world isn\'t quite what it seems"),
        RealityCheckQuestion("Do the same patterns keep repeating in politics, media, and society?", "\uD83D\uDD04", "Left vs Right, crisis after crisis, but nothing actually changes"),
        RealityCheckQuestion("Do you feel like you\'re being manipulated but don\'t know how?", "\uD83D\uDC41\uFE0F", "The news, social media, even conversations feel... scripted"),
    )
    val features = listOf(
        AwakeningFeature("Pattern Recognition", "See the connections they don\'t want you to see", "\uD83D\uDC41\uFE0F\u200D\uD83D\uDDE8\uFE0F", Color(0xFF9C27B0)),
        AwakeningFeature("Deprogramming Tools", "Break free from left/right division and institutional lies", "\uD83E\uDDE0", Color.Cyan),
        AwakeningFeature("Truth Archives", "Documented history they removed from textbooks", "\uD83D\uDCDA", Color(0xFFFF9800)),
        AwakeningFeature("Consciousness Expansion", "Tools for awakening your inner knowing", "\u2728", Color(0xFFFFD700)),
    )
}

// ── Pulsing CTA Button (mirrors iOS RealityCheckButton) ─────
@Composable
fun RealityCheckButton(onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.03f,
        animationSpec = infiniteRepeatable(tween(1200, easing = EaseInOut), RepeatMode.Reverse),
        label = "pulseScale"
    )
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f, targetValue = 0.8f,
        animationSpec = infiniteRepeatable(tween(1200, easing = EaseInOut), RepeatMode.Reverse),
        label = "pulseGlow"
    )

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .scale(scale)
            .background(
                brush = Brush.horizontalGradient(listOf(Color(0xFF9C27B0), Color(0xFF9C27B0).copy(alpha = 0.8f))),
                shape = RoundedCornerShape(50)
            )
    ) {
        Text("\u2753", fontSize = 16.sp)
        Spacer(Modifier.width(8.dp))
        Text("My reality doesn\'t make sense", style = ApertureTypography.labelMedium, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

// ── Full Flow View (mirrors iOS RealityCheckFlowView) ───────
@Composable
fun RealityCheckFlowView(onDismiss: () -> Unit) {
    var currentStep by remember { mutableIntStateOf(0) }
    var showFeatures by remember { mutableStateOf(false) }
    var revealedCount by remember { mutableIntStateOf(0) }
    var showSignUp by remember { mutableStateOf(false) }
    val totalSteps = RealityCheckData.questions.size
    val gold = Color(0xFFFFD700)

    CosmicBackground {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            // Close
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, "Close", tint = Color.White.copy(alpha = 0.6f), modifier = Modifier.size(20.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.1f)).padding(2.dp))
                }
            }

            AnimatedContent(targetState = when {
                currentStep < totalSteps -> 0
                !showFeatures -> 1
                else -> 2
            }, label = "rcPhase") { phase ->
                when (phase) {
                    0 -> {
                        // Questions
                        val q = RealityCheckData.questions[currentStep]
                        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                repeat(totalSteps) { i ->
                                    Box(Modifier.size(8.dp).clip(CircleShape).background(if (i <= currentStep) Color(0xFF9C27B0) else Color.White.copy(alpha = 0.2f)))
                                }
                            }
                            Spacer(Modifier.weight(0.3f))
                            Text(q.icon, fontSize = 60.sp)
                            Spacer(Modifier.height(24.dp))
                            Text(q.question, style = ApertureTypography.headlineMedium.copy(fontSize = 22.sp), color = Color.White, textAlign = TextAlign.Center)
                            Spacer(Modifier.height(12.dp))
                            Text(q.description, style = ApertureTypography.bodySmall, color = Color.White.copy(alpha = 0.6f), textAlign = TextAlign.Center)
                            Spacer(Modifier.weight(0.3f))
                            Button(onClick = { currentStep++ }, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0)), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().height(54.dp)) {
                                Text("Yes, this resonates", fontWeight = FontWeight.SemiBold, color = Color.Black)
                            }
                            Spacer(Modifier.height(12.dp))
                            OutlinedButton(onClick = { currentStep++ }, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().height(54.dp), border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))) {
                                Text("Not really", color = Color.White)
                            }
                            Spacer(Modifier.height(32.dp))
                        }
                    }
                    1 -> {
                        // Transition: "You're not alone"
                        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                            Text("\u2728", fontSize = 80.sp)
                            Spacer(Modifier.height(24.dp))
                            Text("You\'re not alone.", style = ApertureTypography.headlineMedium.copy(fontSize = 28.sp), color = Color.White)
                            Spacer(Modifier.height(12.dp))
                            Text("Millions are waking up to the same realization.", style = ApertureTypography.bodyMedium, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center)
                            Spacer(Modifier.height(8.dp))
                            Text("And we built something to help.", style = ApertureTypography.bodyMedium, color = Color(0xFF9C27B0), fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(40.dp))
                            Button(onClick = {
                                showFeatures = true
                            }, colors = ButtonDefaults.buttonColors(containerColor = gold), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth().height(54.dp)) {
                                Text("Show Me", color = Color.Black, fontWeight = FontWeight.Bold)
                            }
                        }
                        // Auto-advance after 3s
                        LaunchedEffect(Unit) {
                            delay(3000)
                            if (!showFeatures) showFeatures = true
                        }
                    }
                    2 -> {
                        // Features reveal
                        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("WE CAN HELP", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp), color = Color.White.copy(alpha = 0.5f))
                            Spacer(Modifier.height(8.dp))
                            Text("Make Sense of Your Reality", style = ApertureTypography.headlineMedium.copy(fontSize = 26.sp), color = Color.White)
                            Spacer(Modifier.height(20.dp))
                            RealityCheckData.features.forEachIndexed { i, feat ->
                                AnimatedVisibility(visible = i < revealedCount, enter = fadeIn() + slideInVertically { it / 2 }) {
                                    Card(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                                        colors = CardDefaults.cardColors(containerColor = feat.color.copy(alpha = 0.1f)),
                                        border = BorderStroke(1.dp, feat.color.copy(alpha = 0.3f)),
                                        shape = RoundedCornerShape(14.dp)
                                    ) {
                                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Text(feat.icon, fontSize = 28.sp, modifier = Modifier.width(50.dp))
                                            Column {
                                                Text(feat.title, style = ApertureTypography.titleSmall, color = Color.White, fontWeight = FontWeight.Bold)
                                                Text(feat.description, style = ApertureTypography.labelSmall, color = Color.White.copy(alpha = 0.7f))
                                            }
                                        }
                                    }
                                }
                            }
                            AnimatedVisibility(visible = showSignUp) {
                                Column(Modifier.padding(top = 20.dp)) {
                                    Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(containerColor = gold), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth().height(54.dp)) {
                                        Text("Start My Awakening", color = Color.Black, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(Modifier.height(12.dp))
                                    TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                                        Text("Maybe later", color = Color.White.copy(alpha = 0.5f))
                                    }
                                }
                            }
                        }
                        // Staggered reveal
                        LaunchedEffect(Unit) {
                            RealityCheckData.features.indices.forEach { i ->
                                delay(300)
                                revealedCount = i + 1
                            }
                            delay(500)
                            showSignUp = true
                        }
                    }
                }
            }
        }
    }
}
