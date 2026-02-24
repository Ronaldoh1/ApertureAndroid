package com.sunflow.reignited.aperture.features.awaketogether.ui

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
fun AwakeTogetherScreen(onBack: () -> Unit = {}) {
    var selectedTool by remember { mutableStateOf<String?>(null) }

    CosmicBackground {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
    TopAppBar(
                title = { Text("AwakeTogether", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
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
                Text("\uD83C\uDF10", fontSize = 44.sp)
                Text("AwakeTogether", style = ApertureTypography.headlineLarge, color = Color(0xFFFF9800))
                Text("The Empathy Engine for Humanity's Great Awakening", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, textAlign = TextAlign.Center)
                Spacer(Modifier.height(24.dp))

                val tools = listOf(
                    Triple("\uD83D\uDD0D", "Truth Verification Toolkit", "Fact-check modern myths against Gnostic principles"),
                    Triple("\uD83D\uDFE5", "Matrix Lies (\u7834\u58CA HAKAI)", "Unprogramming the societal deceptions"),
                    Triple("\uD83D\uDEE1\uFE0F", "MindShield", "Scan media diet, detect manipulation patterns"),
                    Triple("\uD83E\uDDE0", "Consciousness Hub", "Curated library of consciousness research"),
                    Triple("\uD83C\uDF93", "Consciousness Course", "4 levels: Basics \u2192 Intermediate \u2192 Advanced \u2192 Ascension"),
                    Triple("\u2696\uFE0F", "EquityWeave", "Analyze offer letters, understand pay equity"),
                    Triple("\u2764\uFE0F", "Check Yourself", "AI post analysis \u2014 eliminate hate before sharing"),
                    Triple("\uD83D\uDCCD", "Awakening Tracker", "Track your journey with personalized milestones")
                )

                tools.forEach { (emoji, title, sub) ->
                    ToolCard(emoji, title, sub, Color(0xFFFF9800)) { selectedTool = if (selectedTool == title) null else title }
                    if (selectedTool == title) {
                        ToolExpanded(title)
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
private fun ToolExpanded(title: String) {
    var input by remember { mutableStateOf("") }
    Card(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFF9800).copy(alpha = 0.06f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = ApertureTypography.titleSmall, color = Color(0xFFFF9800))
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = input, onValueChange = { input = it },
                label = { Text("Enter text to analyze...") },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFFFF9800), unfocusedBorderColor = Color.White.copy(alpha = 0.15f), focusedTextColor = Color.White, unfocusedTextColor = Color.White)
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)), modifier = Modifier.fillMaxWidth()) {
                Text("Analyze")
            }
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
