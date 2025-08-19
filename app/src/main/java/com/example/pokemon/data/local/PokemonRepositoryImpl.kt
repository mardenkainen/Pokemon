package com.example.pokemon.data.local

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.pokemon.data.local.dao.PokemonsDao
import com.example.pokemon.data.local.dao.selectPokemonsQuery
import com.example.pokemon.data.toPokemon
import com.example.pokemon.data.toPokemonDetail
import com.example.pokemon.data.toPokemonOrder
import com.example.pokemon.data.toPokemonType
import com.example.pokemon.domain.models.Filter
import com.example.pokemon.domain.models.PokemonBase
import com.example.pokemon.domain.models.PokemonDetail
import com.example.pokemon.domain.repositories.PokemonsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val pokemonsDao: PokemonsDao
) : PokemonsRepository {
    override fun getPokemons(filter: Filter): Flow<PagingData<PokemonBase>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                val typesFilter = filter.types.map { it.toPokemonType() }
                val pokemonOrder = filter.order.toPokemonOrder()
                val query = selectPokemonsQuery(
                    types = typesFilter,
                    order = pokemonOrder,
                    name = filter.name
                )
                pokemonsDao.selectPokemonsRaw(
                    query = query
                )
            }
        ).flow.map { pagingData ->
            pagingData.map { it.toPokemon() }
        }
    }

    override suspend fun getPokemon(name: String): PokemonDetail {
        return pokemonsDao.getPokemonInfo(name).toPokemonDetail()
    }
}