package com.sunflow.reignited.aperture.features.alexandria.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.alexandria.entity.SacredText
import com.sunflow.reignited.aperture.features.alexandria.entity.TextTradition

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SacredTextDetailSheet(
    text: SacredText,
    tradition: TextTradition?,
    onDismiss: () -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = ApertureColors.GradientStart,
        contentColor = ApertureColors.TextPrimary,
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 40.dp),
        ) {
            // Icon + Name
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = text.icon,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(text.color.copy(alpha = 0.12f))
                        .padding(8.dp),
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(text = text.name, style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
                    if (text.alternateNames.isNotEmpty()) {
                        Text(
                            text = text.alternateNames.joinToString(" · "),
                            style = ApertureTypography.labelMedium, color = ApertureColors.TextMuted,
                        )
                    }
                }
            }

            // Period + Importance + Tradition
            Spacer(modifier = Modifier.height(12.dp))
            Row {
                Text(
                    text = text.period, style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(ApertureColors.TextMuted.copy(alpha = 0.08f))
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = text.importance.label,
                    style = ApertureTypography.labelSmall, color = text.importance.color,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(text.importance.color.copy(alpha = 0.12f))
                        .padding(horizontal = 8.dp, vertical = 3.dp),
                )
                if (tradition != null) {
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = tradition.name,
                        style = ApertureTypography.labelSmall, color = tradition.color,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(tradition.color.copy(alpha = 0.10f))
                            .padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                }
            }

            // Summary
            SectionHeader("About")
            Text(text = text.summary, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)

            // Key Teachings
            SectionHeader("Key Teachings")
            text.keyTeachings.forEach { teaching ->
                Row(modifier = Modifier.padding(bottom = 6.dp)) {
                    Text(text = "✦ ", color = ApertureColors.Cyan)
                    Text(text = teaching, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)
                }
            }

            // What They Buried
            SectionHeader("What They Buried")
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ApertureColors.Red.copy(alpha = 0.06f))
                    .border(0.5.dp, ApertureColors.Red.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .padding(14.dp),
            ) {
                Text(text = text.whatTheyBuried, style = ApertureTypography.bodyMedium, color = ApertureColors.Red.copy(alpha = 0.9f))
            }

            // Text Preview
            if (text.fullTextPreview.isNotBlank()) {
                SectionHeader("Opening Lines")
                Text(
                    text = "\"${text.fullTextPreview}\"",
                    style = ApertureTypography.bodyMedium,
                    color = ApertureColors.TextSecondary.copy(alpha = 0.75f),
                )
            }

            // Dragon
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ApertureColors.Gold.copy(alpha = 0.06f))
                    .border(0.5.dp, ApertureColors.Gold.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.Top,
            ) {
                Text(text = "📜", modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = text.guideComment, style = ApertureTypography.labelMedium, color = ApertureColors.Gold)
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Spacer(modifier = Modifier.height(18.dp))
    Text(
        text = title.uppercase(), style = ApertureTypography.labelSmall,
        color = ApertureColors.TextMuted, modifier = Modifier.padding(bottom = 6.dp),
    )
}
