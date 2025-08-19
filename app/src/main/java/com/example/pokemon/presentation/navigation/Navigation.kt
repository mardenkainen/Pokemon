package com.example.pokemon.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.pokemon.presentation.screen.pokemon_info.PokemonInfoScreen
import com.example.pokemon.presentation.screen.pokemon_info.PokemonViewModel
import com.example.pokemon.presentation.screen.pokemons.PokemonsListScreen
import com.example.pokemon.presentation.screen.pokemons.PokemonsViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        startDestination = Screen.PokemonsList,
        navController = navController
    ) {
        composable<Screen.PokemonsList> {
            val viewModel: PokemonsViewModel = hiltViewModel()
            val pokemonList = viewModel.pokemonsData.collectAsLazyPagingItems()
            val searchFilter = viewModel.searchFilter.collectAsStateWithLifecycle()
            PokemonsListScreen(
                pokemons = pokemonList,
                appliedSearchFilter = searchFilter,
                onPokemonClick = { pokemon->
                    navController.navigate(Screen.PokemonInfo(pokemonName = pokemon.name))
                },
                onSearch = { searchFilter ->
                    viewModel.search(searchFilter)
                }
            )
        }

        composable<Screen.PokemonInfo> { backStackEntry ->
            val pokemonInfo: Screen.PokemonInfo = backStackEntry.toRoute()
            val viewModel: PokemonViewModel = hiltViewModel()
            viewModel.loadDetailInfo(pokemonInfo.pokemonName)
            val data = viewModel.pokemonData.collectAsStateWithLifecycle()
            PokemonInfoScreen(data) {
                navController.popBackStack()
            }
        }
    }
}