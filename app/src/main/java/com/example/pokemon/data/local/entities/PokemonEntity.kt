package com.example.pokemon.data.local.entities

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.pokemon.data.local.model.PokemonType
import com.example.pokemon.data.local.converters.EnumConverter

@Entity(tableName = "pokemon_table")
@TypeConverters(EnumConverter::class)
data class PokemonEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val pokemonName: String,
    val number:Int,
    val weight: Int,
    val height: Int,
    @Embedded
    val images: Images,
    @Embedded
    val stats: StatsEntity,
    val types: List<PokemonType>
)