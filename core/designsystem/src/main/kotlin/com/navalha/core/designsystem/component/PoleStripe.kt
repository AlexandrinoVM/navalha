package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Diagonal red / paper / blue band, the barber-pole signature. [phase] 0..1 scrolls the stripes. */
@Composable
fun PoleStripe(modifier: Modifier = Modifier, height: Dp = 14.dp, phase: Float = 0f) {
    Canvas(modifier.fillMaxWidth().height(height)) {
        val h = size.height
        val band = h * 1.1f
        val period = band * 4f
        val shift = (phase % 1f) * period
        drawRect(NavalhaColors.Card)
        clipRect {
            var x = -period - h + shift
            var i = 0
            while (x < size.width + h) {
                val color = when (i % 4) {
                    0 -> NavalhaColors.Red
                    2 -> NavalhaColors.Blue
                    else -> null
                }
                if (color != null) {
                    drawPath(
                        Path().apply {
                            moveTo(x, h)
                            lineTo(x + h, 0f)
                            lineTo(x + h + band, 0f)
                            lineTo(x + band, h)
                            close()
                        },
                        color,
                    )
                }
                x += band
                i++
            }
        }
        val line = 2.dp.toPx()
        drawLine(NavalhaColors.Ink, Offset(0f, line / 2f), Offset(size.width, line / 2f), line)
        drawLine(NavalhaColors.Ink, Offset(0f, h - line / 2f), Offset(size.width, h - line / 2f), line)
    }
}
