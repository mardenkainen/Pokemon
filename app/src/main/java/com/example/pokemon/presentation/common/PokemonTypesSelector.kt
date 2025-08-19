package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.ui.theme.BorderGray
import com.example.pokemon.presentation.ui.theme.PokemonTheme

@Composable
fun PokemonTypesSelector(selectedTypes: MutableList<PokemonType> = mutableStateListOf()) {
    FlowRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PokemonType.entries.forEach {
            Box(
                modifier = Modifier.clickable(
                    interactionSource = null,
                    indication = ripple(radius = 0.dp)
                ) {
                    if (selectedTypes.contains(it)) selectedTypes.remove(it) else selectedTypes.add(
                        it
                    )
                }) {
                PokemonTypeSelectableItem(it, selectedTypes.contains(it))
            }
        }
    }
}

@Composable
fun PokemonTypeSelectableItem(pokemonType: PokemonType, selected: Boolean) {
    val backgroundColor = if (selected) pokemonType.color else Color.Transparent
    val tint = if (selected) Color.White else BorderGray
    val borderWidth = if (selected) (-1).dp else 2.dp
    Box(
        modifier = Modifier
            .clip(
                shape = RoundedCornerShape(64.dp)
            )
            .background(
                color = backgroundColor
            )
            .border(width = borderWidth, color = tint, shape = RoundedCornerShape(64.dp))
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = pokemonType.iconId),
                contentDescription = "",
                modifier = Modifier.size(22.dp),
                colorFilter = ColorFilter.tint(tint)
            )
            Text(
                text = stringResource(id = pokemonType.nameId).uppercase(),
                style = MaterialTheme.typography.bodyMedium,
                color = tint,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

@Preview
@Composable
fun PokemonTypeSelectorPreview() {
    PokemonTheme {
        PokemonTypesSelector(selectedTypes = mutableListOf(PokemonType.Grass, PokemonType.Psychic))
    }
}