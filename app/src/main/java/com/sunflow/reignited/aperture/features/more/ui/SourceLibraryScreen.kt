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

data class SourceCategory(val title: String, val emoji: String, val sources: List<SourceItem>)
data class SourceItem(val title: String, val author: String, val description: String, val type: String)

/**
 * SourceLibraryScreen — mirrors iOS SourceLibraryView.
 * Citations, primary texts, and transparency.
 */
@Composable
fun SourceLibraryScreen(onBack: () -> Unit = {}) {
    val categories = listOf(
        SourceCategory("Gnostic Primary Texts", "\uD83D\uDCDC", listOf(
            SourceItem("The Nag Hammadi Library", "James M. Robinson (ed.)", "Complete collection of 52 texts discovered in 1945, including the Gospel of Thomas and Apocryphon of John.", "Primary Text"),
            SourceItem("The Gnostic Gospels", "Elaine Pagels", "Groundbreaking analysis of Nag Hammadi texts and their implications for early Christianity.", "Academic"),
            SourceItem("Pistis Sophia", "G.R.S. Mead (trans.)", "Gnostic scripture recording Yeshua\'s post-resurrection teachings to his disciples about Sophia.", "Primary Text"),
            SourceItem("The Gospel of Philip", "Nag Hammadi Codex II", "Valentinian text discussing sacraments, the bridal chamber, and the divine feminine.", "Primary Text"),
        )),
        SourceCategory("Hidden History", "\uD83D\uDDFF", listOf(
            SourceItem("Fingerprints of the Gods", "Graham Hancock", "Evidence for an advanced lost civilization predating recorded history.", "Research"),
            SourceItem("The Templar Revelation", "Lynn Picknett & Clive Prince", "Investigation of Templar secrets and their connection to Mary Magdalene traditions.", "Research"),
            SourceItem("Holy Blood, Holy Grail", "Baigent, Leigh & Lincoln", "Research into the Merovingian bloodline and the Priory of Sion.", "Research"),
        )),
        SourceCategory("Institutional Control", "\uD83C\uDFDB\uFE0F", listOf(
            SourceItem("Manufacturing Consent", "Noam Chomsky", "How mass media serves as propaganda for dominant institutional interests.", "Academic"),
            SourceItem("The Creature from Jekyll Island", "G. Edward Griffin", "History of the Federal Reserve and international banking systems.", "Research"),
            SourceItem("Confessions of an Economic Hit Man", "John Perkins", "First-person account of how the US uses economic manipulation globally.", "Memoir"),
        )),
        SourceCategory("Consciousness & Awakening", "\u2728", listOf(
            SourceItem("The Kybalion", "Three Initiates", "Hermetic philosophy: the seven principles underlying reality.", "Primary Text"),
            SourceItem("The Secret Teachings of All Ages", "Manly P. Hall", "Encyclopedia of ancient wisdom traditions, symbols, and mystery schools.", "Reference"),
            SourceItem("Be Here Now", "Ram Dass", "Classic account of spiritual awakening and Eastern philosophy for Western minds.", "Spiritual"),
        )),
        SourceCategory("Food & Health", "\uD83C\uDF31", listOf(
            SourceItem("Fast Food Nation", "Eric Schlosser", "Investigation of the fast food industry\'s impact on health, workers, and culture.", "Journalism"),
            SourceItem("Salt Sugar Fat", "Michael Moss", "How food companies engineer addictive products.", "Journalism"),
            SourceItem("The Fluoride Deception", "Christopher Bryson", "Investigation of fluoride\'s industrial origins and health effects.", "Research"),
        )),
    )

    var expandedCategory by remember { mutableStateOf<String?>(null) }

    CosmicBackground {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextSecondary) }
                Column {
                    Text("Sources & Further Reading", style = ApertureTypography.titleMedium.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary)
                    Text("Citations, primary texts, and transparency", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
                }
            }

            // Transparency statement
            Box(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFFFD700).copy(alpha = 0.04f))
                    .border(1.dp, Color(0xFFFFD700).copy(alpha = 0.15f), RoundedCornerShape(14.dp))
                    .padding(16.dp)
            ) {
                Text("Aperture is committed to transparency. Every claim in this app can be traced to a source. We encourage you to read the primary texts yourself — never take anyone\'s word for it, including ours.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, lineHeight = 22.sp)
            }

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(categories, key = { it.title }) { category ->
                    val isExpanded = expandedCategory == category.title
                    val shape = RoundedCornerShape(14.dp)

                    Column(
                        Modifier.fillMaxWidth().clip(shape)
                            .background(Color.White.copy(alpha = 0.03f))
                            .border(1.dp, Color.White.copy(alpha = 0.08f), shape)
                            .clickable { expandedCategory = if (isExpanded) null else category.title }
                            .padding(16.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(category.emoji, fontSize = 22.sp)
                            Spacer(Modifier.width(12.dp))
                            Text(category.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.Bold), color = ApertureColors.TextPrimary, modifier = Modifier.weight(1f))
                            Text("${category.sources.size}", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                            Spacer(Modifier.width(8.dp))
                            Icon(if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, null, tint = ApertureColors.TextMuted)
                        }

                        AnimatedVisibility(isExpanded) {
                            Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                category.sources.forEach { source ->
                                    Column(
                                        Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp))
                                            .background(Color.White.copy(alpha = 0.02f))
                                            .padding(12.dp)
                                    ) {
                                        Text(source.title, style = ApertureTypography.titleSmall.copy(fontWeight = FontWeight.SemiBold), color = ApertureColors.TextPrimary)
                                        Text(source.author, style = ApertureTypography.labelSmall, color = ApertureColors.Cyan)
                                        Spacer(Modifier.height(4.dp))
                                        Text(source.description, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted, lineHeight = 18.sp)
                                        Spacer(Modifier.height(4.dp))
                                        Text(source.type, style = ApertureTypography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold), color = Color(0xFFFFD700).copy(alpha = 0.7f))
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}
