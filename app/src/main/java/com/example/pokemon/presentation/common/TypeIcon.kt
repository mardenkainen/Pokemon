package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.ui.theme.PokemonTheme

@Composable
fun TypeIconList(type: List<PokemonType>) {
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        type.forEach {
            TypeIcon(it)
        }
    }
}

@Composable
fun TypeIcon(type: PokemonType) {
    Box(
        Modifier
            .size(24.dp)
            .background(type.color, shape = CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(id = type.iconId),
            contentDescription = "",
            modifier = Modifier.fillMaxSize(0.7f),
            colorFilter = ColorFilter.tint(Color.White)
        )
    }
}

@Preview
@Composable
fun TypeIconPreview() {
    PokemonTheme {
        TypeIcon(PokemonType.Fire)
    }
}

@Preview
@Composable
fun TypeIconListPreview() {
    PokemonTheme {
        TypeIconList(listOf(PokemonType.Bug, PokemonType.Electric))
    }
}