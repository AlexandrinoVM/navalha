package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect

/**
 * Barber pole mark on a 24x48 grid: ink caps, glass tube with diagonal red/blue stripes.
 * [phase] 0..1 spins the stripes upward.
 */
@Composable
fun NavalhaLogo(modifier: Modifier = Modifier, phase: Float = 0f) {
    Canvas(modifier) {
        val u = minOf(size.width / 24f, size.height / 48f)
        val ox = (size.width - 24f * u) / 2f
        val oy = (size.height - 48f * u) / 2f
        fun p(x: Float, y: Float) = Offset(ox + x * u, oy + y * u)
        val ink = NavalhaColors.Ink
        val line = 2f * u

        // tube
        val tubeLeft = 5f
        val tubeTop = 9f
        val tubeW = 14f
        val tubeH = 30f
        drawRect(NavalhaColors.Card, p(tubeLeft, tubeTop), Size(tubeW * u, tubeH * u))
        clipRect(ox + tubeLeft * u, oy + tubeTop * u, ox + (tubeLeft + tubeW) * u, oy + (tubeTop + tubeH) * u) {
            val band = 4f
            val period = band * 4f
            var y = tubeTop - period - tubeW + (1f - phase % 1f) * period
            var i = 0
            while (y < tubeTop + tubeH + tubeW) {
                val color = when (i % 4) {
                    0 -> NavalhaColors.Red
                    2 -> NavalhaColors.Blue
                    else -> null
                }
                if (color != null) {
                    drawPath(
                        Path().apply {
                            moveTo(p(tubeLeft, y + tubeW * 0.6f).x, p(tubeLeft, y + tubeW * 0.6f).y)
                            lineTo(p(tubeLeft + tubeW, y).x, p(tubeLeft + tubeW, y).y)
                            lineTo(p(tubeLeft + tubeW, y + band).x, p(tubeLeft + tubeW, y + band).y)
                            lineTo(p(tubeLeft, y + band + tubeW * 0.6f).x, p(tubeLeft, y + band + tubeW * 0.6f).y)
                            close()
                        },
                        color,
                    )
                }
                y += band
                i++
            }
        }
        drawRect(ink, p(tubeLeft, tubeTop), Size(tubeW * u, tubeH * u), style = Stroke(line))

        // caps
        drawRoundRect(ink, p(3f, 4f), Size(18f * u, 5f * u), CornerRadius(1f * u))
        drawRoundRect(ink, p(3f, 39f), Size(18f * u, 5f * u), CornerRadius(1f * u))
        drawCircle(ink, 3f * u, p(12f, 2.5f))
        drawRect(ink, p(10f, 44f), Size(4f * u, 3f * u))
    }
}
