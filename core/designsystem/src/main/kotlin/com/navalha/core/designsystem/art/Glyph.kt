package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.art.ArtGrid.inGrid
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp

@Composable
fun Glyph(kind: GlyphKind, modifier: Modifier = Modifier, tint: Color = NavalhaColors.Ink) {
    Canvas(modifier.size(24.dp)) {
        inGrid(24f) {
            val line = Stroke(2f, cap = StrokeCap.Round, join = StrokeJoin.Round)
            when (kind) {
                GlyphKind.MENU -> listOf(7f, 12f, 17f).forEach {
                    drawLine(tint, Offset(4f, it), Offset(20f, it), strokeWidth = 2f, cap = StrokeCap.Round)
                }
                GlyphKind.BACK -> drawPath(Path().apply { moveTo(15f, 5f); lineTo(8f, 12f); lineTo(15f, 19f) }, tint, style = line)
                GlyphKind.SEARCH -> {
                    drawCircle(tint, 6f, Offset(10.5f, 10.5f), style = line)
                    drawLine(tint, Offset(15f, 15f), Offset(20f, 20f), strokeWidth = 2f, cap = StrokeCap.Round)
                }
                GlyphKind.GEAR -> {
                    for (i in 0 until 8) {
                        rotate(i * 45f, pivot = Offset(12f, 12f)) {
                            drawRoundRect(tint, Offset(10.6f, 2.4f), Size(2.8f, 4f), CornerRadius(0.8f))
                        }
                    }
                    drawCircle(tint, 6.6f, Offset(12f, 12f), style = Stroke(2.4f))
                    drawCircle(tint, 2.4f, Offset(12f, 12f), style = Stroke(2f))
                }
                GlyphKind.CHECK -> drawPath(Path().apply { moveTo(5f, 12.5f); lineTo(10f, 17.5f); lineTo(19f, 7f) }, tint, style = Stroke(2.6f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                GlyphKind.CLOSE -> {
                    drawLine(tint, Offset(6f, 6f), Offset(18f, 18f), strokeWidth = 2f, cap = StrokeCap.Round)
                    drawLine(tint, Offset(18f, 6f), Offset(6f, 18f), strokeWidth = 2f, cap = StrokeCap.Round)
                }
            }
        }
    }
}
