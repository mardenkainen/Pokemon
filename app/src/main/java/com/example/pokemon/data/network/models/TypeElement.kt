package com.example.pokemon.data.network.models

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
enum class TypeElement {
    @SerializedName("bug")
    Bug,
    @SerializedName("dark")
    Dark,
    @SerializedName("dragon")
    Dragon,
    @SerializedName("electric")
    Electric,
    @SerializedName("fairy")
    Fairy,
    @SerializedName("fighting")
    Fighting,
    @SerializedName("fire")
    Fire,
    @SerializedName("flying")
    Flying,
    @SerializedName("ghost")
    Ghost,
    @SerializedName("grass")
    Grass,
    @SerializedName("ground")
    Ground,
    @SerializedName("ice")
    Ice,
    @SerializedName("normal")
    Normal,
    @SerializedName("poison")
    Poison,
    @SerializedName("psychic")
    Psychic,
    @SerializedName("rock")
    Rock,
    @SerializedName("steel")
    Steel,
    @SerializedName("water")
    Water
}