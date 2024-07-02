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
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults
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
import com.ramcosta.composedestinations.annotation.Destination
import com.ramcosta.composedestinations.annotation.RootNavGraph
import com.ramcosta.composedestinations.navigation.DestinationsNavigator
import com.sd.pokedex.R
import com.sd.pokedex.presentation.pokemonlist.components.ErrorScreen
import com.sd.pokedex.presentation.pokemonlist.components.LoadingScreen
import com.sd.pokedex.presentation.pokemonlist.components.PokemonListItem
import com.sd.pokedex.util.images
import org.koin.java.KoinJavaComponent

@OptIn(ExperimentalMaterial3Api::class)
@Destination
@RootNavGraph(start = true)
@Composable
fun PokemonListScreen(
    navigator: DestinationsNavigator,
) {
    val backgroundImage = images.random()
    val screenHeight = LocalConfiguration.current.screenHeightDp
    val viewModel by KoinJavaComponent.inject<PokemonListViewModel>(PokemonListViewModel::class.java)
    val pokeList by viewModel.pokemonList.collectAsState()
    val defaultDominantColor = MaterialTheme.colorScheme.surface
    val endReached by viewModel.endReached.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val isError by viewModel.loadError.collectAsState()
    val isSearching by viewModel.isSearching.collectAsState()
    var progressAnimPlayed by rememberSaveable { mutableStateOf(false) }
    val curProgress by animateFloatAsState(
        targetValue = if (progressAnimPlayed) 1f else 0f,
        animationSpec = TweenSpec(
            durationMillis = 2500,
            delay = 200
        ),
        finishedListener = { progressAnimPlayed = false }
    )
    val loadingColor by animateColorAsState(
        targetValue = if (progressAnimPlayed) Color.Green.copy(green = 0.7f) else Color.Red,
        animationSpec = TweenSpec(
            durationMillis = 2200,
            delay = 100
        ),
        label = "Color Anim",
        finishedListener = { progressAnimPlayed = false }
    )

    LaunchedEffect(key1 = Unit) {
        progressAnimPlayed = true
    }

    var query by remember { mutableStateOf("") }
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
                        DockedSearchBar(
                            modifier = Modifier
                                .padding(horizontal = 12.dp)
                                .height((screenHeight * 0.08).dp)
                                .fillMaxWidth(),
                            shape = SearchBarDefaults.dockedShape,
                            colors = SearchBarDefaults.colors(),
                            tonalElevation = 8.dp,
                            placeholder = {
                                Text(
                                    text = "Search",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Outlined.Search,
                                    contentDescription = "Search"
                                )
                            },
                            trailingIcon = {
                                IconButton(onClick = {
                                    query = ""
                                    viewModel.searchPokemonList(query)
                                }
                                )
                                {
                                    Icon(
                                        imageVector = Icons.Outlined.Clear,
                                        contentDescription = "Clear"
                                    )
                                }
                            },
                            query = query,
                            onQueryChange = {
                                query = it
                                viewModel.searchPokemonList(query = query)
                            },
                            onSearch = { },
                            active = true,
                            content = {},
                            onActiveChange = {}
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
                    state = LazyGridState(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    columns = GridCells.Fixed(count = 2),
                    modifier = Modifier
                        .background(Color.White)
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


