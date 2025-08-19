package com.example.pokemon.domain.use_cases

import androidx.paging.PagingData
import com.example.pokemon.domain.models.PokemonBase
import com.example.pokemon.domain.models.Filter
import com.example.pokemon.domain.repositories.PokemonsRepository
import kotlinx.coroutines.flow.Flow

class GetPokemonsUseCase(
    private val pokemonsRepository: PokemonsRepository
) {
    operator fun invoke(filter: Filter): Flow<PagingData<PokemonBase>> {
        return pokemonsRepository.getPokemons(filter)
    }
}