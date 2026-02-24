package com.sunflow.reignited.aperture.features.awakening.submodules.beliefanalyzer
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.components.CosmicBackground
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeliefAnalyzerResultScreen(belief: String = "", source: String = "", onBack: () -> Unit = {}) {
    val accent = Color(0xFFE74C3C)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text("Analysis Result", color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(20.dp)) {
                Text("\uD83D\uDD0D", fontSize = 48.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(12.dp))
                Text("Belief Examined", style = ApertureTypography.headlineMedium, color = accent, modifier = Modifier.align(Alignment.CenterHorizontally))
                Spacer(Modifier.height(20.dp))
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.08f)), shape = RoundedCornerShape(14.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text("The Belief", style = ApertureTypography.labelSmall, color = accent)
                        Text(belief.ifEmpty { "Unexamined belief" }, style = ApertureTypography.titleSmall, color = ApertureColors.TextPrimary)
                        Spacer(Modifier.height(12.dp))
                        Text("Origin Source", style = ApertureTypography.labelSmall, color = accent)
                        Text(source.ifEmpty { "Unknown — and that\'s the point" }, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                        Spacer(Modifier.height(12.dp))
                        Text("Key Question", style = ApertureTypography.labelSmall, color = accent)
                        Text("If you had never been told this, would you have arrived at it yourself?", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                    }
                }
            }
        }
    }
}