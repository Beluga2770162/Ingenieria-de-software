package com.example.appinventario.data.repository

import com.example.appinventario.data.local.dao.EmbarqueDao
import com.example.appinventario.data.local.entity.EmbarqueEntity
import com.example.appinventario.data.local.entity.EmbarqueProductoCrossRef
import com.example.appinventario.data.local.model.EmbarqueConProductos
import kotlinx.coroutines.flow.Flow

class EmbarqueRepository(private val embarqueDao: EmbarqueDao) {

    val todosLosEmbarques: Flow<List<EmbarqueEntity>> = embarqueDao.obtenerTodosLosEmbarques()

    // Lógica para registrar un embarque completo (Transacción)
    suspend fun registrarRecepcion(embarque: EmbarqueEntity, productos: List<EmbarqueProductoCrossRef>) {
        val idGenerado = embarqueDao.insertarEmbarque(embarque)

        // Asignamos el ID del embarque recién creado a cada producto de la lista
        val productosConId = productos.map { it.copy(idEmbarque = idGenerado.toInt()) }

        embarqueDao.insertarProductosAEmbarque(productosConId)
    }

    fun obtenerDetalle(id: Int): Flow<EmbarqueConProductos> = embarqueDao.obtenerDetalleEmbarque(id)
}
