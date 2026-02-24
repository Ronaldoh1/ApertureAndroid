package com.sunflow.reignited.aperture.features.awakening.submodules.consciousnesscourse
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
fun LessonScreen(lessonId: String = "", onBack: () -> Unit = {}) {
    val lesson = ConsciousnessCourseData.modules.flatMap { it.lessons }.find { it.id == lessonId }
    val accent = Color(0xFF9B59B6)
    CosmicBackground {
        Scaffold(containerColor = Color.Transparent, topBar = {
            TopAppBar(title = { Text(lesson?.title ?: "Lesson", color = accent) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Filled.ArrowBack, "Back", tint = ApertureColors.TextPrimary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent))
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(20.dp)) {
                lesson?.let { l ->
                    Text(l.content, style = ApertureTypography.bodyMedium, color = ApertureColors.TextPrimary)
                    Spacer(Modifier.height(20.dp))
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = accent.copy(0.1f)), shape = RoundedCornerShape(14.dp)) {
                        Column(Modifier.padding(16.dp)) {
                            Text("\uD83D\uDCA1 Key Insight", style = ApertureTypography.titleSmall, color = accent)
                            Text(l.keyInsight, style = ApertureTypography.bodySmall, color = ApertureColors.TextSecondary)
                        }
                    }
                }
            }
        }
    }
}