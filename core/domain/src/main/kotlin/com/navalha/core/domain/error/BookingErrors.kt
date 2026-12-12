package com.navalha.core.domain.error

object BookingErrors {
    const val NAME_REQUIRED = "Informe seu nome para o barbeiro saber quem chamar."
    const val SLOT_TAKEN = "Esse horário acabou de ser ocupado. Escolha outro."
    const val SHOP_CLOSED = "A barbearia não abre nesse dia. Escolha outra data."
    const val NOT_FOUND = "Horário não encontrado. Ele pode já ter sido cancelado."
    const val UNKNOWN_SELECTION = "Serviço ou barbeiro não encontrado. Recomece o agendamento."
}
