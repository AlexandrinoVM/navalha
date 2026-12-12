package com.navalha.feature.hub.component

import com.navalha.core.designsystem.art.Avatar
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.art.Glyph
import com.navalha.core.designsystem.art.GlyphKind
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

/** Editorial greeting: square portrait, mono kicker, big serif name. */
@Composable
internal fun ProfileHeader(name: String, onSettings: () -> Unit, modifier: Modifier = Modifier) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Avatar(CatalogArt.clientLook, size = 72.dp)
        Column(Modifier.weight(1f).padding(start = 16.dp)) {
            Text("BEM-VINDO DE VOLTA", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.Red)
            Text(name, style = MaterialTheme.typography.headlineMedium, color = NavalhaColors.Ink)
        }
        IconButton(onClick = onSettings, modifier = Modifier.semantics { contentDescription = "Configurações" }) { Glyph(GlyphKind.GEAR) }
    }
}
