package com.example.pokemon.presentation.models

data class PokemonDetailInfo(
    val id: Int,
    val number: String,
    val name: String,
    val height: Int,
    val weight: Int,
    val stats: PokemonStats,
    val imageUrl: String?,
    val types: List<PokemonType>
)
