package com.example.appinventario.data.repository

import com.example.appinventario.data.local.dao.ProductoDao
import com.example.appinventario.data.local.entity.ProductoEntity
import com.example.appinventario.data.remote.ApiService

class ProductoRepository(
    private val productoDao: ProductoDao,
    private val apiService: ApiService
) {
    // --- Lógica de Red (Sincronización) ---
    suspend fun sincronizarConServidor(): Result<Unit> {
        return try {
            val productosRemotos = apiService.obtenerProductosServidor()
            productoDao.insertarProductos(productosRemotos)
            Result.success(Unit)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

    // --- ESTAS SON LAS FUNCIONES QUE TE FALTAN (Los puentes al DAO) ---

    // Obtiene todos los productos de la DB local para la lista
    suspend fun obtenerTodos(): List<ProductoEntity> {
        return productoDao.obtenerTodos()
    }

    // Busca un producto específico por su código SKU
    suspend fun buscarPorSku(sku: String): ProductoEntity? {
        return productoDao.buscarPorSku(sku)
    }

    // Permite insertar productos manualmente (útil para pruebas)
    suspend fun insertarProductos(productos: List<ProductoEntity>) {
        productoDao.insertarProductos(productos)
    }
}