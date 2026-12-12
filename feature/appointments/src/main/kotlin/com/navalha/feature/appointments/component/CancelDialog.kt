package com.navalha.feature.appointments.component

import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.border
import com.navalha.core.designsystem.format.NavalhaFormat
import com.navalha.core.designsystem.theme.NavalhaColors
import com.navalha.core.model.appointment.Appointment
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
internal fun CancelDialog(appointment: Appointment, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = NavalhaColors.Paper,
        shape = RectangleShape,
        modifier = Modifier.border(2.dp, NavalhaColors.Ink),
        title = { Text("Cancelar horário?", style = MaterialTheme.typography.titleLarge, color = NavalhaColors.Ink) },
        text = {
            Text(
                "${appointment.service.name} com ${appointment.barber.name}, " +
                    "${NavalhaFormat.relativeDay(appointment.start.toLocalDate()).lowercase()} às ${NavalhaFormat.time(appointment.start)}. " +
                    "O horário volta a ficar livre para outros clientes.",
                style = MaterialTheme.typography.bodyMedium,
                color = NavalhaColors.InkSoft,
            )
        },
        confirmButton = { TextButton(onClick = onConfirm) { Text("Cancelar horário", color = NavalhaColors.RedDeep) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Manter", color = NavalhaColors.Ink) } },
    )
}
