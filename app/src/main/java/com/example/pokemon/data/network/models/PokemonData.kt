package com.example.pokemon.data.network.models

data class PokemonData(
    val name: String,
    val id: Int,
    val weight: Int,
    val height: Int,
    val sprites: Sprites,
    val stats: List<StatInfo>,
    val types: List<TypeSlot>
)
