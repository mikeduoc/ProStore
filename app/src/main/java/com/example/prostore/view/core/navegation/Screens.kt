package com.example.prostore.view.core.navegation

import kotlinx.serialization.Serializable

@Serializable
object Registro

@Serializable
object Login

@Serializable
object Home

@Serializable
object Categories

@Serializable
data class StoresByCategory(val category: String)

@Serializable
data class StoreDetail(val storeId: String)

@Serializable
object Favorites

@Serializable
object Ajustes
