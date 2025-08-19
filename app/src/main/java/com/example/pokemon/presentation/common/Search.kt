package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.isImeVisible
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pokemon.R
import com.example.pokemon.presentation.ui.theme.Grey
import com.example.pokemon.presentation.ui.theme.PokemonTheme
import com.example.pokemon.presentation.ui.theme.Red

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Search(
    searchText: MutableState<String> = mutableStateOf(""),
    onFilterClick: () -> Unit = {},
    onSearch: (String) -> Unit = {}
) {
    val focusManager = LocalFocusManager.current
    val insets = WindowInsets
    val isKeyboardVisible = insets.isImeVisible

    if (!isKeyboardVisible) {
        focusManager.clearFocus()
    }
    OutlinedTextField(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(64.dp))
            .background(
                color = MaterialTheme.colorScheme.background
            ),
        shape = RoundedCornerShape(64.dp),
        value = searchText.value,
        onValueChange = { searchText.value = it },
        textStyle = MaterialTheme.typography.titleMedium,
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Red,
            unfocusedBorderColor = Grey
        ),
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Search,
            keyboardType = KeyboardType.Text
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                focusManager.clearFocus()
                onSearch(searchText.value)
            }
        ),
        trailingIcon = {
            IconButton(
                onClick = onFilterClick
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_filter),
                    contentDescription = "",
                    modifier = Modifier.fillMaxSize(0.7f),
                    colorFilter = ColorFilter.tint(Color.Black)
                )
            }
        }
    )
}

@Preview
@Composable
fun SearchPreview() {
    PokemonTheme {
        Search()
    }
}