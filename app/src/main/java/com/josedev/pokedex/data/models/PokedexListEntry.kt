package com.josedev.pokedex.data.models

data class PokedexListEntry(
    val pokemonName: String,
    val imgURL: String,
    val number: Int,
    val isFavourite: Boolean = false
)
