package com.example.pokemon.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    object PokemonsList: Screen()
    @Serializable
    data class PokemonInfo(val pokemonName: String): Screen()
}