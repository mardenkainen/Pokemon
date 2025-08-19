package com.example.pokemon.presentation.screen.pokemons

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.pokemon.domain.use_cases.GetPokemonsUseCase
import com.example.pokemon.presentation.mappers.toFilter
import com.example.pokemon.presentation.mappers.toPokemonBaseInfo
import com.example.pokemon.presentation.models.PokemonBaseInfo
import com.example.pokemon.presentation.models.SearchFilter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonsViewModel @Inject constructor(
    private val getPokemonsUseCase: GetPokemonsUseCase
) : ViewModel() {
    private val _pokemonsData = MutableStateFlow<PagingData<PokemonBaseInfo>>(
        PagingData.from(
            emptyList()
        )
    )
    val pokemonsData = _pokemonsData.asStateFlow()
    private val _searchFilter = MutableStateFlow(SearchFilter())
    val searchFilter = _searchFilter.asStateFlow()

    private var job: Job? = null

    init {
        search(SearchFilter())
    }

    fun search(searchFilter: SearchFilter) {
        job?.cancel()
        job = viewModelScope.launch {
            _searchFilter.value = searchFilter
            val data = getPokemonsUseCase(searchFilter.toFilter())
            data.map { paging -> paging.map { it.toPokemonBaseInfo() } }
                .cachedIn(viewModelScope).collect {
                    _pokemonsData.value = it
                }
        }
    }
}