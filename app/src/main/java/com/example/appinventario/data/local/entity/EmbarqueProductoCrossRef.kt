package com.example.appinventario.data.local.entity

import androidx.room.Entity

@Entity(
    tableName = "embarque_producto_cross_ref",
    primaryKeys = ["idEmbarque", "sku"] // Cambiado a sku
)
data class EmbarqueProductoCrossRef(
    val idEmbarque: Int,
    val sku: String, // <--- Ahora es String para hacer match con ProductoEntity
    val cantidadRecibida: Int
)