package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.motion.NavalhaMotion
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

/** Square ink-outlined button. Pressing pushes it into its hard shadow. */
@Composable
fun PillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    outlined: Boolean = false,
    small: Boolean = false,
    enabled: Boolean = true,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val lift = if (small) 3f else 5f
    val depth by animateFloatAsState(if (pressed || !enabled) 0f else 1f, NavalhaMotion.press, label = "button-depth")
    val alpha by animateFloatAsState(if (enabled) 1f else 0.4f, NavalhaMotion.settle, label = "button-enabled")
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .padding(end = lift.dp, bottom = lift.dp)
            .graphicsLayer {
                translationX = (1f - depth) * lift.dp.toPx()
                translationY = (1f - depth) * lift.dp.toPx()
                this.alpha = alpha
            }
            .inkBlock(fill = if (outlined) NavalhaColors.Card else NavalhaColors.Red, shadow = (lift * depth).dp)
            .clickable(interactionSource = interaction, indication = null, enabled = enabled, role = Role.Button, onClick = onClick)
            .heightIn(min = if (small) 36.dp else 54.dp)
            .padding(horizontal = if (small) 16.dp else 24.dp, vertical = if (small) 8.dp else 14.dp),
    ) {
        Text(
            text.uppercase(),
            style = if (small) MaterialTheme.typography.labelMedium else MaterialTheme.typography.labelLarge,
            color = if (outlined) NavalhaColors.Ink else NavalhaColors.Card,
        )
    }
}
