package com.example.appinventario.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appinventario.data.local.entity.ProveedorEntity
import com.example.appinventario.data.repository.ProveedorRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProveedorViewModel(private val repository: ProveedorRepository) : ViewModel() {

    val proveedores = repository.todosLosProveedores.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun agregarProveedor(nombre: String, contacto: String, telefono: String) {
        viewModelScope.launch {
            val nuevo = ProveedorEntity(nombre = nombre, contacto = contacto, telefono = telefono)
            repository.insertar(nuevo)
        }
    }
}
