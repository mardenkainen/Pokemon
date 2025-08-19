package com.example.pokemon.domain.repositories

import com.example.pokemon.domain.ApiResponse
import kotlinx.coroutines.flow.Flow

interface PokemonsLoader {
    fun loadPokemonsData(): Flow<ApiResponse<Int>>
}