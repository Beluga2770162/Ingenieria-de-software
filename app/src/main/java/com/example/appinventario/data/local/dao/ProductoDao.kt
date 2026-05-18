package com.example.appinventario.data.local.dao

import androidx.room.*
import com.example.appinventario.data.local.entity.ProductoEntity

@Dao
interface ProductoDao {
    // Busca productos por SKU para el escáner láser [cite: 1016, 1076]
    @Query("SELECT * FROM productos_locales WHERE sku = :sku LIMIT 1")
    suspend fun buscarPorSku(sku: String): ProductoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProductos(productos: List<ProductoEntity>)

    @Query("SELECT * FROM productos_locales")
    suspend fun obtenerTodos(): List<ProductoEntity>
}