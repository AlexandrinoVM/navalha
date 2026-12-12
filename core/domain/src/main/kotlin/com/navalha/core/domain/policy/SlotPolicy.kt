package com.navalha.core.domain.policy

import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.appointment.TimeSlot
import java.time.LocalDate
import java.time.LocalDateTime

object SlotPolicy {
    fun slots(
        date: LocalDate,
        durationMinutes: Int,
        barberAppointments: List<Appointment>,
        now: LocalDateTime,
    ): List<TimeSlot> {
        if (!ShopHours.isOpen(date)) return emptyList()
        val close = date.atTime(ShopHours.CLOSE)
        val result = mutableListOf<TimeSlot>()
        var start = date.atTime(ShopHours.OPEN)
        while (!start.plusMinutes(durationMinutes.toLong()).isAfter(close)) {
            result += TimeSlot(start, isFree(start, durationMinutes, barberAppointments, now))
            start = start.plusMinutes(ShopHours.SLOT_STEP_MINUTES)
        }
        return result
    }

    fun isFree(start: LocalDateTime, durationMinutes: Int, barberAppointments: List<Appointment>, now: LocalDateTime): Boolean {
        if (!start.isAfter(now)) return false
        val end = start.plusMinutes(durationMinutes.toLong())
        return barberAppointments.none { start.isBefore(it.end) && it.start.isBefore(end) }
    }
}
