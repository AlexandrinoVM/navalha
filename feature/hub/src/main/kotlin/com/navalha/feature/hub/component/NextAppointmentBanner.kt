package com.navalha.feature.hub.component

import com.navalha.core.designsystem.art.Avatar
import com.navalha.core.designsystem.art.CatalogArt
import com.navalha.core.designsystem.component.inkBlock
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.core.model.appointment.Appointment
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Inverted ink ticket: the one dark block on the home screen, so the next booking reads first. */
@Composable
internal fun NextAppointmentBanner(appointment: Appointment, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier
            .padding(end = 5.dp, bottom = 5.dp)
            .fillMaxWidth()
            .inkBlock(NavalhaColors.Ink, shadow = 5.dp, shadowColor = NavalhaColors.Red)
            .clickable(onClickLabel = "Ver meus horários", onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Avatar(CatalogArt.barberLook(appointment.barber.id), size = 48.dp, ring = NavalhaColors.OnInk)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text("PRÓXIMO HORÁRIO", style = MaterialTheme.typography.labelSmall, color = NavalhaColors.Red)
            Text(
                "${NavalhaFormat.relativeDay(appointment.start.toLocalDate())} · ${appointment.service.name}",
                style = MaterialTheme.typography.titleMedium,
                color = NavalhaColors.OnInk,
            )
        }
        Text(NavalhaFormat.time(appointment.start), style = MaterialTheme.typography.headlineMedium, color = NavalhaColors.OnInk)
    }
}
