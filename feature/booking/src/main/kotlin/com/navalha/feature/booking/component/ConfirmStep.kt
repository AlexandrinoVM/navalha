package com.navalha.feature.booking.component

import androidx.compose.foundation.border
import com.navalha.core.designsystem.component.inkBlock
import com.navalha.core.designsystem.art.Avatar
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.feature.booking.state.BookingUiState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp

@Composable
internal fun ConfirmStep(state: BookingUiState, onNameChange: (String) -> Unit, onConfirm: () -> Unit) {
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(top = 4.dp, bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        StepTitle("Confere se\nestá tudo certo")
        Column(Modifier.fillMaxWidth().padding(end = 4.dp, bottom = 4.dp).inkBlock(NavalhaColors.Card).padding(18.dp)) {
            state.barber?.let { barber ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Avatar(CatalogArt.barberLook(barber.id), size = 52.dp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(barber.name, style = MaterialTheme.typography.titleMedium, color = NavalhaColors.Ink)
                        Text(barber.specialty, style = MaterialTheme.typography.bodySmall, color = NavalhaColors.InkSoft)
                    }
                }
            }
            HorizontalDivider(Modifier.padding(vertical = 14.dp), thickness = 2.dp, color = NavalhaColors.PaperDeep)
            DetailRow("Serviço", state.service?.name.orEmpty())
            DetailRow("Dia", state.slot?.let { "${NavalhaFormat.relativeDay(it.toLocalDate())}, ${NavalhaFormat.dayMonth(it.toLocalDate())}" }.orEmpty())
            DetailRow("Hora", state.slot?.let { NavalhaFormat.time(it) }.orEmpty())
            DetailRow("Duração", state.service?.let { NavalhaFormat.duration(it.durationMinutes) }.orEmpty())
        }
        Column {
            Text("SEU NOME", style = MaterialTheme.typography.labelMedium, color = NavalhaColors.Ink)
            Spacer(Modifier.height(6.dp))
            BasicTextField(
                value = state.clientName,
                onValueChange = onNameChange,
                singleLine = true,
                textStyle = MaterialTheme.typography.titleMedium.copy(color = NavalhaColors.Ink),
                cursorBrush = SolidColor(NavalhaColors.Red),
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { onConfirm() }),
                modifier = Modifier.fillMaxWidth().background(NavalhaColors.Card).border(2.dp, NavalhaColors.Ink).padding(horizontal = 16.dp, vertical = 14.dp),
            )
            Text("É o nome que o barbeiro vai chamar.", style = MaterialTheme.typography.bodySmall, color = NavalhaColors.InkSoft, modifier = Modifier.padding(top = 6.dp))
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = NavalhaColors.InkSoft, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.titleSmall, color = NavalhaColors.Ink)
    }
}
