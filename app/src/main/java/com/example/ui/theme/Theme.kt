package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ChidiyaUddLightColorScheme = lightColorScheme(
    primary = PeacockTealPrimary,
    onPrimary = Color.White,
    primaryContainer = PeacockTealContainer,
    onPrimaryContainer = OnPeacockTealContainer,
    secondary = MarigoldAmberSecondary,
    onSecondary = Color.White,
    secondaryContainer = MarigoldAmberContainer,
    onSecondaryContainer = OnMarigoldAmberContainer,
    tertiary = FestiveGoldTertiary,
    onTertiary = DeepIndigoInk,
    tertiaryContainer = FestiveGoldContainer,
    onTertiaryContainer = OnFestiveGoldContainer,
    background = WarmIvoryBackground,
    onBackground = DeepIndigoInk,
    surface = WarmParchmentSurface,
    onSurface = DeepIndigoInk,
    surfaceVariant = WarmSandSurfaceVariant,
    onSurfaceVariant = MutedSlateText,
    outline = SubtleOutline,
    error = FeedbackWrongRed,
    onError = Color.White
)

private val ChidiyaUddShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

/**
 * Root Material 3 Theme for the Chidiya Udd two-player party game.
 * Uses our intentional high-contrast Peacock Teal & Marigold Saffron brand palette
 * rather than generic dynamic grays so both player zones remain distinct and vibrant.
 */
@Composable
fun ChidiyaUddTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ChidiyaUddLightColorScheme,
        typography = ChidiyaUddTypography,
        shapes = ChidiyaUddShapes,
        content = content
    )
}

/**
 * Backward-compatible alias preserved for template unit tests.
 */
@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    ChidiyaUddTheme(content = content)
}
