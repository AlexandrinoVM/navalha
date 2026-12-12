package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.art.ArtGrid.placed
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

object ArtShapes {
    private fun stroke(width: Float) = Stroke(width, cap = StrokeCap.Round, join = StrokeJoin.Round)

    fun mustachePath(): Path = Path().apply {
        moveTo(12f, 11.8f)
        cubicTo(13.5f, 10.2f, 16.5f, 9.8f, 18.5f, 11.2f)
        cubicTo(19.6f, 12f, 20.4f, 12.2f, 21.6f, 11.2f)
        cubicTo(21.2f, 13.4f, 19.4f, 14.6f, 17.2f, 14.4f)
        cubicTo(15.2f, 14.2f, 13.4f, 13.4f, 12f, 13.2f)
        cubicTo(10.6f, 13.4f, 8.8f, 14.2f, 6.8f, 14.4f)
        cubicTo(4.6f, 14.6f, 2.8f, 13.4f, 2.4f, 11.2f)
        cubicTo(3.6f, 12.2f, 4.4f, 12f, 5.5f, 11.2f)
        cubicTo(7.5f, 9.8f, 10.5f, 10.2f, 12f, 11.8f)
        close()
    }

    fun DrawScope.scissors(color: Color) {
        drawPath(Path().apply { moveTo(8.4f, 14.6f); lineTo(17.2f, 3.2f); lineTo(18.6f, 4.6f); lineTo(10.4f, 15.6f); close() }, color, style = stroke(1.2f))
        drawPath(Path().apply { moveTo(15.6f, 14.6f); lineTo(6.8f, 3.2f); lineTo(5.4f, 4.6f); lineTo(13.6f, 15.6f); close() }, color, style = stroke(1.2f))
        drawPath(Path().apply { moveTo(8.4f, 14.6f); lineTo(17.2f, 3.2f); lineTo(18.6f, 4.6f); lineTo(10.4f, 15.6f); close() }, color)
        drawPath(Path().apply { moveTo(15.6f, 14.6f); lineTo(6.8f, 3.2f); lineTo(5.4f, 4.6f); lineTo(13.6f, 15.6f); close() }, color)
        drawCircle(color, 3.3f, Offset(7.2f, 17.6f), style = stroke(2.2f))
        drawCircle(color, 3.3f, Offset(16.8f, 17.6f), style = stroke(2.2f))
        drawCircle(color, 1.4f, Offset(12f, 10.9f))
    }

    fun DrawScope.mustache(color: Color) {
        placed(0f, 0.6f, 1f) { drawPath(mustachePath(), color) }
    }

    fun DrawScope.clipper(color: Color, background: Color) {
        drawRoundRect(color, Offset(8f, 7f), Size(8f, 14.5f), CornerRadius(2.2f))
        drawRect(color, Offset(7f, 3.6f), Size(10f, 3f))
        var x = 7.6f
        while (x < 16.8f) {
            drawLine(color, Offset(x, 3.8f), Offset(x, 2.1f), strokeWidth = 0.9f, cap = StrokeCap.Round)
            x += 1.5f
        }
        drawCircle(background, 1.2f, Offset(12f, 12f))
        drawLine(background, Offset(10f, 16.5f), Offset(14f, 16.5f), strokeWidth = 0.9f, cap = StrokeCap.Round)
        drawLine(background, Offset(10f, 18.2f), Offset(14f, 18.2f), strokeWidth = 0.9f, cap = StrokeCap.Round)
    }

    fun DrawScope.hairwash(color: Color, background: Color) {
        drawCircle(color, 5.4f, Offset(12f, 15.6f))
        drawCircle(background, 0.65f, Offset(10.1f, 15.2f))
        drawCircle(background, 0.65f, Offset(13.9f, 15.2f))
        drawPath(Path().apply { moveTo(10.2f, 17.4f); quadraticTo(12f, 18.9f, 13.8f, 17.4f) }, background, style = stroke(0.9f))
        listOf(
            Offset(7.4f, 10.4f) to 2.5f,
            Offset(11f, 8.6f) to 3f,
            Offset(15.1f, 9.4f) to 2.7f,
            Offset(17.7f, 11.8f) to 1.9f,
            Offset(6.1f, 12.9f) to 1.6f,
        ).forEach { (center, radius) ->
            drawCircle(background, radius, center)
            drawCircle(color, radius, center, style = stroke(1.1f))
        }
        drawCircle(color, 1f, Offset(19.2f, 5.6f), style = stroke(0.9f))
        drawCircle(color, 0.7f, Offset(4.8f, 6.2f), style = stroke(0.8f))
    }

    fun DrawScope.bottles(color: Color, background: Color) {
        drawRoundRect(color, Offset(4.5f, 8.5f), Size(7f, 13f), CornerRadius(1.5f))
        drawRect(color, Offset(6.2f, 5.2f), Size(3.6f, 3.3f))
        drawRect(background, Offset(5.7f, 12.6f), Size(4.6f, 4f))
        drawRoundRect(color, Offset(13f, 12.5f), Size(7f, 9f), CornerRadius(1.5f))
        drawRect(color, Offset(15.6f, 9.8f), Size(1.8f, 2.8f))
        drawRect(color, Offset(14.4f, 8.6f), Size(4.2f, 1.4f))
        drawLine(color, Offset(18.4f, 9.3f), Offset(20.2f, 9.3f), strokeWidth = 1f, cap = StrokeCap.Round)
        drawRect(background, Offset(14.2f, 15f), Size(4.6f, 3.2f))
    }

    fun DrawScope.brow(color: Color, background: Color) {
        drawPath(Path().apply { moveTo(4.5f, 8.8f); quadraticTo(12f, 3.6f, 19.5f, 8.4f) }, color, style = stroke(2.4f))
        drawPath(
            Path().apply {
                moveTo(4.5f, 14.5f)
                quadraticTo(12f, 8.2f, 19.5f, 14.5f)
                quadraticTo(12f, 20.8f, 4.5f, 14.5f)
                close()
            },
            color,
            style = stroke(1.8f),
        )
        drawCircle(color, 2.6f, Offset(12f, 14.5f))
        drawCircle(background, 0.7f, Offset(12.8f, 13.7f))
    }

    fun DrawScope.combo(color: Color) {
        placed(5.2f, 0f, 0.56f) { scissors(color) }
        placed(1.8f, 6.8f, 0.85f) { mustache(color) }
    }

    fun DrawScope.star(color: Color, center: Offset, radius: Float) {
        val path = Path()
        for (i in 0 until 10) {
            val r = if (i % 2 == 0) radius else radius * 0.45f
            val angle = -PI / 2 + i * PI / 5
            val point = Offset(center.x + (r * cos(angle)).toFloat(), center.y + (r * sin(angle)).toFloat())
            if (i == 0) path.moveTo(point.x, point.y) else path.lineTo(point.x, point.y)
        }
        path.close()
        drawPath(path, color)
    }
}
