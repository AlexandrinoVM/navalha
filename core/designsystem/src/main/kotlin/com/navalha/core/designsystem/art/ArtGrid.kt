package com.navalha.core.designsystem.art

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate

object ArtGrid {
    inline fun DrawScope.inGrid(units: Float, block: DrawScope.() -> Unit) {
        val unit = size.minDimension / units
        translate((size.width - units * unit) / 2f, (size.height - units * unit) / 2f) {
            scale(unit, unit, pivot = Offset.Zero) { block() }
        }
    }

    inline fun DrawScope.placed(x: Float, y: Float, factor: Float, block: DrawScope.() -> Unit) {
        translate(x, y) {
            scale(factor, factor, pivot = Offset.Zero) { block() }
        }
    }
}
