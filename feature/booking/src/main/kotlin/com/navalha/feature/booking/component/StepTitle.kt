package com.navalha.feature.booking.component

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal fun StepTitle(text: String, modifier: Modifier = Modifier) {
    Text(text, style = MaterialTheme.typography.headlineSmall, color = NavalhaColors.Ink, modifier = modifier)
}
