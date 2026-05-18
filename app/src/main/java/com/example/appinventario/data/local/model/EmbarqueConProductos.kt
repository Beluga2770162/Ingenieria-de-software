package com.example.appinventario.data.local.model

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import com.example.appinventario.data.local.entity.EmbarqueEntity
import com.example.appinventario.data.local.entity.EmbarqueProductoCrossRef
import com.example.appinventario.data.local.entity.ProductoEntity

data class EmbarqueConProductos(
    @Embedded val embarque: EmbarqueEntity,
    @Relation(
        parentColumn = "idEmbarque", // Llave en EmbarqueEntity
        entityColumn = "sku",        // ¡Tu llave primaria real en ProductoEntity!
        associateBy = Junction(
            value = EmbarqueProductoCrossRef::class,
            parentColumn = "idEmbarque",
            entityColumn = "sku"     // Columna correspondiente en la tabla de cruce
        )
    )
    val productos: List<ProductoEntity>
)