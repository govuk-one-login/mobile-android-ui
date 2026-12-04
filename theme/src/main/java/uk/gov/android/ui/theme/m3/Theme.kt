package uk.gov.android.ui.theme.m3

import android.annotation.SuppressLint
import android.app.Activity
import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import uk.gov.android.ui.theme.color.extendedDarkColorScheme
import uk.gov.android.ui.theme.color.extendedLightColorScheme
import uk.gov.android.ui.theme.meta.ExcludeFromJacocoGeneratedReport
import uk.gov.android.ui.theme.swatch.Swatch
import uk.gov.android.ui.theme.swatch.SwatchColor

/**
 * @param colorScheme The Material 3 colour scheme
 * @param extendedColorScheme The GDS extended colour scheme
 * @param shapes
 * @param typography
 * @param enableActivityEdgeToEdge
 *   When `true`, manually enables edge-to-edge display in the host Activity.
 *
 *   This is an Activity-level side effect that extends beyond the composable content within this theme.
 *
 *   Activities that don't yet support edge-to-edge can pass `false` to opt out from this behaviour.
 *
 *   This parameter becomes redundant once the app targets Android 16 (API 36), where edge-to-edge is enforced.
 *
 *   See [edge-to-edge opt-out going away](https://developer.android.com/about/versions/16/behavior-changes-16#edge-to-edge)
 * @param content
 */
@Suppress("DEPRECATED")
@Composable
fun GdsTheme(
    colorScheme: ColorScheme = GdsThemeDefaults.colorScheme(),
    extendedColorScheme: CustomColorsScheme = GdsThemeDefaults.defaultExtendedColorScheme(),
    shapes: Shapes = Shapes,
    typography: Typography = Typography,
    enableActivityEdgeToEdge: Boolean = true,
    content: @Composable () -> Unit,
) {
    val darkTheme = isSystemInDarkTheme()

    CompositionLocalProvider(
        GdsLocalColorScheme provides extendedColorScheme,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = shapes,
            typography = typography,
        ) {
            val view = LocalView.current

            if (!view.isInEditMode && view.context is Activity) {
                SideEffect {
                    val window = (view.context as Activity).window
                    window.statusBarColor = Color.Transparent.toArgb()
                    WindowCompat
                        .getInsetsController(window, view)
                        .isAppearanceLightStatusBars = !darkTheme
                    if (enableActivityEdgeToEdge) {
                        WindowCompat.setDecorFitsSystemWindows(window, false)
                    }
                    val insetsController = WindowCompat.getInsetsController(window, view)
                    insetsController.isAppearanceLightNavigationBars = !darkTheme
                    insetsController.isAppearanceLightStatusBars = !darkTheme
                }
            }
            content()
        }
    }
}

object GdsTheme {
    /**
     * The extended GDS colour scheme. For the Material 3 colours, use [colorSchemeM3] or
     * [MaterialTheme.colorScheme].
     */
    val colorScheme: CustomColorsScheme
        @Composable @ReadOnlyComposable
        get() = GdsLocalColorScheme.current

    /**
     * The current Material 3 colour scheme. Equivalent to [MaterialTheme.colorScheme].
     */
    val colorSchemeM3: ColorScheme
        @Composable @ReadOnlyComposable
        get() = MaterialTheme.colorScheme
}

@Deprecated(
    message = "Use GdsTheme with colorScheme and extendedColorScheme parameters. " +
        "To be removed on 16th November 2026 (DCMAW-23507)",
    level = DeprecationLevel.HIDDEN,
)
@Composable
fun GdsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    shapes: Shapes = Shapes,
    typography: Typography = Typography,
    enableActivityEdgeToEdge: Boolean = true,
    content: @Composable () -> Unit,
) = GdsTheme(
    colorScheme = if (darkTheme) DarkColorPaletteV2 else LightColorPaletteV2,
    extendedColorScheme = if (darkTheme) extendedDarkColorScheme() else extendedLightColorScheme(),
    shapes = shapes,
    typography = typography,
    enableActivityEdgeToEdge = enableActivityEdgeToEdge,
    content = content,
)

@Suppress("LongParameterList")
@Immutable
class CustomColorsScheme(
    val cardBackground: Color = Color.Unspecified,
    val rowBackground: Color = Color.Unspecified,
    @Deprecated(
        message = "The previously named List Component has been renamed to Row to avoid confusion.",
        replaceWith = ReplaceWith(
            "uk.gov.android.ui.theme.m3.GdsLocalColorScheme.current.rowBackground",
        ),
    )
    val listBackground: Color = rowBackground,
    val topBarBackground: Color = Color.Unspecified,
    val topBarScrolledBackground: Color = Color.Unspecified,
    val statusOverlayBackground: Color = Color.Unspecified,
    val statusOverlayContent: Color = Color.Unspecified,
    val dialogBackground: Color = Color.Unspecified,
    val menuItemBackground: Color = Color.Unspecified,
    val menuItemHighlightedBackground: Color = Color.Unspecified,
    val topBarTitle: Color = Color.Unspecified,
    val topBarIcon: Color = Color.Unspecified,
    val navigationBarBackground: Color = Color.Unspecified,
    val navigationBarSelectedState: Color = Color.Unspecified,
    val navigationBarContent: Color = Color.Unspecified,
    val selectedRadioButton: Color = Color.Unspecified,
    val unselectedRadioButton: Color = Color.Unspecified,
    val buttonShadow: Color = Color.Unspecified,
    val dividerDefault: Color = Color.Unspecified,
    val dividerCard: Color = Color.Unspecified,
    val primaryButtonHighlighted: Color = Color.Unspecified,
    val secondaryTextAndSymbolButtonHighlighted: Color = Color.Unspecified,
    val disabledButton: Color = Color.Unspecified,
    val disabledButtonContent: Color = Color.Unspecified,
    val disabledButtonShadow: Color = Color.Unspecified,
    val unselectedBackgroundSwitch: Color = Color.Unspecified,
    val unselectedBorderAndHandleSwitch: Color = Color.Unspecified,
    val selectedBackgroundSwitch: Color = Color.Unspecified,
    val selectedHandleSwitch: Color = Color.Unspecified,
    val focusState: Color = Color.Unspecified,
    val focusStateContent: Color = Color.Unspecified,
    val focusButtonHighlighted: Color = Color.Unspecified,
    val focusStateShadow: Color = Color.Unspecified,
    val destructiveButtonHighlighted: Color = Color.Unspecified,
    val destructiveButtonShadow: Color = Color.Unspecified,
    val nativeButtonText: Color = Color.Unspecified,
    val iconDefault: Color = Color.Unspecified,
    val successIcon: Color = Color.Unspecified,
    val destructiveIcon: Color = Color.Unspecified,
    val spinnerIcon: Color = Color.Unspecified,
    val errorIcon: Color = Color.Unspecified,
    val linkDefault: Color = Color.Unspecified,
    val menuItem: Color = Color.Unspecified,
    val menuItemHighlighted: Color = Color.Unspecified,
    @Deprecated(
        message = "Use onErrorContainer instead. " +
            "To be removed on 4th February 2026 (DCMAW-25271)",
        replaceWith = ReplaceWith(
            "MaterialTheme.colorScheme.onErrorContainer",
        ),
    )
    val destructiveNativeButtonText: Color = Color.Unspecified,
    val destructiveNativeButtonTextHighlighted: Color = Color.Unspecified,
    val secondaryOutlinedBackground: Color = Color.Unspecified,
    val borderQrScanner: Color = Color.Unspecified,
    val borderCard: Color = Color.Unspecified,
    val qrScannerBackground: Color = Color.Unspecified,
    val qrScannerPromptBackground: Color = Color.Unspecified,
    val qrScannerText: Color = Color.Unspecified,
    val dividerRow: Color = Color.Unspecified,
)

@SuppressLint("CompositionLocalNaming")
val GdsLocalColorScheme = staticCompositionLocalOf { CustomColorsScheme() }

object GdsThemeDefaults {
    @Composable
    fun colorScheme() = if (isSystemInDarkTheme()) {
        DarkColorPaletteV2
    } else {
        LightColorPaletteV2
    }

    @Composable
    internal fun defaultExtendedColorScheme() = if (isSystemInDarkTheme()) {
        extendedDarkColorScheme()
    } else {
        extendedLightColorScheme()
    }

    @Deprecated(
        message = "Use extendedLightColorScheme() and extendedDarkColorScheme(). " +
            "To be removed on 4th February 2026 (DCMAW-25271)",
    )
    @Suppress("LongParameterList")
    @Composable
    fun extendedColorScheme(
        cardBackground: Color = Backgrounds.card.toMappedColors(),
        listBackground: Color = Backgrounds.row.toMappedColors(),
        rowBackground: Color = Backgrounds.row.toMappedColors(),
        topBarBackground: Color = Backgrounds.topBar.toMappedColors(),
        topBarScrolledBackground: Color = Backgrounds.topBarScrolled.toMappedColors(),
        statusOverlayBackground: Color = Backgrounds.statusOverlay.toMappedColors(),
        statusOverlayContent: Color = Text.statusOverlay.toMappedColors(),
        dialogBackground: Color = Backgrounds.dialogue.toMappedColors(),
        menuItemBackground: Color = Backgrounds.menuItem.toMappedColors(),
        menuItemHighlightedBackground: Color = Backgrounds.menuItemHighlighted.toMappedColors(),
        topBarTitle: Color = NavigationElements.topBarTitle.toMappedColors(),
        topBarIcon: Color = NavigationElements.topBarIcon.toMappedColors(),
        navigationBarBackground: Color = Backgrounds.navigationBar.toMappedColors(),
        navigationBarSelectedState: Color =
            NavigationElements.navigationBarSelectedState.toMappedColors(),
        navigationBarContent: Color = NavigationElements.navigationBarIconAndLabel.toMappedColors(),
        unselectedRadioButton: Color = Radios.unselectedRadioButton.toMappedColors(),
        primaryButtonHighlighted: Color = Buttons.primaryHighlighted.toMappedColors(),
        secondaryTextAndSymbolButtonHighlighted: Color =
            Buttons.secondaryTextAndSymbolHighlighted.toMappedColors(),
        buttonShadow: Color = Buttons.shadow.toMappedColors(),
        disabledButton: Color = Buttons.disabled.toMappedColors(),
        disabledButtonContent: Color = Buttons.disabledTextAndSymbol.toMappedColors(),
        disabledButtonShadow: Color = Buttons.disabledShadow.toMappedColors(),
        unselectedBackgroundSwitch: Color = Switch.unselectedBackground.toMappedColors(),
        unselectedBorderAndHandleSwitch: Color = Switch.unselectedBorderAndHandle.toMappedColors(),
        selectedBackgroundSwitch: Color = Switch.selectedBackground.toMappedColors(),
        selectedHandleSwitch: Color = Switch.selectedHandle.toMappedColors(),
        dividerDefault: Color = Dividers.default.toMappedColors(),
        dividerCard: Color = Dividers.card.toMappedColors(),
        focusState: Color = Buttons.focusState.toMappedColors(),
        focusStateContent: Color = Buttons.focusStateTextAndSymbol.toMappedColors(),
        focusButtonHighlighted: Color = Buttons.focusStateHighlighted.toMappedColors(),
        focusStateShadow: Color = Buttons.focusStateShadow.toMappedColors(),
        destructiveButtonHighlighted: Color = Buttons.destructiveHighlighted.toMappedColors(),
        destructiveButtonShadow: Color = Buttons.destructiveShadow.toMappedColors(),
        nativeButtonText: Color = Buttons.nativeButtonText.toMappedColors(),
        iconDefault: Color = Icons.default.toMappedColors(),
        successIcon: Color = Icons.success.toMappedColors(),
        destructiveIcon: Color = Icons.destructive.toMappedColors(),
        spinnerIcon: Color = Icons.spinner.toMappedColors(),
        errorIcon: Color = Icons.error.toMappedColors(),
        linkDefault: Color = Links.default.toMappedColors(),
        menuItemHighlighted: Color = Menu.menuItemHighlighted.toMappedColors(),
        menuItem: Color = Menu.menuItem.toMappedColors(),
        destructiveNativeButtonText: Color = Buttons.destructiveNativeButtonText.toMappedColors(),
        destructiveNativeButtonTextHighlighted: Color =
            Buttons.destructiveNativeButtonTextHighlighted.toMappedColors(),
        secondaryOutlinedBackground: Color = Buttons.secondaryOutlined.toMappedColors(),
        borderQrScanner: Color = Borders.qrScanner.toMappedColors(),
        borderCard: Color = Borders.card.toMappedColors(),
    ): CustomColorsScheme = CustomColorsScheme(
        cardBackground = cardBackground,
        listBackground = listBackground,
        rowBackground = rowBackground,
        topBarBackground = topBarBackground,
        topBarScrolledBackground = topBarScrolledBackground,
        statusOverlayBackground = statusOverlayBackground,
        statusOverlayContent = statusOverlayContent,
        dialogBackground = dialogBackground,
        menuItemBackground = menuItemBackground,
        menuItemHighlightedBackground = menuItemHighlightedBackground,
        topBarTitle = topBarTitle,
        topBarIcon = topBarIcon,
        navigationBarBackground = navigationBarBackground,
        navigationBarSelectedState = navigationBarSelectedState,
        navigationBarContent = navigationBarContent,
        // TODO Once deprecated code is removed, please update these - this is kept only to avoid a breaking change
        selectedRadioButton = Radios.selectedRadioButton.toMappedColors(),
        unselectedRadioButton = unselectedRadioButton,
        primaryButtonHighlighted = primaryButtonHighlighted,
        secondaryTextAndSymbolButtonHighlighted = secondaryTextAndSymbolButtonHighlighted,
        buttonShadow = buttonShadow,
        disabledButton = disabledButton,
        disabledButtonContent = disabledButtonContent,
        disabledButtonShadow = disabledButtonShadow,
        unselectedBackgroundSwitch = unselectedBackgroundSwitch,
        unselectedBorderAndHandleSwitch = unselectedBorderAndHandleSwitch,
        selectedBackgroundSwitch = selectedBackgroundSwitch,
        selectedHandleSwitch = selectedHandleSwitch,
        dividerDefault = dividerDefault,
        dividerCard = dividerCard,
        focusState = focusState,
        focusStateContent = focusStateContent,
        focusButtonHighlighted = focusButtonHighlighted,
        focusStateShadow = focusStateShadow,
        destructiveButtonHighlighted = destructiveButtonHighlighted,
        destructiveButtonShadow = destructiveButtonShadow,
        nativeButtonText = nativeButtonText,
        iconDefault = iconDefault,
        successIcon = successIcon,
        destructiveIcon = destructiveIcon,
        spinnerIcon = spinnerIcon,
        errorIcon = errorIcon,
        linkDefault = linkDefault,
        menuItemHighlighted = menuItemHighlighted,
        menuItem = menuItem,
        destructiveNativeButtonText = destructiveNativeButtonText,
        destructiveNativeButtonTextHighlighted = destructiveNativeButtonTextHighlighted,
        secondaryOutlinedBackground = secondaryOutlinedBackground,
        borderQrScanner = borderQrScanner,
        borderCard = borderCard,
    )
}

/**
 * This provides a Custom Color Scheme specific GDS adhering to the Design System.
 * These colours are only the ones that could not be mapped to the Material3 ones.
 */
@Composable
@Deprecated(
    "Use ThemeDefaults.extendedColors. " +
        "To be removed on 16th November 2026 (DCMAW-23507)",
)
private fun customColors(): CustomColorsScheme = GdsThemeDefaults.extendedColorScheme()

internal const val SWATCH_SIZE = 200
internal const val PALETTE_PADDING = 20
internal const val PALETTE_WIDTH_V2 = (SWATCH_SIZE * 7) + (PALETTE_PADDING * 2)
internal const val PALETTE_HEIGHT_V2 = 1700

@ExcludeFromJacocoGeneratedReport
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = PALETTE_WIDTH_V2,
    heightDp = PALETTE_HEIGHT_V2,
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = PALETTE_WIDTH_V2,
    heightDp = PALETTE_HEIGHT_V2,
)
@Composable
@Suppress("LongMethod")
internal fun ThemeV2Material3Preview() {
    GdsTheme {
        with(MaterialTheme.colorScheme) {
            // Used existing mappings
            val backgroundColors = listOf(
                SwatchColor(background, "Background - Background Android Screen"),
                SwatchColor(onBackground, "On Background - Text Primary"),
            )

            val usedStandardMaterialColors = listOf(
                SwatchColor(primary, "Primary - Button Primary"),
                SwatchColor(secondary, "Secondary - Button Secondary"),
                SwatchColor(error, "Error - Button Destructive"),
            )
            val usedOnStandardMaterialColors = listOf(
                SwatchColor(onPrimary, "On Primary - Button Primary text"),
                SwatchColor(onSecondary, "On Secondary NOT USED"),
                SwatchColor(onError, "On Error - Button Destructive Text"),
            )

            val usedContainerMaterialColors = listOf(
                SwatchColor(
                    onErrorContainer,
                    "On Error Container - Destructive Native Button Text",
                    Color.White,
                ),
            )

            val usedAdditionalMaterialColors = listOf(
                SwatchColor(surface, "Surface - Same as Background"),
                SwatchColor(scrim, "Scrim - Used within Dialog (30% opacity)"),
            )

            // Unused Material3 colours
            val usedOnAdditionalMaterialColors = listOf(
                SwatchColor(onSurface, "On Surface - Same as onBackground"),
                SwatchColor(onSurfaceVariant, "On Surface Variant - Secondary Text"),
            )

            val unusedStandardMaterialColors = listOf(
                SwatchColor(tertiary, "Tertiary NOT USED", Color.Black),
                SwatchColor(
                    onTertiary,
                    "On Tertiary NOT USED",
                    Color.Black,
                ),
            )

            val unusedStandardContainerMaterialColors = listOf(
                SwatchColor(
                    primaryContainer,
                    "Primary Container NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    secondaryContainer,
                    "Secondary Container NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    tertiaryContainer,
                    "Tertiary Container NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    errorContainer,
                    "Error Container NOT USED",
                    Color.Black,
                ),
            )

            val unusedOnStandardContainerMaterialColors = listOf(
                SwatchColor(
                    onPrimaryContainer,
                    "On Primary Container NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    onSecondaryContainer,
                    "On Secondary Container - NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    onTertiaryContainer,
                    "On Tertiary Container NOT USED",
                    Color.Black,
                ),
            )

            val unusedContainerMaterialColors = listOf(
                SwatchColor(
                    surfaceContainerLowest,
                    "Surface Container Lowest NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    surfaceContainerLow,
                    "Surface Container Low NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    surfaceContainer,
                    "Surface Container - NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    surfaceContainerHigh,
                    "Surface Container High NOT USED",
                    Color.Black,
                ),
                SwatchColor(
                    surfaceContainerHighest,
                    "Surface Container Highest NOT USED",
                    Color.Black,
                ),
            )

            val unusedAdditionalMaterialColors = listOf(
                SwatchColor(outline, "Outline NOT USED", Color.Black),
                SwatchColor(inversePrimary, "Inverse Primary NOT USED", Color.Black),
                SwatchColor(inverseSurface, "Inverse Surface NOT USED", Color.Black),
                SwatchColor(inverseOnSurface, "Inverse On Surface NOT USED", Color.Black),
                SwatchColor(surfaceDim, "Surface Dim NOT USED", Color.Black),
                SwatchColor(surfaceBright, "Surface Bright NOt USED", Color.Black),
            )

            Column {
                Text(
                    "Material 3 Mappings to GDS Colors",
                    textAlign = TextAlign.Center,
                    style = Typography.displayMedium,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(PALETTE_PADDING.dp))
                Row { backgroundColors.forEach { Swatch(data = it) } }
                Spacer(Modifier.height(PALETTE_PADDING.dp))
                Row { usedStandardMaterialColors.forEach { Swatch(data = it) } }
                Row { usedOnStandardMaterialColors.forEach { Swatch(data = it) } }
                Spacer(Modifier.height(PALETTE_PADDING.dp))
                Row { usedContainerMaterialColors.forEach { Swatch(data = it) } }
                Spacer(Modifier.height(PALETTE_PADDING.dp))
                Row { usedAdditionalMaterialColors.forEach { Swatch(data = it) } }
                Spacer(Modifier.height(PALETTE_PADDING.dp))
                Row { usedOnAdditionalMaterialColors.forEach { Swatch(data = it) } }
                Text(
                    "Unused Material3 Colors",
                    textAlign = TextAlign.Center,
                    style = Typography.displayMedium,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(Modifier.height(PALETTE_PADDING.dp))
                Row { unusedStandardMaterialColors.forEach { Swatch(data = it) } }
                Row { unusedContainerMaterialColors.forEach { Swatch(data = it) } }
                Row { unusedStandardContainerMaterialColors.forEach { Swatch(data = it) } }
                Row { unusedOnStandardContainerMaterialColors.forEach { Swatch(data = it) } }
                Row { unusedAdditionalMaterialColors.forEach { Swatch(data = it) } }
            }
        }
    }
}

@ExcludeFromJacocoGeneratedReport
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    widthDp = PALETTE_WIDTH_V2,
    heightDp = PALETTE_HEIGHT_V2,
)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    widthDp = PALETTE_WIDTH_V2,
    heightDp = PALETTE_HEIGHT_V2,
)
@Composable
@Suppress("LongMethod", "CyclomaticComplexMethod")
internal fun ThemeV2CustomPreview() {
    GdsTheme {
        // Custom colors
        val backgroundCustomColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(cardBackground, "Backgrounds - Card"),
                SwatchColor(listBackground, "Backgrounds - List"),
                SwatchColor(rowBackground, "Backgrounds - Row"),
                SwatchColor(topBarBackground, "Backgrounds - Top Bar"),
                SwatchColor(topBarScrolledBackground, "Backgrounds - Top Bar Scrolled"),
                SwatchColor(navigationBarBackground, "Backgrounds - Navigation Bar"),
            )
        }

        val backgroundCustomColorsPt2 = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(statusOverlayBackground, "Backgrounds - Status Overlay"),
                SwatchColor(dialogBackground, "Backgrounds - Dialog"),
                SwatchColor(menuItemBackground, "Backgrounds - Menu Item"),
                SwatchColor(
                    menuItemHighlightedBackground,
                    "Backgrounds - Menu Item Highlighted/ Tapped",
                ),
            )
        }

        val contentCustomColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(statusOverlayContent, "Text - Status Overlay Content"),
            )
        }

        val buttonsColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(focusState, "Buttons - Focus State"),
                SwatchColor(focusStateContent, "Buttons - Focus State Text/ Content"),
                SwatchColor(disabledButton, "Buttons - Disabled Button"),
                SwatchColor(disabledButtonContent, "Buttons - Disabled Text/ Content"),
                SwatchColor(nativeButtonText, "Buttons - Native Text/ Content"),
            )
        }

        val buttonsShadowColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(buttonShadow, "Buttons Shadow - Default"),
                SwatchColor(disabledButtonShadow, "Buttons Shadow - Disabled"),
                SwatchColor(focusStateShadow, "Buttons - Focus State Shadow"),
                SwatchColor(destructiveButtonShadow, "Buttons - Destructive Button Shadow"),
            )
        }

        val iconsAndLinksColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(iconDefault, "Icons - Default"),
                SwatchColor(successIcon, "Icons - Success"),
                SwatchColor(destructiveIcon, "Icons - Destructive"),
                SwatchColor(spinnerIcon, "Icons - Spinner"),
                SwatchColor(errorIcon, "Icons - Error"),
                SwatchColor(linkDefault, "Links - Default"),
            )
        }

        val navigationElementsColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(topBarTitle, "Navigation Elements - Top Bar Title"),
                SwatchColor(topBarIcon, "Navigation Elements - Top Bar Icon"),
                SwatchColor(
                    navigationBarContent,
                    "Navigation Elements - Navigation Bar Icon and Label",
                ),
                SwatchColor(
                    navigationBarSelectedState,
                    "Navigation Elements - Navigation Bar Selected State",
                ),
            )
        }

        val selectionAndSwitchColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(unselectedRadioButton, "Radio - Unselected Radio Button"),
                SwatchColor(selectedRadioButton, "Radio - Selected Radio Button"),
                SwatchColor(selectedBackgroundSwitch, "Switch - Selected Background"),
                SwatchColor(selectedHandleSwitch, "Switch - Selected Handle"),
                SwatchColor(unselectedBackgroundSwitch, "Switch - Unselected Background"),
                SwatchColor(
                    unselectedBorderAndHandleSwitch,
                    "Switch - Unselected Border and Handle",
                ),
            )
        }

        val dividersCustomColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(dividerDefault, "Divider - Default"),
                SwatchColor(dividerCard, "Divider - Card"),
            )
        }

        val bordersCustomColors = with(GdsLocalColorScheme.current) {
            listOf(
                SwatchColor(borderQrScanner, "Border - QR Scanner"),
                SwatchColor(borderCard, "Border - Card"),
            )
        }

        Column {
            Text(
                "Custom Colors",
                textAlign = TextAlign.Center,
                style = Typography.displayMedium,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Background Common Colours",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { backgroundCustomColors.forEach { Swatch(data = it) } }
            Row { backgroundCustomColorsPt2.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Text Content Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { contentCustomColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Buttons Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { buttonsColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Buttons Shadow Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { buttonsShadowColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Icons and Links Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { iconsAndLinksColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Navigation Elements Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { navigationElementsColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Radio and Switch Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { selectionAndSwitchColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Divider Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { dividersCustomColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
            Text(
                "Border Colors",
                style = Typography.headlineSmall,
                color = Color.White,
            )
            Row { bordersCustomColors.forEach { Swatch(data = it) } }
            Spacer(Modifier.height(PALETTE_PADDING.dp))
        }
    }
}
