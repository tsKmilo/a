package com.example.huerto_app.data.local

import android.content.Context
import com.example.huerto_app.data.local.database.AppDatabase
import com.example.huerto_app.domain.model.Producto
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object ProductoInic {
    /**
     * Inserta productos de ejemplo si la base de datos está vacía
     */
    fun inicializarProductos(context: Context) {
        val database = AppDatabase.getDatabase(context)
        val productoDao = database.productoDao()

        // Ejecutar en background (no bloquear la UI)
        CoroutineScope(Dispatchers.IO).launch {
            // Solo insertar si no hay productos
            val productosExistentes = productoDao.obtenerProductoPorId(1)
            if (productosExistentes == null) {
                val productosDeEjemplo = listOf(
                    Producto(
                        id = "FR001",
                        nombre = "Manzanas Fuji",
                        precio = 1200,
                        unidad = "kilo",
                        stock = 150,
                        descripcion = "Manzanas Fuji crujientes y dulces, cultivadas en el Valle del Maule. Perfectas para meriendas saludables o como ingrediente en postres. Estas manzanas son conocidas por su textura firme y su sabor equilibrado entre dulce y ácido.",
                        categoria = "Frutas Frescas",
                        imagenUrl = ""
                    ),
                    Producto(
                        id = "FR002",
                        nombre = "Naranja Valencia",
                        precio = 1000,
                        unidad = "kilo",
                        stock = 200,
                        descripcion = "Jugosas y ricas en vitamina C, estas naranjas Valencia son ideales para zumos frescos y refrescantes. Cultivadas en condiciones climáticas óptimas que aseguran su dulzura y jugosidad.",
                        categoria = "Frutas Frescas",
                        imagenUrl = "https://lamejornaranjadevalencia.com/UserFiles/images/naranjas-ok.png"
                    ),
                    Producto(
                        id = "FR003",
                        nombre = "Plátanos Cavendish",
                        precio = 800,
                        unidad = "kilo",
                        stock = 250,
                        descripcion = "Plátanos maduros y dulces, perfectos para el desayuno o como snack energético. Estos plátanos son ricos en potasio y vitaminas, ideales para mantener una dieta equilibrada.",
                        categoria = "Frutas Frescas",
                        imagenUrl = "https://cdn-redagricola.s3-accelerate.amazonaws.com/2025/09/Cientificos_alemanes_desarrollan_platano_Cavendish_resistente_a_la_oxidacion_y_con_mayor_vida_util.jpg"
                    ),
                    Producto(
                        id = "VR001",
                        nombre = "Zanahorias Orgánicas",
                        precio = 900,
                        unidad = "kilo",
                        stock = 100,
                        descripcion = "Zanahorias crujientes cultivadas sin pesticidas en la Región de O'Higgins. Excelente fuente de vitamina A y fibra, ideales para ensaladas, jugos o como snack saludable.",
                        categoria = "Verduras Organicas",
                        imagenUrl = "https://5aldia.cl/wp-content/uploads/2018/03/zanahoria.jpg"
                    ),
                    Producto(
                        id = "VR002",
                        nombre = "Espinacas Frescas",
                        precio = 700,
                        unidad = "bolsa de 500g",
                        stock = 80,
                        descripcion = "Espinacas frescas y nutritivas, perfectas para ensaladas y batidos verdes. Estas espinacas son cultivadas bajo prácticas orgánicas que garantizan su calidad y valor nutricional.",
                        categoria = "Verduras Organicas",
                        imagenUrl = "https://verduras.consumer.es/sites/verduras/files/styles/pagina_cabecera_desktop/public/2025-05/espinacas_0.webp?h=06f752a4&itok=DptoxTmb"
                    ),
                    Producto(
                        id = "VR003",
                        nombre = "Pimientos Tricolores",
                        precio = 1500,
                        unidad = "kilo",
                        stock = 120,
                        descripcion = "Pimientos rojos, amarillos y verdes, ideales para salteados y platos coloridos. Ricos en antioxidantes y vitaminas, estos pimientos añaden un toque vibrante y saludable a cualquier receta.",
                        categoria = "Verduras Organicas",
                        imagenUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRiyE-D6EQNf6J_nWY9IVm2rvcRtYm-3oR5Gg&s"
                    ),
                    Producto(
                        id = "PO001",
                        nombre = "Miel Orgánica",
                        precio = 5000,
                        unidad = "frasco de 500g",
                        stock = 50,
                        descripcion = "Miel pura y orgánica producida por apicultores locales. Rica en antioxidantes y con un sabor inigualable, perfecta para endulzar de manera natural tus comidas y bebidas.",
                        categoria = "Productos Organicos",
                        imagenUrl = "https://www.ricardovaldes.cl/wp-content/uploads/2023/02/miel-1.jpg"
                    ),
                    Producto(
                        id = "PO003",
                        nombre = "Quinua Orgánica",
                        precio = 6000,
                        unidad = "bolsa de 500g",
                        stock = 70,
                        descripcion = "Quinua orgánica de alta calidad, perfecta para una dieta saludable y balanceada. Rica en proteinas y nutrientes.",
                        categoria = "Productos Organicos",
                        imagenUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRg5cSs5F3LyiVhPY9mkbEc-_OYWQU8wXVKDw&s"
                    ),
                    Producto(
                        id = "PL001",
                        nombre = "Leche Entera",
                        precio = 1000,
                        unidad = "litro",
                        stock = 90,
                        descripcion = "Leche entera fresca de granjas locales. Rica en calcio y perfecta para toda la familia.",
                        categoria = "Productos Lacteos",
                        imagenUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRl5g7dVNhlJ3tjj3enH3t3tEJgOd9cTtEwkA&s"
                    )
                )

                // Insertar en la base de datos
                productoDao.insertarProductos(productosDeEjemplo.map { it.toEntity() })
            }
        }
    }
}

// Extension function para convertir Producto a ProductoEntity
private fun Producto.toEntity() = com.example.huerto_app.data.local.entities.ProductoEntity(
    id = id,
    nombre = nombre,
    descripcion = descripcion,
    precio = precio,
    imagenUrl = imagenUrl,
    categoria = categoria,
    stock = stock,
    unidad = unidad
)
