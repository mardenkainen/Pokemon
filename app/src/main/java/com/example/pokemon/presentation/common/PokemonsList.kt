package com.example.pokemon.presentation.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.pokemon.presentation.models.PokemonBaseInfo
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.ui.theme.PokemonTheme
import kotlinx.coroutines.flow.flowOf


@Composable
private fun PokemonsList(
    pokemonBaseInfos: List<PokemonBaseInfo>,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    onClick: (PokemonBaseInfo) -> Unit
) {
    PokemonsList(
        pokemonBaseInfos = flowOf(
            PagingData.from(
                pokemonBaseInfos
            ),
        ).collectAsLazyPagingItems(),
        paddingValues = paddingValues,
        onClick = onClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonsList(
    pokemonBaseInfos: LazyPagingItems<PokemonBaseInfo>,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    state: LazyGridState = rememberLazyGridState(),
    onClick: (PokemonBaseInfo) -> Unit
) {
    LazyVerticalGrid(
        modifier = Modifier.fillMaxSize(),
        contentPadding = paddingValues,
        state = state,
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(count = pokemonBaseInfos.itemCount) {
            pokemonBaseInfos[it]?.let { info ->
                Box(modifier = Modifier.clickable { onClick(info) }) {
                    PokemonCard(pokemonBaseInfo = info)
                }
            }
        }
        if (pokemonBaseInfos.itemCount==0) {
            item {
                Box(modifier = Modifier.fillMaxSize())
            }
        }
    }

}

@Preview
@Composable
fun PokemonsListPreview() {
    PokemonTheme {
        PokemonsList(
            pokemonBaseInfos = listOf(
                PokemonBaseInfo(
                    name = "Charizard",
                    number = "006",
                    types = listOf(PokemonType.Fire, PokemonType.Flying)
                ),
                PokemonBaseInfo(
                    name = "Crabominabjkhllfujdfhfdh",
                    number = "006",
                    types = listOf(PokemonType.Dark, PokemonType.Grass)
                ),
                PokemonBaseInfo(
                    name = "Crabominabjkhllfujdfhfdh",
                    number = "006",
                    types = listOf(PokemonType.Fairy, PokemonType.Ice)
                )
            )
        ) {

        }
    }
}