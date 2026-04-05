package com.josedev.pokedex.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.josedev.pokedex.data.models.FavoritePokemon

@Database(entities = [FavoritePokemon::class], version = 1)
abstract class PokemonDatabase : RoomDatabase() {
    abstract val dao: FavoritePokemonDao
}
