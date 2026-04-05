package com.josedev.pokedex.pokemonlist

import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.palette.graphics.Palette
import com.josedev.pokedex.data.FavoritePokemonDao
import com.josedev.pokedex.data.models.FavoritePokemon
import com.josedev.pokedex.data.models.PokedexListEntry
import com.josedev.pokedex.repository.PokemonRepository
import com.josedev.pokedex.util.Constants.PAGE_SIZE
import com.josedev.pokedex.util.ResourceClass
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    private val repository: PokemonRepository,
    private val favoritePokemonDao: FavoritePokemonDao
) :  ViewModel() {

    private var curPage = 0

    var pokemonList = mutableStateOf<List<PokedexListEntry>>(listOf())
    var loadError = mutableStateOf("")
    var isLoading = mutableStateOf(false)
    var endReached = mutableStateOf(false)

    private var caughtPokemonList = listOf<PokedexListEntry>()
    private var isSearchStarting = true
    var isSearching = mutableStateOf(false)

    init {
        loadPokemonPaginated()
    }

    fun toggleFavorite(entry: PokedexListEntry) {
        viewModelScope.launch {
            val isCurrentlyFavorite = entry.isFavourite
            val updatedEntry = entry.copy(isFavourite = !isCurrentlyFavorite)
            
            // Update local list
            pokemonList.value = pokemonList.value.map {
                if (it.pokemonName == entry.pokemonName) updatedEntry else it
            }

            // Persist to database
            if (updatedEntry.isFavourite) {
                favoritePokemonDao.insertFavorite(
                    FavoritePokemon(
                        pokemonName = entry.pokemonName,
                        imgURL = entry.imgURL,
                        number = entry.number
                    )
                )
            } else {
                favoritePokemonDao.deleteFavorite(
                    FavoritePokemon(
                        pokemonName = entry.pokemonName,
                        imgURL = entry.imgURL,
                        number = entry.number
                    )
                )
            }
        }
    }

    fun searchPokemon(query: String){
        val listToSearch = if(isSearchStarting){
            pokemonList.value
        }else{
            caughtPokemonList
        }
        viewModelScope.launch(Dispatchers.Default) {
            if(query.isEmpty()){
                pokemonList.value = caughtPokemonList
                isSearching.value = false
                isSearchStarting = true
                return@launch
            }
            val results = listToSearch.filter {
                it.pokemonName.contains(query.trim(), ignoreCase = true) ||
                        it.number.toString() == query.trim()
            }
            if(isSearchStarting){
                caughtPokemonList = pokemonList.value
                isSearchStarting = false
            }
            pokemonList.value = results
            isSearching.value = true
        }
    }

    fun loadPokemonPaginated(){
        viewModelScope.launch {
            isLoading.value = true
            val result = repository.getPokemonList(PAGE_SIZE, curPage * PAGE_SIZE)

            when (result){
                is ResourceClass.Success ->{
                    endReached.value = curPage * PAGE_SIZE >= result.data!!.count
                    
                    // Get favorites from DB to mark them correctly
                    val favoriteNames = favoritePokemonDao.getAllFavorites().first().map { it.pokemonName }.toSet()

                    val pokedexEntries = result.data.results.mapIndexed { index, entry ->
                        val number = if(entry.url.endsWith("/")){
                            entry.url.dropLast(1).takeLastWhile { it.isDigit() }
                        } else {
                            entry.url.takeLastWhile { it.isDigit() }
                        }
                        val url = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${number}.png"
                        val name = entry.name.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString() }
                        
                        PokedexListEntry(
                            pokemonName = name, 
                            imgURL = url, 
                            number = number.toInt(),
                            isFavourite = favoriteNames.contains(name)
                        )
                    }
                    curPage++
                    loadError.value = ""
                    isLoading.value = false
                    pokemonList.value +=pokedexEntries
                }
                is ResourceClass.Error ->{
                    loadError.value = result.message!!
                    isLoading.value = false
                }

                is ResourceClass.Loading<*> -> TODO()
            }
        }
    }

    fun calcdominantColor(drawable: Drawable, onFinish: (Color) -> Unit){
        val bmp = (drawable as BitmapDrawable).bitmap.copy(Bitmap.Config.ARGB_8888, true)

        Palette.from(bmp).generate { palette ->
            palette?.dominantSwatch?.rgb?.let { colorValue ->
                onFinish(Color(colorValue))
            }
        }
    }
}
