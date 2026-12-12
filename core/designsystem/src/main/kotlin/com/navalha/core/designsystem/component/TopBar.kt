package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.art.Glyph
import com.navalha.core.designsystem.art.GlyphKind
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

@Composable
fun TopBar(
    onMenu: () -> Unit,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    center: @Composable (() -> Unit)? = null,
) {
    Row(modifier.fillMaxWidth().height(56.dp), verticalAlignment = Alignment.CenterVertically) {
        if (onBack != null) {
            IconButton(onClick = onBack, modifier = Modifier.semantics { contentDescription = "Voltar" }) { Glyph(GlyphKind.BACK) }
        } else {
            IconButton(onClick = onMenu, modifier = Modifier.semantics { contentDescription = "Abrir menu" }) { Glyph(GlyphKind.MENU) }
        }
        Box(Modifier.weight(1f)) { center?.invoke() }
        if (onBack != null) {
            IconButton(onClick = onMenu, modifier = Modifier.semantics { contentDescription = "Abrir menu" }) { Glyph(GlyphKind.MENU) }
        } else {
            Spacer(Modifier.size(8.dp))
        }
    }
}
