package com.example.huerto_app.domain.model

import androidx.compose.ui.graphics.drawscope.DrawScopeMarker
import com.google.gson.annotations.SerializedName

data class Producto(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val unidad: String,
    @SerializedName("imagenUrl")
    val imagenUrl: String,
    val categoria: String,
    val stock: Int
) {
    /**
     * Formatea el precio con separador de miles
     * Ejemplo: 25000.0 -> "$25.000"
     */
    fun precioFormateado(): String {
        val precioEntero = precio.toInt()
        return "$$${precioEntero.toString().reversed().chunked(3).joinToString(".").reversed()}"
    }

    /**
     * Verifica si hay stock disponible
     */
    val hayStock: Boolean
        get() = stock > 0
}
