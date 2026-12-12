package com.navalha.core.domain.contract

import com.navalha.core.model.service.BarberService

interface IListServicesUseCase {
    suspend fun execute(): Result<List<BarberService>>
}
