package com.example.weatherapp.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.weatherapp.screens.cities.CitiesScreen
import com.example.weatherapp.screens.details.DetailsScreen
import com.example.weatherapp.screens.search.SearchScreen

@Composable
fun WeatherAppRoot() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "cities"
    ) {
        composable("cities") {
            CitiesScreen(
                onAddClick = {
                    navController.navigate("search")
                },
                onCityClick = { cityId ->
                    navController.navigate("details/${Uri.encode(cityId)}")
                }
            )
        }

        composable("search") {
            SearchScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "details/{cityId}",
            arguments = listOf(
                navArgument("cityId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val cityId = backStackEntry.arguments?.getString("cityId").orEmpty()

            DetailsScreen(
                cityId = cityId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}