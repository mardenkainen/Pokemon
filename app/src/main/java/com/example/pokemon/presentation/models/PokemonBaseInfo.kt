package com.example.pokemon.presentation.models

data class PokemonBaseInfo(
    val name: String = "",
    val number: String = "",
    val imageUrl: String? = null,
    val types: List<PokemonType> = listOf()
)
