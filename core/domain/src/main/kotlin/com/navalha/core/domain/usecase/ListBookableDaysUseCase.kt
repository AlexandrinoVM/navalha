package com.navalha.core.domain.usecase

import com.navalha.core.domain.contract.IListBookableDaysUseCase
import com.navalha.core.domain.policy.ShopHours
import java.time.Clock
import java.time.LocalDate
import java.time.LocalDateTime

class ListBookableDaysUseCase(private val clock: Clock) : IListBookableDaysUseCase {
    override suspend fun execute(): Result<List<LocalDate>> = runCatching {
        val now = LocalDateTime.now(clock)
        val firstDay = if (now.toLocalTime().isBefore(ShopHours.CLOSE)) now.toLocalDate() else now.toLocalDate().plusDays(1)
        (0 until ShopHours.BOOKING_WINDOW_DAYS)
            .map { firstDay.plusDays(it) }
            .filter { ShopHours.isOpen(it) }
    }
}
