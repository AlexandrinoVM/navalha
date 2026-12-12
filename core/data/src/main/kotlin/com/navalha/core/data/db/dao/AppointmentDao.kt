package com.navalha.core.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.navalha.core.data.db.entity.AppointmentEntity

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments ORDER BY start_at")
    suspend fun all(): List<AppointmentEntity>

    @Insert
    suspend fun insert(appointment: AppointmentEntity): Long

    @Query("DELETE FROM appointments WHERE id = :id")
    suspend fun delete(id: Long): Int
}
