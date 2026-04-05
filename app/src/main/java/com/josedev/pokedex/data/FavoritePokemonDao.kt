package com.josedev.pokedex.data

import androidx.room.*
import com.josedev.pokedex.data.models.FavoritePokemon
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritePokemonDao {
    @Query("SELECT * FROM favorites")
    fun getAllFavorites(): Flow<List<FavoritePokemon>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(pokemon: FavoritePokemon)

    @Delete
    suspend fun deleteFavorite(pokemon: FavoritePokemon)

    @Query("SELECT EXISTS(SELECT * FROM favorites WHERE pokemonName = :name)")
    suspend fun isFavorite(name: String): Boolean
}
