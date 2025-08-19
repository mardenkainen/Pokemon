package com.example.pokemon.data.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StatInfo(
    @SerialName("base_stat")
    val base_stat: Int,
    @SerialName("stat")
    val stat: Stat
) {
    @Serializable
    data class Stat(
        val name: String
    )
}
