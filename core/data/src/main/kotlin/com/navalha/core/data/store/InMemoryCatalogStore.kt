package com.navalha.core.data.store

import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.data.seed.DefaultCatalog
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService

class InMemoryCatalogStore : ICatalogStore {
    override suspend fun services(): List<BarberService> = DefaultCatalog.services

    override suspend fun barbers(): List<Barber> = DefaultCatalog.barbers
}
