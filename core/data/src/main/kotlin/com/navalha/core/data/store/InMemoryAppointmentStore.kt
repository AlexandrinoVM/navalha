package com.navalha.core.data.store

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import java.time.LocalDateTime

class InMemoryAppointmentStore : IAppointmentStore {
    private val lock = Any()
    private val appointments = mutableListOf<Appointment>()
    private var nextId = 1L

    override suspend fun all(): List<Appointment> = synchronized(lock) { appointments.toList() }

    override suspend fun add(clientName: String, service: BarberService, barber: Barber, start: LocalDateTime): Appointment =
        synchronized(lock) {
            val appointment = Appointment(nextId++, clientName, service, barber, start)
            appointments += appointment
            appointment
        }

    override suspend fun remove(id: Long): Boolean = synchronized(lock) { appointments.removeAll { it.id == id } }
}
