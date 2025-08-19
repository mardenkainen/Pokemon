package com.example.pokemon.presentation.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemon.R
import com.example.pokemon.presentation.models.PokemonType
import com.example.pokemon.presentation.models.SortType
import com.example.pokemon.presentation.ui.theme.PokemonTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersBottomSheet(
    sheetState: SheetState,
    showSheet: MutableState<Boolean> = mutableStateOf(false),
    startSelectedTypes: List<PokemonType> = listOf(),
    selectedSortOption: SortType = SortType.Hp,
    onApplyFilters: (SortType, List<PokemonType>) -> Unit = { type, list ->

    }
) {
    val selectedTypes = remember { startSelectedTypes.toMutableStateList() }
    val selectedSortOption = remember { mutableStateOf(selectedSortOption) }
    val showDialog = remember { mutableStateOf(false) }
    ModalBottomSheet(
        onDismissRequest = {
            showSheet.value = false
        },
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.background
    ) {
        MaterialTheme.shapes
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable {
                        showDialog.value = true
                    },
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.sorted_by),
                    fontSize = 22.sp,
                )
                Text(
                    text = stringResource(selectedSortOption.value.nameId),
                    fontSize = 22.sp,
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    tint = Color.Black,
                    contentDescription = "Drop down"
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally),
                text = stringResource(R.string.filter_by_type),
                fontSize = 18.sp,
            )
            Spacer(modifier = Modifier.height(12.dp))
            PokemonTypesSelector(selectedTypes)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    showSheet.value = false
                    onApplyFilters( selectedSortOption.value, selectedTypes.toList())
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Apply filters")
            }
        }
    }

    SelectSortTypeDialog(
        showDialog = showDialog,
        selectedOption = selectedSortOption
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun BottomSheetPreview() {
    PokemonTheme {
        FiltersBottomSheet(
            rememberStandardBottomSheetState(
                initialValue = SheetValue.Expanded
            )
        )
    }
}