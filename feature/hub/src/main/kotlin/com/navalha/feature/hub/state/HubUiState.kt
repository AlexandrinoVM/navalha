package com.navalha.feature.hub.state

import com.navalha.core.model.appointment.Appointment
import com.navalha.core.model.service.BarberService

data class HubUiState(
    val userName: String = "",
    val next: Appointment? = null,
    val services: List<BarberService> = emptyList(),
    val query: String = "",
    val showAll: Boolean = false,
) {
    val visibleServices: List<BarberService>
        get() {
            val term = query.trim()
            if (term.isNotEmpty()) return services.filter { it.name.contains(term, ignoreCase = true) || it.description.contains(term, ignoreCase = true) }
            return if (showAll) services else services.take(COLLAPSED_COUNT)
        }

    val canShowMore: Boolean
        get() = query.isBlank() && !showAll && services.size > COLLAPSED_COUNT

    companion object {
        const val COLLAPSED_COUNT = 4
    }
}
