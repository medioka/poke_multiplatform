package com.medioka.pokemon

import DetailRoutes
import HomeRoutes
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.medioka.pokemon.core.ui.theme.PokemonTheme
import com.medioka.pokemon.features.detail.DetailFeatureProvider
import com.medioka.pokemon.features.home.HomeFeatureProvider
import org.koin.compose.koinInject

@Composable
fun App() {
    PokemonTheme {
        val navController = rememberNavController()
        val homeFeature = koinInject<HomeFeatureProvider>()
        val detailFeature = koinInject<DetailFeatureProvider>()

        NavHost(
            navController = navController,
            startDestination = HomeRoutes.HomeRoute
        ) {
            composable<HomeRoutes.HomeRoute>(
                exitTransition = {
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(300)
                    )
                },
                popEnterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(300)
                    )
                }
            ) {
                homeFeature.HomeScreen(
                    onPokemonClick = {
                        navController.navigate(DetailRoutes.DetailRoute(it.name))
                    }
                )
            }
            composable<DetailRoutes.DetailRoute>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(300)
                    )
                },
                popExitTransition = {
                    slideOutOfContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(300)
                    )
                }
            ) {
                val args = it.toRoute<DetailRoutes.DetailRoute>()
                detailFeature.DetailScreen(
                    pokemonName = args.name,
                    onBackClick = navController::popBackStack
                )
            }
        }
    }
}
