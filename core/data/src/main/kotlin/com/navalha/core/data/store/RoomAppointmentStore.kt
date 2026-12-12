package com.navalha.core.data.store

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.data.db.NavalhaDatabase
import com.navalha.core.data.db.entity.AppointmentEntity
import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import java.time.LocalDateTime

class RoomAppointmentStore(database: NavalhaDatabase) : IAppointmentStore {
    private val appointmentDao = database.appointmentDao()
    private val catalogDao = database.catalogDao()

    override suspend fun all(): List<Appointment> {
        val services = catalogDao.services().associate { it.id to it.toModel() }
        val barbers = catalogDao.barbers().associate { it.id to it.toModel() }
        return appointmentDao.all().map {
            Appointment(it.id, it.clientName, services.getValue(it.serviceId), barbers.getValue(it.barberId), it.start)
        }
    }

    override suspend fun add(clientName: String, service: BarberService, barber: Barber, start: LocalDateTime): Appointment {
        val entity = AppointmentEntity(
            clientName = clientName,
            serviceId = service.id,
            barberId = barber.id,
            start = start,
            createdAt = LocalDateTime.now(),
        )
        val id = appointmentDao.insert(entity)
        return Appointment(id, clientName, service, barber, start)
    }

    override suspend fun remove(id: Long): Boolean = appointmentDao.delete(id) > 0
}
