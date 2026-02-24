package com.sunflow.reignited.aperture.features.more.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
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

data class FAQItem(val question: String, val answer: String)

/**
 * FAQScreen — mirrors iOS FAQView.
 */
@Composable
fun FAQScreen(onBack: () -> Unit = {}) {
    val faqs = listOf(
        FAQItem("What is Aperture?", "Aperture is a consciousness education platform that synthesizes wisdom traditions, hidden history, and practical awakening methods into a coherent journey. We believe all paths point to the same truth—and we\'re here to help you find yours."),
        FAQItem("Is Aperture a religion or cult?", "Absolutely not. Aperture is an educational tool, not a belief system. We present comparative information from many traditions and encourage you to question everything—including us. There are no gurus here, no required beliefs, and no pressure. Your journey is self-directed."),
        FAQItem("Why do you present controversial content?", "We believe in presenting multiple perspectives on important topics. Our goal isn\'t to tell you what to think, but to show you patterns that might otherwise remain hidden. We compare traditional teachings with alternative historical sources so you can form your own understanding."),
        FAQItem("Is my data private?", "Yes. Your spiritual journey is personal. We use industry-standard encryption, and your data is never sold. Dragon Companion conversations are processed locally when possible. See our Privacy Policy for details."),
        FAQItem("What are Sacred Geometry badges?", "Sacred Geometry badges are achievements earned through learning. Each badge features a real geometric form found in nature, sacred architecture, and ancient mathematics. They\'re not gamification — they\'re recognition of patterns you\'ve recognized."),
        FAQItem("What is spiritual awakening?", "Awakening is the process of becoming aware of deeper aspects of reality and yourself. Different traditions call it enlightenment, gnosis, satori, or union with the divine. The mechanism is universal: dormant inner potential activates, limited ego-identity loosens, and a sense of unity emerges."),
        FAQItem("Is awakening dangerous?", "Like any transformative process, awakening can be challenging. That\'s why we emphasize safety, grounding, and gradual practice. If you experience overwhelming symptoms, we recommend pausing practice and consulting a professional. The Dragon Companion can help you navigate difficult moments."),
    )

    var expandedIndex by remember { mutableStateOf<Int?>(null) }

    CosmicBackground {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextSecondary) }
                Column {
                    Text("Frequently Asked Questions", style = ApertureTypography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                    Text("Common questions about Aperture and your journey", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(faqs.size) { index ->
                    val faq = faqs[index]
                    val isExpanded = expandedIndex == index
                    val shape = RoundedCornerShape(14.dp)

                    Column(
                        Modifier.fillMaxWidth().clip(shape)
                            .background(Color.White.copy(alpha = 0.03f))
                            .border(1.dp, Color.White.copy(alpha = 0.08f), shape)
                            .clickable { expandedIndex = if (isExpanded) null else index }
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(faq.question, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary, modifier = Modifier.weight(1f))
                            Icon(if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, null, tint = ApertureColors.TextMuted)
                        }
                        AnimatedVisibility(isExpanded) {
                            Text(faq.answer, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, modifier = Modifier.padding(top = 10.dp), lineHeight = 22.sp)
                        }
                    }
                }

                // Trust statement
                item {
                    Spacer(Modifier.height(16.dp))
                    val shape = RoundedCornerShape(14.dp)
                    Column(
                        Modifier.fillMaxWidth().clip(shape)
                            .background(Color(0xFFFFD700).copy(alpha = 0.04f))
                            .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.15f), shape)
                            .padding(16.dp)
                    ) {
                        Text("Our Commitment", style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = Color(0xFFFFD700))
                        Spacer(Modifier.height(8.dp))
                        Text("Aperture is educational, comparative, and exploratory. We encourage you to question all material—including this platform. Form your own conclusions. Your awakening is yours alone.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, lineHeight = 22.sp)
                    }
                }

                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}
