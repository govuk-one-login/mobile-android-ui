package uk.gov.android.ui.theme.m3

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
val adminButton = Color(0xFF4C2C92)

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
val scrim = ColorPair(Color(0x4D000000))

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Backgrounds {
    val screen = ColorPair(Color(0xFFFFFFFF), Color(0xFF0B0C0C))
    val card = ColorPair(Color(0xFFF3F2F1), Color(0xFF262626))
    val row = ColorPair(Color(0xFFF3F2F1), Color(0xFF262626))
    val topBar = ColorPair(Color(0xFFFFFFFF), Color(0xFF0B0C0C))
    val topBarScrolled = ColorPair(Color(0xFFF3F2F1), Color(0xFF262626))
    val navigationBar = ColorPair(Color(0xFFFFFFFF), Color(0xFF262626))
    val statusOverlay = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val dialogue = ColorPair(Color(0xFFFFFFFF), Color(0xFF262626))
    val menuItem = ColorPair(Color(0xFFF3F2F1), Color(0xFF262626))
    val menuItemHighlighted = ColorPair(Color(0xFFE7E6E5), Color(0xFF3C3C3C))
    val qrScanner = ColorPair(Color(0x4D000000))
    val qrScannerPrompt = ColorPair(Color(0x80000000))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Buttons {
    val primary = ColorPair(Color(0xFF00703C), Color(0xFF008547))
    val primaryTextAndSymbol = ColorPair(Color(0xFFFFFFFF))
    val primaryHighlighted = ColorPair(Color(0xFF00542D), Color(0xFF007840))
    val focusState = ColorPair(Color(0xFFFFDD00))
    val focusStateTextAndSymbol = ColorPair(Color(0xFF0B0C0C))
    val focusStateHighlighted = ColorPair(Color(0xFFBFA600))
    val secondaryTextAndSymbol = ColorPair(Color(0xFF00703C), Color(0xFF03CD6E))
    val secondaryTextAndSymbolHighlighted = ColorPair(Color(0xFF00542D), Color(0xFF02A458))
    val secondaryOutlined = ColorPair(Color(0xFFFFFFFF), Color(0xFF0B0C0C))
    val disabled = ColorPair(Color(0xFFB1B4B6))
    val disabledTextAndSymbol = ColorPair(Color(0xFF262626))
    val destructive = ColorPair(Color(0xFFD4351C))
    val destructiveTextAndSymbol = ColorPair(Color(0xFFFFFFFF))
    val destructiveHighlighted = ColorPair(Color(0xFF9F2815))
    val nativeButtonText = ColorPair(Color(0xFF00703C), Color(0xFF03CD6E))
    val destructiveNativeButtonText = ColorPair(Color(0xFFD4351C), Color(0xFFFF6961))
    val destructiveNativeButtonTextHighlighted = ColorPair(Color(0xFF9F2815), Color(0xFFCC544E))
    val shadow = ColorPair(Color(0xFF002D18))
    val disabledShadow = ColorPair(Color(0xFF939393))
    val focusStateShadow = ColorPair(Color(0xFF665800))
    val destructiveShadow = ColorPair(Color(0xFF55150B))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Dividers {
    val default = ColorPair(Color(0xFF6F777B), Color(0xFFFFFFFF))
    val card = ColorPair(Color(0xFF505A5f), Color(0xFFB1B4B6))
    val row = ColorPair(Color(0xFFB1B4B6), Color(0xFF505A5f))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Icons {
    // icon -> iconDefault in GdsLocalColorScheme
    val default = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val success = ColorPair(Color(0xFF00703C), Color(0xFF008547))
    val error = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val destructive = ColorPair(Color(0xFFD4351C))
    val spinner = ColorPair(Color(0xFF00703C), Color(0xFF03CD6E))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Links {
    val default = ColorPair(Color(0xFF00703C), Color(0xFF03CD6E))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Text {
    val primary = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val secondary = ColorPair(Color(0xFF505A5F), Color(0xFFFFFFFF))
    val statusOverlay = ColorPair(Color(0xFFFFFFFF), Color(0xFF0B0C0C))
    val qrScanner = ColorPair(Color(0xFFFFFFFF))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object NavigationElements {
    val topBarTitle = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val topBarIcon = ColorPair(Color(0xFF00703C), Color(0xFF03CD6E))
    val navigationBarIconAndLabel = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val navigationBarSelectedState = ColorPair(Color(0xFFCCE2D8), Color(0xFF008547))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Radios {
    val unselectedRadioButton = ColorPair(Color(0xFF49454F), Color(0xFFFFFFFF))
    val selectedRadioButton = ColorPair(Color(0xFF00703C), Color(0xFF03CD6E))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Switch {
    val unselectedBackground = ColorPair(Color(0xFFF3F2F1), Color(0xFF262626))
    val unselectedBorderAndHandle = ColorPair(Color(0xFF0B0C0C), Color(0xFFFFFFFF))
    val selectedBackground = ColorPair(Color(0xFF00703C), Color(0xFF008547))
    val selectedHandle = ColorPair(Color(0xFFFFFFFF))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Menu {
    val menuItem = ColorPair(Color(0xFFF3F2F1), Color(0xFF262626))
    val menuItemHighlighted = ColorPair(Color(0xFFE7E6E5), Color(0xFF3C3C3C))
}

@Deprecated(
    message = "Please access theme colours via GdsTheme.colorScheme. " +
        "To be removed on 4th February 2026 (DCMAW-25271)",
    replaceWith = ReplaceWith("GdsTheme.colorScheme"),
)
object Borders {
    val qrScanner = ColorPair(Color(0xFFFFFFFF))
    val card = ColorPair(Color(0xFFB1B4B6))
}

/**
 * Class that allows setting the corresponding dark and light mode colors.
 *
 * When the colors are the same for both environments, then  the dark mode can be left as null as it will default to the light color.
 */
data class ColorPair(val light: Color, var dark: Color = light)

/**
 * Allows for custom/ specific colors to be displayed based on the dynamic light/ dark mode
 */
@Composable
fun customDynamicColor(light: Color, dark: Color): Color = if (isSystemInDarkTheme()) {
    dark
} else {
    light
}

/**
 * Maps the ColorPair to use correct color when in light or dark mode
 */
@Composable
fun ColorPair.toMappedColors(): Color = customDynamicColor(this.light, this.dark)
