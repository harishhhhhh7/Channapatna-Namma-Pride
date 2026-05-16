package com.channapatna.namma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PrideRed = Color(0xFFE53935)
val ToyYellow = Color(0xFFFDD835)
val LacGreen = Color(0xFF43A047)
val WarmCream = Color(0xFFFFF9E6)
val WoodBrown = Color(0xFF2C1810)
val LightBrown = Color(0xFF6D4C41)

private val Scheme = lightColorScheme(
    primary = PrideRed,
    secondary = ToyYellow,
    tertiary = LacGreen,
    background = WarmCream,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = WoodBrown,
    onTertiary = Color.White,
    onBackground = WoodBrown,
    onSurface = WoodBrown
)

@Composable
fun ChannapatnaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}
