package com.navalha.feature.appointments.state

import com.navalha.core.model.appointment.Appointment

data class AppointmentsUiState(
    val items: List<Appointment> = emptyList(),
    val loaded: Boolean = false,
    val pendingCancel: Appointment? = null,
    val message: String? = null,
)
