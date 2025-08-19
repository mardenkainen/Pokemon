package com.example.pokemon.data

import androidx.compose.ui.util.fastFilterNotNull
import com.example.pokemon.data.local.entities.Images
import com.example.pokemon.data.local.entities.PokemonEntity
import com.example.pokemon.data.local.entities.StatsEntity
import com.example.pokemon.data.local.model.PokemonOrder
import com.example.pokemon.data.local.model.PokemonType
import com.example.pokemon.data.network.models.PokemonData
import com.example.pokemon.data.network.models.Sprites
import com.example.pokemon.data.network.models.StatInfo
import com.example.pokemon.data.network.models.Type
import com.example.pokemon.data.network.models.TypeElement
import com.example.pokemon.domain.models.Element
import com.example.pokemon.domain.models.PokemonBase
import com.example.pokemon.domain.models.Order
import com.example.pokemon.domain.models.PokemonDetail
import com.example.pokemon.domain.models.Stats

fun PokemonEntity.toPokemon() = PokemonBase(
    id = id,
    number = number,
    name = pokemonName,
    imageUrl =  images.svgUrl,
    elements = types.map{ it.toElement() }
)

fun PokemonEntity.toPokemonDetail() = PokemonDetail(
    id = id,
    number = number,
    name = pokemonName,
    height = height,
    weight = weight,
    stats = stats.toStats(),
    imageUrl =  images.svgUrl,
    elements = types.map{ it.toElement() }
)

fun StatsEntity.toStats() = Stats(
    hp = hp,
    attack = attack,
    defense = defense,
    specialAttack = specialAttack,
    specialDefense = specialDefense,
    speed = speed
)

fun PokemonData.toPokemonEntity(): PokemonEntity {
    return PokemonEntity(
        id = id,
        pokemonName = name,
        number = id,
        weight = weight,
        height = height,
        types = types.sortedBy { it.slot }.map { it.type.toPokemonType() }.fastFilterNotNull(),
        images = sprites.toImages(),
        stats = stats.toStat()
    )
}

fun List<StatInfo>.toStat(): StatsEntity {
    val hp = this.firstOrNull { it.stat.name=="hp" }?.base_stat ?: 0
    val attack = this.firstOrNull { it.stat.name=="attack" }?.base_stat ?: 0
    val defense = this.firstOrNull { it.stat.name=="defense" }?.base_stat ?: 0
    val specialAttack = this.firstOrNull { it.stat.name=="special-attack" }?.base_stat ?: 0
    val specialDefense = this.firstOrNull { it.stat.name=="special-defense" }?.base_stat ?: 0
    val speed = this.firstOrNull { it.stat.name=="speed" }?.base_stat ?: 0
    return StatsEntity(
        hp = hp,
        attack = attack,
        defense = defense,
        specialAttack = specialAttack,
        specialDefense = specialDefense,
        speed = speed
    )
}

fun Sprites.toImages() = Images(
    svgUrl = other?.dream_world?.front_default
)

fun Order.toPokemonOrder() = when(this) {
    Order.Number -> PokemonOrder.Number
    Order.Name -> PokemonOrder.Name
    Order.Hp -> PokemonOrder.Hp
    Order.Attack -> PokemonOrder.Attack
    Order.Defence -> PokemonOrder.Defence
}

private fun Type.toPokemonType(): PokemonType? =  try {
    when (this.name) {
        TypeElement.Bug -> PokemonType.Bug
        TypeElement.Dark -> PokemonType.Dark
        TypeElement.Dragon -> PokemonType.Dragon
        TypeElement.Electric -> PokemonType.Electric
        TypeElement.Fairy -> PokemonType.Fairy
        TypeElement.Fighting -> PokemonType.Fighting
        TypeElement.Fire -> PokemonType.Fire
        TypeElement.Flying -> PokemonType.Flying
        TypeElement.Ghost -> PokemonType.Ghost
        TypeElement.Grass -> PokemonType.Grass
        TypeElement.Ground -> PokemonType.Ground
        TypeElement.Ice -> PokemonType.Ice
        TypeElement.Normal -> PokemonType.Normal
        TypeElement.Poison -> PokemonType.Poison
        TypeElement.Psychic -> PokemonType.Psychic
        TypeElement.Rock -> PokemonType.Rock
        TypeElement.Steel -> PokemonType.Steel
        TypeElement.Water -> PokemonType.Water
    }
} catch (_: Exception) {
    null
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