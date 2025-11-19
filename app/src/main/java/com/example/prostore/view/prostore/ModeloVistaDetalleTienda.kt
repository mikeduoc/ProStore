package com.example.prostore.view.prostore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prostore.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ModeloVistaDetalleTienda(
    private val repositorio: StoreRepository = StoreRepository
) : ViewModel() {

    private val _estadoUI = MutableStateFlow(EstadoUIDetalleTienda())
    val estadoUI: StateFlow<EstadoUIDetalleTienda> = _estadoUI.asStateFlow()

    fun cargarTienda(idTienda: String) {
        viewModelScope.launch {
            val tienda = repositorio.getStoreById(idTienda)
            if (tienda != null) {
                val esFavorito = repositorio.isFavorite(idTienda)
                _estadoUI.value = _estadoUI.value.copy(
                    tienda = tienda.copy(isFavorite = esFavorito),
                    estaCargando = false
                )
            } else {
                _estadoUI.value = _estadoUI.value.copy(
                    estaCargando = false,
                    mensajeError = "Tienda no encontrada"
                )
            }
        }
    }

    fun alternarFavorito(idTienda: String) {
        repositorio.toggleFavorite(idTienda)
        _estadoUI.value.tienda?.let { tienda ->
            _estadoUI.value = _estadoUI.value.copy(
                tienda = tienda.copy(isFavorite = !tienda.isFavorite)
            )
        }
    }
}

data class EstadoUIDetalleTienda(
    val tienda: com.example.prostore.data.model.Store? = null,
    val estaCargando: Boolean = true,
    val mensajeError: String? = null
)