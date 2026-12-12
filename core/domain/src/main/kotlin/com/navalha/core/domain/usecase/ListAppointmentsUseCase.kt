package com.navalha.core.domain.usecase

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.domain.contract.IListAppointmentsUseCase
import com.navalha.core.model.appointment.Appointment
import java.time.Clock
import java.time.LocalDateTime

class ListAppointmentsUseCase(
    private val appointments: IAppointmentStore,
    private val clock: Clock,
) : IListAppointmentsUseCase {
    override suspend fun execute(): Result<List<Appointment>> = runCatching {
        val now = LocalDateTime.now(clock)
        appointments.all().filter { it.end.isAfter(now) }.sortedBy { it.start }
    }
}
