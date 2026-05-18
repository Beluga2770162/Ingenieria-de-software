package com.example.appinventario.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos_locales")
data class ProductoEntity(
    @PrimaryKey val sku: String, // ID único del producto [cite: 1003]
    val nombre: String,
    val stockActual: Int,
    val precioVenta: Double,
    val ubicacion: String? // Ej: Pasillo 3 [cite: 1011]
)

