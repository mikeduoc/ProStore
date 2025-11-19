package com.example.prostore.view.prostore

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.prostore.data.model.Category
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBar
import com.example.prostore.view.core.navegation.Categories
import com.example.prostore.view.core.navegation.StoresByCategory
import androidx.compose.material.icons.filled.Settings

@Composable
fun PantallaInicioProStore(
    controladorNavegacion: NavController,
    modeloVista: ModeloVistaInicioProStore = viewModel()
) {
    val estadoUI by modeloVista.estadoUI.collectAsStateWithLifecycle()
    val categorias = Category.values().toList()


    Scaffold(
        bottomBar = {
            BarraNavegacionInferior(
                controladorNavegacion = controladorNavegacion,
                rutaActual = "home"
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "ProStore",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Tiendas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(categorias) { categoria ->
                    TarjetaCategoria(
                        categoria = categoria,
                        alHacerClic = {
                            controladorNavegacion.navigate(StoresByCategory(categoria.name))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TarjetaCategoria(
    categoria: Category,
    alHacerClic: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = alHacerClic),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = when (categoria) {
                        Category.SUPERMERCADO -> Icons.Default.ShoppingCart
                        Category.FARMACIA -> Icons.Default.LocalPharmacy
                        Category.MULTI_TIENDA -> Icons.Default.Storefront
                        Category.COMIDA -> Icons.Default.Fastfood
                        Category.BANCO -> Icons.Default.AccountBalance
                    },
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = categoria.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun BarraNavegacionInferior(
    controladorNavegacion: NavController,
    rutaActual: String
) {
    val destinoActual = controladorNavegacion.currentDestination?.route

    fun estaSeleccionado(ruta: String): Boolean {
        return when {
            ruta == "home" -> destinoActual == "Home" || rutaActual == "home"
            ruta == "categories" -> destinoActual == "Categories" || rutaActual == "categories" || destinoActual?.contains("StoresByCategory") == true
            ruta == "favorites" -> destinoActual == "Favorites" || rutaActual == "favorites"
            else -> false
        }
    }

    NavigationBar {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Store, contentDescription = "Tiendas") },
            label = { Text("Tiendas") },
            selected = estaSeleccionado("home"),
            onClick = {
                controladorNavegacion.navigate(com.example.prostore.view.core.navegation.Home) {
                    popUpTo(com.example.prostore.view.core.navegation.Home) {
                        inclusive = true
                    }
                }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = "Categorías") },
            label = { Text("Categorías") },
            selected = estaSeleccionado("categories"),
            onClick = {
                controladorNavegacion.navigate(Categories) {
                    popUpTo(com.example.prostore.view.core.navegation.Home) {
                        inclusive = false
                    }
                }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
            label = { Text("Favoritos") },
            selected = estaSeleccionado("favorites"),
            onClick = {
                controladorNavegacion.navigate(com.example.prostore.view.core.navegation.Favorites) {
                    popUpTo(com.example.prostore.view.core.navegation.Home) {
                        inclusive = false
                    }
                }
            }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Settings, contentDescription = "Ajustes") },
            label = { Text("Ajustes") },
            selected = estaSeleccionado("ajustes"),
            onClick = {
                controladorNavegacion.navigate(com.example.prostore.view.core.navegation.Ajustes) {
                    popUpTo(com.example.prostore.view.core.navegation.Home) {
                        inclusive = false
                    }
                }
            }
        )
    }
}