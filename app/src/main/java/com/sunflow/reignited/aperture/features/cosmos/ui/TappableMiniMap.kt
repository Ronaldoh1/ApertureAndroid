package com.sunflow.reignited.aperture.features.cosmos.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.features.cosmos.entity.CosmicRealm

/**
 * Tappable minimap — matches iOS TappableMiniMap.
 * Dots for each realm, colored. Tap to scroll to that realm.
 */
@Composable
fun TappableMiniMap(
    realms: List<CosmicRealm>,
    currentRealmIndex: Int,
    onRealmTap: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .width(56.dp)
            .padding(vertical = 24.dp, horizontal = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.04f))
            .border(0.5.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
            .padding(vertical = 12.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        realms.forEachIndexed { index, realm ->
            val isCurrent = index == currentRealmIndex
            val dotSize = if (isCurrent) 18.dp else 12.dp
            val alpha = if (isCurrent) 1f else 0.55f

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable { onRealmTap(realm.id) }
                    .padding(vertical = 2.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(dotSize)
                        .clip(CircleShape)
                        .background(realm.color.copy(alpha = alpha))
                        .then(
                            if (isCurrent) Modifier.border(1.5.dp, Color.White.copy(alpha = 0.6f), CircleShape)
                            else Modifier
                        ),
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "L${realm.order}",
                    fontSize = 8.sp,
                    color = ApertureColors.TextMuted.copy(alpha = if (isCurrent) 1f else 0.5f),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}
