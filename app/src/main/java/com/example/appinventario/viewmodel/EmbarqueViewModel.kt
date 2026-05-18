package com.example.appinventario.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appinventario.data.local.entity.EmbarqueEntity
import com.example.appinventario.data.repository.EmbarqueRepository
import kotlinx.coroutines.flow.*

class EmbarqueViewModel(private val repository: EmbarqueRepository) : ViewModel() {

    // Lista de todos los embarques registrados
    val listaEmbarques: StateFlow<List<EmbarqueEntity>> = repository.todosLosEmbarques
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
