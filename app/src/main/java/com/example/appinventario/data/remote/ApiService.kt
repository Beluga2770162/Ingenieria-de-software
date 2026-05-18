package com.example.appinventario.data.remote

import com.example.appinventario.data.local.entity.ProductoEntity
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    // Obtiene la lista global de productos desde SQL Server
    @GET("productos")
    suspend fun obtenerProductosServidor(): List<ProductoEntity>

    // Envía una actualización de stock (Meta: Registrar entrada/salida)
    @POST("productos/actualizar")
    suspend fun sincronizarProducto(@Body producto: ProductoEntity): Response<Unit>
}