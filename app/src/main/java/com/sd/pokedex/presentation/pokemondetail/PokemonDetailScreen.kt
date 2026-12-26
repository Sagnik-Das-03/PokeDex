package com.sd.pokedex.presentation.pokemondetail


import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sd.pokedex.R
import com.sd.pokedex.data.repository.PokemonRepository
import com.sd.pokedex.presentation.destinations.PokemonListScreenDestination

import com.sd.pokedex.util.Resource
import com.sd.pokedex.util.parseStatToAbbr
import com.sd.pokedex.util.parseStatToColor
import com.sd.pokedex.util.parseTypeToColor
import com.sd.pokedex.util.parseTypeToIcon
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon
import com.sd.pokedex.data.remote.responses.pokemondto.Type
import com.sd.pokedex.presentation.pokemondetail.components.PokemonDetailStateWrapper
import com.sd.pokedex.presentation.pokemondetail.components.PokemonDetailTopSection
import com.sd.pokedex.presentation.pokemondetail.components.PokemonStat
import org.koin.java.KoinJavaComponent
import timber.log.Timber

import java.util.*
import kotlin.math.round
@Destination
@Composable
fun PokemonDetailScreen(
    dominantColor: Int,
    pokemonName: String,
    navigator: DestinationsNavigator,
) {
    val topPadding: Dp = 20.dp
    val pokemonImageSize: Dp = 200.dp
    // Kept for as long as the screen is open, so redraws don't download everything again
    val viewModel = viewModel { PokemonDetailViewModel(KoinJavaComponent.get(PokemonRepository::class.java)) }
    val pokemon by produceState<Resource<Pokemon>>(initialValue = Resource.Loading()) {
        value = viewModel.getPokemonInfo(pokemonName.lowercase())
    }
    Timber.tag("PokeInfo").i(pokemonName)
    Timber.tag("PokeInfo").i("${pokemon.data}")
    LaunchedEffect(pokemonName) {
        viewModel.getPokemonInfo(pokemonName.lowercase())
    }
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(dominantColor))
        .padding(bottom = 0.dp)
    ){
        PokemonDetailTopSection(
            navigator = navigator,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.2f)
                .align(Alignment.TopCenter)
        )

        PokemonDetailStateWrapper(
            pokemon = pokemon,
            dominantColor = dominantColor,
            pokemonName = pokemonName,
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = topPadding + pokemonImageSize / 2f,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                )
                .shadow(10.dp, RoundedCornerShape(10.dp))
                .clip(RoundedCornerShape(10.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(16.dp)
                .align(Alignment.BottomCenter),
            loadingModifier = Modifier
                .size(100.dp)
                .padding(
                    top = topPadding + pokemonImageSize / 2f,
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                )

        )
        Box(contentAlignment = Alignment.TopCenter,
            modifier = Modifier
                .fillMaxSize())
        {
            if(pokemon is Resource.Success) {
                pokemon.data?.sprites?.let {
                    AsyncImage(
                        model = it.other.home.front_default,
                        contentDescription = pokemon.data!!.name,
                        modifier = Modifier
                            .size(pokemonImageSize)
                            .offset(y = topPadding)
                    )
                }
            }
        }
    }
}











