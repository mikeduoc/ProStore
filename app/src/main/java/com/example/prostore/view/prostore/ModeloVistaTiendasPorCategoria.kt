package com.example.prostore.view.prostore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prostore.data.model.Category
import com.example.prostore.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ModeloVistaTiendasPorCategoria(
    private val repositorio: StoreRepository = StoreRepository
) : ViewModel() {

    private val _estadoUI = MutableStateFlow(EstadoUITiendasPorCategoria())
    val estadoUI: StateFlow<EstadoUITiendasPorCategoria> = _estadoUI.asStateFlow()

    fun cargarTiendasPorCategoria(categoria: Category) {
        viewModelScope.launch {
            repositorio.getStoresByCategory(categoria).collect { tiendas ->
                _estadoUI.value = _estadoUI.value.copy(
                    tiendas = tiendas,
                    estaCargando = false
                )
            }
        }
    }

    fun alternarFavorito(idTienda: String) {
        repositorio.toggleFavorite(idTienda)
    }
}

data class EstadoUITiendasPorCategoria(
    val tiendas: List<com.example.prostore.data.model.Store> = emptyList(),
    val estaCargando: Boolean = true,
    val mensajeError: String? = null
)