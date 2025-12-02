package com.example.huerto_app.data.remote.api


import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.Body
import retrofit2.http.Path
import com.example.huerto_app.data.remote.dto.ProductoDto

interface HuertoApiService {

    // GET: Obtener todos los productos
    // Endpoint sugerido: "productos" o "products"
    @GET("productos")
    suspend fun obtenerProductos(): Response<List<ProductoDto>>

    // GET: Obtener un solo producto por ID
    // La parte {id} se reemplaza con el valor del parámetro @Path
    @GET("productos/{id}")
    suspend fun obtenerProductoPorId(@Path("id") id: Int): Response<ProductoDto>

    // POST: Crear un nuevo producto
    // @Body envía el objeto como JSON
    @POST("productos")
    suspend fun agregarProducto(@Body producto: ProductoDto): Response<ProductoDto>

    // PUT: Actualizar un producto completo
    @PUT("productos/{id}")
    suspend fun modificarProducto(@Path("id") id: Int, @Body producto: ProductoDto): Response<ProductoDto>

    // DELETE: Borrar un producto
    @DELETE("productos/{id}")
    suspend fun borrarProducto(@Path("id") id: Int): Response<Unit>
}
