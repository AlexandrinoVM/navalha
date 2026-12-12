package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun CategoryChip(text: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val fill by animateColorAsState(if (selected) NavalhaColors.Ink else NavalhaColors.Card, label = "chip-fill")
    val color by animateColorAsState(if (selected) NavalhaColors.OnInk else NavalhaColors.Ink, label = "chip-text")
    Text(
        text.uppercase(),
        style = MaterialTheme.typography.labelMedium,
        color = color,
        modifier = modifier
            .background(fill)
            .border(2.dp, NavalhaColors.Ink)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
    )
}
