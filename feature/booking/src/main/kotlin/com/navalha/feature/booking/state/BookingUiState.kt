package com.navalha.feature.booking.state

import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.appointment.TimeSlot
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import com.navalha.core.model.service.ServiceCategory
import java.time.LocalDate
import java.time.LocalDateTime

data class BookingUiState(
    val step: BookingStep = BookingStep.SERVICE,
    val services: List<BarberService> = emptyList(),
    val barbers: List<Barber> = emptyList(),
    val days: List<LocalDate> = emptyList(),
    val category: ServiceCategory? = null,
    val service: BarberService? = null,
    val barber: Barber? = null,
    val day: LocalDate? = null,
    val slots: List<TimeSlot> = emptyList(),
    val loadingSlots: Boolean = false,
    val slot: LocalDateTime? = null,
    val clientName: String = "",
    val saving: Boolean = false,
    val error: String? = null,
    val confirmed: Appointment? = null,
) {
    val visibleServices: List<BarberService>
        get() = if (category == null) services else services.filter { it.category == category }

    val canAdvance: Boolean
        get() = when (step) {
            BookingStep.SERVICE -> service != null
            BookingStep.BARBER -> barber != null
            BookingStep.TIME -> slot != null
            BookingStep.CONFIRM -> clientName.isNotBlank() && !saving
        }

    val hasSelection: Boolean
        get() = service != null || barber != null || slot != null
}
