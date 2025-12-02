package com.example.huerto_app.presentation.ui.state

import com.example.huerto_app.domain.model.Producto

data class ProductoUiState(
    val cargar: Boolean = false,
    val productos: List<Producto> = emptyList(),
    val error: String? = null
) {
    // Helper: verifica si hay productos
    val hayProductos: Boolean
        get() = productos.isNotEmpty()
}
