package com.sd.pokedex.presentation.pokemondetail.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon

@Composable
fun PokemonAbilitySection(pokemon: Pokemon) {
    Spacer(modifier = Modifier.height(12.dp))
    Text(
        text = "Abilities:",
        fontSize = 25.sp,
        color = MaterialTheme.colorScheme.onSurface,
        fontWeight = FontWeight.Bold
    )
    Column {
        pokemon.abilities.forEach {
            Text(
                text = it.ability.name,
                fontSize = 16.sp,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(8.dp),
                color = MaterialTheme.colorScheme.scrim
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}