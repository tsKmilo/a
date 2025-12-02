package com.example.huerto_app.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.huerto_app.data.local.dao.CarritoDao
import com.example.huerto_app.data.local.dao.ProductoDao

@Database(
    entities = [CarritoEntity::class, ProductoEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    /**
     * Provee el acceso al DAO de carrito
     */
    abstract fun carritoDao(): CarritoDao

    /**
     * Provee acceso al DAeO de productos
     */
    abstract fun productoDao(): ProductoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Obtiene instancia única de la base de datos
         * Thread-safe con synchronized
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "labx_database" // Renombrado para reflejar ambas tablas
                )
                    .fallbackToDestructiveMigration() // Borra BD si cambia versión
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
