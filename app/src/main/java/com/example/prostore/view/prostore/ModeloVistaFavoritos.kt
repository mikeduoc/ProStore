package com.example.prostore.view.prostore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prostore.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ModeloVistaFavoritos(
    private val repositorio: StoreRepository = StoreRepository
) : ViewModel() {

    private val _estadoUI = MutableStateFlow(EstadoUIFavoritos())
    val estadoUI: StateFlow<EstadoUIFavoritos> = _estadoUI.asStateFlow()

    init {
        cargarFavoritos()
    }

    private fun cargarFavoritos() {
        viewModelScope.launch {
            repositorio.getFavoriteStores().collect { tiendas ->
                _estadoUI.value = _estadoUI.value.copy(
                    tiendasFavoritas = tiendas,
                    estaCargando = false
                )
            }
        }
    }

    fun alternarFavorito(idTienda: String) {
        repositorio.toggleFavorite(idTienda)
    }
}

data class EstadoUIFavoritos(
    val tiendasFavoritas: List<com.example.prostore.data.model.Store> = emptyList(),
    val estaCargando: Boolean = true,
    val mensajeError: String? = null
)