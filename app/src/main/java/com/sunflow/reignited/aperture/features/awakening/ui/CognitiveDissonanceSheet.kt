package com.sunflow.reignited.aperture.features.awakening.ui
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
fun CognitiveDissonanceSheet(onDismiss: () -> Unit = {}) {
    val accent = Color(0xFFFFD700)
    Column(Modifier.fillMaxWidth().background(Color(0xFF0D0D1A)).padding(24.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Cognitive Dissonance", style = ApertureTypography.titleMedium, color = accent)
            TextButton(onClick = onDismiss) { Text("Done", color = accent) }
        }
        Spacer(Modifier.height(8.dp))
        Text("When two beliefs collide — that\'s where growth lives", style = ApertureTypography.bodySmall, color = ApertureColors.TextMuted)
        Spacer(Modifier.height(16.dp))
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = accent.copy(0.06f)), shape = RoundedCornerShape(14.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("Coming soon — this feature is being built for your journey.", style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
            }
        }
    }
}
