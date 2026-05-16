package com.example.foodspot.data

import com.example.foodspot.model.Dish
import com.example.foodspot.model.Restaurant

interface RestaurantRepository {
    fun getRestaurants(): List<Restaurant>
    fun getRestaurantById(id: Int): Restaurant?
    fun searchRestaurants(query: String): List<Restaurant>
}

class RestaurantRepositoryImpl : RestaurantRepository {

    private val restaurants = listOf(

        //Rapida
        Restaurant(
            id = 1,
            name = "Burger House",
            description = "Las hamburguesas más jugosas de la ciudad, hechas con carne 100% de res.",
            imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=999",
            categories = listOf("Comida Rápida"),
            menu = listOf(
                Dish(1, "Classic Burger", "Carne de res, lechuga, tomate y queso cheddar.", "https://images.unsplash.com/photo-1553979459-d2229ba7433b?q=80&w=768"),
                Dish(2, "BBQ Bacon Burger", "Doble carne, tocino crujiente y salsa BBQ.", "https://images.unsplash.com/photo-1586816001966-79b736744398?q=80&w=870"),
                Dish(3, "Mushroom Swiss", "Champiñones salteados y queso suizo derretido.", "https://images.unsplash.com/photo-1571091718767-18b5b1457add?q=80&w=872"),
                Dish(4, "Papas Fritas", "Papas doradas y crujientes con sal marina.", "https://images.unsplash.com/photo-1576107232684-1279f0b62e4a?q=80&w=768")
            )
        ),

        Restaurant(
            id = 2,
            name = "Pollo Loco",
            description = "Pollo a la brasa y frito con las mejores salsas artesanales.",
            imageUrl = "https://images.unsplash.com/photo-1626645738196-c2a7c87a8f58?q=80&w=870",
            categories = listOf("Comida Rápida"),
            menu = listOf(
                Dish(5, "Pollo Entero a la Brasa", "Marinado 24 horas con especias secretas.", "https://images.unsplash.com/photo-1598103442097-8b74394b95c8?q=80&w=876"),
                Dish(6, "Alitas Buffalo", "Alitas crujientes bañadas en salsa buffalo picante.", "https://images.unsplash.com/photo-1567620832903-9fc6debc209f?q=80&w=780"),
                Dish(7, "Wrap de Pollo", "Tortilla de harina, pollo a la plancha y vegetales frescos.", "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?q=80&w=864")
            )
        ),

        Restaurant(
            id = 3,
            name = "Tacos Mex",
            description = "Auténtica comida mexicana con recetas tradicionales de la familia.",
            imageUrl = "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?q=80&w=780",
            categories = listOf("Comida Rápida", "Mexicana"),
            menu = listOf(
                Dish(8, "Taco al Pastor", "Carne de cerdo marinada, piña, cilantro y cebolla.", "https://images.unsplash.com/photo-1551504734-5ee1c4a1479b?q=80&w=870"),
                Dish(9, "Taco de Birria", "Carne de res estofada con consomé para remojar.", "https://images.unsplash.com/photo-1599974579688-8dbdd335c77f?q=80&w=894"),
                Dish(10, "Guacamole con Totopos", "Aguacate fresco, tomate, limón y cilantro.", "https://images.unsplash.com/photo-1615870216519-2f9fa575b7b6?q=80&w=870"),
                Dish(11, "Quesadilla de Chorizo", "Tortilla de maíz con chorizo y queso Oaxaca fundido.", "https://images.unsplash.com/photo-1601080626919-61ebb48f4047?q=80&w=870")
            )
        ),

        //italiana
        Restaurant(
            id = 4,
            name = "Pizza Place",
            description = "Las mejores pizzas artesanales de la ciudad, con ingredientes frescos.",
            imageUrl = "https://images.unsplash.com/photo-1611915365928-565c527a0590?q=80&w=1025",
            categories = listOf("Italiana"),
            menu = listOf(
                Dish(12, "Pizza Margarita", "Mozzarella fresca, albahaca, salsa de tomate casera.", "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?q=80&w=781"),
                Dish(13, "Pizza Pepperoni", "Pepperoni, mozzarella, salsa picante opcional.", "https://images.unsplash.com/photo-1534308983496-4fabb1a015ee?q=80&w=1176"),
                Dish(14, "Pizza Cuatro Quesos", "Mozzarella, parmesano, gorgonzola, ricotta.", "https://images.unsplash.com/photo-1513104890138-7c749659a591?q=80&w=870"),
                Dish(15, "Pizza Hawaiana", "Jamón, piña, mozzarella y salsa de tomate.", "https://images.unsplash.com/photo-1565299507177-b0ac66763828?q=80&w=822")
            )
        ),

        Restaurant(
            id = 5,
            name = "Bella Pasta",
            description = "Pasta fresca y pizza al horno de leña con tradición italiana.",
            imageUrl = "https://images.unsplash.com/photo-1555396273-367ea4eb4db5?q=80&w=1074",
            categories = listOf("Italiana"),
            menu = listOf(
                Dish(16, "Spaghetti Carbonara", "Pasta, huevo, panceta, parmesano y pimienta negra.", "https://images.unsplash.com/photo-1612874742237-6526221588e3?q=80&w=871"),
                Dish(17, "Fettuccine Alfredo", "Pasta ancha con salsa cremosa de mantequilla y parmesano.", "https://images.unsplash.com/photo-1645112411341-6c4fd023714a?q=80&w=870"),
                Dish(18, "Lasaña Boloñesa", "Capas de pasta, carne, bechamel y queso gratinado.", "https://images.unsplash.com/photo-1574894709920-11b28e7367e3?q=80&w=435"),
                Dish(19, "Risotto ai Funghi", "Arroz arborio con hongos porcini y parmesano.", "https://images.unsplash.com/photo-1476124369491-e7addf5db371?q=80&w=870")
            )
        ),

        //asiatica
        Restaurant(
            id = 6,
            name = "Sushi Bar",
            description = "Sushi de alta calidad preparado por chef japonés certificado.",
            imageUrl = "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?q=80&w=870",
            categories = listOf("Asiática", "Japonesa"),
            menu = listOf(
                Dish(20, "Sashimi de Salmón", "Láminas frescas de salmón del Atlántico con wasabi.", "https://images.unsplash.com/photo-1617196034183-421b4040ed20?q=80&w=870"),
                Dish(21, "Roll Spicy Tuna", "Atún picante, aguacate y masago.", "https://images.unsplash.com/photo-1562802378-063ec186a863?q=80&w=928"),
                Dish(22, "Ramen Tonkotsu", "Caldo de cerdo cremoso, fideos, chashu y huevo marinado.", "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?q=80&w=880"),
                Dish(23, "Gyoza de Cerdo", "Dumplings fritos con cerdo, jengibre y cebollín.", "https://images.unsplash.com/photo-1496116218417-1a781b1c416c?q=80&w=870")
            )
        ),

        Restaurant(
            id = 7,
            name = "Wok Express",
            description = "Salteados y fideos asiáticos al momento, estilo street food.",
            imageUrl = "https://images.unsplash.com/photo-1525755662778-989d0524087e?q=80&w=987",
            categories = listOf("Asiática", "China"),
            menu = listOf(
                Dish(24, "Pad Thai", "Fideos de arroz, camarón, maní y brotes de soya.", "https://images.unsplash.com/photo-1559314809-0d155014e29e?q=80&w=870"),
                Dish(25, "Arroz Frito Especial", "Arroz con huevo, verduras y salsa de soya.", "https://images.unsplash.com/photo-1603133872878-684f208fb84b?q=80&w=1025"),
                Dish(26, "Pollo Kung Pao", "Pollo salteado con chiles, maní y verduras.", "https://images.unsplash.com/photo-1525755662778-989d0524087e?q=80&w=987"),
                Dish(27, "Chow Mein de Res", "Fideos salteados con tiras de res y vegetales.", "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?q=80&w=880")
            )
        ),

        //fitness
        Restaurant(
            id = 8,
            name = "Green Bowl",
            description = "Bowls nutritivos, ensaladas y jugos naturales para una vida saludable.",
            imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?q=80&w=870",
            categories = listOf("Saludable"),
            menu = listOf(
                Dish(28, "Buddha Bowl", "Quinoa, aguacate, garbanzos, espinaca y tahini.", "https://images.unsplash.com/photo-1546793665-c74683f339c1?q=80&w=987"),
                Dish(29, "Ensalada César", "Lechuga romana, crutones, parmesano y aderezo casero.", "https://images.unsplash.com/photo-1550304943-4f24f54ddde9?q=80&w=870"),
                Dish(30, "Wrap Veggie", "Tortilla integral con hummus, vegetales asados y rúcula.", "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?q=80&w=864"),
                Dish(31, "Smoothie Bowl Tropical", "Base de mango y banana con granola, kiwi y coco.", "https://images.unsplash.com/photo-1490474418585-ba9bad8fd0ea?q=80&w=870")
            )
        ),

        //psotres
        Restaurant(
            id = 9,
            name = "Sweet Dreams",
            description = "Postres artesanales y pasteles de autor para todos los antojos.",
            imageUrl = "https://images.unsplash.com/photo-1578985545062-69928b1d9587?q=80&w=989",
            categories = listOf("Postres"),
            menu = listOf(
                Dish(32, "Cheesecake de Frutos Rojos", "Base de galleta, crema de queso y coulis de frambuesa.", "https://images.unsplash.com/photo-1565958011703-44f9829ba187?q=80&w=765"),
                Dish(33, "Brownie con Helado", "Brownie de chocolate caliente con bola de vainilla.", "https://images.unsplash.com/photo-1564355808539-22fda35bed7e?q=80&w=687"),
                Dish(34, "Crepas de Nutella", "Crepas finas con Nutella, fresa y azúcar glass.", "https://images.unsplash.com/photo-1519676867240-f03562e64548?q=80&w=987"),
                Dish(35, "Macarons Surtidos", "6 macarons de distintos sabores: vainilla, frambuesa, pistache, limón, chocolate y caramelo.", "https://images.unsplash.com/photo-1558961363-fa8fdf82db35?q=80&w=930")
            )
        ),

        //bebidas
        Restaurant(
            id = 10,
            name = "Brew & Co",
            description = "Café de especialidad, tés artesanales y bebidas frías únicas.",
            imageUrl = "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?q=80&w=870",
            categories = listOf("Bebidas"),
            menu = listOf(
                Dish(36, "Flat White", "Doble espresso con leche cremosa microespumada.", "https://images.unsplash.com/photo-1534040385115-33dcb3acba5b?q=80&w=987"),
                Dish(37, "Cold Brew Caramel", "Cold brew de 18 horas con caramelo y leche de avena.", "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?q=80&w=869"),
                Dish(38, "Matcha Latte", "Té matcha japonés con leche de almendra y miel.", "https://images.unsplash.com/photo-1536256263959-770b48d82b0a?q=80&w=870"),
                Dish(39, "Smoothie Verde", "Espinaca, manzana verde, jengibre y limón.", "https://images.unsplash.com/photo-1505252585461-04db1eb84625?q=80&w=808")
            )
        ),

        //extras mexicana
        Restaurant(
            id = 11,
            name = "La Cantina",
            description = "Cocina mexicana tradicional con sabores del sur de México.",
            imageUrl = "https://images.unsplash.com/photo-1551504734-5ee1c4a1479b?q=80&w=870",
            categories = listOf("Mexicana"),
            menu = listOf(
                Dish(40, "Enchiladas Verdes", "Tortillas rellenas de pollo con salsa verde y crema.", "https://images.unsplash.com/photo-1534352956036-cd81e27dd615?q=80&w=870"),
                Dish(41, "Chiles en Nogada", "Chile poblano relleno de picadillo con salsa de nuez y granada.", "https://images.unsplash.com/photo-1615870216519-2f9fa575b7b6?q=80&w=870"),
                Dish(42, "Pozole Rojo", "Caldo de maíz cacahuazintle con cerdo y chile guajillo.", "https://images.unsplash.com/photo-1612871689557-a9cad0a80e63?q=80&w=870"),
                Dish(43, "Tamales de Rajas", "Masa de maíz con rajas de chile poblano y crema.", "https://images.unsplash.com/photo-1623341214825-9f4f963727da?q=80&w=870")
            )
        ),

        //extras japonesas
        Restaurant(
            id = 12,
            name = "Pho Saigon",
            description = "Sopas vietnamitas y platos asiáticos con hierbas frescas.",
            imageUrl = "https://images.unsplash.com/photo-1555396273-367ea4eb4db5?q=80&w=1074",
            categories = listOf("Asiática"),
            menu = listOf(
                Dish(44, "Pho Bo", "Caldo de res con fideos de arroz, hierbas y lima.", "https://images.unsplash.com/photo-1583032015879-e5022cb87c3b?q=80&w=870"),
                Dish(45, "Bún Bò Huế", "Sopa picante con fideos gruesos y carne de res.", "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?q=80&w=880"),
                Dish(46, "Goi Cuon", "Rollos de verano con camarón, fideos y menta fresca.", "https://images.unsplash.com/photo-1562802378-063ec186a863?q=80&w=928"),
                Dish(47, "Banh Mi", "Baguette vietnamita con pâté, cerdo asado y vegetales encurtidos.", "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?q=80&w=870")
            )
        )
    )

    override fun getRestaurants(): List<Restaurant> = restaurants

    override fun getRestaurantById(id: Int): Restaurant? =
        restaurants.find { it.id == id }

    override fun searchRestaurants(query: String): List<Restaurant> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        return restaurants.filter { restaurant ->
            restaurant.name.lowercase().contains(q) ||
                    restaurant.menu.any { dish -> dish.name.lowercase().contains(q) }
        }
    }
}