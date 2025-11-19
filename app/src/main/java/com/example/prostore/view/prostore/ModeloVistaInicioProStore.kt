package com.example.prostore.view.prostore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prostore.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ModeloVistaInicioProStore(
    private val repositorio: StoreRepository = StoreRepository
) : ViewModel() {

    private val _estadoUI = MutableStateFlow(EstadoUIHome())
    val estadoUI: StateFlow<EstadoUIHome> = _estadoUI.asStateFlow()

    init {
        cargarTiendas()
    }

    private fun cargarTiendas() {
        viewModelScope.launch {
            repositorio.stores.collect { tiendas ->
                _estadoUI.value = _estadoUI.value.copy(
                    tiendas = tiendas,
                    estaCargando = false
                )
            }
        }
    }
}

data class EstadoUIHome(
    val tiendas: List<com.example.prostore.data.model.Store> = emptyList(),
    val estaCargando: Boolean = true,
    val mensajeError: String? = null
)