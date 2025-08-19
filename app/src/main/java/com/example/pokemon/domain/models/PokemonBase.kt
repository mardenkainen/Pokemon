package com.example.pokemon.domain.models

data class PokemonBase(
    val id: Int,
    val number: Int,
    val name: String,
    val imageUrl: String?,
    val elements: List<Element>
)
