package com.navalha.core.domain.usecase

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.domain.contract.IListAvailableSlotsUseCase
import com.navalha.core.domain.policy.SlotPolicy
import com.navalha.core.model.appointment.TimeSlot
import java.time.Clock
import java.time.LocalDate
import java.time.LocalDateTime

class ListAvailableSlotsUseCase(
    private val appointments: IAppointmentStore,
    private val clock: Clock,
) : IListAvailableSlotsUseCase {
    override suspend fun execute(barberId: String, date: LocalDate, durationMinutes: Int): Result<List<TimeSlot>> = runCatching {
        val booked = appointments.all().filter { it.barber.id == barberId && it.start.toLocalDate() == date }
        SlotPolicy.slots(date, durationMinutes, booked, LocalDateTime.now(clock))
    }
}
