package com.example.prostore.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Store(
    val id: String,
    val name: String,
    val category: Category,
    val location: String,
    val openingHours: String,
    val description: String,
    val imageUrl: String? = null,
    val imageResId: Int,
    val contact: String,
    val isFavorite: Boolean = false
)

@Serializable
enum class Category(val displayName: String) {
    SUPERMERCADO("SUPERMERCADO"),
    FARMACIA("FARMACIA"),
    MULTI_TIENDA("MULTI TIENDA"),
    COMIDA("COMIDA"),
    BANCO("BANCO")
}