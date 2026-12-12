package com.navalha.core.model.service

data class BarberService(
    val id: String,
    val name: String,
    val description: String,
    val durationMinutes: Int,
    val priceCents: Int,
    val category: ServiceCategory = ServiceCategory.HAIR,
    val promoPercent: Int? = null,
)
