package com.example.pokemon.presentation.models

data class PokemonStats (
    val hp: Stat,
    val attack: Stat,
    val defense: Stat,
    val specialAttack: Stat,
    val specialDefense: Stat,
    val speed: Stat,
)