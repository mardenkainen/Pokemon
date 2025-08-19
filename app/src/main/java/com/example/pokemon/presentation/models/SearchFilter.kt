package com.example.pokemon.presentation.models

data class SearchFilter(
    val name: String = "",
    val sortType: SortType = SortType.Number,
    val pokemonTypes: List<PokemonType> = listOf()
)
