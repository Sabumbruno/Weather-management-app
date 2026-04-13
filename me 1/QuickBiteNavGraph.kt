package com.quickbite.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.quickbite.app.ui.screens.CartScreen
import com.quickbite.app.ui.screens.HomeScreen
import com.quickbite.app.ui.screens.MenuScreen
import com.quickbite.app.ui.screens.OrderTrackingScreen
import com.quickbite.app.ui.screens.SplashScreen

// ── Route constants ──────────────────────────────────────────────────────────
object Routes {
    const val SPLASH    = "splash"
    const val HOME      = "home"
    const val MENU      = "menu/{restaurantId}/{restaurantName}"
    const val CART      = "cart"
    const val TRACKING  = "tracking"

    fun menuRoute(restaurantId: Int, restaurantName: String) =
        "menu/$restaurantId/$restaurantName"
}

// ── Nav graph ────────────────────────────────────────────────────────────────
@Composable
fun QuickBiteNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onRestaurantClick = { id, name ->
                    navController.navigate(Routes.menuRoute(id, name))
                }
            )
        }

        composable(Routes.MENU) { backStack ->
            val restaurantId   = backStack.arguments?.getString("restaurantId")?.toInt() ?: 0
            val restaurantName = backStack.arguments?.getString("restaurantName") ?: ""
            MenuScreen(
                restaurantId   = restaurantId,
                restaurantName = restaurantName,
                onBackClick    = { navController.popBackStack() },
                onCartClick    = { navController.navigate(Routes.CART) }
            )
        }

        composable(Routes.CART) {
            CartScreen(
                onBackClick       = { navController.popBackStack() },
                onPlaceOrderClick = {
                    navController.navigate(Routes.TRACKING) {
                        popUpTo(Routes.HOME)
                    }
                }
            )
        }

        composable(Routes.TRACKING) {
            OrderTrackingScreen(
                onBackToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}
