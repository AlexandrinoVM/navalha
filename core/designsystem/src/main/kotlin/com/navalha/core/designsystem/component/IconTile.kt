package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/** Catalog card: art on paper, name on an ink-ruled footer, optional red sticker badge. */
@Composable
fun IconTile(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    badge: String? = null,
    art: @Composable BoxScope.() -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val depth by animateFloatAsState(if (pressed) 0f else 1f, NavalhaMotion.press, label = "tile-depth")
    Box(
        modifier
            .padding(end = 5.dp, bottom = 5.dp)
            .clickable(interactionSource = interaction, indication = null, role = Role.Button, onClickLabel = label, onClick = onClick),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    translationX = (1f - depth) * 5.dp.toPx()
                    translationY = (1f - depth) * 5.dp.toPx()
                }
                .inkBlock(NavalhaColors.Card, shadow = (5f * depth).dp),
        ) {
            Box(Modifier.fillMaxWidth().aspectRatio(1.15f).padding(28.dp), contentAlignment = Alignment.Center, content = art)
            HorizontalDivider(thickness = 2.dp, color = NavalhaColors.Ink)
            Text(
                label.uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = NavalhaColors.Ink,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            )
        }
        if (badge != null) {
            Text(
                badge.replace('\n', ' '),
                style = MaterialTheme.typography.labelSmall,
                color = NavalhaColors.Card,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 6.dp, y = (-8).dp)
                    .rotate(6f)
                    .background(NavalhaColors.Red)
                    .border(2.dp, NavalhaColors.Ink)
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
    }
}
