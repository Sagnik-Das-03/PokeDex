package com.sd.pokedex.presentation.pokemondetail


import androidx.lifecycle.ViewModel
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon
import com.sd.pokedex.data.repository.PokemonRepository
import com.sd.pokedex.util.Resource

class PokemonDetailViewModel(
    private val repository: PokemonRepository
) : ViewModel() {

    suspend fun getPokemonInfo(pokemonName: String): Resource<Pokemon> {
        return repository.getPokemonInfo(pokemonName)
    }
}

