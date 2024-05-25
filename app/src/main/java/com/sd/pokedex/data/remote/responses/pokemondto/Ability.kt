package com.sd.pokedex.data.remote.responses.pokemondto

data class Ability(
    val ability: AbilityX,
    val is_hidden: Boolean,
    val slot: Int
)