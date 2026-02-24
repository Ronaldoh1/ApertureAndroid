package com.sunflow.reignited.aperture.core.onboarding

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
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
 * Belief Background — mirrors iOS BeliefBackground enum.
 * Users select their belief background → receive curated awakening path.
 */
enum class BeliefBackground(
    val displayName: String,
    val icon: String,
    val emoji: String,
    val color: Color,
    val pathIntro: String,
) {
    CHRISTIAN("Christian", "\u271A", "\u271A", Color(0xFF9980E6),
        "You already know the story of Yeshua. But there are gospels they didn\'t put in the Bible — and they change everything. Your path starts with what was hidden from you."),
    CATHOLIC("Catholic", "\u271A", "\u271A", Color(0xFFCC9933),
        "You were raised in the tradition of Rome. The rituals are beautiful — but they\'re older than Rome itself. Your path reveals what the Church built upon and what it buried."),
    MUSLIM("Muslim", "\u262A", "\u262A", Color(0xFF33B37F),
        "Islam carries deep mystical wisdom through Sufism — the heart of the tradition that institutions sometimes suppress. Your path connects Fana and Christ Consciousness."),
    JEWISH("Jewish", "\u2721", "\u2721", Color(0xFF4D80E6),
        "Kabbalah is already in your tradition — the mystical current beneath the surface. Your path explores the Sefirot, Ein Sof, and how Gnostic teachings echo Jewish mysticism."),
    HINDU("Hindu", "\uD83D\uDD25", "\uD83D\uDD25", Color(0xFFFF8033),
        "Brahman, Atman, Maya — you already speak the language of consciousness. Your path shows how Gnostic concepts mirror Vedantic truth in stunning ways."),
    BUDDHIST("Buddhist", "\u26AB", "\u26AB", Color(0xFFE6B31A),
        "Siddhartha taught that reality is constructed by mind. Gnostic teachings arrive at the same truth from a different door. Your path bridges East and West."),
    AGNOSTIC("Agnostic", "\u2753", "\u2753", Color.Cyan,
        "You\'re open but not committed. Perfect. This path is designed for those who want evidence before belief. We\'ll show you the patterns — you draw your own conclusions."),
    ATHEIST("Atheist", "\u269B", "\u269B", Color(0xFF80B3CC),
        "No gods required. We approach consciousness from neuroscience, quantum physics, and information theory. Your path is evidence-based awakening."),
    SPIRITUAL("Spiritual, No Religion", "\u2728", "\u2728", Color(0xFFB366FF),
        "You feel the truth but don\'t need a label. Your path weaves together the common threads that all traditions share — the perennial philosophy."),
    INDIGENOUS("Indigenous / Earth-Based", "\uD83C\uDF3F", "\uD83C\uDF3F", Color(0xFF66B34D),
        "The oldest wisdom traditions on Earth understood consciousness, energy, and the living cosmos. Your path honors that knowing while adding new dimensions."),
    MEXICAN("Mexican / Guadalupano", "\u2600\uFE0F", "\uD83C\uDDF2\uD83C\uDDFD", Color(0xFF009933),
        "La Virgen de Guadalupe carries a secret older than Christianity. Your path reveals the Aztec goddess beneath the Catholic image — and why that matters."),
    NONE("Rather Not Say", "\uD83D\uDC64", "\uD83D\uDC64", Color.Gray,
        "That\'s perfectly fine. We\'ll start you on the universal path — designed for anyone, regardless of background.");

    companion object {
        val all = entries.toList()
    }
}

/**
 * GnosticPathfinderModal — mirrors iOS GnosticPathfinderModal.
 * First-launch modal: select belief background → get curated path.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GnosticPathfinderModal(
    onDismiss: () -> Unit,
    onPathSelected: (BeliefBackground) -> Unit,
) {
    var selectedBelief by remember { mutableStateOf<BeliefBackground?>(null) }
    var showPath by remember { mutableStateOf(false) }

    CosmicBackground {
        Scaffold(containerColor = Color.Transparent) { pad ->
            Column(
                Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Close
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Filled.Close, "Close", tint = Color.White.copy(alpha = 0.6f))
                    }
                }

                if (!showPath) {
                    // Selection phase
                    Text("THE PATHFINDER", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp), color = Color(0xFFFFD700))
                    Spacer(Modifier.height(8.dp))
                    Text("Your Background,\nYour Path", style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(4.dp))
                    Text("Select what resonates. There are no wrong answers.", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(24.dp))

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.height(480.dp)
                    ) {
                        items(BeliefBackground.all) { belief ->
                            val isSelected = selectedBelief == belief
                            Card(
                                modifier = Modifier.fillMaxWidth().clickable {
                                    selectedBelief = belief
                                },
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) belief.color.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.04f)
                                ),
                                border = if (isSelected) BorderStroke(2.dp, belief.color) else null,
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(belief.emoji, fontSize = 24.sp)
                                    Spacer(Modifier.height(6.dp))
                                    Text(belief.displayName, style = ApertureTypography.labelSmall, color = ApertureColors.TextPrimary, textAlign = TextAlign.Center, maxLines = 2)
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    selectedBelief?.let { belief ->
                        Button(
                            onClick = { showPath = true },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().height(54.dp)
                        ) {
                            Text("Show My Path", color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    // Path reveal
                    selectedBelief?.let { belief ->
                        AnimatedVisibility(visible = showPath, enter = fadeIn() + slideInVertically { it / 3 }) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(belief.emoji, fontSize = 48.sp)
                                Spacer(Modifier.height(12.dp))
                                Text("YOUR PATH", style = ApertureTypography.labelSmall.copy(letterSpacing = 3.sp), color = belief.color)
                                Spacer(Modifier.height(8.dp))
                                Text(belief.displayName, style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
                                Spacer(Modifier.height(16.dp))
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = belief.color.copy(alpha = 0.08f)),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        belief.pathIntro,
                                        style = ApertureTypography.bodyMedium,
                                        color = ApertureColors.TextSecondary,
                                        modifier = Modifier.padding(16.dp)
                                    )
                                }
                                Spacer(Modifier.height(20.dp))
                                Text("We recommend starting with:", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                                Spacer(Modifier.height(8.dp))
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFD700).copy(alpha = 0.1f)),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text("\uD83D\uDCDC", fontSize = 28.sp)
                                        Spacer(Modifier.width(12.dp))
                                        Column {
                                            Text("The Timeline", style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                                            Text("See history as it really happened", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                                        }
                                    }
                                }
                                Spacer(Modifier.height(24.dp))
                                Button(
                                    onClick = { onPathSelected(belief) },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD700)),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth().height(54.dp)
                                ) {
                                    Text("Begin My Journey", color = Color.Black, fontWeight = FontWeight.Bold)
                                }
                                Spacer(Modifier.height(12.dp))
                                TextButton(onClick = onDismiss) {
                                    Text("Skip for now", color = ApertureColors.TextMuted)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
