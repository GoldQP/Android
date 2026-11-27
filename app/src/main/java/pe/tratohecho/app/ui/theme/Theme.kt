package pe.tratohecho.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Primary = Color(0xFF5E2BE9)
val Secondary = Color(0xFF7C3AED)
val Tertiary = Color(0xFFF59E0B)
val Ink = Color(0xFF1E1B4B)
val Background = Color(0xFFFAF8FF)
val SurfaceSoft = Color(0xFFF0ECFF)
val Muted = Color(0xFF746F82)
val Success = Color(0xFF15803D)

private val colors = lightColorScheme(
    primary = Primary,
    secondary = Secondary,
    tertiary = Tertiary,
    background = Background,
    surface = Color.White,
    onPrimary = Color.White,
    onBackground = Ink,
    onSurface = Ink,
    surfaceVariant = SurfaceSoft,
    outline = Color(0xFFD7D1E5)
)

@Composable
fun TratoHechoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = colors, typography = AppTypography, content = content)
}
