package com.example.pokemon.presentation.models

import androidx.compose.ui.graphics.Color
import com.example.pokemon.R
import com.example.pokemon.presentation.ui.theme.Blue
import com.example.pokemon.presentation.ui.theme.BlueGrey
import com.example.pokemon.presentation.ui.theme.DarkBlue
import com.example.pokemon.presentation.ui.theme.DarkGreen
import com.example.pokemon.presentation.ui.theme.DarkOrange
import com.example.pokemon.presentation.ui.theme.DarkPink
import com.example.pokemon.presentation.ui.theme.Green
import com.example.pokemon.presentation.ui.theme.Grey
import com.example.pokemon.presentation.ui.theme.LightBlue
import com.example.pokemon.presentation.ui.theme.LightRed
import com.example.pokemon.presentation.ui.theme.Orange
import com.example.pokemon.presentation.ui.theme.Pink
import com.example.pokemon.presentation.ui.theme.Red
import com.example.pokemon.presentation.ui.theme.Turquoise
import com.example.pokemon.presentation.ui.theme.TurquoiseGrey
import com.example.pokemon.presentation.ui.theme.Violet
import com.example.pokemon.presentation.ui.theme.Yellow
import com.example.pokemon.presentation.ui.theme.YellowGrey

enum class PokemonType(
    val iconId: Int,
    val color: Color,
    val nameId: Int
) {
    Bug(
        iconId = R.drawable.ic_type_bug,
        color = DarkGreen,
        nameId = R.string.bug
    ),
    Dark(
        iconId = R.drawable.ic_type_dark,
        color = DarkPink,
        nameId = R.string.dark
    ),
    Dragon(
        iconId = R.drawable.ic_type_dragon,
        color = Blue,
        nameId = R.string.dragon
    ),
    Electric(
        iconId = R.drawable.ic_type_electric,
        color = Yellow,
        nameId = R.string.electric
    ),
    Fairy(
        iconId = R.drawable.ic_type_fairy,
        color = Pink,
        nameId = R.string.fairy
    ),
    Fighting(
        iconId = R.drawable.ic_type_fighting,
        color = Red,
        nameId = R.string.fighting
    ),
    Fire(
        iconId = R.drawable.ic_type_fire,
        color = Orange,
        nameId = R.string.fire
    ),
    Flying(
        iconId = R.drawable.ic_type_flying,
        color = BlueGrey,
        nameId = R.string.flying
    ),
    Ghost(
        iconId = R.drawable.ic_type_ghost,
        color = DarkBlue,
        nameId = R.string.ghost
    ),
    Grass(
        iconId = R.drawable.ic_type_grass,
        color = Green,
        nameId = R.string.grass
    ),
    Ground(
        iconId = R.drawable.ic_type_ground,
        color = DarkOrange,
        nameId = R.string.ground
    ),
    Ice(
        iconId = R.drawable.ic_type_ice,
        color = Turquoise,
        nameId = R.string.ice
    ),
    Normal(
        iconId = R.drawable.ic_type_normal,
        color = Grey,
        nameId = R.string.normal
    ),
    Poison(
        iconId = R.drawable.ic_type_poison,
        color = Violet,
        nameId = R.string.poison
    ),
    Psychic(
        iconId = R.drawable.ic_type_psychic,
        color = LightRed,
        nameId = R.string.psychic
    ),
    Rock(
        iconId = R.drawable.ic_type_rock,
        color = YellowGrey,
        nameId = R.string.rock
    ),
    Steel(
        iconId = R.drawable.ic_type_steel,
        color = TurquoiseGrey,
        nameId = R.string.steel
    ),
    Water(
        iconId = R.drawable.ic_type_water,
        color = LightBlue,
        nameId = R.string.water
    ),
}