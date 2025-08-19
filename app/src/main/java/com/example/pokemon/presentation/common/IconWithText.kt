package com.example.pokemon.presentation.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemon.presentation.ui.theme.DarkGrey

@Composable
fun IconWithText(text: String, painter: Painter) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Image(
            modifier = Modifier
                .size(24.dp)
                .aspectRatio(1f),
            painter = painter,
            colorFilter = ColorFilter.tint(DarkGrey),
            contentDescription = null
        )
        Text(
            textAlign = TextAlign.Center,
            fontSize = 22.sp,
            color = DarkGrey,
            text = text
        )
    }
}