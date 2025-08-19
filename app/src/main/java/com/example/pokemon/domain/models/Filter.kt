package com.example.pokemon.domain.models

data class Filter(
    val name: String,
    val order: Order,
    val types: List<Element>
)
