package com.example.pokemon.data.network.models

import kotlinx.serialization.Serializable

@Serializable
data class PokemonsRequest(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PokemonLink>
)