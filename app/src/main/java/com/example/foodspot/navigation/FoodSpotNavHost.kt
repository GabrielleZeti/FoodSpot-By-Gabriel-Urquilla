package com.example.foodspot.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.foodspot.screens.detail.DetailScreen
import com.example.foodspot.screens.home.HomeScreen
import com.example.foodspot.screens.search.SearchScreen

@Composable
fun FoodSpotNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        composable<HomeRoute> {
            HomeScreen(
                onRestaurantClick = { id ->
                    navController.navigate(DetailRoute(restaurantId = id))
                },
                onSearchClick = {
                    navController.navigate(SearchRoute)
                }
            )
        }

        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()
            DetailScreen(
                restaurantId = route.restaurantId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<SearchRoute> {
            SearchScreen(
                onRestaurantClick = { id ->
                    navController.navigate(DetailRoute(restaurantId = id))
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}