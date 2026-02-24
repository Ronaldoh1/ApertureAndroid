package com.sunflow.reignited.aperture.features.quantumnourish.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuantumNourishScreen(onBack: () -> Unit = {}) {
    var currentTool by remember { mutableStateOf<String?>(null) }
    when (currentTool) {
        "scanner" -> QuantumScannerScreen(onBack = { currentTool = null })
        "vibe" -> VibeSpectrumScreen(onBack = { currentTool = null })
        "fitness" -> QuantumFitnessScreen(onBack = { currentTool = null })
        "cleansing" -> QuantumCleansingScreen(onBack = { currentTool = null })
        "baby" -> BabyNutritionScreen(onBack = { currentTool = null })
        "budget" -> BudgetShoppingScreen(onBack = { currentTool = null })
        "supplements" -> SupplementsScreen(onBack = { currentTool = null })
        null -> QuantumNourishScreenContent(onBack = onBack, onTool = { currentTool = it })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuantumNourishScreenContent(onBack: () -> Unit, onTool: (String) -> Unit) {
    val color = ApertureColors.Green
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = { TopAppBar(
            title = { Text("Quantum Nourish", style = ApertureTypography.titleMedium, color = ApertureColors.TextPrimary) },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
        ) }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(12.dp))
                Text("\uD83C\uDF31", fontSize = 48.sp)
                Text("Quantum Nourish", style = ApertureTypography.headlineLarge, color = color)
                Spacer(Modifier.height(20.dp))
                val tools = listOf(
                    Triple("scanner", "\uD83D\uDD0D Ingredient Scanner", "Scan food labels for hidden toxins"),
                    Triple("vibe", "\uD83C\uDF08 Vibe Spectrum", "Energy frequency database for all foods"),
                    Triple("fitness", "\uD83D\uDCAA Quantum Fitness", "Exercise aligned with your energy centers"),
                    Triple("cleansing", "\uD83E\uDDFC Quantum Cleansing", "Detox protocols for body and mind"),
                    Triple("baby", "\uD83D\uDC76 Baby Nutrition", "Conscious nutrition for little ones"),
                    Triple("budget", "\uD83D\uDED2 Budget Shopping", "Clean eating on any budget"),
                    Triple("supplements", "\uD83D\uDC8A Supplements Guide", "What you actually need vs marketing"),
                )
                tools.forEach { (key, title, sub) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp).clip(RoundedCornerShape(14.dp)).background(color.copy(alpha = 0.06f)).border(0.5.dp, color.copy(alpha = 0.15f), RoundedCornerShape(14.dp)).clickable { onTool(key) }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text(title, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary); Text(sub, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary) }
                        Text("\u203A", fontSize = 18.sp, color = ApertureColors.TextMuted)
                    }
                }
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}
