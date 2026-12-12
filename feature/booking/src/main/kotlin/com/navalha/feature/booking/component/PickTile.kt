package com.navalha.feature.booking.component

import com.navalha.core.designsystem.art.Glyph
import com.navalha.core.designsystem.art.GlyphKind
import com.navalha.core.designsystem.component.inkBlock
import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/** Square framed pick. Selected = blue wash, red shadow and a check stamp in the corner. */
@Composable
internal fun PickTile(
    label: String,
    caption: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    art: @Composable BoxScope.() -> Unit,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val depth by animateFloatAsState(if (pressed) 0f else 1f, NavalhaMotion.press, label = "pick-depth")
    val wash by animateColorAsState(if (selected) NavalhaColors.BlueSoft else NavalhaColors.Card, label = "pick-wash")
    val shadow = if (selected) NavalhaColors.Red else NavalhaColors.Ink

    Column(
        modifier
            .padding(end = 4.dp, bottom = 4.dp)
            .selectable(selected = selected, role = Role.RadioButton, interactionSource = interaction, indication = null, onClick = onClick),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .graphicsLayer {
                    translationX = (1f - depth) * 4.dp.toPx()
                    translationY = (1f - depth) * 4.dp.toPx()
                },
        ) {
            Box(Modifier.fillMaxSize().inkBlock(wash, shadow = (4f * depth).dp, shadowColor = shadow).padding(2.dp).clipToBounds(), content = art)
            androidx.compose.animation.AnimatedVisibility(
                selected,
                enter = scaleIn() + fadeIn(),
                exit = scaleOut() + fadeOut(),
                modifier = Modifier.align(Alignment.TopEnd).offset(x = 6.dp, y = (-6).dp),
            ) {
                Box(Modifier.size(24.dp).background(NavalhaColors.Red).border(2.dp, NavalhaColors.Ink), contentAlignment = Alignment.Center) {
                    Glyph(GlyphKind.CHECK, Modifier.size(14.dp), tint = NavalhaColors.Card)
                }
            }
        }
        Text(
            label.uppercase(),
            style = MaterialTheme.typography.labelMedium,
            color = if (selected) NavalhaColors.Red else NavalhaColors.Ink,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 10.dp),
        )
        Text(caption, style = MaterialTheme.typography.bodySmall, color = NavalhaColors.InkSoft, maxLines = 2, overflow = TextOverflow.Ellipsis, minLines = 2)
    }
}
