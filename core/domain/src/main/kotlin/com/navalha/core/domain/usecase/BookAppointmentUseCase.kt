package com.navalha.core.domain.usecase

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.domain.contract.IBookAppointmentUseCase
import com.navalha.core.domain.error.BookingErrors
import com.navalha.core.domain.policy.ShopHours
import com.navalha.core.domain.policy.SlotPolicy
import com.navalha.core.model.appointment.Appointment
import java.time.Clock
import java.time.LocalDateTime
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class BookAppointmentUseCase(
    private val catalog: ICatalogStore,
    private val appointments: IAppointmentStore,
    private val clock: Clock,
) : IBookAppointmentUseCase {
    // Check-then-insert must not interleave, or two bookings can take the same slot.
    private val bookingLock = Mutex()

    override suspend fun execute(clientName: String, serviceId: String, barberId: String, start: LocalDateTime): Result<Appointment> =
        runCatching {
            val name = clientName.trim()
            require(name.isNotEmpty()) { BookingErrors.NAME_REQUIRED }
            val service = catalog.services().firstOrNull { it.id == serviceId }
            val barber = catalog.barbers().firstOrNull { it.id == barberId }
            require(service != null && barber != null) { BookingErrors.UNKNOWN_SELECTION }
            require(ShopHours.isOpen(start.toLocalDate())) { BookingErrors.SHOP_CLOSED }
            bookingLock.withLock {
                val booked = appointments.all().filter { it.barber.id == barberId }
                require(SlotPolicy.isFree(start, service.durationMinutes, booked, LocalDateTime.now(clock))) { BookingErrors.SLOT_TAKEN }
                appointments.add(name, service, barber, start)
            }
        }
}
