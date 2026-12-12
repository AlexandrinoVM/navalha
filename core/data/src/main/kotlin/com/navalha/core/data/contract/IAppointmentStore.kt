package com.navalha.core.data.contract

import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import java.time.LocalDateTime

interface IAppointmentStore {
    suspend fun all(): List<Appointment>
    suspend fun add(clientName: String, service: BarberService, barber: Barber, start: LocalDateTime): Appointment
    suspend fun remove(id: Long): Boolean
}
