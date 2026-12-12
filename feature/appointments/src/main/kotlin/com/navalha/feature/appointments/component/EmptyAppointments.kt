package com.navalha.feature.appointments.component

import com.navalha.core.designsystem.art.ArtIcon
import com.navalha.core.designsystem.art.ArtKind
import com.navalha.core.designsystem.component.PillButton
import com.navalha.core.designsystem.component.Reveal
import com.navalha.core.designsystem.theme.NavalhaColors
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
internal fun EmptyAppointments(onBook: () -> Unit, modifier: Modifier = Modifier) {
    Reveal(0, modifier) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ArtIcon(ArtKind.SCISSORS, Modifier.size(96.dp), color = NavalhaColors.Red)
            Text("A cadeira está livre", style = MaterialTheme.typography.headlineSmall, color = NavalhaColors.Ink)
            Text(
                "Você não tem nenhum horário marcado.",
                style = MaterialTheme.typography.bodyMedium,
                color = NavalhaColors.InkSoft,
                textAlign = TextAlign.Center,
            )
            PillButton("Agendar agora", onClick = onBook)
        }
    }
}
