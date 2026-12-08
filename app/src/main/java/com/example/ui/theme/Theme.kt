package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val JiaDarkColorScheme = darkColorScheme(
    primary = JiaElectricBright,
    onPrimary = JiaWhite,
    primaryContainer = JiaNightElevated,
    onPrimaryContainer = JiaCyanSoft,
    secondary = JiaCyan,
    onSecondary = JiaNightDeep,
    secondaryContainer = Color(0xFF0A324D),
    onSecondaryContainer = JiaCyanSoft,
    tertiary = JiaViolet,
    onTertiary = JiaWhite,
    background = JiaNightDeep,
    onBackground = JiaWhite,
    surface = JiaNightSurface,
    onSurface = JiaWhite,
    surfaceVariant = JiaNightElevated,
    onSurfaceVariant = JiaSilver,
    outline = JiaNightBorder,
    outlineVariant = JiaSlate,
    error = JiaDanger,
    onError = JiaWhite
)

private val JiaLightColorScheme = lightColorScheme(
    primary = JiaElectricBlue,
    onPrimary = JiaWhite,
    primaryContainer = Color(0xFFD6E9FF),
    onPrimaryContainer = JiaNightDeep,
    secondary = JiaCyanDark,
    onSecondary = JiaWhite,
    secondaryContainer = Color(0xFFD0F4F9),
    onSecondaryContainer = JiaNightDeep,
    tertiary = JiaViolet,
    onTertiary = JiaWhite,
    background = JiaLightBg,
    onBackground = JiaNightDeep,
    surface = JiaLightSurface,
    onSurface = JiaNightDeep,
    surfaceVariant = JiaLightSurfaceVariant,
    onSurfaceVariant = JiaSlate,
    outline = JiaLightBorder,
    outlineVariant = Color(0xFFDFE7F3),
    error = JiaDanger,
    onError = JiaWhite
)

val JiaShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun JiaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) JiaDarkColorScheme else JiaLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = JiaTypography,
        shapes = JiaShapes,
        content = content
    )
}
