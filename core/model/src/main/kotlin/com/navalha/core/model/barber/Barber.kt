package com.navalha.core.model.barber

data class Barber(
    val id: String,
    val name: String,
    val specialty: String,
) {
    val initials: String
        get() = name.split(' ').filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercase() }
}
