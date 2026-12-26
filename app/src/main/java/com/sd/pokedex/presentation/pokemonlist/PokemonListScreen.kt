package com.sd.pokedex.presentation.pokemonlist

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sd.pokedex.R
import com.sd.pokedex.data.repository.PokemonRepository
import com.sd.pokedex.presentation.pokemonlist.components.ErrorScreen
import com.sd.pokedex.presentation.pokemonlist.components.LoadingScreen
import com.sd.pokedex.presentation.pokemonlist.components.PokemonListItem
import com.sd.pokedex.util.images
import org.koin.java.KoinJavaComponent

@Destination
@RootNavGraph(start = true)
@Composable
fun PokemonListScreen(
    navigator: DestinationsNavigator,
) {
    val backgroundImage = images.random()
    val screenHeight = LocalConfiguration.current.screenHeightDp
    // Kept for as long as the screen is open, so redraws don't download everything again
    val viewModel = viewModel { PokemonListViewModel(KoinJavaComponent.get(PokemonRepository::class.java)) }
    val pokeList by viewModel.pokemonList.collectAsState()
    val defaultDominantColor = MaterialTheme.colorScheme.surface
    val endReached by viewModel.endReached.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isError by viewModel.loadError.collectAsState()
    val isSearching by viewModel.isSearching.collectAsState()
    // The intro plays once, not every time the list comes back on screen
    var introShown by rememberSaveable { mutableStateOf(false) }
    var progressAnimPlayed by remember { mutableStateOf(!introShown) }
    var progressTarget by remember { mutableStateOf(0f) }
    val curProgress by animateFloatAsState(
        targetValue = progressTarget,
        animationSpec = TweenSpec(
            durationMillis = 2500,
            delay = 200
        ),
        finishedListener = {
            introShown = true
            progressAnimPlayed = false
        }
    )
    val loadingColor by animateColorAsState(
        targetValue = if (progressTarget == 1f) Color.Green.copy(green = 0.7f) else Color.Red,
        animationSpec = TweenSpec(
            durationMillis = 2200,
            delay = 100
        ),
        label = "Color Anim"
    )

    LaunchedEffect(key1 = Unit) {
        progressTarget = 1f
    }

    var query by rememberSaveable { mutableStateOf("") }
    val gridState = rememberLazyGridState()
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Scaffold(
            topBar = {
                if (!progressAnimPlayed && !isLoading && isError == "") {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .height((screenHeight * 0.35).dp)
                            .padding(horizontal = 8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(20.dp)
                                .scale(0.7f)
                                .fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {

                            Image(
                                painter = painterResource(id = R.drawable.pokeball),
                                contentDescription = "pokemon_logo"
                            )
                            Image(
                                painter = painterResource(id = R.drawable.ic_international_pok_mon_logo),
                                contentDescription = "pokemon_logo",
                                modifier = Modifier.scale(1.2f)
                            )
                        }
                        OutlinedTextField(
                            value = query,
                            onValueChange = {
                                query = it
                                viewModel.searchPokemonList(query = query)
                            },
                            modifier = Modifier
                                .padding(horizontal = 12.dp)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(28.dp),
                            singleLine = true,
                            placeholder = { Text(text = "Search") },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Outlined.Search,
                                    contentDescription = "Search"
                                )
                            },
                            trailingIcon = {
                                if (query.isNotEmpty()) {
                                    IconButton(onClick = {
                                        query = ""
                                        viewModel.searchPokemonList(query)
                                    }) {
                                        Icon(
                                            imageVector = Icons.Outlined.Clear,
                                            contentDescription = "Clear"
                                        )
                                    }
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        ) { paddingValues ->
            if (progressAnimPlayed) {
                LoadingScreen(paddingValues, screenHeight, curProgress, loadingColor, backgroundImage)
            } else if (isError != "") {
                ErrorScreen(message = isError)
            }
            else {
                LazyVerticalGrid(
                    state = gridState,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    columns = GridCells.Fixed(count = 2),
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.background)
                        .fillMaxSize()
                        .padding(start = 16.dp, end = 16.dp, top = ((screenHeight * 0.38) + 16).dp)
                ) {
                    itemsIndexed(items = pokeList) { index, pokedexEntry ->
                        if (index >= (pokeList.size - 1) && !endReached && !isSearching) {
                            viewModel.loadPokemonPaginated()
                        }
                        PokemonListItem(
                            pokedexEntry = pokedexEntry,
                            viewModel = viewModel,
                            defaultColor = defaultDominantColor,
                            navigator = navigator
                        )
                    }
                }
            }
        }
    }
}


