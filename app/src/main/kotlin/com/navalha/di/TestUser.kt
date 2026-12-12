package com.navalha.di

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.domain.policy.ShopHours
import java.time.Clock
import java.time.LocalDate
import java.time.LocalTime

object TestUser {
    const val NAME = "Cliente Teste"

    /** Adds two sample bookings, but only on an empty database so relaunches don't pile up duplicates. */
    suspend fun seed(catalog: ICatalogStore, appointments: IAppointmentStore, clock: Clock) {
        if (appointments.all().isNotEmpty()) return
        val services = catalog.services().associateBy { it.id }
        val barbers = catalog.barbers().associateBy { it.id }
        val openDays = generateSequence(LocalDate.now(clock).plusDays(1)) { it.plusDays(1) }.filter { ShopHours.isOpen(it) }.take(2).toList()
        appointments.add(NAME, services.getValue("degrade"), barbers.getValue("rafa"), openDays[0].atTime(LocalTime.of(10, 0)))
        appointments.add(NAME, services.getValue("corte-barba"), barbers.getValue("ze"), openDays[1].atTime(LocalTime.of(15, 30)))
    }
}
