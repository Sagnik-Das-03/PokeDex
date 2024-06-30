package com.sd.pokedex.presentation.pokemonlist.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sd.pokedex.data.models.PokeDexListEntry
import com.sd.pokedex.presentation.destinations.PokemonDetailScreenDestination
import com.sd.pokedex.presentation.pokemonlist.PokemonListViewModel

@Composable
fun PokemonListItem(
    pokedexEntry: PokeDexListEntry,
    viewModel: PokemonListViewModel,
    defaultColor: Color,
    navigator: DestinationsNavigator
) {
    val screenHeight = LocalConfiguration.current.screenHeightDp
    val screenWidth = LocalConfiguration.current.screenWidthDp
    var dominantColor by remember { mutableStateOf(defaultColor) }
    var mutedColor by remember { mutableStateOf(defaultColor) }
    var colorparsed by remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .padding(8.dp)
            .clickable {
                navigator.navigate(PokemonDetailScreenDestination(pokemonName = pokedexEntry.pokemonName, dominantColor = colorparsed))
            }
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        dominantColor,
                        dominantColor.copy(alpha = 0.3f),
                        Color.White
                    ),
                    start = Offset(0.4f, 0.4f)
                ),
                shape = RoundedCornerShape(12.dp)
            )
            .fillMaxWidth()
            .height((screenHeight * 0.3).dp)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
        ) {
            val imageRequest = ImageRequest.Builder(context)
                .data(pokedexEntry.imageUrl)
                .target { result ->
                    viewModel.calcDominantColor(result) { newColor ->
                        dominantColor = newColor
                        colorparsed = dominantColor.toArgb()
                    }
                    viewModel.mutedColor(result) { newColor ->
                        mutedColor = newColor
                    }
                }
                .build()
            AsyncImage(
                model = pokedexEntry.imageUrl,
                contentDescription = "Image of : ${pokedexEntry.pokemonName}",
                onSuccess = {
                    ImageLoader.Builder(context).build().enqueue(imageRequest)
                },
                modifier = Modifier
                    .size((screenHeight * 0.2).dp)
                    .aspectRatio(1f)
            )
            Text(text = pokedexEntry.pokemonName,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth())
            Text(text = "#${pokedexEntry.number}",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp))
        }
    }
}