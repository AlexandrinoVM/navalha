package com.navalha.feature.hub.state

import com.navalha.core.model.service.BarberService

data class HubActions(
    val onMenu: () -> Unit,
    val onQueryChange: (String) -> Unit,
    val onShowMore: () -> Unit,
    val onBookService: (BarberService) -> Unit,
    val onOpenAppointments: () -> Unit,
)
