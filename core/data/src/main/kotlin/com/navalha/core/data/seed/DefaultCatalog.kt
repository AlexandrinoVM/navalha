package com.navalha.core.data.seed

import com.navalha.core.model.barber.Barber
import com.navalha.core.model.service.BarberService
import com.navalha.core.model.service.ServiceCategory

object DefaultCatalog {
    val services = listOf(
        BarberService("corte", "Corte", "Tesoura e máquina, lavagem e finalização.", 30, 4500, ServiceCategory.HAIR),
        BarberService("barba", "Barba", "Toalha quente, navalha e balm.", 30, 3500, ServiceCategory.BEARD),
        BarberService("hidratacao", "Lavagem", "Lavagem com hidratação e massagem.", 30, 3000, ServiceCategory.HAIR),
        BarberService("pigmentacao", "Tratamento", "Pigmentação que disfarça falhas.", 30, 4000, ServiceCategory.HAIR),
        BarberService("degrade", "Degradê", "Máquina em degradê, acabamento na navalha.", 45, 5500, ServiceCategory.HAIR),
        BarberService("corte-barba", "Corte + barba", "O combo completo, sem pressa.", 60, 7200, ServiceCategory.BEARD, promoPercent = 20),
        BarberService("sobrancelha", "Sobrancelha", "Alinhamento na navalha.", 15, 1500, ServiceCategory.FACE),
    )

    val barbers = listOf(
        Barber("rafa", "Rafael Souza", "Degradê e navalhado"),
        Barber("ze", "Zé Carlos", "Barba e toalha quente"),
        Barber("lia", "Lia Moraes", "Cortes clássicos e tesoura"),
    )
}
