package com.example.pokemon.presentation.mappers

import com.example.pokemon.domain.models.Element
import com.example.pokemon.domain.models.PokemonBase
import com.example.pokemon.domain.models.Filter
import com.example.pokemon.domain.models.Order
import com.example.pokemon.domain.models.PokemonDetail
import com.example.pokemon.domain.models.Stats
import com.example.pokemon.presentation.models.PokemonBaseInfo
import com.example.pokemon.presentation.models.PokemonDetailInfo
import com.example.pokemon.presentation.models.PokemonStats
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.models.SearchFilter
import com.example.pokemon.presentation.models.SortType
import com.example.pokemon.presentation.models.Stat

fun PokemonBase.toPokemonBaseInfo() = PokemonBaseInfo(
    name = name,
    number = number.toString(),
    imageUrl = imageUrl,
    types = elements.map { it.toPokemonType() }
)

fun PokemonDetail.toPokemonDetailInfo() = PokemonDetailInfo(
    id = id,
    number = number.toString(),
    name = name,
    height = height,
    weight = weight,
    stats = stats.toPokemonStats(),
    imageUrl = imageUrl,
    types = elements.map { it.toPokemonType() }
)

fun Stats.toPokemonStats() = PokemonStats(
    hp = Stat(hp, 255),
    attack = Stat(attack, 255),
    defense = Stat(defense, 255),
    specialAttack = Stat(specialAttack, 255),
    specialDefense = Stat(specialDefense, 255),
    speed = Stat(speed, 255)
)

fun SearchFilter.toFilter() = Filter(
    name = name,
    order = sortType.toOrder(),
    types = pokemonTypes.map { it.toElement() }
)

fun SortType.toOrder() = when(this) {
    SortType.Number -> Order.Number
    SortType.Name -> Order.Name
    SortType.Hp -> Order.Hp
    SortType.Attack -> Order.Attack
    SortType.Defence -> Order.Defence
}

fun Element.toPokemonType() = when(this) {
    Element.Bug -> PokemonType.Bug
    Element.Dark -> PokemonType.Dark
    Element.Dragon -> PokemonType.Dragon
    Element.Electric -> PokemonType.Electric
    Element.Fairy -> PokemonType.Fairy
    Element.Fighting -> PokemonType.Fighting
    Element.Fire -> PokemonType.Fire
    Element.Flying -> PokemonType.Flying
    Element.Ghost -> PokemonType.Ghost
    Element.Grass -> PokemonType.Grass
    Element.Ground -> PokemonType.Ground
    Element.Ice -> PokemonType.Ice
    Element.Normal -> PokemonType.Normal
    Element.Poison -> PokemonType.Poison
    Element.Psychic -> PokemonType.Psychic
    Element.Rock -> PokemonType.Rock
    Element.Steel -> PokemonType.Steel
    Element.Water -> PokemonType.Water
}

fun PokemonType.toElement() = when(this) {
    PokemonType.Bug -> Element.Bug
    PokemonType.Dark -> Element.Dark
    PokemonType.Dragon -> Element.Dragon
    PokemonType.Electric -> Element.Electric
    PokemonType.Fairy -> Element.Fairy
    PokemonType.Fighting -> Element.Fighting
    PokemonType.Fire -> Element.Fire
    PokemonType.Flying -> Element.Flying
    PokemonType.Ghost -> Element.Ghost
    PokemonType.Grass -> Element.Grass
    PokemonType.Ground -> Element.Ground
    PokemonType.Ice -> Element.Ice
    PokemonType.Normal -> Element.Normal
    PokemonType.Poison -> Element.Poison
    PokemonType.Psychic -> Element.Psychic
    PokemonType.Rock -> Element.Rock
    PokemonType.Steel -> Element.Steel
    PokemonType.Water -> Element.Water
}