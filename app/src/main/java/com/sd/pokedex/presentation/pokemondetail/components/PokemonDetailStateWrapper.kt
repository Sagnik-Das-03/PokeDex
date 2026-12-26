package com.sd.pokedex.presentation.pokemondetail.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon
import com.sd.pokedex.presentation.pokemondetail.loading.LoadingDetailsScreen
import com.sd.pokedex.util.Resource

@Composable
fun PokemonDetailStateWrapper(
    pokemonName : String,
    dominantColor: Int,
    pokemon: Resource<Pokemon>,
    modifier: Modifier = Modifier,
    loadingModifier: Modifier = Modifier
) {
    val screenheight = LocalConfiguration.current.screenHeightDp
    when(pokemon) {
        is Resource.Success -> {
            PokemonDetailSection(
                pokemon = pokemon.data!!,
                modifier = modifier
                    .offset(y = (-20).dp)
            )
        }
        is Resource.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                Text(
                    text = pokemon.message!!,
                    color = Color.Red,
                    modifier = modifier
                )
            }
        }
        is Resource.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                LoadingDetailsScreen(screenHeight = screenheight, pokemomName = pokemonName, dominantColor= dominantColor)
            }
        }
    }
}