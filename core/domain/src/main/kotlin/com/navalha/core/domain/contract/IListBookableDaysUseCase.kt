package com.navalha.core.domain.contract

import java.time.LocalDate

interface IListBookableDaysUseCase {
    suspend fun execute(): Result<List<LocalDate>>
}
