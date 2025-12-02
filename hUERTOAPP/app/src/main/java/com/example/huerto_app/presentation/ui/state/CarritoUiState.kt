package com.example.huerto_app.presentation.ui.state

import com.example.huerto_app.domain.model.Carrito
import com.example.huerto_app.domain.model.ItemCarrito

data class CarritoUiState(
    val items: List<ItemCarrito> = emptyList(),
    val estaCarando: Boolean = false
){
    // Calcula el carrito en base a los items
    val carrito: Carrito
        get() = Carrito(items)
}
