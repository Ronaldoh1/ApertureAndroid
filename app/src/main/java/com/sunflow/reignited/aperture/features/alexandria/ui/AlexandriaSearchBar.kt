package com.sunflow.reignited.aperture.features.alexandria.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureColors
import com.sunflow.reignited.aperture.core.designsystem.theme.ApertureTypography

@Composable
fun AlexandriaSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(14.dp)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(shape)
            .background(ApertureColors.TextPrimary.copy(alpha = 0.05f))
            .border(1.dp, ApertureColors.TextPrimary.copy(alpha = 0.08f), shape)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Filled.Search,
            contentDescription = null,
            tint = ApertureColors.TextMuted,
            modifier = Modifier.size(18.dp),
        )

        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            textStyle = ApertureTypography.bodyMedium.copy(color = ApertureColors.TextPrimary),
            cursorBrush = SolidColor(ApertureColors.Cyan),
            modifier = Modifier
                .weight(1f)
                .padding(start = 10.dp),
            decorationBox = { inner ->
                if (query.isEmpty()) {
                    Text(
                        text = "Search traditions, texts...",
                        style = ApertureTypography.bodyMedium,
                        color = ApertureColors.TextMuted,
                    )
                }
                inner()
            },
        )
    }
}
