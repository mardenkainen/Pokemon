package com.example.pokemon.presentation.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.pokemon.R

private val LightColorScheme = lightColorScheme(
    primary = PastelBlue,
    secondary = PastelBlue,
    tertiary = Pink40,
    background = PrimaryWhite,
    secondaryContainer = PastelGray,
    onPrimaryContainer = CreamText,
)

private val AppFont = FontFamily(
    Font(R.font.pocket_monk)
)

private val AppTypography = Typography.copy(
    displayLarge = Typography.displayLarge.copy(fontFamily = AppFont),
    displayMedium = Typography.displayMedium.copy(fontFamily = AppFont),
    displaySmall = Typography.displaySmall.copy(fontFamily = AppFont),
    headlineLarge = Typography.headlineLarge.copy(fontFamily = AppFont),
    headlineMedium = Typography.headlineMedium.copy(fontFamily = AppFont),
    headlineSmall = Typography.headlineSmall.copy(fontFamily = AppFont),
    titleLarge = Typography.titleLarge.copy(fontFamily = AppFont),
    titleMedium = Typography.titleMedium.copy(fontFamily = AppFont),
    titleSmall = Typography.titleSmall.copy(fontFamily = AppFont),
    bodyLarge = Typography.bodyLarge.copy(fontFamily = AppFont),
    bodyMedium = Typography.bodyMedium.copy(fontFamily = AppFont),
    bodySmall = Typography.bodySmall.copy(fontFamily = AppFont),
    labelLarge = Typography.labelLarge.copy(fontFamily = AppFont),
    labelMedium = Typography.labelMedium.copy(fontFamily = AppFont),
    labelSmall = Typography.labelSmall.copy(fontFamily = AppFont)
)

@Composable
fun PokemonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content
    )
}