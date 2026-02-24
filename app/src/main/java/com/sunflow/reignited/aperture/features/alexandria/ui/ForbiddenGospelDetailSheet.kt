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
import com.sunflow.reignited.aperture.features.alexandria.entity.ForbiddenGospel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForbiddenGospelDetailSheet(
    gospel: ForbiddenGospel,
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
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = gospel.icon,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(gospel.color.copy(alpha = 0.12f))
                        .padding(8.dp),
                )
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(text = gospel.name, style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
                    Text(text = "Written: ${gospel.dateWritten}", style = ApertureTypography.labelMedium, color = ApertureColors.TextMuted)
                }
            }

            // Removed info
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ApertureColors.Red.copy(alpha = 0.05f))
                    .border(0.5.dp, ApertureColors.Red.copy(alpha = 0.12f), RoundedCornerShape(12.dp))
                    .padding(12.dp),
            ) {
                Text(text = "REMOVED: ${gospel.dateRemoved}", style = ApertureTypography.labelSmall, color = ApertureColors.Red)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = "BY: ${gospel.removedBy}", style = ApertureTypography.labelSmall, color = ApertureColors.Red.copy(alpha = 0.8f))
            }

            // Key Quote
            Spacer(modifier = Modifier.height(18.dp))
            Text(text = "KEY QUOTE", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            Spacer(modifier = Modifier.height(6.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ApertureColors.Cyan.copy(alpha = 0.05f))
                    .border(0.5.dp, ApertureColors.Cyan.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .padding(14.dp),
            ) {
                Text(
                    text = "\"${gospel.keyQuote}\"",
                    style = ApertureTypography.bodyMedium, color = ApertureColors.Cyan,
                )
            }

            // Teaching
            Spacer(modifier = Modifier.height(18.dp))
            Text(text = "THE TEACHING", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = gospel.teaching, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)

            // Why Hidden
            Spacer(modifier = Modifier.height(18.dp))
            Text(text = "WHY THEY HID IT", style = ApertureTypography.labelSmall, color = ApertureColors.Red)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = gospel.whyHidden, style = ApertureTypography.bodyMedium, color = ApertureColors.Red.copy(alpha = 0.85f))

            // Modern Relevance
            Spacer(modifier = Modifier.height(18.dp))
            Text(text = "MODERN RELEVANCE", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = gospel.modernRelevance, style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary)

            // Dragon
            Spacer(modifier = Modifier.height(18.dp))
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
                Text(text = gospel.guideComment, style = ApertureTypography.labelMedium, color = ApertureColors.Gold)
            }
        }
    }
}
