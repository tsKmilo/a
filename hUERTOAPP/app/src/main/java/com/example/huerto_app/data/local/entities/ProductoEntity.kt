package com.example.huerto_app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.huerto_app.domain.model.Producto

@Entity(tableName = "productos")
data class ProductoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: String,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val imagenUrl: String,
    val categoria: String,
    val unidad: String,
    val stock: Int
)

/**
 * Convierte la entidad de base de datos al modelo del dominio
 */
fun ProductoEntity.toProducto() = Producto(
    id = id,
    nombre = nombre,
    descripcion = descripcion,
    precio = precio,
    imagenUrl = imagenUrl,
    categoria = categoria,
    unidad = unidad,
    stock = stock
)

/**
 * Convierte el modelo del dominio a entidad de base de datos
 */
fun Producto.toEntity() = ProductoEntity(
    id = id,
    nombre = nombre,
    descripcion = descripcion,
    precio = precio,
    imagenUrl = imagenUrl,
    categoria = categoria,
    unidad = unidad,
    stock = stock
)
