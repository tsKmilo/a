package com.example.huerto_app.data.remote.dto

import com.example.huerto_app.domain.model.Producto
import com.google.gson.annotations.SerializedName

data class ProductoDto(

    @field:SerializedName("id")
    public final val identificador: Int,

    @SerializedName("nombre")
    val nombre: String,

    @SerializedName("descripcion")
    val descripcion: String,

    @SerializedName("precio")
    val precio: Int,

    @SerializedName("imagenUrl")
    val imagenUrl: String,

    @SerializedName("categoria")
    val categoria: String,

    @SerializedName("unidad")
    val unidad: String,

    @SerializedName("stock")
    val stock: Int
)


fun ProductoDto.aModelo(): Producto {
    return Producto(
        id = this.identificador.toString(),
        nombre = this.nombre,
        descripcion = this.descripcion,
        precio = this.precio,
        imagenUrl = this.imagenUrl,
        categoria = this.categoria,
        unidad = this.unidad,
        stock = this.stock

    )
}

fun ProductoDto.aModeloConStock(stockDisponible: Int): Producto {
    return Producto(
        id = this.identificador.toString(),
        nombre = this.nombre,
        descripcion = this.descripcion,
        precio = this.precio,
        imagenUrl = this.imagenUrl,
        categoria = this.categoria,
        unidad = this.unidad,
        stock = this.stock
    )
}
