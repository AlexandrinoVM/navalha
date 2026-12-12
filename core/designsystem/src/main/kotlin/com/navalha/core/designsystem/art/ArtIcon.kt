package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.art.ArtGrid.inGrid
import com.navalha.core.designsystem.art.ArtShapes.bottles
import com.navalha.core.designsystem.art.ArtShapes.brow
import com.navalha.core.designsystem.art.ArtShapes.clipper
import com.navalha.core.designsystem.art.ArtShapes.combo
import com.navalha.core.designsystem.art.ArtShapes.hairwash
import com.navalha.core.designsystem.art.ArtShapes.mustache
import com.navalha.core.designsystem.art.ArtShapes.scissors
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun ArtIcon(kind: ArtKind, modifier: Modifier = Modifier, color: Color = NavalhaColors.Ink, background: Color = NavalhaColors.Card) {
    Canvas(modifier) {
        inGrid(24f) {
            when (kind) {
                ArtKind.SCISSORS -> scissors(color)
                ArtKind.MUSTACHE -> mustache(color)
                ArtKind.CLIPPER -> clipper(color, background)
                ArtKind.HAIRWASH -> hairwash(color, background)
                ArtKind.BOTTLES -> bottles(color, background)
                ArtKind.BROW -> brow(color, background)
                ArtKind.COMBO -> combo(color)
            }
        }
    }
}
