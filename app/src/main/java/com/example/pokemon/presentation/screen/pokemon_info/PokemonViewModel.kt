package com.example.pokemon.presentation.screen.pokemon_info

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemon.domain.use_cases.GetPokemonUseCase
import com.example.pokemon.presentation.mappers.toPokemonDetailInfo
import com.example.pokemon.presentation.models.PokemonDetailInfo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val getPokemonUseCase: GetPokemonUseCase
) : ViewModel() {
    private val _pokemonData = MutableStateFlow<PokemonDetailInfo?>(null)
    val pokemonData = _pokemonData.asStateFlow()

    fun loadDetailInfo(name: String) {
        viewModelScope.launch {
            _pokemonData.value = getPokemonUseCase(name).toPokemonDetailInfo()
        }
    }
}