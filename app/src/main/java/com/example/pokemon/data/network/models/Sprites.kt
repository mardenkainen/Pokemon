package com.example.pokemon.data.network.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Sprites(
    @SerialName("other")
    val other: Other?
) {
    @Serializable
    data class Other(
        @SerialName("dream_world")
        val dream_world: DreamWorld?
    ) {
        @Serializable
        data class DreamWorld(
            @SerialName("front_default")
            val front_default: String?
        )
    }
}
