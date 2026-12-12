package com.navalha.feature.appointments.state

import com.navalha.core.model.appointment.Appointment

data class AppointmentsActions(
    val onMenu: () -> Unit,
    val onAskCancel: (Appointment) -> Unit,
    val onDismissCancel: () -> Unit,
    val onConfirmCancel: () -> Unit,
    val onMessageShown: () -> Unit,
    val onBook: () -> Unit,
)
