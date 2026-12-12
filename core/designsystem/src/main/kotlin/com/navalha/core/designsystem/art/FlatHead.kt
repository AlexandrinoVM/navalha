package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.art.ArtGrid.inGrid
import com.navalha.core.designsystem.art.ArtGrid.placed
import com.navalha.core.designsystem.art.ArtShapes.mustache
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

@Composable
fun FlatHead(look: HeadLook, modifier: Modifier = Modifier) {
    Canvas(modifier) {
        inGrid(100f) { head(look) }
    }
}

private fun DrawScope.head(look: HeadLook) {
    val hair = look.hairColor

    drawRoundRect(look.shirt, Offset(16f, 80f), Size(68f, 40f), CornerRadius(28f))
    drawRect(look.skinShade, Offset(42f, 62f), Size(16f, 20f))
    drawPath(Path().apply { moveTo(42f, 80f); lineTo(50f, 89f); lineTo(58f, 80f); close() }, look.skinShade)

    if (look.hair == HairStyle.LONG) {
        drawRoundRect(hair, Offset(24f, 28f), Size(52f, 54f), CornerRadius(22f))
    }

    drawCircle(look.skin, 5.5f, Offset(29.5f, 50f))
    drawCircle(look.skin, 5.5f, Offset(70.5f, 50f))
    drawCircle(look.skinShade, 2.4f, Offset(29.5f, 50f))
    drawCircle(look.skinShade, 2.4f, Offset(70.5f, 50f))
    drawOval(look.skin, Offset(29f, 23f), Size(42f, 50f))

    when (look.beard) {
        BeardStyle.FULL -> {
            drawArc(hair, 0f, 180f, true, Offset(29f, 34f), Size(42f, 42f))
            drawRect(hair, Offset(29f, 50f), Size(4f, 6f))
            drawRect(hair, Offset(67f, 50f), Size(4f, 6f))
            drawRoundRect(look.skinShade, Offset(44f, 61.5f), Size(12f, 4f), CornerRadius(2f))
            placed(50f - 12f * 0.85f, 54.5f - 12.2f * 0.85f, 0.85f) { mustache(hair) }
        }
        BeardStyle.GOATEE -> {
            drawOval(hair, Offset(44f, 63f), Size(12f, 11f))
            drawRoundRect(look.skinShade, Offset(46f, 62f), Size(8f, 3f), CornerRadius(1.5f))
            placed(50f - 12f * 0.7f, 55.5f - 12.2f * 0.7f, 0.7f) { mustache(hair) }
        }
        BeardStyle.MUSTACHE -> {
            placed(50f - 12f * 0.75f, 55.5f - 12.2f * 0.75f, 0.75f) { mustache(hair) }
            drawPath(Path().apply { moveTo(46f, 64f); quadraticTo(50f, 66.5f, 54f, 64f) }, NavalhaColors.Ink, style = Stroke(1.6f, cap = StrokeCap.Round))
        }
        BeardStyle.NONE -> {
            drawPath(Path().apply { moveTo(45f, 62.5f); quadraticTo(50f, 66.5f, 55f, 62.5f) }, NavalhaColors.Ink, style = Stroke(1.8f, cap = StrokeCap.Round))
        }
    }

    drawCircle(NavalhaColors.Ink, 2.1f, Offset(42f, 48f))
    drawCircle(NavalhaColors.Ink, 2.1f, Offset(58f, 48f))
    val brow = if (look.thickBrows) 3.4f else 2.2f
    drawLine(hair, Offset(38.5f, 43f), Offset(45.5f, 42f), strokeWidth = brow, cap = StrokeCap.Round)
    drawLine(hair, Offset(54.5f, 42f), Offset(61.5f, 43f), strokeWidth = brow, cap = StrokeCap.Round)
    drawOval(look.skinShade, Offset(47.5f, 52f), Size(5f, 4f))

    when (look.hair) {
        HairStyle.CLASSIC -> {
            drawArc(hair, 180f, 180f, true, Offset(27.5f, 17f), Size(45f, 36f))
            drawPath(
                Path().apply {
                    moveTo(30f, 35f)
                    quadraticTo(40f, 27f, 56f, 30f)
                    quadraticTo(66f, 31f, 70f, 36f)
                    lineTo(70f, 33f)
                    lineTo(30f, 33f)
                    close()
                },
                hair,
            )
            drawRoundRect(hair, Offset(28.5f, 33f), Size(3.5f, 9f), CornerRadius(1.5f))
            drawRoundRect(hair, Offset(68f, 33f), Size(3.5f, 9f), CornerRadius(1.5f))
        }
        HairStyle.FADE -> {
            drawArc(hair.copy(alpha = 0.4f), 180f, 180f, true, Offset(28.5f, 20f), Size(43f, 34f))
            drawArc(hair, 180f, 180f, true, Offset(32f, 15f), Size(36f, 28f))
            drawRoundRect(hair, Offset(34f, 26f), Size(32f, 5f), CornerRadius(2.5f))
        }
        HairStyle.BUZZ -> {
            drawArc(hair.copy(alpha = 0.55f), 180f, 180f, true, Offset(29f, 21f), Size(42f, 30f))
        }
        HairStyle.POMPADOUR -> {
            drawArc(hair, 180f, 180f, true, Offset(28.5f, 20f), Size(43f, 32f))
            drawOval(hair, Offset(31f, 10f), Size(38f, 22f))
            drawOval(NavalhaColors.HairLight, Offset(39f, 13f), Size(16f, 5f))
        }
        HairStyle.LONG -> {
            drawArc(hair, 180f, 180f, true, Offset(26f, 17f), Size(48f, 38f))
            drawOval(hair, Offset(36f, 23f), Size(30f, 12f))
        }
        HairStyle.BALD -> {
            drawRoundRect(hair, Offset(28f, 36f), Size(3.5f, 9f), CornerRadius(1.5f))
            drawRoundRect(hair, Offset(68.5f, 36f), Size(3.5f, 9f), CornerRadius(1.5f))
            drawOval(NavalhaColors.Card.copy(alpha = 0.35f), Offset(40f, 26f), Size(12f, 5f))
        }
    }
}
