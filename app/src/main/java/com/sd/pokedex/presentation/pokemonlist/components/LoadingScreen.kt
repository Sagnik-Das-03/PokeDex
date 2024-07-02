package com.sd.pokedex.presentation.pokemonlist.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sd.pokedex.R

@Composable
fun LoadingScreen(
    paddingValues: PaddingValues,
    screenHeight: Int,
    curProgress: Float,
    loadingColor:Color,
    drawable: Int
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(paddingValues = paddingValues)
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.scrim)
    ) {
        Box(modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.scrim),
            contentAlignment = Alignment.BottomCenter,){
            Image(
                painter = painterResource(id = R.drawable.pokeball),
                contentDescription = "Loading Image",
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .fillMaxSize()
                    .aspectRatio(1f)
                    .offset(x = (-screenHeight * 0.25).dp, y = (-screenHeight * 0.05).dp)
                    .padding(28.dp),
            )
            Image(
                painter = painterResource(id = drawable),
                contentDescription = "Loading Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .aspectRatio(1f)
                    .scale(1f)
                    .padding(bottom = 32.dp),
            )
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(top = (50).dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height((screenHeight * 0.56).dp))
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .height((screenHeight * 0.4).dp)
                        .width((screenHeight * 0.5).dp)
                        .padding(vertical = 28.dp, horizontal = 64.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(modifier = Modifier,
                        contentAlignment = Alignment.Center){
                        CircularProgressIndicator(
                            modifier = Modifier.size((screenHeight * 0.24).dp),
                            color = loadingColor,
                            trackColor = Color.LightGray,
                            strokeCap = StrokeCap.Round,
                            strokeWidth = 10.dp,
                            progress = curProgress
                        )
                        Column(
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_international_pok_mon_logo),
                                contentDescription = "poke logo",
                                alignment = Alignment.Center,
                                modifier = Modifier.scale(0.5f)
                            )
                            Text(
                                text = "${(curProgress * 100).toInt()}%",
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.titleLarge
                                    .copy(fontWeight = FontWeight.ExtraBold,
                                        fontStyle = FontStyle.Italic),
                                color = loadingColor)
                            Text(
                                text = "Loading",
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.titleLarge
                                    .copy(fontWeight = FontWeight.ExtraBold,
                                        fontStyle = FontStyle.Italic),
                                color = Color.White)
                            Spacer(modifier = Modifier.height(32.dp))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}