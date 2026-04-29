package com.example.flashcardquizcode.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = PrimaryBlueDark,
    onPrimaryContainer = Color.White,
    
    secondary = SecondaryPurple,
    onSecondary = Color.White,
    secondaryContainer = SecondaryPurpleDark,
    onSecondaryContainer = Color.White,
    
    tertiary = AccentOrange,
    onTertiary = Color.White,
    tertiaryContainer = AccentOrange,
    onTertiaryContainer = Color.White,
    
    background = NeutralGray900,
    onBackground = NeutralGray100,
    
    surface = NeutralGray800,
    onSurface = NeutralGray100,
    
    surfaceVariant = NeutralGray700,
    onSurfaceVariant = NeutralGray200,
    
    outline = NeutralGray500,
    outlineVariant = NeutralGray600,
    
    error = Error,
    onError = Color.White,
    errorContainer = Error,
    onErrorContainer = Color.White,
    
    scrim = Color.Black,
    inverseSurface = NeutralGray200,
    inverseOnSurface = NeutralGray800,
    inversePrimary = PrimaryBlueLight
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = PrimaryBlueLight,
    onPrimaryContainer = PrimaryBlueDark,
    
    secondary = SecondaryPurple,
    onSecondary = Color.White,
    secondaryContainer = SecondaryPurpleLight,
    onSecondaryContainer = SecondaryPurpleDark,
    
    tertiary = AccentOrange,
    onTertiary = Color.White,
    tertiaryContainer = AccentOrangeLight,
    onTertiaryContainer = AccentOrange,
    
    background = Background,
    onBackground = NeutralGray900,
    
    surface = Surface,
    onSurface = NeutralGray900,
    
    surfaceVariant = NeutralGray100,
    onSurfaceVariant = NeutralGray700,
    
    outline = NeutralGray300,
    outlineVariant = NeutralGray400,
    
    error = Error,
    onError = Color.White,
    errorContainer = ErrorLight,
    onErrorContainer = Error,
    
    scrim = Color.Black,
    inverseSurface = NeutralGray800,
    inverseOnSurface = NeutralGray100,
    inversePrimary = PrimaryBlueLight
)

@Composable
fun FlashCardQuizCodeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}