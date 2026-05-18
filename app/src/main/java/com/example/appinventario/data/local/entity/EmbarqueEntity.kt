package com.example.appinventario.data.local.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "embarques",
    foreignKeys = [
        ForeignKey(
            entity = ProveedorEntity::class,
            parentColumns = ["idProveedor"], // <--- Verifica que en ProveedorEntity se llame así
            childColumns = ["idProveedorRef"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class EmbarqueEntity(
    @PrimaryKey(autoGenerate = true) val idEmbarque: Int = 0,
    val idProveedorRef: Int,
    val numeroGuia: String,
    val fecha: String,
    val estado: String
)