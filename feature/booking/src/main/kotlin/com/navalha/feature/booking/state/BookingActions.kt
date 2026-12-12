package com.navalha.feature.booking.state

import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import com.navalha.core.model.service.ServiceCategory
import java.time.LocalDate
import java.time.LocalDateTime

data class BookingActions(
    val onMenu: () -> Unit,
    val onSelectCategory: (ServiceCategory?) -> Unit,
    val onSelectService: (BarberService) -> Unit,
    val onSelectBarber: (Barber) -> Unit,
    val onSelectDay: (LocalDate) -> Unit,
    val onSelectSlot: (LocalDateTime) -> Unit,
    val onNameChange: (String) -> Unit,
    val onNext: () -> Unit,
    val onBack: () -> Unit,
    val onStartOver: () -> Unit,
    val onSeeAppointments: () -> Unit,
)
