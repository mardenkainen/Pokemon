package com.example.pokemon.presentation.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemon.presentation.models.PokemonStats
import com.example.pokemon.presentation.models.Stat
import com.example.pokemon.presentation.ui.theme.Orange
import com.example.pokemon.presentation.ui.theme.PokemonTheme
import com.example.pokemon.presentation.ui.theme.Red

@Composable
fun PokemonStatsInfo(
    modifier: Modifier = Modifier,
    pokemonStats: PokemonStats,
    color: Color
) {
    Row(modifier = modifier) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(fontSize = 12.sp, textAlign = TextAlign.Center, text = "hp")
            Text(fontSize = 12.sp, textAlign = TextAlign.Center, text = "Attack")
            Text(fontSize = 12.sp, textAlign = TextAlign.Center, text = "Defence")
            Text(fontSize = 12.sp, textAlign = TextAlign.Center, text = "Special attack")
            Text(fontSize = 12.sp, textAlign = TextAlign.Center, text = "Special defence")
            Text(fontSize = 12.sp, textAlign = TextAlign.Center, text = "Speed")
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Stat(stat = pokemonStats.hp, color = color)
            Stat(stat = pokemonStats.attack, color = color)
            Stat(stat = pokemonStats.defense, color = color)
            Stat(stat = pokemonStats.specialAttack, color = color)
            Stat(stat = pokemonStats.specialDefense, color = color)
            Stat(stat = pokemonStats.speed, color = color)
        }
    }

}

@Composable
fun Stat(stat: Stat, color: Color = Red) {
    val progress = stat.current.toFloat() / stat.max
    LinearProgressIndicator(
        progress = { progress },
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        color = color,
        trackColor = color.copy(alpha = 0.5f),
        strokeCap = StrokeCap.Round,
        gapSize = (-6).dp,
        drawStopIndicator = {

        }
    )
}

@Composable
@Preview
fun StatsPreview() {
    PokemonTheme {
        PokemonStatsInfo(
            pokemonStats = PokemonStats(
                hp = Stat(90,255),
                attack = Stat(23,255),
                defense = Stat(84,255),
                specialAttack = Stat(11,255),
                specialDefense = Stat(56,255),
                speed = Stat(200,255)
            ),
            color = Orange
        )
    }
}

@Composable
@Preview
fun StatPreview() {
    PokemonTheme {
        Stat(Stat(90, 255))
    }
}