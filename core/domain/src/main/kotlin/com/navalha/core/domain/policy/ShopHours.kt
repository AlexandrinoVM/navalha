package com.navalha.core.domain.policy

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

object ShopHours {
    val OPEN: LocalTime = LocalTime.of(9, 0)
    val CLOSE: LocalTime = LocalTime.of(19, 0)
    const val SLOT_STEP_MINUTES = 30L
    const val BOOKING_WINDOW_DAYS = 21L
    private val CLOSED_DAYS = setOf(DayOfWeek.SUNDAY, DayOfWeek.MONDAY)

    fun isOpen(date: LocalDate): Boolean = date.dayOfWeek !in CLOSED_DAYS

    fun isOpenAt(moment: LocalDateTime): Boolean =
        isOpen(moment.toLocalDate()) && !moment.toLocalTime().isBefore(OPEN) && moment.toLocalTime().isBefore(CLOSE)
}
