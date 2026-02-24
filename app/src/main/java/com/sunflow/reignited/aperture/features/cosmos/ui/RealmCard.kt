package com.sunflow.reignited.aperture.features.cosmos.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicEntity
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicRealm

@Composable
fun RealmCard(
    realm: CosmicRealm,
    isExpanded: Boolean,
    onTap: () -> Unit,
    onEntityTap: (CosmicEntity) -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(16.dp)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(shape)
            .background(realm.color.copy(alpha = 0.08f))
            .border(1.dp, realm.color.copy(alpha = 0.25f), shape)
            .clickable(onClick = onTap)
            .padding(16.dp),
    ) {
        // Header row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth(),
        ) {
            // Realm icon circle
            Text(
                text = realm.icon,
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(realm.color.copy(alpha = 0.15f))
                    .padding(8.dp),
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = realm.name,
                    style = ApertureTypography.titleMedium,
                    color = realm.color,
                )
                realm.greekName?.let {
                    Text(
                        text = it,
                        style = ApertureTypography.labelSmall,
                        color = realm.color.copy(alpha = 0.70f),
                    )
                }
                Text(
                    text = realm.subtitle,
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.TextSecondary,
                )
            }

            // Level badge
            Text(
                text = "L${realm.order}",
                style = ApertureTypography.labelSmall,
                color = realm.color,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(realm.color.copy(alpha = 0.12f))
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )

            Spacer(modifier = Modifier.width(4.dp))

            Icon(
                imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = if (isExpanded) "Collapse" else "Expand",
                tint = ApertureColors.TextMuted,
            )
        }

        // Expanded content
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut(),
        ) {
            Column(modifier = Modifier.padding(top = 12.dp)) {
                Text(
                    text = realm.description,
                    style = ApertureTypography.bodyMedium,
                    color = ApertureColors.TextSecondary,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = realm.significance,
                    style = ApertureTypography.labelMedium,
                    color = ApertureColors.Cyan.copy(alpha = 0.9f),
                )

                if (realm.entities.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "ENTITIES",
                        style = ApertureTypography.labelSmall,
                        color = ApertureColors.TextMuted,
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        realm.entities.forEach { entity ->
                            EntityRow(entity = entity, onClick = { onEntityTap(entity) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EntityRow(
    entity: CosmicEntity,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(entity.color.copy(alpha = 0.06f))
            .border(0.5.dp, entity.color.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = entity.icon, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(
                text = entity.name,
                style = ApertureTypography.labelMedium,
                color = entity.color,
            )
            Text(
                text = entity.titles.firstOrNull() ?: "",
                style = ApertureTypography.labelSmall,
                color = ApertureColors.TextMuted,
            )
        }
    }
}
