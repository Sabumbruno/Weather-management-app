package com.quickbite.app.data.repository

import com.quickbite.app.data.model.MenuCategory
import com.quickbite.app.data.model.MenuItem
import com.quickbite.app.data.model.Restaurant

object FakeDataRepository {

    // ── Restaurants ───────────────────────────────────────────────────────────
    val restaurants = listOf(
        Restaurant(1,  "Burger Palace",     "American",   4.8, "15-25 min", "Free",  "🍔", tags = listOf("Popular","Fast Food")),
        Restaurant(2,  "Pizza Heaven",      "Italian",    4.6, "25-35 min", "$1.99", "🍕", tags = listOf("Best Seller")),
        Restaurant(3,  "Sushi World",       "Japanese",   4.9, "30-45 min", "$2.49", "🍣", tags = listOf("Premium")),
        Restaurant(4,  "Taco Fiesta",       "Mexican",    4.3, "20-30 min", "Free",  "🌮", tags = listOf("Spicy")),
        Restaurant(5,  "Noodle House",      "Chinese",    4.5, "20-35 min", "$0.99", "🍜", tags = listOf("Trending")),
        Restaurant(6,  "Green Bowl",        "Healthy",    4.7, "15-20 min", "Free",  "🥗", tags = listOf("Vegan","Healthy")),
        Restaurant(7,  "Fried Chicken Co.", "American",   4.4, "20-30 min", "Free",  "🍗", tags = listOf("Crispy")),
        Restaurant(8,  "The Dessert Lab",   "Desserts",   4.8, "25-40 min", "$1.49", "🍰", tags = listOf("Sweet"))
    )

    // ── Menu per restaurant ───────────────────────────────────────────────────
    fun getMenuForRestaurant(restaurantId: Int): List<MenuCategory> = when (restaurantId) {
        1 -> burgerMenu
        2 -> pizzaMenu
        3 -> sushiMenu
        else -> genericMenu
    }

    private val burgerMenu = listOf(
        MenuCategory("Burgers", listOf(
            MenuItem(101, "Classic Smash Burger", "Double smash patty, American cheese, pickles, special sauce", 8.99,  "🍔", isPopular = true),
            MenuItem(102, "BBQ Bacon Burger",     "Crispy bacon, BBQ sauce, cheddar, caramelised onions",       10.99, "🥓"),
            MenuItem(103, "Mushroom Swiss",        "Sautéed mushrooms, Swiss cheese, garlic aioli",              9.49,  "🍄"),
            MenuItem(104, "Veggie Burger",         "Black bean patty, avocado, tomato, lettuce",                 8.49,  "🥑", isVeg = true),
        )),
        MenuCategory("Sides", listOf(
            MenuItem(105, "Loaded Fries",   "Cheese sauce, jalapeños, sour cream",    5.99, "🍟", isPopular = true),
            MenuItem(106, "Onion Rings",    "Beer-battered, served with dipping sauce", 4.49, "🧅"),
            MenuItem(107, "Side Salad",     "Mixed greens, cherry tomatoes, vinaigrette", 3.99, "🥗", isVeg = true),
        )),
        MenuCategory("Drinks", listOf(
            MenuItem(108, "Chocolate Shake",  "Thick house-made chocolate milkshake", 4.99, "🥤", isPopular = true),
            MenuItem(109, "Lemonade",         "Fresh-squeezed, mint, ice",             2.99, "🍋", isVeg = true),
            MenuItem(110, "Sparkling Water",  "San Pellegrino 500ml",                  1.99, "💧", isVeg = true),
        ))
    )

    private val pizzaMenu = listOf(
        MenuCategory("Pizzas", listOf(
            MenuItem(201, "Margherita",       "Tomato, mozzarella, fresh basil",             9.99,  "🍕", isVeg = true, isPopular = true),
            MenuItem(202, "Pepperoni Feast",  "Double pepperoni, mozzarella, oregano",       12.99, "🍕"),
            MenuItem(203, "BBQ Chicken",      "Grilled chicken, BBQ base, red onion, jalapeño", 13.49, "🍕"),
            MenuItem(204, "Veggie Supreme",   "Bell peppers, mushrooms, olives, onions",     11.49, "🍕", isVeg = true),
        )),
        MenuCategory("Pastas", listOf(
            MenuItem(205, "Spaghetti Bolognese", "Slow-cooked beef ragu, parmesan",          11.99, "🍝"),
            MenuItem(206, "Penne Arrabbiata",    "Spicy tomato, garlic, fresh chilli",        9.99, "🍝", isVeg = true),
        )),
        MenuCategory("Desserts", listOf(
            MenuItem(207, "Tiramisu",       "Classic Italian, espresso, mascarpone",  5.49, "🍮"),
            MenuItem(208, "Gelato (3 scoops)", "Ask for today's flavours",            4.99, "🍨", isVeg = true),
        ))
    )

    private val sushiMenu = listOf(
        MenuCategory("Rolls", listOf(
            MenuItem(301, "Salmon Avocado Roll",  "Fresh salmon, avocado, cucumber, sesame",   12.99, "🍣", isPopular = true),
            MenuItem(302, "Spicy Tuna Roll",      "Tuna, sriracha mayo, spring onion",          13.49, "🌶️"),
            MenuItem(303, "Veggie Roll",           "Cucumber, avocado, pickled radish, carrot",  9.99, "🥑", isVeg = true),
            MenuItem(304, "Dragon Roll",          "Prawn tempura, avocado top, eel sauce",      14.99, "🐉"),
        )),
        MenuCategory("Starters", listOf(
            MenuItem(305, "Edamame",       "Steamed salted soy beans",        4.49, "🫛", isVeg = true),
            MenuItem(306, "Miso Soup",     "Tofu, wakame, spring onion",       3.49, "🍵", isVeg = true),
            MenuItem(307, "Gyoza (6 pcs)", "Pan-fried pork & cabbage dumplings", 7.99, "🥟"),
        ))
    )

    private val genericMenu = listOf(
        MenuCategory("Mains", listOf(
            MenuItem(401, "House Special",   "Chef's daily recommendation",         12.99, "🍽️", isPopular = true),
            MenuItem(402, "Combo Meal",      "Main + side + drink",                  9.99, "🥡"),
            MenuItem(403, "Vegetarian Bowl", "Seasonal vegetables, sauce, rice",     8.99, "🥗", isVeg = true),
        )),
        MenuCategory("Drinks", listOf(
            MenuItem(404, "Soft Drink",  "Pepsi / 7Up / Orange", 1.99, "🥤", isVeg = true),
            MenuItem(405, "Juice",       "Apple / Mango / Guava", 2.49, "🍹", isVeg = true),
        ))
    )
}
