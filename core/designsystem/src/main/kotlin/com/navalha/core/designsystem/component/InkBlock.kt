package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Flat block with an ink outline and a hard offset shadow (drawn outside the bounds, bottom-right).
 * Leave room for [shadow] in the parent's padding so it is not clipped.
 */
fun Modifier.inkBlock(
    fill: Color,
    shadow: Dp = 4.dp,
    border: Dp = 2.dp,
    shadowColor: Color = NavalhaColors.Ink,
    borderColor: Color = NavalhaColors.Ink,
): Modifier = drawBehind {
    val s = shadow.toPx()
    val b = border.toPx()
    if (s > 0f) drawRect(shadowColor, topLeft = Offset(s, s), size = size)
    drawRect(fill, size = size)
    if (b > 0f) drawRect(borderColor, topLeft = Offset(b / 2f, b / 2f), size = Size(size.width - b, size.height - b), style = Stroke(b))
}
