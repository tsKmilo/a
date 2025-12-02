package com.example.huerto_app

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val uneMed: Int,
    val descripcion: String,
    val stock: Int,
    val categoria: String,
    val ImagenURL: String
)