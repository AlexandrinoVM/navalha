package com.navalha.core.data.contract

import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService

interface ICatalogStore {
    suspend fun services(): List<BarberService>
    suspend fun barbers(): List<Barber>
}
