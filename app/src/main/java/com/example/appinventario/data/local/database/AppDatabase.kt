package com.example.appinventario.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.appinventario.data.local.dao.ProductoDao
import com.example.appinventario.data.local.dao.EmbarqueDao
import com.example.appinventario.data.local.dao.ProveedorDao
import com.example.appinventario.data.local.entity.*

@Database(
    entities = [
        ProductoEntity::class,
        ProveedorEntity::class,
        EmbarqueEntity::class,
        EmbarqueProductoCrossRef::class
    ],
    version = 2, // Se sube la versión por las nuevas tablas de embarques y proveedores
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // Registro de los puntos de acceso a datos (DAOs)
    abstract fun productoDao(): ProductoDao
    abstract fun embarqueDao(): EmbarqueDao
    abstract fun proveedorDao(): ProveedorDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "inventario_database"
                )
                    /* fallbackToDestructiveMigration:
                       Borra y recrea la base de datos si cambias el esquema (versión).
                       Útil durante el desarrollo para evitar errores de migración.
                    */
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}