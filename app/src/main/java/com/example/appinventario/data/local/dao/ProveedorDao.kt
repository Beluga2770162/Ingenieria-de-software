package com.example.appinventario.data.local.dao

import androidx.room.*
import com.example.appinventario.data.local.entity.ProveedorEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProveedorDao {

    // Obtener todos los proveedores ordenados por nombre
    @Query("SELECT * FROM proveedores ORDER BY nombre ASC")
    fun obtenerTodos(): Flow<List<ProveedorEntity>>

    // Buscar un proveedor específico por su ID
    @Query("SELECT * FROM proveedores WHERE idProveedor = :id")
    suspend fun obtenerPorId(id: Int): ProveedorEntity?

    // Insertar un nuevo proveedor
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(proveedor: ProveedorEntity)

    // Eliminar un proveedor (Cuidado: por el CASCADE, esto borraría sus embarques)
    @Delete
    suspend fun eliminar(proveedor: ProveedorEntity)
}
