package com.josedev.pokedex.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.josedev.pokedex.navigation.routes.AppRoute
import com.josedev.pokedex.pokemondetail.PokemonDetailScreen
import com.josedev.pokedex.pokemonlist.PokemonListScreen
import com.josedev.pokedex.screens.SplashScreen

@Composable
fun AppNavigation(
    navigation: NavHostController,
    modifier: Modifier = Modifier
)
{
    NavHost(navController = navigation, startDestination = AppRoute.SplashScreen().route) {
        composable(AppRoute.SplashScreen().route) {
            SplashScreen(navigation)
        }
        composable(AppRoute.PokemonListScreen().route) {
            PokemonListScreen(navigation)
        }
        composable(
            route = AppRoute.PokemonDetailScreenStatic().route,
            arguments = listOf(navArgument("pokemonName") { type = NavType.StringType})
        ) { backStackEntry ->
            val pokemonName = backStackEntry.arguments?.getString("pokemonName")

            if (pokemonName != null) {
                PokemonDetailScreen(pokemonName = pokemonName, navController = navigation)
            }
        }
    }
}