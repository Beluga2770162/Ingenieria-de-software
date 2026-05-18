package com.example.appinventario.data.repository

import com.example.appinventario.data.local.dao.ProveedorDao
import com.example.appinventario.data.local.entity.ProveedorEntity
import kotlinx.coroutines.flow.Flow

class ProveedorRepository(private val proveedorDao: ProveedorDao) {
    val todosLosProveedores: Flow<List<ProveedorEntity>> = proveedorDao.obtenerTodos()

    suspend fun insertar(proveedor: ProveedorEntity) {
        proveedorDao.insertar(proveedor)
    }
}
