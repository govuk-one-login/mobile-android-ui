package uk.gov.android.ui.theme.m3

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import uk.gov.android.ui.theme.color.BaseColors

/**
 * [Material3 colours](https://m3.material.io/blog/migrating-material-3)
 *
 * Colors mapped according to the UCD guideline: https://www.figma.com/design/lpR2hC1JaXR93Pqg9DnFkU/Colours-Mobile-GOV.UK-Design-System?node-id=1938-16290&t=IWTNKupKGb9RDH3O-0
 * */
val DarkColorPaletteV2 = darkColorScheme(
    background = BaseColors.Black1,
    onBackground = BaseColors.White,
    primary = BaseColors.Green2,
    onPrimary = BaseColors.White,
    secondary = BaseColors.Green3,
    // Same as onPrimary to allow compose to resolve colors correctly
    onSecondary = BaseColors.White,
    tertiary = BaseColors.Undefined,
    onTertiary = BaseColors.Undefined,
    error = BaseColors.Red1,
    onError = BaseColors.White,
    primaryContainer = BaseColors.Undefined,
    onPrimaryContainer = BaseColors.Undefined,
    secondaryContainer = BaseColors.Undefined,
    onSecondaryContainer = BaseColors.Undefined,
    tertiaryContainer = BaseColors.Undefined,
    onTertiaryContainer = BaseColors.Undefined,
    errorContainer = BaseColors.Undefined,
    onErrorContainer = BaseColors.Red2,
    surfaceDim = BaseColors.Undefined,
    surface = BaseColors.Black1,
    surfaceBright = BaseColors.Undefined,
    surfaceContainerLowest = BaseColors.Undefined,
    surfaceContainerLow = BaseColors.Undefined,
    surfaceContainer = BaseColors.Undefined,
    surfaceContainerHigh = BaseColors.Undefined,
    surfaceContainerHighest = BaseColors.Undefined,
    onSurface = BaseColors.White,
    onSurfaceVariant = BaseColors.White,
    outline = BaseColors.Undefined,
    inverseSurface = BaseColors.Undefined,
    inverseOnSurface = BaseColors.Undefined,
    inversePrimary = BaseColors.Undefined,
    scrim = BaseColors.Black2Alpha30,
)

/**
 * [Material3 colours](https://m3.material.io/blog/migrating-material-3)
 *
 * Colors mapped according to the UCD guideline: https://www.figma.com/design/lpR2hC1JaXR93Pqg9DnFkU/Colours-Mobile-GOV.UK-Design-System?node-id=1938-16290&t=IWTNKupKGb9RDH3O-0
 * */
val LightColorPaletteV2 = lightColorScheme(
    background = BaseColors.White,
    onBackground = BaseColors.Black1,
    primary = BaseColors.Green1,
    onPrimary = BaseColors.White,
    secondary = BaseColors.Green1,
    // Same as onPrimary to allow compose to resolve colors correctly
    onSecondary = BaseColors.White,
    tertiary = BaseColors.Undefined,
    onTertiary = BaseColors.Undefined,
    error = BaseColors.Red1,
    onError = BaseColors.White,
    primaryContainer = BaseColors.Undefined,
    onPrimaryContainer = BaseColors.Undefined,
    secondaryContainer = BaseColors.Undefined,
    onSecondaryContainer = BaseColors.Undefined,
    tertiaryContainer = BaseColors.Undefined,
    onTertiaryContainer = BaseColors.Undefined,
    errorContainer = BaseColors.Undefined,
    onErrorContainer = BaseColors.Red1,
    surfaceDim = BaseColors.Undefined,
    surface = BaseColors.White,
    surfaceBright = BaseColors.Undefined,
    surfaceContainerLowest = BaseColors.Undefined,
    surfaceContainerLow = BaseColors.Undefined,
    surfaceContainer = BaseColors.Undefined,
    surfaceContainerHigh = BaseColors.Undefined,
    surfaceContainerHighest = BaseColors.Undefined,
    onSurface = BaseColors.Black1,
    onSurfaceVariant = BaseColors.Grey1,
    outline = BaseColors.Undefined,
    inverseSurface = BaseColors.Undefined,
    inverseOnSurface = BaseColors.Undefined,
    inversePrimary = BaseColors.Undefined,
    scrim = BaseColors.Black2Alpha30,
)
