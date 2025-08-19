package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemon.R
import com.example.pokemon.presentation.ui.theme.Grey
import com.example.pokemon.presentation.ui.theme.PokemonTheme

@Composable
fun NoDataInfo() {
    Column(
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxSize(0.5f)
            .alpha(0.5f)
            .fillMaxWidth()
            .padding(horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    )
    {
        Image(
            modifier = Modifier
                .weight(weight = 1f, fill = false).fillMaxSize(),
            painter = painterResource(id = R.drawable.ic_pokeball),
            colorFilter = ColorFilter.tint(Grey),
            contentDescription = null
        )
        Spacer(modifier = Modifier.padding(12.dp))
        Text(
            text = "No data",
            color = Grey,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
    }
}

@Preview
@Composable
fun NoDataInfoPreview() {
    PokemonTheme {
        NoDataInfo()
    }
}