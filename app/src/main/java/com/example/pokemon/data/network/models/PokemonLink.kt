package com.example.pokemon.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class PokemonLink(
    val name: String,
    val url: String
)