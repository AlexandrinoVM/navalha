package com.navalha.feature.booking.state

enum class BookingStep(val title: String) {
    SERVICE("Escolha seu estilo"),
    BARBER("Escolha o barbeiro"),
    TIME("Escolha o horário"),
    CONFIRM("Confirme o pedido"),
}
