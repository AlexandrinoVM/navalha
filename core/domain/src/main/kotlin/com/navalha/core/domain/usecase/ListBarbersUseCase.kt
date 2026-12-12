package com.navalha.core.domain.usecase

import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.domain.contract.IListBarbersUseCase
import com.navalha.core.model.barber.Barber

class ListBarbersUseCase(private val catalog: ICatalogStore) : IListBarbersUseCase {
    override suspend fun execute(): Result<List<Barber>> = runCatching { catalog.barbers() }
}
