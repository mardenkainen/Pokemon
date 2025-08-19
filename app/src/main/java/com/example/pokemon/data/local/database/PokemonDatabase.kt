package com.example.pokemon.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.pokemon.data.local.converters.EnumConverter
import com.example.pokemon.data.local.dao.PokemonsDao
import com.example.pokemon.data.local.entities.PokemonEntity


@Database(
    entities = [PokemonEntity::class],
    version = 1
)
@TypeConverters(
    EnumConverter::class
)
abstract class PokemonDatabase: RoomDatabase() {
    abstract val pokemonDao: PokemonsDao
}
