package com.josedev.pokedex.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoritePokemon(
    @PrimaryKey val pokemonName: String,
    val imgURL: String,
    val number: Int
)
