package com.navalha.core.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.navalha.core.model.barber.Barber

@Entity(tableName = "barbers")
data class BarberEntity(
    @PrimaryKey val id: String,
    val name: String,
    val specialty: String,
) {
    fun toModel() = Barber(id, name, specialty)
}
