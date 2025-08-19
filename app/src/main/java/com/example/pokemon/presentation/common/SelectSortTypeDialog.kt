package com.example.pokemon.presentation.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.pokemon.R
import com.example.pokemon.presentation.models.SortType
import com.example.pokemon.presentation.ui.theme.Dark
import com.example.pokemon.presentation.ui.theme.PokemonTheme
import com.example.pokemon.presentation.ui.theme.Red

@Composable
fun SelectSortTypeDialog(
    showDialog: MutableState<Boolean>,
    selectedOption: MutableState<SortType>
) {
    val sortTypes = SortType.entries.toTypedArray()
    if (showDialog.value) {
        Dialog(
            onDismissRequest = { showDialog.value = false }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(elevation = 5.dp, shape = RoundedCornerShape(12.dp))
                    .background(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 6.dp)
            ) {
                Text(
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    text = stringResource(R.string.sort_by),
                    fontSize = 28.sp
                )
                for (type in sortTypes) {
                    val selected = selectedOption.value == type
                    Row(
                        modifier = Modifier
                            .padding(10.dp)
                            .fillMaxWidth()
                            .selectable(
                                selected = selected,
                                onClick = {
                                    selectedOption.value = type
                                    showDialog.value = false
                                }),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(type.nameId),
                            fontSize = 18.sp,
                            color = if (selected) Red else Dark
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun SelectSortTypeDialogPreview() {
    PokemonTheme {
        SelectSortTypeDialog(
            remember { mutableStateOf(true) },
            remember { mutableStateOf(SortType.Hp) })
    }
}