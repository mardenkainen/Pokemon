package com.example.pokemon.presentation.screen.pokemons

import android.content.Intent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.pokemon.presentation.LoadingService
import com.example.pokemon.presentation.common.FiltersBottomSheet
import com.example.pokemon.presentation.common.NoDataInfo
import com.example.pokemon.presentation.common.PokemonsList
import com.example.pokemon.presentation.common.Search
import com.example.pokemon.presentation.models.PokemonBaseInfo
import com.example.pokemon.presentation.models.SearchFilter
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonsListScreen(
    pokemons: LazyPagingItems<PokemonBaseInfo> = flowOf(
        PagingData.from(
            listOf<PokemonBaseInfo>()
        ),
    ).collectAsLazyPagingItems(),
    appliedSearchFilter: State<SearchFilter> = mutableStateOf(SearchFilter()),
    onPokemonClick: (PokemonBaseInfo)->Unit = { },
    onSearch: (SearchFilter) -> Unit = {}
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val searchedFilter = remember { mutableStateOf(appliedSearchFilter.value) }
    val searchString = remember { mutableStateOf(searchedFilter.value.name) }
    val showBottomSheet = remember { mutableStateOf(false) }
    val refreshState = rememberPullToRefreshState()
    var isRefreshing by remember {
        mutableStateOf(false)
    }
    val coroutineScope = rememberCoroutineScope()
    val gridState = rememberLazyGridState()
    Scaffold { contentPadding ->
        if (showBottomSheet.value) {
            FiltersBottomSheet(
                sheetState = sheetState,
                showSheet = showBottomSheet,
                startSelectedTypes = appliedSearchFilter.value.pokemonTypes,
                selectedSortOption = appliedSearchFilter.value.sortType,
                onApplyFilters = { sort, list ->
                    searchedFilter.value = searchedFilter.value.copy(
                        sortType = sort,
                        pokemonTypes = list,
                        name = searchString.value
                    )
                    onSearch(
                        searchedFilter.value
                    )
                    coroutineScope.launch {
                        gridState.scrollToItem(0)
                    }
                }
            )
        }
        if ((pokemons.loadState.refresh is LoadState.NotLoading) && pokemons.itemSnapshotList.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                NoDataInfo()
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .padding(PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp))
        ) {
            Row(Modifier.padding()) {
                Search(searchString, onFilterClick = {
                    showBottomSheet.value = true
                }) {
                    onSearch(
                        searchedFilter.value.copy(name = it)
                    )
                    coroutineScope.launch {
                        gridState.scrollToItem(0)
                    }
                }
            }
            Spacer(modifier = Modifier.padding(4.dp))
            PullToRefreshBox(
                modifier = Modifier.padding(),
                state = refreshState,
                isRefreshing = isRefreshing,
                onRefresh = {
                    coroutineScope.launch {
                        isRefreshing = true
                        delay(1.seconds)
                        isRefreshing = false
                    }
                    val intent =
                        Intent(context, LoadingService::class.java)
                    context.startService(intent)
                }
            ) {
                PokemonsList(
                    paddingValues = PaddingValues(top = 12.dp, bottom = 100.dp),
                    pokemonBaseInfos = pokemons,
                    state = gridState,
                    onClick = onPokemonClick
                )
            }
        }
    }
}
