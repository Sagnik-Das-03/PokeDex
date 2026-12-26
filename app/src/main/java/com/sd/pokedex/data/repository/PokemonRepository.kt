package com.sd.pokedex.data.repository

import com.sd.pokedex.data.remote.PokeApi

import com.sd.pokedex.util.Resource
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon
import com.sd.pokedex.data.remote.responses.pokelist.PokemonList
import timber.log.Timber


class PokemonRepository(
    private val api: PokeApi
){

    suspend fun getPokemonList(limit: Int, offset: Int) : Resource<PokemonList> {
        val response = try {
            api.getPokemonList(limit, offset)
        }catch (e : Exception) {
            return Resource.Error(
                if(e.javaClass.canonicalName.isNullOrBlank()) ""
                else e.javaClass.canonicalName
            )
        }
        return Resource.Success(response)
    }

    suspend fun getPokemonInfo(pokemonName: String) : Resource<Pokemon> {
        val response = try {
            api.getPokemonInfo(pokemonName)
        }catch (e : Exception) {
            Timber.tag("PokeInfo").i(e)
            return Resource.Error(
                if(e.javaClass.canonicalName.isNullOrBlank()) ""
                else e.javaClass.canonicalName
            )
        }
        return Resource.Success(response)
    }
}