package com.example.huerto_app.data.repository

import android.util.Log
import com.example.huerto_app.data.aDto
import com.example.huerto_app.data.local.dao.ProductoDao
import com.example.huerto_app.data.local.entities.toEntity
import com.example.huerto_app.data.local.entities.toProducto
import com.example.huerto_app.data.remote.api.HuertoApiService
import com.example.huerto_app.data.remote.dto.aModelo
import com.example.huerto_app.domain.model.Producto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import java.net.UnknownHostException

class ProductoRepository(
    private val productoDao: ProductoDao,
    private val apiService: HuertoApiService
) : RepositoryProductos {

    companion object {
        private const val TAG = "ProductoRepository"
    }

    /**
     * Obtiene la lista de productos.
     * Estrategia: Network-First (Intenta API, si falla -> BD Local)
     */
    override fun obtenerProductos(): Flow<List<Producto>> = flow {
        try {
            Log.d(TAG, "Intentando obtener productos desde API REST...")
            val respuesta = apiService.obtenerProductos()

            if (respuesta.isSuccessful) {
                val cuerpoRespuesta = respuesta.body()
                if (cuerpoRespuesta != null) {
                    // 1. Convertimos los datos de la API al modelo de la App
                    val listaProductos = cuerpoRespuesta.map { it.aModelo() }

                    Log.d(TAG, "✓ Productos obtenidos de API exitosamente: ${listaProductos.size} items")

                    // 2. IMPORTANTE: Actualizamos la caché local para que el modo offline funcione en el futuro
                    insertarProductos(listaProductos)

                    // 3. Emitimos los datos frescos a la UI
                    emit(listaProductos)
                } else {
                    Log.w(TAG, "⚠ Respuesta HTTP exitosa pero cuerpo vacío")
                    throw IOException("Cuerpo de respuesta vacío") // Forzamos ir al catch
                }
            } else {
                Log.w(TAG, "⚠ Error HTTP ${respuesta.code()}: ${respuesta.message()}")
                throw IOException("Error HTTP ${respuesta.code()}") // Forzamos ir al catch
            }

        } catch (e: Exception) {
            // Manejo de errores y Log
            when (e) {
                is UnknownHostException -> Log.e(TAG, "✗ Sin conexión o host desconocido. Pasando a modo Offline.")
                is IOException -> Log.e(TAG, "✗ Error de red/API: ${e.message}. Pasando a modo Offline.")
                else -> Log.e(TAG, "✗ Error inesperado: ${e.message}. Pasando a modo Offline.")
            }

            Log.d(TAG, "Recuperando datos desde la base de datos local...")
            emitAll(usarDatosLocales())
        }
    }

    /**
     * Función auxiliar que retorna un Flow directo desde la BD (Room)
     */
    private fun usarDatosLocales(): Flow<List<Producto>> {
        return productoDao.obtenerTodosLosProductos().map { listaEntidades ->
            val productosLocales = listaEntidades.map { it.toProducto() }
            if (productosLocales.isEmpty()) {
                Log.w(TAG, "⚠ La base de datos local está vacía. No hay datos para mostrar.")
            } else {
                Log.d(TAG, "✓ Datos recuperados de caché local: ${productosLocales.size} items")
            }
            productosLocales
        }
    }

    override suspend fun obtenerProductoPorId(id: Int): Producto? {
        return try {
            Log.d(TAG, "Buscando producto ID: $id en API...")
            val respuesta = apiService.obtenerProductoPorId(id)

            if (respuesta.isSuccessful && respuesta.body() != null) {
                val producto = respuesta.body()!!.aModelo()
                Log.d(TAG, "✓ Producto encontrado en API")
                producto
            } else {
                Log.w(TAG, "⚠ No encontrado en API (HTTP ${respuesta.code()}), buscando localmente...")
                productoDao.obtenerProductoPorId(id)?.toProducto()
            }
        } catch (e: Exception) {
            Log.e(TAG, "✗ Error API (${e.message}), buscando localmente...")
            productoDao.obtenerProductoPorId(id)?.toProducto()
        }
    }

    override suspend fun insertarProductos(productos: List<Producto>) {
        val entidades = productos.map { it.toEntity() }
        productoDao.insertarProductos(entidades)
        Log.d(TAG, "✓ Sincronización: ${productos.size} productos guardados en caché local")
    }

    override suspend fun insertarProducto(producto: Producto): Long {
        return try {
            Log.d(TAG, "Subiendo producto: ${producto.nombre} a la API...")
            val respuesta = apiService.agregarProducto(producto.aDto())

            if (respuesta.isSuccessful) {
                Log.d(TAG, "✓ Creado en API. Guardando localmente...")
                productoDao.insertarProducto(producto.toEntity())
            } else {
                Log.w(TAG, "⚠ Falló API (HTTP ${respuesta.code()}). Guardando solo localmente (cola pendiente).")
                productoDao.insertarProducto(producto.toEntity())
            }
        } catch (e: Exception) {
            Log.e(TAG, "✗ Error de red. Guardando offline: ${e.message}")
            productoDao.insertarProducto(producto.toEntity())
        }
    }

    override suspend fun actualizarProducto(producto: Producto) {
        try {
            // Intentar actualizar nube
            val respuesta = apiService.modificarProducto(producto.id, producto.aDto())
            if (respuesta.isSuccessful) Log.d(TAG, "✓ Actualizado en API")
            else Log.w(TAG, "⚠ Error API al actualizar")
        } catch (e: Exception) {
            Log.e(TAG, "✗ Error red al actualizar: ${e.message}")
        } finally {
            // Siempre actualizar local
            productoDao.actualizarProducto(producto.toEntity())
            Log.d(TAG, "✓ Actualizado en local")
        }
    }

    override suspend fun eliminarProducto(producto: Producto) {
        try {
            val respuesta = apiService.borrarProducto(producto.id.toInt())
            if (respuesta.isSuccessful) Log.d(TAG, "✓ Eliminado de API")
            else Log.w(TAG, "⚠ Error API al eliminar")
        } catch (e: Exception) {
            Log.e(TAG, "✗ Error red al eliminar: ${e.message}")
        } finally {
            productoDao.eliminarProducto(producto.toEntity())
            Log.d(TAG, "✓ Eliminado de local")
        }
    }

    override suspend fun eliminarTodosLosProductos() {
        productoDao.eliminarTodosLosProductos()
        Log.d(TAG, "✓ Caché local limpiada")
    }
}