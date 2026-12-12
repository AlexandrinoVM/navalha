package com.navalha.core.data.store

import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.data.db.NavalhaDatabase
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService

class RoomCatalogStore(database: NavalhaDatabase) : ICatalogStore {
    private val dao = database.catalogDao()

    override suspend fun services(): List<BarberService> = dao.services().map { it.toModel() }

    override suspend fun barbers(): List<Barber> = dao.barbers().map { it.toModel() }
}
