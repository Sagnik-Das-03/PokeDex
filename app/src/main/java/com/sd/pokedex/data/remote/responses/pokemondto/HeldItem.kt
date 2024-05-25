package com.sd.pokedex.data.remote.responses.pokemondto

data class HeldItem(
    val item: Item,
    val version_details: List<VersionDetail>
)