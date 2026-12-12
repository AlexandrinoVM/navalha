package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.art.Glyph
import com.navalha.core.designsystem.art.GlyphKind
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@Composable
fun SearchField(query: String, onQueryChange: (String) -> Unit, placeholder: String, modifier: Modifier = Modifier) {
    BasicTextField(
        value = query,
        onValueChange = onQueryChange,
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyMedium.copy(color = NavalhaColors.Ink),
        cursorBrush = SolidColor(NavalhaColors.Red),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        modifier = modifier,
        decorationBox = { inner ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .background(NavalhaColors.Card)
                    .border(2.dp, NavalhaColors.Ink)
                    .padding(horizontal = 12.dp),
            ) {
                Glyph(GlyphKind.SEARCH, Modifier.size(18.dp), tint = NavalhaColors.Ink)
                Spacer(Modifier.width(10.dp))
                Box(Modifier.weight(1f)) {
                    if (query.isEmpty()) Text(placeholder.uppercase(), style = MaterialTheme.typography.labelMedium, color = NavalhaColors.InkSoft)
                    inner()
                }
            }
        },
    )
}
