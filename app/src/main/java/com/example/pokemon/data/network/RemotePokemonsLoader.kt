package com.example.pokemon.data.network

import com.example.pokemon.data.local.dao.PokemonsDao
import com.example.pokemon.data.network.models.PokemonData
import com.example.pokemon.data.network.models.PokemonLink
import com.example.pokemon.data.toPokemonEntity
import com.example.pokemon.domain.ApiResponse
import com.example.pokemon.domain.models.LoadingProgress
import com.example.pokemon.domain.repositories.PokemonsLoader
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RemotePokemonsLoader @Inject constructor(
    private val pokemonApi: PokemonApi,
    private val dao: PokemonsDao
): PokemonsLoader {
    suspend fun PokemonLink.toPokemonData(): PokemonData {
        return pokemonApi.getPokemonInfo(this.name)
    }

    suspend fun List<PokemonLink>.toPokemonDataList(): List<PokemonData> {
        return coroutineScope {
            val list = this@toPokemonDataList.map {
                async {
                    it.toPokemonData()
                }
            }
                .awaitAll()
            return@coroutineScope list
        }
    }

    override fun loadPokemonsData() =
        flow {
            var offset = 0
            var loaded = 0
            while (true) {
                try {
                    val request = pokemonApi.getPokemons(offset = offset)
                    val data = request.results.toPokemonDataList()
                    dao.upsetAll(data.map { it.toPokemonEntity() })
                    loaded += data.size
                    emit(ApiResponse.Loading(LoadingProgress(progress = loaded, max = request.count)))
                    offset = getNextOffset(request.next) ?: break
                } catch (e: Exception) {
                    emit(ApiResponse.Failure(e.message ?: e.toString(), 400))
                    break
                }
            }
            emit(ApiResponse.Success(loaded))
        }

    private fun getNextOffset(nextUrl: String?): Int? {
        return nextUrl?.substringAfter("offset=")?.substringBefore("&limit")?.toIntOrNull()
    }

}