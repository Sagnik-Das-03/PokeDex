package com.sd.pokedex.presentation.pokemonlist.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sd.pokedex.R

@Composable
fun LoadingScreen(
    paddingValues: PaddingValues,
    screenHeight: Int,
    curProgress: Float,
    loadingColor:Color
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        Color.Red,
                        Color.White,
                        Color.White,
                        Color.LightGray
                    )
                )
            )
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_international_pok_mon_logo),
            contentDescription = "poke logo",
            contentScale = ContentScale.FillBounds
        )
        Spacer(modifier = Modifier.height(64.dp))

        Box(modifier = Modifier, contentAlignment = Alignment.Center){
            CircularProgressIndicator(
                modifier = Modifier.size((screenHeight * 0.2).dp),
                color = loadingColor,
                trackColor = Color.LightGray,
                strokeCap = StrokeCap.Round,
                strokeWidth = 10.dp,
                progress = curProgress
            )
            Text(
                text = "${(curProgress * 100).toInt()}%",
                style = MaterialTheme.typography.headlineSmall
                    .copy(fontWeight = FontWeight.ExtraBold,
                        fontStyle = FontStyle.Italic),
                color = loadingColor)
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Loading Pokedex",
            style = MaterialTheme.typography.headlineSmall
                .copy(fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Italic),
            color = loadingColor)
        Spacer(modifier = Modifier.height(32.dp))
    }
}