package com.example.pokemon.presentation.models

import com.example.pokemon.R

enum class SortType(
    val nameId: Int
) {
    Number(
        nameId = R.string.number
    ),
    Name(
        nameId = R.string.name
    ),
    Hp(
        nameId = R.string.hp
    ),
    Attack(
        nameId = R.string.attack
    ),
    Defence(
        nameId = R.string.defence
    )
}