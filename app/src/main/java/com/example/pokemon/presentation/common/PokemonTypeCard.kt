package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.ui.theme.PokemonTheme

@Composable
fun PokemonTypeCard(type: PokemonType) {
    Box(
        modifier = Modifier
            .background(
                color = type.color,
                shape = RoundedCornerShape(64.dp)
            )
            .padding(horizontal = 14.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = type.iconId),
                contentDescription = "",
                modifier = Modifier.size(20.dp),
                colorFilter = ColorFilter.tint(Color.White)
            )
            Text(
                text = stringResource(id = type.nameId).uppercase(),
                style = MaterialTheme.typography.bodySmall,
                color = Color.White,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Preview()
@Composable
fun PokemonTypePreview() {
    PokemonTheme {
        PokemonTypeCard(PokemonType.Fire)
    }
}

@Preview()
@Composable
fun AllTypesPreview() {
    PokemonTheme {
        Column {
            PokemonType.entries.forEach {
                PokemonTypeCard(it)
            }
        }
    }
}