package com.sd.pokedex.data.remote.responses.pokemondto

data class Move(
    val move: MoveX,
    val version_group_details: List<VersionGroupDetail>
)