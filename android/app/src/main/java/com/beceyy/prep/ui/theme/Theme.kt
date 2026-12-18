package com.beceyy.prep.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Blue palette. Dark and light schemes are both defined here.
val Blue50 = androidx.compose.ui.graphics.Color(0xFFEFF6FF)
val Blue100 = androidx.compose.ui.graphics.Color(0xFFDBEAFE)
val Blue200 = androidx.compose.ui.graphics.Color(0xFFBFDBFE)
val Blue400 = androidx.compose.ui.graphics.Color(0xFF60A5FA)
val Blue500 = androidx.compose.ui.graphics.Color(0xFF3B82F6)
val Blue600 = androidx.compose.ui.graphics.Color(0xFF2563EB)
val Blue700 = androidx.compose.ui.graphics.Color(0xFF1D4ED8)
val Blue900 = androidx.compose.ui.graphics.Color(0xFF1E3A8A)
val Navy950 = androidx.compose.ui.graphics.Color(0xFF0A1128)
val Navy900 = androidx.compose.ui.graphics.Color(0xFF0F1B3D)
val Navy800 = androidx.compose.ui.graphics.Color(0xFF162452)

private val DarkColors = darkColorScheme(
    primary = Blue400,
    onPrimary = Navy950,
    primaryContainer = Blue900,
    onPrimaryContainer = Blue100,
    secondary = Blue200,
    onSecondary = Navy950,
    secondaryContainer = Navy800,
    onSecondaryContainer = Blue100,
    tertiary = Blue500,
    background = Navy950,
    onBackground = Blue50,
    surface = Navy900,
    onSurface = Blue50,
    surfaceVariant = Navy800,
    onSurfaceVariant = Blue200,
    outline = Blue700,
)

private val LightColors = lightColorScheme(
    primary = Blue600,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = Blue100,
    onPrimaryContainer = Blue900,
    secondary = Blue500,
    onSecondary = androidx.compose.ui.graphics.Color.White,
    secondaryContainer = Blue50,
    onSecondaryContainer = Blue900,
    tertiary = Blue700,
    background = Blue50,
    onBackground = Navy950,
    surface = androidx.compose.ui.graphics.Color.White,
    onSurface = Navy950,
    surfaceVariant = Blue100,
    onSurfaceVariant = Navy800,
    outline = Blue400,
)

/**
 * App theme. Follows the system light/dark setting by default.
 * Pass darkTheme explicitly to force one. Dynamic (wallpaper) colour is
 * off so the blue brand palette always applies.
 */
@Composable
fun BeceyyPrepTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        content = content,
    )
}
