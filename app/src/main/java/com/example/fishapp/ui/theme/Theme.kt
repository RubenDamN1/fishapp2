package com.example.fishapp.ui.theme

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
    primary = ArenaPrimario,
    secondary = ArenaPrimarioContainer,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = ArenaPrimario,
    secondary = ArenaPrimarioContainer,
    tertiary = Pink40,

    // Other default colors to override
    background = ArenaPrimario,
    surface = ArenaPrimarioContainer,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    // color de borde de outlinedtextfield y exposeddropdownmenubox
    surfaceVariant = Color.Gray,
    outline = Color.Black

)
val TopAppBarBackground = azulmasocuroAguamarina//azuloscuroAguamarina//azulclaroAguamarina//aguamarina //VerdeLima //Coral

@Composable
fun FishAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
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