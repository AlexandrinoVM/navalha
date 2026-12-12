package com.navalha.core.domain.contract

interface ICancelAppointmentUseCase {
    suspend fun execute(appointmentId: Long): Result<Unit>
}
