package com.example.appinventario.data.local.dao

import androidx.room.*
import com.example.appinventario.data.local.entity.EmbarqueEntity
import com.example.appinventario.data.local.entity.EmbarqueProductoCrossRef
import com.example.appinventario.data.local.model.EmbarqueConProductos
import kotlinx.coroutines.flow.Flow

@Dao
interface EmbarqueDao {

    // 1. Insertar el encabezado del embarque
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarEmbarque(embarque: EmbarqueEntity): Long

    // 2. Insertar la relación de productos (tabla de cruce)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProductosAEmbarque(items: List<EmbarqueProductoCrossRef>)

    // 3. Consultar un embarque con todos sus productos (Relación Muchos a Muchos)
    @Transaction
    @Query("SELECT * FROM embarques WHERE idEmbarque = :idEmbarque")
    fun obtenerDetalleEmbarque(idEmbarque: Int): Flow<EmbarqueConProductos>

    // 4. Listado general de embarques
    @Query("SELECT * FROM embarques ORDER BY fecha DESC")
    fun obtenerTodosLosEmbarques(): Flow<List<EmbarqueEntity>>
}