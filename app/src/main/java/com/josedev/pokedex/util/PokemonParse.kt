package com.josedev.pokedex.util

import androidx.compose.ui.graphics.Color
import com.josedev.pokedex.data.remote.responses.Stat
import com.josedev.pokedex.data.remote.responses.Type
import com.josedev.pokedex.ui.theme.AtkColor
import com.josedev.pokedex.ui.theme.DefColor
import com.josedev.pokedex.ui.theme.HPColor
import com.josedev.pokedex.ui.theme.SpAtkColor
import com.josedev.pokedex.ui.theme.SpDefColor
import com.josedev.pokedex.ui.theme.SpdColor
import com.josedev.pokedex.ui.theme.TypeBug
import com.josedev.pokedex.ui.theme.TypeDark
import com.josedev.pokedex.ui.theme.TypeDragon
import com.josedev.pokedex.ui.theme.TypeElectric
import com.josedev.pokedex.ui.theme.TypeFairy
import com.josedev.pokedex.ui.theme.TypeFighting
import com.josedev.pokedex.ui.theme.TypeFire
import com.josedev.pokedex.ui.theme.TypeFlying
import com.josedev.pokedex.ui.theme.TypeGhost
import com.josedev.pokedex.ui.theme.TypeGrass
import com.josedev.pokedex.ui.theme.TypeGround
import com.josedev.pokedex.ui.theme.TypeIce
import com.josedev.pokedex.ui.theme.TypeNormal
import com.josedev.pokedex.ui.theme.TypePoison
import com.josedev.pokedex.ui.theme.TypePsychic
import com.josedev.pokedex.ui.theme.TypeRock
import com.josedev.pokedex.ui.theme.TypeSteel
import com.josedev.pokedex.ui.theme.TypeWater
import java.util.Locale

fun parseTypeToColor(type: Type): Color {
    return when(type.type.name.toLowerCase(Locale.ROOT)) {
        "normal" -> TypeNormal
        "fire" -> TypeFire
        "water" -> TypeWater
        "electric" -> TypeElectric
        "grass" -> TypeGrass
        "ice" -> TypeIce
        "fighting" -> TypeFighting
        "poison" -> TypePoison
        "ground" -> TypeGround
        "flying" -> TypeFlying
        "psychic" -> TypePsychic
        "bug" -> TypeBug
        "rock" -> TypeRock
        "ghost" -> TypeGhost
        "dragon" -> TypeDragon
        "dark" -> TypeDark
        "steel" -> TypeSteel
        "fairy" -> TypeFairy
        else -> Color.Black
    }
}

fun parseTypeToSpanish(type: Type): String{
    return when(type.type.name.toLowerCase(Locale.ROOT)){
        "normal" -> "Normal"
        "fire" -> "Fuego"
        "water" -> "Agua"
        "electric" -> "Electrico"
        "grass" -> "Hierba"
        "ice" -> "Hielo"
        "fighting" -> "Luchador"
        "poison" -> "Venenoso"
        "ground" -> "Tierra"
        "flying" -> "Volador"
        "psychic" -> "Psiquico"
        "bug" -> "Insecto"
        "rock" -> "Roca"
        "ghost" -> "Fantasma"
        "dragon" -> "Dragon"
        "dark" -> "Oscuro"
        "steel" -> "Acero"
        "fairy" -> "Hada"
        else -> ""
    }
}

fun parseStatToColor(stat: Stat): Color {
    return when(stat.stat.name.toLowerCase()) {
        "hp" -> HPColor
        "attack" -> AtkColor
        "defense" -> DefColor
        "special-attack" -> SpAtkColor
        "special-defense" -> SpDefColor
        "speed" -> SpdColor
        else -> Color.White
    }
}

fun parseStatToAbbr(stat: Stat): String {
    return when(stat.stat.name.toLowerCase()) {
        "hp" -> "Puntos de vida"
        "attack" -> "Ataque"
        "defense" -> "Defensa"
        "special-attack" -> "Ataque especial"
        "special-defense" -> "Defensa especial"
        "speed" -> "Velocidad"
        else -> ""
    }
}