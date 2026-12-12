package com.navalha.core.data.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.navalha.core.data.db.dao.AppointmentDao
import com.navalha.core.data.db.dao.CatalogDao
import com.navalha.core.data.db.entity.AppointmentEntity
import com.navalha.core.data.db.entity.BarberEntity
import com.navalha.core.data.db.entity.ServiceEntity
import com.navalha.core.data.seed.DefaultCatalog

@Database(
    entities = [ServiceEntity::class, BarberEntity::class, AppointmentEntity::class],
    version = 1,
    exportSchema = true,
)
@TypeConverters(Converters::class)
abstract class NavalhaDatabase : RoomDatabase() {
    abstract fun catalogDao(): CatalogDao
    abstract fun appointmentDao(): AppointmentDao

    companion object {
        private const val NAME = "navalha.db"

        fun create(context: Context): NavalhaDatabase =
            Room.databaseBuilder(context.applicationContext, NavalhaDatabase::class.java, NAME)
                .addCallback(SeedCatalog)
                .build()
    }

    /** Fills services and barbers once, when the database file is first created. */
    private object SeedCatalog : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            DefaultCatalog.services.forEach {
                db.insert(
                    "services",
                    SQLiteDatabase.CONFLICT_IGNORE,
                    ContentValues().apply {
                        put("id", it.id)
                        put("name", it.name)
                        put("description", it.description)
                        put("duration_minutes", it.durationMinutes)
                        put("price_cents", it.priceCents)
                        put("category", it.category.name)
                        put("promo_percent", it.promoPercent)
                    },
                )
            }
            DefaultCatalog.barbers.forEach {
                db.insert(
                    "barbers",
                    SQLiteDatabase.CONFLICT_IGNORE,
                    ContentValues().apply {
                        put("id", it.id)
                        put("name", it.name)
                        put("specialty", it.specialty)
                    },
                )
            }
        }

        override fun onOpen(db: SupportSQLiteDatabase) {
            db.execSQL("PRAGMA foreign_keys = ON")
        }
    }
}
