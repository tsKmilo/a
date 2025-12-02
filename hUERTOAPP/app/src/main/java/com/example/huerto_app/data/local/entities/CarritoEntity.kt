package com.example.huerto_app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.huerto_app.domain.model.Producto
import kotlin.Int

@Entity(tableName = "carrito")
data class CarritoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val productoId: String,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val imagenUrl: String,
    val categoria: String,
    val stock: Int,
    val cantidad: Int = 1,
    val unidad: String
)

/**
 * Extension function para convertir Entity a Producto
 */
fun CarritoEntity.toDomain(): Producto {
    return Producto(
        id = productoId,
        nombre = nombre,
        descripcion = descripcion,
        precio = precio,
        unidad = unidad,
        imagenUrl = imagenUrl,
        categoria = categoria,
        stock = stock
    )
}
