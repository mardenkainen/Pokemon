package com.example.pokemon.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Query
import androidx.room.RawQuery
import androidx.room.RoomRawQuery
import androidx.room.TypeConverters
import androidx.room.Upsert
import com.example.pokemon.data.local.converters.EnumConverter
import com.example.pokemon.data.local.entities.PokemonEntity
import com.example.pokemon.data.local.model.PokemonOrder
import com.example.pokemon.data.local.model.PokemonType

@Dao
@TypeConverters(EnumConverter::class)
interface PokemonsDao {
    @Upsert
    suspend fun upsetAll(users: List<PokemonEntity>)

    @RawQuery(observedEntities = [PokemonEntity::class])
    fun selectPokemonsRaw(query: RoomRawQuery): PagingSource<Int, PokemonEntity>

    @Query("SELECT * from pokemon_table where pokemonName = :name")
    suspend fun getPokemonInfo(name: String): PokemonEntity

    @Query("DELETE FROM pokemon_table")
    suspend fun clearAll()
}

fun selectPokemonsQuery(types: List<PokemonType>, order: PokemonOrder, name: String) = RoomRawQuery(
    sql = "SELECT * FROM pokemon_table where pokemonName like '$name%' ${
        if (types.isNotEmpty()) {
            types.joinToString(prefix = " and (", separator = " or ", postfix = ")") {
                "types like '%${it.name}%'"
            }
        } else ""
    } ORDER BY ${
        when (order) {
            PokemonOrder.Number -> "number"
            PokemonOrder.Name -> "pokemonName"
            PokemonOrder.Hp -> "hp"
            PokemonOrder.Attack -> "attack"
            PokemonOrder.Defence -> "defence"
        }
    }"
)