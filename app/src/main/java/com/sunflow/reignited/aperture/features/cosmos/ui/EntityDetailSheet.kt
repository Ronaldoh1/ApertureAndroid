package com.sunflow.reignited.aperture.features.cosmos.ui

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureGradients
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicEntity
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicRealm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntityDetailSheet(
    entity: CosmicEntity,
    realm: CosmicRealm?,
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
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 40.dp),
        ) {
            // Icon + Name
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = entity.icon,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(entity.color.copy(alpha = 0.15f))
                        .padding(12.dp),
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = entity.name,
                        style = ApertureTypography.headlineMedium.merge(
                            TextStyle(brush = ApertureGradients.titleGradient)
                        ),
                    )
                    Text(
                        text = entity.titles.joinToString(" · "),
                        style = ApertureTypography.labelMedium,
                        color = entity.color,
                    )
                }
            }

            if (realm != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Realm: ${realm.name} (Level ${realm.order})",
                    style = ApertureTypography.labelSmall,
                    color = realm.color,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(realm.color.copy(alpha = 0.10f))
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Description
            SectionHeader("About")
            Text(
                text = entity.description,
                style = ApertureTypography.bodyMedium,
                color = ApertureColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Symbolism
            SectionHeader("Symbolism")
            Text(
                text = entity.symbolism,
                style = ApertureTypography.bodyMedium,
                color = ApertureColors.TextSecondary,
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Gnostic Teaching
            SectionHeader("Gnostic Teaching")
            Text(
                text = entity.gnosticTeaching,
                style = ApertureTypography.bodyMedium,
                color = ApertureColors.Cyan.copy(alpha = 0.90f),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(ApertureColors.Cyan.copy(alpha = 0.06f))
                    .border(0.5.dp, ApertureColors.Cyan.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .padding(12.dp),
            )

            // Fun fact
            entity.funFact?.let { fact ->
                Spacer(modifier = Modifier.height(16.dp))
                SectionHeader("Did You Know?")
                Text(
                    text = fact,
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.Gold,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(ApertureColors.Gold.copy(alpha = 0.06f))
                        .border(0.5.dp, ApertureColors.Gold.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                )
            }

            // Associated with
            if (entity.associatedWith.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                SectionHeader("Associated With")
                Text(
                    text = entity.associatedWith.joinToString(" · "),
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.TextMuted,
                )
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title.uppercase(),
        style = ApertureTypography.labelSmall,
        color = ApertureColors.TextMuted,
        modifier = Modifier.padding(bottom = 6.dp),
    )
}
