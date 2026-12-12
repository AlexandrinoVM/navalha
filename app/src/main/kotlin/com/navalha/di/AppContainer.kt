package com.navalha.di

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.data.contract.ICatalogStore
import com.navalha.core.data.db.NavalhaDatabase
import com.navalha.core.data.store.RoomAppointmentStore
import com.navalha.core.data.store.RoomCatalogStore
import com.navalha.core.domain.contract.IBookAppointmentUseCase
import com.navalha.core.domain.contract.ICancelAppointmentUseCase
import com.navalha.core.domain.contract.IListAppointmentsUseCase
import com.navalha.core.domain.contract.IListAvailableSlotsUseCase
import com.navalha.core.domain.contract.IListBarbersUseCase
import com.navalha.core.domain.contract.IListBookableDaysUseCase
import com.navalha.core.domain.contract.IListServicesUseCase
import com.navalha.core.domain.usecase.BookAppointmentUseCase
import com.navalha.core.domain.usecase.CancelAppointmentUseCase
import com.navalha.core.domain.usecase.ListAppointmentsUseCase
import com.navalha.core.domain.usecase.ListAvailableSlotsUseCase
import com.navalha.core.domain.usecase.ListBarbersUseCase
import com.navalha.core.domain.usecase.ListBookableDaysUseCase
import com.navalha.core.domain.usecase.ListServicesUseCase
import com.navalha.BuildConfig
import android.content.Context
import java.time.Clock
import kotlinx.coroutines.runBlocking

class AppContainer(context: Context) {
    private val clock: Clock = Clock.systemDefaultZone()
    private val database: NavalhaDatabase = NavalhaDatabase.create(context)
    private val catalog: ICatalogStore = RoomCatalogStore(database)
    private val appointments: IAppointmentStore = RoomAppointmentStore(database)

    val defaultClientName: String = if (BuildConfig.DEBUG) TestUser.NAME else ""
    val displayName: String = defaultClientName.ifBlank { "Cliente" }

    init {
        // Debug only: blocking keeps the sample bookings in place before the first screen loads.
        if (BuildConfig.DEBUG) runBlocking { TestUser.seed(catalog, appointments, clock) }
    }

    val listServices: IListServicesUseCase = ListServicesUseCase(catalog)
    val listBarbers: IListBarbersUseCase = ListBarbersUseCase(catalog)
    val listBookableDays: IListBookableDaysUseCase = ListBookableDaysUseCase(clock)
    val listAvailableSlots: IListAvailableSlotsUseCase = ListAvailableSlotsUseCase(appointments, clock)
    val bookAppointment: IBookAppointmentUseCase = BookAppointmentUseCase(catalog, appointments, clock)
    val listAppointments: IListAppointmentsUseCase = ListAppointmentsUseCase(appointments, clock)
    val cancelAppointment: ICancelAppointmentUseCase = CancelAppointmentUseCase(appointments)
}
