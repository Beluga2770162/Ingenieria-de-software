package com.example.appinventario.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appinventario.data.local.entity.ProductoEntity
import com.example.appinventario.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {

    // Estado: Lista completa de productos (Observa Room en tiempo real)
    private val _productos = MutableStateFlow<List<ProductoEntity>>(emptyList())
    val productos: StateFlow<List<ProductoEntity>> = _productos.asStateFlow()

    // Estado: Último producto escaneado/buscado
    private val _productoEscaneado = MutableStateFlow<ProductoEntity?>(null)
    val productoEscaneado: StateFlow<ProductoEntity?> = _productoEscaneado.asStateFlow()

    // Estado: Indica si hay una sincronización en curso
    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    // Estado: Mensajes de error para la UI (Servidor caído, fallos de red)
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    init {
        // Al iniciar, cargamos los datos que ya tenemos en local
        cargarProductosLocales()
    }

    private fun cargarProductosLocales() {
        viewModelScope.launch {
            // Aquí podrías implementar un Flow en el DAO para que sea automático,
            // por ahora lo pedimos manualmente al iniciar.
            _productos.value = repository.obtenerTodos()
        }
    }

    // Busca un producto por su SKU (Meta Informativa 1.1)
    fun buscarPorSku(sku: String) {
        viewModelScope.launch {
            val resultado = repository.buscarPorSku(sku)
            _productoEscaneado.value = resultado
        }
    }

    // Lógica de Sincronización Manual y Manejo de Errores (Resiliencia GEDS)
    fun sincronizarManual() {
        viewModelScope.launch {
            _isSyncing.value = true
            _errorMessage.value = null // Limpiamos errores previos

            val result = repository.sincronizarConServidor()

            result.onSuccess {
                // Si la sincronización fue exitosa, refrescamos la lista local
                cargarProductosLocales()
            }

            result.onFailure {
                // Si el servidor está caído o no hay red, notificamos a la UI
                _errorMessage.value = "Servidor no disponible. Trabajando con datos locales."
            }

            _isSyncing.value = false
        }
    }

    // Limpia el mensaje de error después de mostrarlo en el Snackbar
    fun clearErrorMessage() {
        _errorMessage.value = null
    }
}