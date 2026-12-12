package com.navalha.feature.hub.viewmodel

import com.navalha.core.domain.contract.IListAppointmentsUseCase
import com.navalha.core.domain.contract.IListServicesUseCase
import com.navalha.feature.hub.state.HubUiState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HubViewModel(
    private val listAppointments: IListAppointmentsUseCase,
    private val listServices: IListServicesUseCase,
    userName: String,
) : ViewModel() {
    private val _state = MutableStateFlow(HubUiState(userName = userName))
    val state: StateFlow<HubUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            val services = listServices.execute().getOrDefault(emptyList())
            val next = listAppointments.execute().getOrDefault(emptyList()).firstOrNull()
            _state.update { it.copy(services = services, next = next) }
        }
    }

    fun onQueryChange(query: String) = _state.update { it.copy(query = query) }

    fun showMore() = _state.update { it.copy(showAll = true) }
}
