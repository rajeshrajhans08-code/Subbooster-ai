package com.example.ui.theme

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

private val HighDensityColorScheme = lightColorScheme(
    primary = HDPrimary,
    onPrimary = Color.White,
    primaryContainer = HDPrimaryContainer,
    onPrimaryContainer = HDOnPrimaryContainer,
    secondary = HDSecondary,
    onSecondary = Color.White,
    secondaryContainer = HDSecondaryContainer,
    onSecondaryContainer = HDOnSecondaryContainer,
    tertiary = HDPrimaryLight,
    onTertiary = Color.White,
    background = HDBackground,
    onBackground = HDTextPrimary,
    surface = HDSurface,
    onSurface = HDTextPrimary,
    surfaceVariant = HDSurfaceVariant,
    onSurfaceVariant = HDTextSecondary,
    outline = HDCardBorder,
    outlineVariant = HDOutline
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // High Density Clean Light theme
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = HighDensityColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
