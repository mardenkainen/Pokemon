package com.example.pokemon.domain.models

data class PokemonDetail(
    val id: Int,
    val number: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val stats: Stats,
    val imageUrl: String?,
    val elements: List<Element>
)
