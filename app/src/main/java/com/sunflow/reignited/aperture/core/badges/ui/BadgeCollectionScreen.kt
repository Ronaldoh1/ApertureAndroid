package com.sunflow.reignited.aperture.core.badges.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.badges.entity.SacredBadge
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BadgeCollectionScreen(
    badges: List<SacredBadge>,
    modifier: Modifier = Modifier,
) {
    var selectedBadge by remember { mutableStateOf<SacredBadge?>(null) }

    selectedBadge?.let { badge ->
        ModalBottomSheet(
            onDismissRequest = { selectedBadge = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = ApertureColors.GradientStart,
        ) {
            BadgeDetailContent(badge)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Header
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(text = "Sacred Geometry Badges", style = ApertureTypography.headlineLarge, color = ApertureColors.Gold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${badges.size} earned",
                style = ApertureTypography.bodyMedium, color = ApertureColors.TextSecondary,
            )
        }

        // Grid
        if (badges.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "Complete modules to earn sacred geometry badges.\nEach module awards a unique shape.",
                    style = ApertureTypography.bodyMedium,
                    color = ApertureColors.TextMuted,
                    textAlign = TextAlign.Center,
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(items = badges, key = { it.id }) { badge ->
                    BadgeGridItem(badge = badge, onClick = { selectedBadge = badge })
                }
            }
        }
    }
}

@Composable
private fun BadgeGridItem(badge: SacredBadge, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .aspectRatio(0.85f)
            .clip(RoundedCornerShape(14.dp))
            .background(badge.shape.color.copy(alpha = 0.08f))
            .border(1.dp, badge.shape.color.copy(alpha = 0.20f), RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        // Shape icon
        Text(text = badge.shape.icon, fontSize = 32.sp)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = badge.shape.displayName,
            style = ApertureTypography.labelSmall,
            color = ApertureColors.TextPrimary,
            textAlign = TextAlign.Center,
            maxLines = 2,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = badge.moduleTitle,
            style = ApertureTypography.labelSmall,
            color = ApertureColors.TextMuted,
            textAlign = TextAlign.Center,
            maxLines = 1,
            fontSize = 9.sp,
        )
    }
}

@Composable
private fun BadgeDetailContent(badge: SacredBadge) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(bottom = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Large icon
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(badge.shape.color.copy(alpha = 0.12f))
                .border(2.dp, badge.shape.color.copy(alpha = 0.3f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = badge.shape.icon, fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = badge.shape.displayName, style = ApertureTypography.headlineMedium, color = ApertureColors.TextPrimary)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "Earned from: ${badge.moduleTitle}", style = ApertureTypography.labelMedium, color = ApertureColors.TextMuted)

        // Gnostic meaning
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "GNOSTIC MEANING", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
        Spacer(modifier = Modifier.height(6.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(badge.shape.color.copy(alpha = 0.06f))
                .border(0.5.dp, badge.shape.color.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                .padding(14.dp),
        ) {
            Text(
                text = badge.shape.gnosticMeaning,
                style = ApertureTypography.bodyMedium,
                color = badge.shape.color,
            )
        }

        // Complexity
        Spacer(modifier = Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Complexity: ", style = ApertureTypography.labelSmall, color = ApertureColors.TextMuted)
            repeat(badge.shape.complexity) {
                Text(text = "★", color = ApertureColors.Gold, fontSize = 14.sp)
            }
            repeat(7 - badge.shape.complexity) {
                Text(text = "☆", color = ApertureColors.TextMuted.copy(alpha = 0.3f), fontSize = 14.sp)
            }
        }
    }
}
