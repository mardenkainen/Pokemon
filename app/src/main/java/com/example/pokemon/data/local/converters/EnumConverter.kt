package com.example.pokemon.data.local.converters

import androidx.room.TypeConverter
import com.example.pokemon.data.local.model.PokemonType

class EnumConverter {
    @TypeConverter
    fun storedStringToEnumList(value: String): List<PokemonType> {
        val dbValues =
            value.split("\\s*,\\s*".toRegex()).dropLastWhile { it.isEmpty() }.toTypedArray()
        val enums: MutableList<PokemonType> = ArrayList()
        for (s in dbValues) enums.add(PokemonType.valueOf(s))
        return enums.toList()
    }

    @TypeConverter
    fun pokemonTypeListToString(cl: List<PokemonType>): String {
        val value = StringBuilder()

        for (lang in cl) value.append(lang.name).append(",")

        return value.toString()
    }
}