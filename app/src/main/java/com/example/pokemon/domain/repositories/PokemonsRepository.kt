package com.example.pokemon.domain.repositories

import androidx.paging.PagingData
import com.example.pokemon.domain.models.Filter
import com.example.pokemon.domain.models.PokemonBase
import com.example.pokemon.domain.models.PokemonDetail
import kotlinx.coroutines.flow.Flow

interface PokemonsRepository {
    fun getPokemons(filter: Filter): Flow<PagingData<PokemonBase>>

    suspend fun getPokemon(name: String): PokemonDetail
}