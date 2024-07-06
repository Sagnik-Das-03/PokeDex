package com.sd.pokedex.presentation.pokemondetail.components

import android.accounts.AuthenticatorDescription
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon

@Composable
fun PokemonImageSection(pokemon: Pokemon) {
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.fillMaxWidth()
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Variants:",
            fontSize = 25.sp,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            if(pokemon.sprites.other.home.front_default.isBlank() || pokemon.sprites.other.home.front_shiny.isBlank()){
                PokemonVariantItem(
                    model = pokemon.sprites.front_default,
                    contentDescription = "default",
                    type = "Normal",
                    modifier = Modifier.weight(1f)
                )
                PokemonVariantItem(
                    model = pokemon.sprites.front_shiny,
                    contentDescription = "shiny",
                    type = "Shiny",
                    modifier = Modifier.weight(1f)
                )
            } else {
                PokemonVariantItem(
                    model = pokemon.sprites.other.home.front_default,
                    contentDescription = "default",
                    type = "Normal",
                    modifier = Modifier.weight(1f)
                )
                PokemonVariantItem(
                    model = pokemon.sprites.other.home.front_shiny,
                    contentDescription = "shiny",
                    type = "Shiny",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun PokemonVariantItem(model: Any, contentDescription: String, type: String, modifier: Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        AsyncImage(
            model = model,
            contentDescription = contentDescription,
            modifier = Modifier.aspectRatio(1f)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = type, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
    }
}