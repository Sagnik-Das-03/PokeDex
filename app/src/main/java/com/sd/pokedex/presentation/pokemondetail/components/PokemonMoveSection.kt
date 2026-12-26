package com.sd.pokedex.presentation.pokemondetail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sd.pokedex.data.remote.responses.pokemondto.Move
import com.sd.pokedex.data.remote.responses.pokemondto.Pokemon


@Composable
fun PokemonMoveSection(pokemon: Pokemon){
    Column {
        Text(
            text = "Moves:",
            fontSize = 25.sp,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )
        MoveGrid(moves = pokemon.moves)
    }
}

@Composable
fun MoveGrid(moves: List<Move>) {
    Column(modifier = Modifier.padding(16.dp)) {
        moves.chunked(3).forEach { rowItems ->
            Row(modifier = Modifier.fillMaxWidth()) {
                rowItems.forEach { move ->
                    Box(contentAlignment = Alignment.Center,
                        modifier = Modifier

                            .background(color = MaterialTheme.colorScheme.scrim.copy(0.9f), shape = RoundedCornerShape(8.dp))
                            .padding(4.dp)
                    ){
                        Text(
                            text = move.move.name,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            modifier = Modifier
                                .padding(4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                }
                if (rowItems.size < 3) {
                    repeat(3 - rowItems.size) {
                        Spacer(modifier = Modifier
                            .weight(1f)
                            .padding(8.dp))
                    }
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
    Spacer(modifier = Modifier.height(80.dp))
}