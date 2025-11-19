package com.example.prostore.view.core.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.prostore.view.prostore.PantallaAjustes
import com.example.prostore.view.prostore.PantallaInicioProStore
import com.example.prostore.view.prostore.PantallaCategorias
import com.example.prostore.view.prostore.PantallaTiendasPorCategoria
import com.example.prostore.view.prostore.PantallaDetalleTienda
import com.example.prostore.view.prostore.PantallaFavoritos
import com.example.prostore.view.prostore.PantallaRegistro
import com.example.prostore.view.prostore.PantallaLogin

@Composable
fun NavigationWrapper(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Login){
        composable<Login> {
            PantallaLogin(navController = navController)
        }
        composable<Registro> {
            PantallaRegistro(navController = navController)
        }
        composable<Home> {
            PantallaInicioProStore(controladorNavegacion = navController)
        }
        composable<Categories> {
            PantallaCategorias(controladorNavegacion = navController)
        }
        composable<StoresByCategory> { backStackEntry ->
            val ruta = backStackEntry.toRoute<StoresByCategory>()
            PantallaTiendasPorCategoria(
                nombreCategoria = ruta.category,
                controladorNavegacion = navController
            )
        }
        composable<StoreDetail> { backStackEntry ->
            val ruta = backStackEntry.toRoute<StoreDetail>()
            PantallaDetalleTienda(
                idTienda = ruta.storeId,
                controladorNavegacion = navController
            )
        }


        composable<Favorites> {
            PantallaFavoritos(controladorNavegacion = navController)
        }
        composable<Ajustes> {
            PantallaAjustes(controladorNavegacion = navController)
        }

    }
}
