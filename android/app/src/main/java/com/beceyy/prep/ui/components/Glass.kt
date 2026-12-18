package com.beceyy.prep.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/** A translucent "liquid glass" panel: soft tint, luminous edge, rounded corners. */
@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    radius: Int = 28,
    tint: Color = MaterialTheme.colorScheme.surface,
    content: @Composable () -> Unit,
) {
    val shape = RoundedCornerShape(radius.dp)
    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        tint.copy(alpha = 0.78f),
                        tint.copy(alpha = 0.58f),
                    ),
                ),
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.05f)),
                ),
                shape = shape,
            ),
    ) { content() }
}

/** Soft blue light blobs behind the content so the glass has something to refract. */
@Composable
fun AmbientBackground(base: Color, glow: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.radialGradient(
                    colors = listOf(glow.copy(alpha = 0.45f), base),
                    radius = 900f,
                ),
            ),
    )
}

data class NavItem(val label: String, val icon: ImageVector)

/** Floating glass pill with a sliding highlight, used as the bottom menu. */
@Composable
fun FloatingGlassNav(
    items: List<NavItem>,
    selected: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    GlassPanel(modifier = modifier.padding(horizontal = 20.dp, vertical = 12.dp), radius = 36) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEachIndexed { index, item ->
                val isSelected = index == selected
                val pill by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.22f) else Color.Transparent,
                    label = "navPill",
                )
                val content by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    label = "navContent",
                )
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(pill)
                        .clickable(
                            interactionSource = MutableInteractionSource(),
                            indication = null,
                        ) { onSelect(index) }
                        .padding(horizontal = if (isSelected) 16.dp else 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(item.icon, contentDescription = item.label, tint = content, modifier = Modifier.height(22.dp))
                    if (isSelected) {
                        Box(Modifier.width(8.dp))
                        Text(item.label, color = content, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}
