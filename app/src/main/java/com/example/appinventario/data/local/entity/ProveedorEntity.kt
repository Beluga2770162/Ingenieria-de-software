package com.example.appinventario.data.local.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "proveedores")
data class ProveedorEntity(
    @PrimaryKey(autoGenerate = true) val idProveedor: Int = 0,
    val nombre: String,
    val contacto: String,
    val telefono: String
)