package com.navalha.core.domain.contract

import com.navalha.core.model.appointment.TimeSlot
import java.time.LocalDate

interface IListAvailableSlotsUseCase {
    suspend fun execute(barberId: String, date: LocalDate, durationMinutes: Int): Result<List<TimeSlot>>
}
