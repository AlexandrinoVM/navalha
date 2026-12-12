package com.navalha.core.designsystem.art

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Square portrait frame, like a mugshot pinned to the shop wall. */
@Composable
fun Avatar(look: HeadLook, size: Dp, modifier: Modifier = Modifier, ring: Color = NavalhaColors.Ink, fill: Color = NavalhaColors.BlueSoft) {
    Box(
        modifier
            .size(size)
            .clipToBounds()
            .background(fill)
            .border(2.dp, ring),
    ) {
        FlatHead(look, Modifier.fillMaxSize())
    }
}
