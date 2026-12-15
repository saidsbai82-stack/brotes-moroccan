package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = CreamSurface,
    primaryContainer = SageContainer,
    onPrimaryContainer = OnSageContainer,
    secondary = SkySecondary,
    onSecondary = CreamSurface,
    secondaryContainer = SkyContainer,
    onSecondaryContainer = OnSkyContainer,
    tertiary = AmberTertiary,
    onTertiary = CreamSurface,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = OnAmberContainer,
    background = CreamBackground,
    onBackground = CharcoalText,
    surface = CreamSurface,
    onSurface = CharcoalText,
    surfaceVariant = SoftWarmSurface,
    onSurfaceVariant = MutedText,
    outline = SoftOutline,
    error = ErrorCoral,
    onError = CreamSurface,
    errorContainer = ErrorContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = ColorTokens.DarkSagePrimary,
    onPrimary = DarkBackground,
    primaryContainer = ColorTokens.DarkSageContainer,
    onPrimaryContainer = DarkText,
    secondary = ColorTokens.DarkSky,
    onSecondary = DarkBackground,
    secondaryContainer = ColorTokens.DarkSkyContainer,
    onSecondaryContainer = DarkText,
    tertiary = ColorTokens.DarkAmber,
    onTertiary = DarkBackground,
    tertiaryContainer = ColorTokens.DarkAmberContainer,
    onTertiaryContainer = DarkText,
    background = DarkBackground,
    onBackground = DarkText,
    surface = DarkSurface,
    onSurface = DarkText,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = ColorTokens.DarkMuted,
    outline = ColorTokens.DarkOutline,
    error = ErrorCoral,
    onError = CreamSurface
)

private object ColorTokens {
    val DarkSagePrimary = androidx.compose.ui.graphics.Color(0xFF7FD69F)
    val DarkSageContainer = androidx.compose.ui.graphics.Color(0xFF214A32)
    val DarkSky = androidx.compose.ui.graphics.Color(0xFF81C2FF)
    val DarkSkyContainer = androidx.compose.ui.graphics.Color(0xFF183B59)
    val DarkAmber = androidx.compose.ui.graphics.Color(0xFFFFC86B)
    val DarkAmberContainer = androidx.compose.ui.graphics.Color(0xFF4C330C)
    val DarkMuted = androidx.compose.ui.graphics.Color(0xFFA7B8AE)
    val DarkOutline = androidx.compose.ui.graphics.Color(0xFF34453B)
}

val BrotesShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun BrotesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = BrotesTypography,
        shapes = BrotesShapes,
        content = content
    )
}
