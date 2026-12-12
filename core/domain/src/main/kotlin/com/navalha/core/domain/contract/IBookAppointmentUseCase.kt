package com.navalha.core.domain.contract

import com.navalha.core.model.appointment.Appointment
import java.time.LocalDateTime

interface IBookAppointmentUseCase {
    suspend fun execute(clientName: String, serviceId: String, barberId: String, start: LocalDateTime): Result<Appointment>
}
