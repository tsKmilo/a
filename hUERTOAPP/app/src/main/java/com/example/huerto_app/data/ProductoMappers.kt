package com.example.huerto_app.data

import com.example.huerto_app.data.local.entities.ProductoEntity
import com.example.huerto_app.data.remote.dto.ProductoDto
import com.example.huerto_app.domain.model.Producto

fun ProductoDto.aModelo(): Producto {
    return Producto(
        id = this.identificador.toString(),
        nombre = this.nombre,
        precio = this.precio,
        unidad = this.unidad,
        stock = this.stock,
        descripcion = this.descripcion,
        categoria = this.categoria,
        imagenUrl = this.imagenUrl,
    )
}

fun Producto.aDto(): ProductoDto {
    return ProductoDto(
        identificador = this.id.toInt(),
        nombre = this.nombre,
        precio = this.precio,
        unidad = this.unidad,
        stock = this.stock,
        descripcion = this.descripcion,
        categoria = this.categoria,
        imagenUrl = this.imagenUrl
    )
}

// SECCIÓN 2: BASE DE DATOS (ROOM) <-> APP

fun ProductoEntity.toProducto(): Producto {
    return Producto(
        id = this.id,
        nombre = this.nombre,
        precio = this.precio,
        unidad = this.unidad,
        stock = this.stock,
        descripcion = this.descripcion,
        categoria = this.categoria,
        imagenUrl = this.imagenUrl
    )
}


fun Producto.toEntity(): ProductoEntity {
    return ProductoEntity(
        id = this.id,
        nombre = this.nombre,
        precio = this.precio,
        unidad = this.unidad,
        stock = this.stock,
        descripcion = this.descripcion,
        categoria = this.categoria,
        imagenUrl = this.imagenUrl
    )
}