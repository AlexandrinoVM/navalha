package com.navalha.core.domain.usecase

import com.navalha.core.data.contract.IAppointmentStore
import com.navalha.core.domain.contract.ICancelAppointmentUseCase
import com.navalha.core.domain.error.BookingErrors

class CancelAppointmentUseCase(private val appointments: IAppointmentStore) : ICancelAppointmentUseCase {
    override suspend fun execute(appointmentId: Long): Result<Unit> = runCatching {
        require(appointments.remove(appointmentId)) { BookingErrors.NOT_FOUND }
    }
}
