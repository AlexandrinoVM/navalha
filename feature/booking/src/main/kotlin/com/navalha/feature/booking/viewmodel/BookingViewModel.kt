package com.navalha.feature.booking.viewmodel

import com.navalha.core.domain.contract.IBookAppointmentUseCase
import com.navalha.core.domain.contract.IListAvailableSlotsUseCase
import com.navalha.core.domain.contract.IListBarbersUseCase
import com.navalha.core.domain.contract.IListBookableDaysUseCase
import com.navalha.core.domain.contract.IListServicesUseCase
import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import com.navalha.core.model.service.ServiceCategory
import com.navalha.feature.booking.state.BookingStep
import com.navalha.feature.booking.state.BookingUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import java.time.LocalDate
import java.time.LocalDateTime
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookingViewModel(
    private val listServices: IListServicesUseCase,
    private val listBarbers: IListBarbersUseCase,
    private val listDays: IListBookableDaysUseCase,
    private val listSlots: IListAvailableSlotsUseCase,
    private val book: IBookAppointmentUseCase,
    defaultClientName: String = "",
) : ViewModel() {
    private val _state = MutableStateFlow(BookingUiState(clientName = defaultClientName))
    val state: StateFlow<BookingUiState> = _state.asStateFlow()
    private var slotsJob: Job? = null

    init {
        loadCatalog()
    }

    fun startWith(service: BarberService) {
        _state.update { it.copy(step = BookingStep.BARBER, service = service, slot = null, confirmed = null, error = null) }
    }

    fun selectCategory(category: ServiceCategory?) = _state.update { it.copy(category = category) }

    fun selectService(service: BarberService) = _state.update { it.copy(service = service, slot = null, error = null) }

    fun selectBarber(barber: Barber) = _state.update { it.copy(barber = barber, slot = null, error = null) }

    fun selectDay(day: LocalDate) {
        _state.update { it.copy(day = day, slot = null, error = null) }
        loadSlots()
    }

    fun selectSlot(slot: LocalDateTime) = _state.update { it.copy(slot = slot, error = null) }

    fun onNameChange(name: String) = _state.update { it.copy(clientName = name, error = null) }

    fun next() {
        val current = _state.value
        if (!current.canAdvance) return
        when (current.step) {
            BookingStep.SERVICE -> _state.update { it.copy(step = BookingStep.BARBER) }
            BookingStep.BARBER -> {
                _state.update { it.copy(step = BookingStep.TIME, day = it.day ?: it.days.firstOrNull()) }
                loadSlots()
            }
            BookingStep.TIME -> _state.update { it.copy(step = BookingStep.CONFIRM) }
            BookingStep.CONFIRM -> confirm()
        }
    }

    fun back() {
        _state.update { current ->
            val previous = BookingStep.entries.getOrNull(current.step.ordinal - 1) ?: return@update current
            current.copy(step = previous, error = null)
        }
    }

    fun startOver() {
        _state.update { BookingUiState(services = it.services, barbers = it.barbers, days = it.days, clientName = it.clientName) }
        loadCatalog()
    }

    private fun confirm() {
        val current = _state.value
        val service = current.service ?: return
        val barber = current.barber ?: return
        val slot = current.slot ?: return
        _state.update { it.copy(saving = true, error = null) }
        viewModelScope.launch {
            book.execute(current.clientName, service.id, barber.id, slot)
                .onSuccess { appointment -> _state.update { it.copy(saving = false, confirmed = appointment) } }
                .onFailure { error ->
                    _state.update { it.copy(saving = false, error = error.message, step = BookingStep.TIME, slot = null) }
                    loadSlots()
                }
        }
    }

    private fun loadCatalog() {
        viewModelScope.launch {
            val services = listServices.execute().getOrDefault(emptyList())
            val barbers = listBarbers.execute().getOrDefault(emptyList())
            val days = listDays.execute().getOrDefault(emptyList())
            _state.update { it.copy(services = services, barbers = barbers, days = days) }
        }
    }

    private fun loadSlots() {
        val current = _state.value
        val service = current.service ?: return
        val barber = current.barber ?: return
        val day = current.day ?: return
        slotsJob?.cancel()
        _state.update { it.copy(loadingSlots = true) }
        slotsJob = viewModelScope.launch {
            listSlots.execute(barber.id, day, service.durationMinutes)
                .onSuccess { slots -> _state.update { it.copy(slots = slots, loadingSlots = false) } }
                .onFailure { error -> _state.update { it.copy(slots = emptyList(), loadingSlots = false, error = error.message) } }
        }
    }
}
