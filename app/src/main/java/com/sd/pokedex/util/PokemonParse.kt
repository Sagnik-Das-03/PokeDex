package com.sd.pokedex.util

import androidx.compose.ui.graphics.Color
import com.sd.pokedex.R
import com.sd.pokedex.ui.theme.AtkColor
import com.sd.pokedex.ui.theme.DefColor
import com.sd.pokedex.ui.theme.HPColor
import com.sd.pokedex.ui.theme.SpAtkColor
import com.sd.pokedex.ui.theme.SpDefColor
import com.sd.pokedex.ui.theme.SpdColor
import com.sd.pokedex.ui.theme.TypeBug
import com.sd.pokedex.ui.theme.TypeDark
import com.sd.pokedex.ui.theme.TypeDragon
import com.sd.pokedex.ui.theme.TypeElectric
import com.sd.pokedex.ui.theme.TypeFairy
import com.sd.pokedex.ui.theme.TypeFighting
import com.sd.pokedex.ui.theme.TypeFire
import com.sd.pokedex.ui.theme.TypeFlying
import com.sd.pokedex.ui.theme.TypeGhost
import com.sd.pokedex.ui.theme.TypeGrass
import com.sd.pokedex.ui.theme.TypeGround
import com.sd.pokedex.ui.theme.TypeIce
import com.sd.pokedex.ui.theme.TypeNormal
import com.sd.pokedex.ui.theme.TypePoison
import com.sd.pokedex.ui.theme.TypePsychic
import com.sd.pokedex.ui.theme.TypeRock
import com.sd.pokedex.ui.theme.TypeSteel
import com.sd.pokedex.ui.theme.TypeWater
import com.sd.pokedex.data.remote.responses.pokemondto.Stat
import com.sd.pokedex.data.remote.responses.pokemondto.Type
import java.util.*

fun parseTypeToColor(type: Type): Color {
    return when(type.type.name.lowercase(Locale.ROOT)) {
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
fun parseTypeToIcon(type: Type): Int {
    return when(type.type.name.lowercase(Locale.ROOT)) {
        "normal" -> R.drawable.normal
        "fire" -> R.drawable.fire
        "water" -> R.drawable.water
        "electric" -> R.drawable.electric
        "grass" -> R.drawable.grass
        "ice" -> R.drawable.ice
        "fighting" -> R.drawable.fighting
        "poison" -> R.drawable.poison
        "ground" -> R.drawable.ground
        "flying" -> R.drawable.flying
        "psychic" -> R.drawable.psychic
        "bug" -> R.drawable.bug
        "rock" -> R.drawable.rock
        "ghost" -> R.drawable.ghost
        "dragon" -> R.drawable.dragon
        "dark" -> R.drawable.dark
        "steel" -> R.drawable.steel
        "fairy" -> R.drawable.fairy
        else -> R.drawable.normal
    }
}

fun parseStatToColor(stat: Stat): Color {
    return when(stat.stat.name.lowercase(Locale.ROOT)) {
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
    return when(stat.stat.name.lowercase(Locale.ROOT)) {
        "hp" -> "HP"
        "attack" -> "Atk"
        "defense" -> "Def"
        "special-attack" -> "SpAtk"
        "special-defense" -> "SpDef"
        "speed" -> "Spd"
        else -> ""
    }
}