package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.example.pokemon.presentation.models.PokemonBaseInfo
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.ui.theme.PokemonTheme

@Composable
fun PokemonCard(pokemonBaseInfo: PokemonBaseInfo) {
    val mainType = pokemonBaseInfo.types.getOrNull(0)
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxWidth()
            .shadow(elevation = 5.dp, shape = RoundedCornerShape(12.dp))
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 6.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    )
    {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                modifier = Modifier.wrapContentHeight(),
                text = pokemonBaseInfo.number,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
            )
            TypeIconList(pokemonBaseInfo.types)
        }
        Box(
            modifier = Modifier
                .weight(weight = 1f, fill = false)
                .aspectRatio(1f),
            contentAlignment = Alignment.Center
        ) {
            if (mainType != null) {
                Image(
                    modifier = Modifier.fillMaxSize()
                        .alpha(0.4f),
                    painter = painterResource(id = mainType.iconId),
                    colorFilter = ColorFilter.tint(mainType.color),
                    contentDescription = null
                )
            }
            AsyncImage(
                modifier = Modifier.fillMaxSize(0.9f),
                model = ImageRequest.Builder(context).data(pokemonBaseInfo.imageUrl).build(),
                contentDescription = null
            )
        }
        Spacer(modifier = Modifier.padding(4.dp))
        Box(
            contentAlignment = Alignment.Center
        ) {
            BasicText(
                text = pokemonBaseInfo.name,
                maxLines = 1,
                autoSize = TextAutoSize.StepBased(maxFontSize = 22.sp),
                style = LocalTextStyle.current
            )
            Text(text = " ", fontSize = 28.sp)
        }
    }
}

@Preview
@Composable
fun PokemonCardPreview() {
    PokemonTheme {
        PokemonCard(
            PokemonBaseInfo(
                name = "Charizard",
                number = "006",
                imageUrl = null,
                types = listOf(PokemonType.Fire, PokemonType.Flying)
            )
        )
    }
}