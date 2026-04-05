package com.josedev.pokedex.navigation.routes

sealed class AppRoute(val route: String) {
    class SplashScreen: AppRoute("splash_screen")
    class PokemonListScreen: AppRoute("pokedex_list_screen")

    class PokemonDetailScreenStatic: AppRoute("pokemon_detail_screen/{pokemonName}")
    class PokemonDetailScreen(pokemonName: String): AppRoute("pokemon_detail_screen/$pokemonName")
}