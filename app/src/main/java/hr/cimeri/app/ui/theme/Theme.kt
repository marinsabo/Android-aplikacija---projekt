package hr.cimeri.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = SagePrimary,
    onPrimary = SageOnPrimary,
    primaryContainer = SagePrimaryContainer,
    onPrimaryContainer = SageOnPrimaryContainer,
    secondary = Apricot,
    onSecondary = OnApricot,
    secondaryContainer = LightAccentContainer,
    onSecondaryContainer = LightOnAccentContainer,
    background = LinenBackground,
    onBackground = LinenOnSurface,
    surface = LinenSurface,
    onSurface = LinenOnSurface,
    surfaceVariant = LinenSurfaceVariant,
    onSurfaceVariant = LinenOnSurfaceVariant,
    surfaceContainer = LinenSurfaceVariant,
    outline = LinenOutline,
    outlineVariant = LinenOutline,
    error = ErrorLight,
)

private val DarkColors = darkColorScheme(
    primary = SageLightPrimary,
    onPrimary = SageLightOnPrimary,
    primaryContainer = OlivePrimaryContainer,
    onPrimaryContainer = OliveOnPrimaryContainer,
    secondary = Apricot,
    onSecondary = OnApricot,
    secondaryContainer = DarkAccentContainer,
    onSecondaryContainer = DarkOnAccentContainer,
    background = OliveBackground,
    onBackground = OliveOnSurface,
    surface = OliveSurface,
    onSurface = OliveOnSurface,
    surfaceVariant = OliveSurfaceVariant,
    onSurfaceVariant = OliveOnSurfaceVariant,
    surfaceContainer = OliveSurfaceVariant,
    outline = OliveOutline,
    outlineVariant = OliveOutline,
    error = ErrorDark,
)

/** Boje koje Material 3 shema nema: glavni CTA naglasak, saldo (+/−) i linkovi. */
@Immutable
data class CimeriExtraColors(
    val accent: Color,
    val onAccent: Color,
    val positive: Color,
    val negative: Color,
    val link: Color,
)

private val LightExtra = CimeriExtraColors(
    accent = Apricot,
    onAccent = OnApricot,
    positive = LightPositive,
    negative = LightNegative,
    link = LightLink,
)

private val DarkExtra = CimeriExtraColors(
    accent = Apricot,
    onAccent = OnApricot,
    positive = DarkPositive,
    negative = DarkNegative,
    link = DarkLink,
)

private val LocalCimeriExtraColors = staticCompositionLocalOf { LightExtra }

object CimeriTheme {
    val extraColors: CimeriExtraColors
        @Composable get() = LocalCimeriExtraColors.current
}

@Composable
fun CimeriTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalCimeriExtraColors provides if (darkTheme) DarkExtra else LightExtra) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = CimeriTypography,
            shapes = CimeriShapes,
            content = content,
        )
    }
}
