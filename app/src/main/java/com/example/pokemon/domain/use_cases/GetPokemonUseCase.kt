package com.example.pokemon.domain.use_cases

import com.example.pokemon.domain.models.PokemonDetail
import com.example.pokemon.domain.repositories.PokemonsRepository

class GetPokemonUseCase(
    private val pokemonsRepository: PokemonsRepository
) {
    suspend operator fun invoke(name: String): PokemonDetail {
        return pokemonsRepository.getPokemon(name)
    }
}