package com.navalha.core.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.navalha.core.model.service.BarberService
import com.navalha.core.model.service.ServiceCategory

@Entity(tableName = "services")
data class ServiceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    @ColumnInfo(name = "duration_minutes") val durationMinutes: Int,
    @ColumnInfo(name = "price_cents") val priceCents: Int,
    val category: ServiceCategory,
    @ColumnInfo(name = "promo_percent") val promoPercent: Int?,
) {
    fun toModel() = BarberService(id, name, description, durationMinutes, priceCents, category, promoPercent)
}
