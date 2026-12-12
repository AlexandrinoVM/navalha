package com.navalha.core.designsystem.component

import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Red square marker, mono label, then a heavy ink rule to the edge. */
@Composable
fun SectionDivider(label: String, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(10.dp).background(NavalhaColors.Red))
        Text(label.uppercase(), style = MaterialTheme.typography.labelMedium, color = NavalhaColors.Ink, modifier = Modifier.padding(horizontal = 10.dp))
        HorizontalDivider(Modifier.weight(1f), thickness = 2.dp, color = NavalhaColors.Ink)
    }
}
