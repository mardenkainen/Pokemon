package com.example.pokemon.data.network

import com.example.pokemon.data.network.models.PokemonData
import com.example.pokemon.data.network.models.PokemonsRequest
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApi {
    @GET("api/v2/pokemon")
    suspend fun getPokemons(@Query("offset") offset: Int): PokemonsRequest

    @GET("api/v2/pokemon/{name}")
    suspend fun getPokemonInfo(@Path("name") id: String): PokemonData
}