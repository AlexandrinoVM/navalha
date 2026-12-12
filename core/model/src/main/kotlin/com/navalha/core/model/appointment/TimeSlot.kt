package com.navalha.core.model.appointment

import java.time.LocalDateTime

data class TimeSlot(
    val start: LocalDateTime,
    val available: Boolean,
)
