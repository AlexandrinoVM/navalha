package com.navalha.feature.appointments.component

import com.navalha.core.designsystem.component.inkBlock
import com.navalha.core.designsystem.art.Avatar
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.core.model.appointment.Appointment
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun AppointmentCard(appointment: Appointment, onCancel: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth().padding(end = 4.dp, bottom = 4.dp).inkBlock(NavalhaColors.Card).padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Avatar(CatalogArt.barberLook(appointment.barber.id), size = 56.dp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(appointment.service.name, style = MaterialTheme.typography.titleMedium, color = NavalhaColors.Ink)
                Text("com ${appointment.barber.name}", style = MaterialTheme.typography.bodySmall, color = NavalhaColors.InkSoft)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(NavalhaFormat.time(appointment.start), style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold), color = NavalhaColors.Red)
                Text(NavalhaFormat.relativeDay(appointment.start.toLocalDate()), style = MaterialTheme.typography.labelSmall, color = NavalhaColors.InkSoft)
            }
        }
        HorizontalDivider(Modifier.padding(top = 12.dp), thickness = 2.dp, color = NavalhaColors.PaperDeep)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                "${NavalhaFormat.dayMonth(appointment.start.toLocalDate())} · ${NavalhaFormat.money(appointment.service.priceCents)}",
                style = MaterialTheme.typography.bodySmall,
                color = NavalhaColors.InkSoft,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = onCancel) { Text("Cancelar", style = MaterialTheme.typography.labelMedium, color = NavalhaColors.RedDeep) }
        }
    }
}
