package com.example.huerto_app.data.local.database

import com.example.huerto_app.domain.model.Categoria
import com.example.huerto_app.domain.model.Producto

object dbHuerto {
    val categorias = listOf(
        Categoria(
            nombre = "Frutas Frescas",
            descripcion = "Nuestra selección de frutas frescas ofrece una experiencia directa del campo a tu hogar. Estas frutas se cultivan y cosechan en el punto óptimo de madurez para asegurar su sabor y frescura. Disfruta de una variedad de frutas de temporada que aportan vitaminas y nutrientes esenciales a tu dieta diaria. Perfectas para consumir solas, en ensaladas o como ingrediente principal en postres y smoothies."
        ),
        Categoria(
            nombre = "Verduras Organicas",
            descripcion = "Descubre nuestra gama de verduras orgánicas, cultivadas sin el uso de pesticidas ni químicos, garantizando un sabor auténtico y natural. Cada verdura es seleccionada por su calidad y valor nutricional, ofreciendo una excelente fuente de vitaminas, minerales y fibra. Ideales para ensaladas, guisos y platos saludables, nuestras verduras orgánicas promueven una alimentación consciente y sostenible."
        ),
        Categoria(
            nombre = "Productos Organicos",
            descripcion = "Nuestros productos orgánicos están elaborados con ingredientes naturales y procesados de manera responsable para mantener sus beneficios saludables. Desde aceites y miel hasta granos y semillas, ofrecemos una selección que apoya un estilo de vida saludable y respetuoso con el medio ambiente. Estos productos son perfectos para quienes buscan opciones alimenticias que aporten bienestar sin comprometer el sabor ni la calidad."
        ),
        Categoria(
            nombre = "Productos Lacteos",
            descripcion = "Los productos lácteos de HuertoHogar provienen de granjas locales que se dedican a la producción responsable y de calidad. Ofrecemos una gama de leches, yogures y otros derivados que conservan su frescura y sabor auténtico. Ricos en calcio y nutrientes esenciales, nuestros lácteos son perfectos para complementar una dieta equilibrada, proporcionando el mejor sabor y nutrición para toda la familia."
        )
    )

    val productos = listOf(
        Producto(
            id = "FR001",
            nombre = "Manzanas Fuji",
            precio = 1200,
            unidad = "kilo",
            stock = 150,
            descripcion = "Manzanas Fuji crujientes y dulces, cultivadas en el Valle del Maule. Perfectas para meriendas saludables o como ingrediente en postres. Estas manzanas son conocidas por su textura firme y su sabor equilibrado entre dulce y ácido.",
            categoria = "Frutas Frescas",
            imagenURL = "https://santaisabel.vtexassets.com/arquivos/ids/174684/Manzana-Fuji-granel.jpg?v=637574808673230000"
        ),
        Producto(
            id = "FR002",
            nombre = "Naranja Valencia",
            precio = 1000,
            unidad = "kilo",
            stock = 200,
            descripcion = "Jugosas y ricas en vitamina C, estas naranjas Valencia son ideales para zumos frescos y refrescantes. Cultivadas en condiciones climáticas óptimas que aseguran su dulzura y jugosidad.",
            categoria = "Frutas Frescas",
            imagenURL = "https://lamejornaranjadevalencia.com/UserFiles/images/naranjas-ok.png"
        ),
        Producto(
            id = "FR003",
            nombre = "Plátanos Cavendish",
            precio = 800,
            unidad = "kilo",
            stock = 250,
            descripcion = "Plátanos maduros y dulces, perfectos para el desayuno o como snack energético. Estos plátanos son ricos en potasio y vitaminas, ideales para mantener una dieta equilibrada.",
            categoria = "Frutas Frescas",
            imagenURL = "https://cdn-redagricola.s3-accelerate.amazonaws.com/2025/09/Cientificos_alemanes_desarrollan_platano_Cavendish_resistente_a_la_oxidacion_y_con_mayor_vida_util.jpg"
        ),
        Producto(
            id = "VR001",
            nombre = "Zanahorias Orgánicas",
            precio = 900,
            unidad = "kilo",
            stock = 100,
            descripcion = "Zanahorias crujientes cultivadas sin pesticidas en la Región de O'Higgins. Excelente fuente de vitamina A y fibra, ideales para ensaladas, jugos o como snack saludable.",
            categoria = "Verduras Organicas",
            imagenURL = "https://5aldia.cl/wp-content/uploads/2018/03/zanahoria.jpg"
        ),
        Producto(
            id = "VR002",
            nombre = "Espinacas Frescas",
            precio = 700,
            unidad = "bolsa de 500g",
            stock = 80,
            descripcion = "Espinacas frescas y nutritivas, perfectas para ensaladas y batidos verdes. Estas espinacas son cultivadas bajo prácticas orgánicas que garantizan su calidad y valor nutricional.",
            categoria = "Verduras Organicas",
            imagenURL = "https://verduras.consumer.es/sites/verduras/files/styles/pagina_cabecera_desktop/public/2025-05/espinacas_0.webp?h=06f752a4&itok=DptoxTmb"
        ),
        Producto(
            id = "VR003",
            nombre = "Pimientos Tricolores",
            precio = 1500,
            unidad = "kilo",
            stock = 120,
            descripcion = "Pimientos rojos, amarillos y verdes, ideales para salteados y platos coloridos. Ricos en antioxidantes y vitaminas, estos pimientos añaden un toque vibrante y saludable a cualquier receta.",
            categoria = "Verduras Organicas",
            imagenURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRiyE-D6EQNf6J_nWY9IVm2rvcRtYm-3oR5Gg&s"
        ),
        Producto(
            id = "PO001",
            nombre = "Miel Orgánica",
            precio = 5000,
            unidad = "frasco de 500g",
            stock = 50,
            descripcion = "Miel pura y orgánica producida por apicultores locales. Rica en antioxidantes y con un sabor inigualable, perfecta para endulzar de manera natural tus comidas y bebidas.",
            categoria = "Productos Organicos",
            imagenURL = "https://www.ricardovaldes.cl/wp-content/uploads/2023/02/miel-1.jpg"
        ),
        Producto(
            id = "PO003",
            nombre = "Quinua Orgánica",
            precio = 6000,
            unidad = "bolsa de 500g",
            stock = 70,
            descripcion = "Quinua orgánica de alta calidad, perfecta para una dieta saludable y balanceada. Rica en proteinas y nutrientes.",
            categoria = "Productos Organicos",
            imagenURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRg5cSs5F3LyiVhPY9mkbEc-_OYWQU8wXVKDw&s"
        ),
        Producto(
            id = "PL001",
            nombre = "Leche Entera",
            precio = 1000,
            unidad = "litro",
            stock = 90,
            descripcion = "Leche entera fresca de granjas locales. Rica en calcio y perfecta para toda la familia.",
            categoria = "Productos Lacteos",
            imagenURL = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRl5g7dVNhlJ3tjj3enH3t3tEJgOd9cTtEwkA&s"
        )
    )
}