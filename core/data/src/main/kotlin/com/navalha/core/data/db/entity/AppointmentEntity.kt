package com.navalha.core.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(
    tableName = "appointments",
    foreignKeys = [
        ForeignKey(entity = ServiceEntity::class, parentColumns = ["id"], childColumns = ["service_id"]),
        ForeignKey(entity = BarberEntity::class, parentColumns = ["id"], childColumns = ["barber_id"]),
    ],
    indices = [
        Index("service_id"),
        Index("barber_id", "start_at"),
    ],
)
data class AppointmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "client_name") val clientName: String,
    @ColumnInfo(name = "service_id") val serviceId: String,
    @ColumnInfo(name = "barber_id") val barberId: String,
    @ColumnInfo(name = "start_at") val start: LocalDateTime,
    @ColumnInfo(name = "created_at") val createdAt: LocalDateTime,
)
