package com.navalha.core.domain.usecase

import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.domain.contract.IListServicesUseCase
import com.navalha.core.model.service.BarberService

class ListServicesUseCase(private val catalog: ICatalogStore) : IListServicesUseCase {
    override suspend fun execute(): Result<List<BarberService>> = runCatching { catalog.services() }
}
