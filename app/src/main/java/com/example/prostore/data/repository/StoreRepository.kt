package com.example.prostore.data.repository

import com.example.prostore.data.model.Category
import com.example.prostore.data.model.Store
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import com.example.prostore.R

object StoreRepository {

    private val _stores = MutableStateFlow(getAllStores())
    val stores: Flow<List<Store>> = _stores.asStateFlow()

    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: Flow<Set<String>> = _favorites.asStateFlow()

    fun getAllStores(): List<Store> {
        return listOf(
            Store(
                id = "express_lider",
                name = "Express Lider",
                category = Category.SUPERMERCADO,
                imageResId = R.drawable.express_lider,
                location = "Espacio urbano",
                openingHours = "08:00 - 22:00",
                description = "Supermercado Express Lider, tu tienda de conveniencia para compras rápidas y productos frescos.",
                contact = "+56 9 1234 5678",
                isFavorite = false
            ),
            Store(
                id = "santa_isabel",
                name = "Santa Isabel",
                category = Category.SUPERMERCADO,
                imageResId = R.drawable.santa_isabel,
                location = "Nivel 1",
                openingHours = "09:00 - 21:00",
                description = "Supermercado Santa Isabel con amplia variedad de productos alimenticios y del hogar.",
                contact = "+56 9 2345 6789",
                isFavorite = false
            ),
            Store(
                id = "alvi",
                name = "Alvi",
                category = Category.SUPERMERCADO,
                location = "Nivel 1",
                imageResId = R.drawable.alvi,
                openingHours = "08:30 - 21:30",
                description = "Supermercado Alvi, ofreciendo productos de calidad y precios competitivos.",
                contact = "+56 9 3456 7890",
                isFavorite = false
            ),

            Store(
                id = "ahumada",
                name = "Ahumada",
                category = Category.FARMACIA,
                imageResId = R.drawable.ahumada,
                location = "Espacio urbano",
                openingHours = "09:00 - 22:00",
                description = "Farmacia Ahumada, tu salud es nuestra prioridad. Medicamentos y productos de cuidado personal.",
                contact = "+56 9 4567 8901",
                isFavorite = false
            ),
            Store(
                id = "cruz_verde_1",
                name = "Cruz Verde",
                category = Category.FARMACIA,
                imageResId = R.drawable.cruz_verde_1,
                location = "Nivel 2",
                openingHours = "09:00 - 21:00",
                description = "Farmacia Cruz Verde, atención farmacéutica profesional y productos de salud.",
                contact = "+56 9 5678 9012",
                isFavorite = false
            ),
            Store(
                id = "cruz_verde_2",
                name = "Cruz Verde",
                category = Category.FARMACIA,
                imageResId = R.drawable.cruz_verde_2,
                location = "Nivel 1",
                openingHours = "09:00 - 21:00",
                description = "Farmacia Cruz Verde, atención farmacéutica profesional y productos de salud.",
                contact = "+56 9 5678 9013",
                isFavorite = false
            ),
            Store(
                id = "cruz_verde_3",
                name = "Cruz Verde",
                category = Category.FARMACIA,
                imageResId = R.drawable.cruz_verde_3,
                location = "Nivel 3",
                openingHours = "09:00 - 21:00",
                description = "Farmacia Cruz Verde, atención farmacéutica profesional y productos de salud.",
                contact = "+56 9 5678 9014",
                isFavorite = false
            ),
            Store(
                id = "salcobrand",
                name = "Salcobrand",
                category = Category.FARMACIA,
                imageResId = R.drawable.salcobrand,
                location = "Nivel 2",
                openingHours = "09:00 - 21:00",
                description = "Farmacia Salcobrand, comprometidos con tu bienestar y salud.",
                contact = "+56 9 6789 0123",
                isFavorite = false
            ),
            Store(
                id = "dr_simi_1",
                name = "Dr. Simi",
                category = Category.FARMACIA,
                location = "Nivel 1",
                openingHours = "09:00 - 22:00",
                imageResId = R.drawable.dr_simi_1,
                description = "Farmacia Dr. Simi, medicamentos a precios justos y atención de calidad.",
                contact = "+56 9 7890 1234",
                isFavorite = false
            ),
            Store(
                id = "dr_simi_2",
                name = "Dr. Simi",
                category = Category.FARMACIA,
                imageResId = R.drawable.dr_simi_2,
                location = "Nivel 2",
                openingHours = "09:00 - 22:00",
                description = "Farmacia Dr. Simi, medicamentos a precios justos y atención de calidad.",
                contact = "+56 9 7890 1235",
                isFavorite = false
            ),

            Store(
                id = "tricot",
                name = "Tricot",
                category = Category.MULTI_TIENDA,
                imageResId = R.drawable.tricot,
                location = "Nivel 2",
                openingHours = "10:00 - 21:00",
                description = "Tricot, tienda por departamentos con moda, hogar, tecnología y más.",
                contact = "+56 9 8901 2345",
                isFavorite = false
            ),
            Store(
                id = "hites",
                name = "Hites",
                category = Category.MULTI_TIENDA,
                imageResId = R.drawable.hites,
                location = "Nivel 2 y 3",
                openingHours = "10:00 - 21:00",
                description = "Hites, todo lo que necesitas en un solo lugar. Moda, tecnología, hogar y más.",
                contact = "+56 9 9012 3456",
                isFavorite = false
            ),
            Store(
                id = "sybilla",
                name = "Sybilla",
                category = Category.MULTI_TIENDA,
                imageResId = R.drawable.sybilla,
                location = "Nivel 2 y 3",
                openingHours = "10:00 - 21:00",
                description = "Sybilla, tienda por departamentos con las mejores marcas y productos.",
                contact = "+56 9 0123 4567",
                isFavorite = false
            ),
            Store(
                id = "la_polar",
                name = "La Polar",
                category = Category.MULTI_TIENDA,
                imageResId = R.drawable.la_polar,
                location = "Nivel 2",
                openingHours = "10:00 - 21:00",
                description = "La Polar, moda, hogar y tecnología para toda la familia.",
                contact = "+56 9 1234 5679",
                isFavorite = false
            ),

            Store(
                id = "buffalo_waffles",
                name = "Buffalo Waffles",
                category = Category.COMIDA,
                imageResId = R.drawable.buffalo_waffles,
                location = "Espacio urbano",
                openingHours = "10:00 - 22:00",
                description = "Buffalo Waffles, los mejores waffles dulces y salados para disfrutar en cualquier momento.",
                contact = "+56 9 2345 6780",
                isFavorite = false
            ),
            Store(
                id = "doggis",
                name = "Doggis",
                category = Category.COMIDA,
                imageResId = R.drawable.doggis,
                location = "Espacio urbano",
                openingHours = "11:00 - 23:00",
                description = "Doggis, hot dogs y completos con los mejores ingredientes y salsas.",
                contact = "+56 9 3456 7891",
                isFavorite = false
            ),
            Store(
                id = "tarragona",
                name = "Tarragona",
                category = Category.COMIDA,
                imageResId = R.drawable.tarragona,
                location = "Espacio urbano",
                openingHours = "12:00 - 24:00",
                description = "Tarragona, restaurante con comida española y mediterránea de alta calidad.",
                contact = "+56 9 4567 8902",
                isFavorite = false
            ),
            Store(
                id = "wendys",
                name = "Wendy's",
                category = Category.COMIDA,
                imageResId = R.drawable.wendys,
                location = "Espacio urbano",
                openingHours = "10:00 - 23:00",
                description = "Wendy's, hamburguesas frescas y deliciosas con ingredientes de calidad.",
                contact = "+56 9 5678 9015",
                isFavorite = false
            ),
            Store(
                id = "buffalo_beef",
                name = "Buffalo Beef",
                category = Category.COMIDA,
                imageResId = R.drawable.buffalo_beef,
                location = "Espacio urbano",
                openingHours = "12:00 - 23:00",
                description = "Buffalo Beef, especialistas en carnes y hamburguesas gourmet.",
                contact = "+56 9 6789 0124",
                isFavorite = false
            ),
            Store(
                id = "kfc",
                name = "KFC",
                category = Category.COMIDA,
                imageResId = R.drawable.kfc,
                location = "Patio de comidas",
                openingHours = "11:00 - 22:00",
                description = "KFC, el mejor pollo frito del mundo con nuestra receta secreta de 11 hierbas y especias.",
                contact = "+56 9 8901 2346",
                isFavorite = false
            ),
            Store(
                id = "mcdonalds",
                name = "McDonald's",
                category = Category.COMIDA,
                imageResId = R.drawable.mcdonald,
                location = "Patio de comidas",
                openingHours = "08:00 - 24:00",
                description = "McDonald's, hamburguesas, papas fritas y más. Comida rápida de calidad.",
                contact = "+56 9 9012 3457",
                isFavorite = false
            ),
            Store(
                id = "subway",
                name = "Subway",
                category = Category.COMIDA,
                imageResId = R.drawable.subway,
                location = "Patio de comidas",
                openingHours = "09:00 - 22:00",
                description = "Subway, sándwiches frescos y personalizados con ingredientes de calidad.",
                contact = "+56 9 1234 5680",
                isFavorite = false
            ),
            Store(
                id = "burger_king",
                name = "Burger King",
                category = Category.COMIDA,
                imageResId = R.drawable.burger_king,
                location = "Patio de comidas",
                openingHours = "10:00 - 23:00",
                description = "Burger King, flame-grilled burgers y papas fritas crujientes.",
                contact = "+56 9 2345 6790",
                isFavorite = false
            ),

            Store(
                id = "banco_chile",
                name = "Banco de Chile",
                category = Category.BANCO,
                imageResId = R.drawable.banco_chile,
                location = "Nivel 1",
                openingHours = "09:00 - 14:00 (Lun-Vie)",
                description = "Banco de Chile, servicios bancarios completos y atención personalizada.",
                contact = "600 637 3737",
                isFavorite = false
            ),
            Store(
                id = "banco_santander",
                name = "Banco Santander",
                category = Category.BANCO,
                imageResId = R.drawable.santander,
                location = "Nivel 1",
                openingHours = "09:00 - 14:00 (Lun-Vie)",
                description = "Banco Santander, soluciones financieras para personas y empresas.",
                contact = "600 320 3000",
                isFavorite = false
            ),
            Store(
                id = "banco_estado",
                name = "Banco Estado",
                category = Category.BANCO,
                imageResId = R.drawable.banco_estado,
                location = "Nivel 1",
                openingHours = "09:00 - 14:00 (Lun-Vie)",
                description = "Banco Estado, el banco de todos los chilenos con servicios accesibles.",
                contact = "600 200 0100",
                isFavorite = false
            ),
            Store(
                id = "banco_bci",
                name = "Banco BCI",
                category = Category.BANCO,
                imageResId = R.drawable.banco_bci,
                location = "Nivel 1",
                openingHours = "09:00 - 14:00 (Lun-Vie)",
                description = "Banco BCI, innovación y tecnología al servicio de nuestros clientes.",
                contact = "600 400 4000",
                isFavorite = false
            ),
            Store(
                id = "scotiabank",
                name = "Scotiabank",
                category = Category.BANCO,
                imageResId = R.drawable.banco_scotiabank,
                location = "Nivel 1",
                openingHours = "09:00 - 14:00 (Lun-Vie)",
                description = "Scotiabank, servicios bancarios internacionales y locales.",
                contact = "600 300 3000",
                isFavorite = false
            ),
            Store(
                id = "servipag",
                name = "Servipag",
                category = Category.BANCO,
                imageResId = R.drawable.servipag,
                location = "Nivel 1",
                openingHours = "09:00 - 18:00",
                description = "Servipag, pagos de servicios, giros y servicios financieros.",
                contact = "600 400 0400",
                isFavorite = false
            )
        )
    }

    fun getStoresByCategory(category: Category): Flow<List<Store>> {
        return stores.map { storeList ->
            storeList.filter { it.category == category }
        }
    }

    fun getStoreById(id: String): Store? {
        val store = _stores.value.find { it.id == id }
        return store?.copy(isFavorite = _favorites.value.contains(id))
    }

    fun toggleFavorite(storeId: String) {
        val currentFavorites = _favorites.value.toMutableSet()
        if (currentFavorites.contains(storeId)) {
            currentFavorites.remove(storeId)
        } else {
            currentFavorites.add(storeId)
        }
        _favorites.value = currentFavorites

        _stores.value = _stores.value.map { store ->
            if (store.id == storeId) {
                store.copy(isFavorite = !store.isFavorite)
            } else {
                store
            }
        }
    }

    fun getFavoriteStores(): Flow<List<Store>> {
        return stores.map { storeList ->
            storeList.filter { _favorites.value.contains(it.id) }
        }
    }

    fun isFavorite(storeId: String): Boolean {
        return _favorites.value.contains(storeId)
    }
}