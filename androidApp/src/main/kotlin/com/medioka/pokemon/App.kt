package com.medioka.pokemon

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.medioka.pokemon.features.detail.DetailScreen
import com.medioka.pokemon.features.home.HomeScreen
import com.medioka.pokemon.ui.theme.PokemonTheme

@Composable
fun App() {
    PokemonTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable("home") {
                HomeScreen(
                    onPokemonClick = { pokemon ->
                        navController.navigate("detail/${pokemon.name}")
                    }
                )
            }
            composable(
                route = "detail/{name}",
                arguments = listOf(navArgument("name") { type = NavType.StringType })
            ) { backStackEntry ->
                val name = backStackEntry.arguments?.getString("name") ?: ""
                DetailScreen(
                    pokemonName = name,
                    onBackClick = navController::popBackStack
                )
            }
        }
    }
}
