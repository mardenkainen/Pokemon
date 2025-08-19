package com.example.pokemon.presentation.screen.pokemon_info

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.example.pokemon.R
import com.example.pokemon.presentation.common.IconWithText
import com.example.pokemon.presentation.common.PokemonStatsInfo
import com.example.pokemon.presentation.common.PokemonTypeCard
import com.example.pokemon.presentation.models.PokemonDetailInfo
import com.example.pokemon.presentation.models.PokemonStats
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.models.Stat
import com.example.pokemon.presentation.ui.theme.Grey
import com.example.pokemon.presentation.ui.theme.PokemonTheme
import com.example.pokemon.presentation.ui.theme.PrimaryWhite

@Composable
fun PokemonInfoScreen(
    pokemon: State<PokemonDetailInfo?>,
    onBackClick: () -> Unit = { }
) {
    val context = LocalContext.current

    val mainColor = pokemon.value?.types?.getOrNull(0)?.color ?: Grey
    Scaffold { contentPadding ->
        Box(
            modifier = Modifier
                .padding(contentPadding)
                .padding(top = 6.dp)
                .clip(
                    shape = RoundedCornerShape(topEnd = 32.dp, bottomEnd = 32.dp))
                .background(
                    color = mainColor
                )
                .clickable {
                    onBackClick.invoke()
                }
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.TopStart
        ) {
            Icon(
                modifier = Modifier
                    .padding(12.dp)
                    .size(24.dp)
                    .aspectRatio(1f),
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                tint = PrimaryWhite,
                contentDescription = null
            )
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            pokemon.value?.let { pokemon ->
                val mainType = pokemon.types.getOrNull(0)
                Spacer(modifier = Modifier.padding(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .aspectRatio(1f),
                    contentAlignment = Alignment.Center
                ) {
                    if (mainType != null) {
                        Image(
                            modifier = Modifier
                                .fillMaxSize()
                                .alpha(0.4f),
                            painter = painterResource(id = mainType.iconId),
                            colorFilter = ColorFilter.tint(mainType.color),
                            contentDescription = null
                        )
                    }
                    AsyncImage(
                        modifier = Modifier.fillMaxSize(0.9f),
                        model = ImageRequest.Builder(context).data(pokemon.imageUrl).build(),
                        contentDescription = null
                    )
                }
                Spacer(modifier = Modifier.padding(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                color = mainType?.color ?: Grey,
                                shape = RoundedCornerShape(topEnd = 32.dp, bottomEnd = 32.dp)
                            )
                            .padding(12.dp),
                        contentAlignment = Alignment.TopStart
                    ) {
                        BasicText(
                            text = pokemon.name,
                            maxLines = 1,
                            autoSize = TextAutoSize.StepBased(maxFontSize = 29.sp),
                            style = LocalTextStyle.current.copy(color = Color.White)
                        )
                        Text(text = " ", fontSize = 28.sp)
                    }
                    Text(
                        modifier = Modifier
                            .wrapContentHeight()
                            .padding(end = 6.dp),
                        text = pokemon.number,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    pokemon.types.forEach {
                        PokemonTypeCard(it)
                    }
                }
                Spacer(modifier = Modifier.padding(12.dp))
                PokemonStatsInfo(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    pokemonStats = pokemon.stats,
                    color = mainType?.color ?: Grey
                )
                Column(
                    modifier = Modifier
                        .padding(12.dp)
                        .align(Alignment.End),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    IconWithText("${pokemon.weight}", painterResource(id = R.drawable.ic_weight))
                    IconWithText("${pokemon.height}", painterResource(id = R.drawable.ic_height))
                }

            }
        }
    }
}


@Composable
@Preview
fun PokemonInfoPreview() {
    PokemonTheme {
        PokemonInfoScreen(
            remember {
                mutableStateOf(
                    PokemonDetailInfo(
                        id = 1,
                        number = "100",
                        name = "Pokemon name",
                        height = 10,
                        weight = 90,
                        stats = PokemonStats(
                            hp = Stat(90, 255),
                            attack = Stat(90, 255),
                            defense = Stat(90, 255),
                            specialAttack = Stat(90, 255),
                            specialDefense = Stat(90, 255),
                            speed = Stat(90, 255)
                        ),
                        imageUrl = "",
                        types = listOf(PokemonType.Dark, PokemonType.Ice)
                    )
                )
            }
        )
    }
}