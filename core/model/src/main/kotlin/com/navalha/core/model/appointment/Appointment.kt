package com.navalha.core.model.appointment

import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import java.time.LocalDateTime

data class Appointment(
    val id: Long,
    val clientName: String,
    val service: BarberService,
    val barber: Barber,
    val start: LocalDateTime,
) {
    val end: LocalDateTime
        get() = start.plusMinutes(service.durationMinutes.toLong())
}
