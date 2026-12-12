package com.navalha.feature.appointments.viewmodel

import com.navalha.core.domain.contract.ICancelAppointmentUseCase
import com.navalha.core.domain.contract.IListAppointmentsUseCase
import com.navalha.core.model.appointment.Appointment
import com.navalha.feature.appointments.state.AppointmentsUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AppointmentsViewModel(
    private val listAppointments: IListAppointmentsUseCase,
    private val cancelAppointment: ICancelAppointmentUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(AppointmentsUiState())
    val state: StateFlow<AppointmentsUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            listAppointments.execute()
                .onSuccess { items -> _state.update { it.copy(items = items, loaded = true) } }
                .onFailure { error -> _state.update { it.copy(loaded = true, message = error.message) } }
        }
    }

    fun askCancel(appointment: Appointment) = _state.update { it.copy(pendingCancel = appointment) }

    fun dismissCancel() = _state.update { it.copy(pendingCancel = null) }

    fun messageShown() = _state.update { it.copy(message = null) }

    fun confirmCancel() {
        val target = _state.value.pendingCancel ?: return
        _state.update { it.copy(pendingCancel = null) }
        viewModelScope.launch {
            cancelAppointment.execute(target.id)
                .onSuccess { _state.update { it.copy(message = "Horário cancelado.") } }
                .onFailure { error -> _state.update { it.copy(message = error.message) } }
            refresh()
        }
    }
}
