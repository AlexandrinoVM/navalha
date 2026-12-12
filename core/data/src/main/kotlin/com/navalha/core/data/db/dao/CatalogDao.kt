package com.navalha.core.data.db.dao

import androidx.room.Dao
import androidx.room.Query
import com.navalha.core.data.db.entity.BarberEntity
import com.navalha.core.data.db.entity.ServiceEntity

@Dao
interface CatalogDao {
    @Query("SELECT * FROM services ORDER BY rowid")
    suspend fun services(): List<ServiceEntity>

    @Query("SELECT * FROM barbers ORDER BY rowid")
    suspend fun barbers(): List<BarberEntity>
}
