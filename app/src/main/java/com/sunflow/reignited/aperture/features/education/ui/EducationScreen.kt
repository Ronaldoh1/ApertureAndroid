package com.sunflow.reignited.aperture.features.education.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EducationScreen(onBack: () -> Unit = {}) {
    var selectedSection by remember { mutableStateOf<String?>(null) }

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("Education", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
            }
        ) { pad ->
            Column(
                Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83C\uDF31", fontSize = 44.sp)
                Text("Education", style = ApertureTypography.headlineLarge, color = Color(0xFF2ECC71))
                Spacer(Modifier.height(20.dp))

                // Unlearn
                ToolCard("\uD83E\uDDE0", "Unlearn", "Deprogram inherited bias through consciousness", Color(0xFF66C8FF)) {
                    selectedSection = if (selectedSection == "unlearn") null else "unlearn"
                }
                if (selectedSection == "unlearn") UnlearnExpanded()

                // Free Education
                ToolCard("\uD83D\uDCDA", "Free World-Class Education", "MIT, Harvard, and more — all free", Color(0xFF2ECC71)) {
                    selectedSection = if (selectedSection == "free") null else "free"
                }
                if (selectedSection == "free") FreeEduExpanded()

                // Life Simulation
                ToolCard("\uD83C\uDFAE", "Walk A Mile", "Society simulation engine — see through different eyes", Color(0xFFE67E22)) {
                    selectedSection = if (selectedSection == "sim") null else "sim"
                }
                if (selectedSection == "sim") SimExpanded()

                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun UnlearnExpanded() {
    val sections = listOf(
        "\uD83E\uDDE0" to "Bias Check" to "Private self-assessment",
        "\uD83D\uDC65" to "Empathy Engine" to "Walk in different shoes",
        "\uD83D\uDCDA" to "Myths vs Reality" to "What they taught vs what's real",
        "\u2600\uFE0F" to "We Are One" to "Source experiencing itself",
        "\uD83C\uDF33" to "Awakening Paths" to "Different names, same truth",
        "\u270D\uFE0F" to "Deprogram Journal" to "Write your way free"
    )
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF66C8FF).copy(alpha = 0.06f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("UNLEARN — Deprogramming Sections", style = ApertureTypography.titleSmall, color = Color(0xFF66C8FF))
            Spacer(Modifier.height(8.dp))
            sections.forEach { (pair, sub) ->
                val (emoji, title) = pair
                Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(emoji, fontSize = 20.sp)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(title, style = ApertureTypography.labelMedium, color = ApertureColors.TextPrimary)
                        Text(sub, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
                    }
                }
            }
        }
    }
}

@Composable
private fun FreeEduExpanded() {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF2ECC71).copy(alpha = 0.06f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("The same knowledge that costs \$60,000/year\nat elite universities — completely free.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
            Spacer(Modifier.height(12.dp))
            listOf("MIT OpenCourseWare", "Harvard CS50", "Khan Academy", "Coursera (audit)", "Stanford Online", "edX").forEach {
                Row(Modifier.padding(vertical = 4.dp)) {
                    Text("\u2022 ", color = Color(0xFF2ECC71))
                    Text(it, style = ApertureTypography.bodySmall, color = ApertureColors.TextPrimary)
                }
            }
        }
    }
}

@Composable
private fun SimExpanded() {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE67E22).copy(alpha = 0.06f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Pick your identity. Get your budget. Navigate society.\nSee what cascading bias does to everything.",
                style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
            Spacer(Modifier.height(8.dp))
            Text("Then replay as someone else. Compare. Understand.",
                style = ApertureTypography.bodySmall, color = Color(0xFFE67E22))
        }
    }
}

@Composable
private fun ToolCard(emoji: String, title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(color.copy(alpha = 0.08f))
            .border(0.5.dp, color.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(emoji, fontSize = 28.sp)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
            Text(subtitle, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
        }
    }
}
