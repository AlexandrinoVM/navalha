package com.navalha.core.domain.contract

import com.navalha.core.model.appointment.Appointment

interface IListAppointmentsUseCase {
    suspend fun execute(): Result<List<Appointment>>
}
