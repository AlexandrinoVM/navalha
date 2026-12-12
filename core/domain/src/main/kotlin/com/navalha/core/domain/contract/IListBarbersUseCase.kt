package com.navalha.core.domain.contract

import com.navalha.core.model.barber.Barber

interface IListBarbersUseCase {
    suspend fun execute(): Result<List<Barber>>
}
