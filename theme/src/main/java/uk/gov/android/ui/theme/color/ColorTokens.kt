package uk.gov.android.ui.theme.color

/**
 * You can use these tokens to build colour schemes for light themes.
 *
 * Don't use these tokens directly in your UI. Instead, access colours through the theme like so:
 *
 * ```kotlin
 * // Bad
 * Card(color = LightTokens.Backgrounds.Card)
 *
 * // Good
 * Card(color = GdsTheme.colorScheme.card)
 * ```
 */
internal object LightTokens {
    object Backgrounds {
        val ActionNeededCard = BaseColors.White

        // TODO: Confirm Green or Grey
        val ActionNeededCardHeader = BaseColors.Grey9

        /**
         * No token is defined here because this colour already exists in M3 as Background / Surface.
         */
        val Screen = BaseColors.Undefined
        val Card = BaseColors.Grey4
        val Row = BaseColors.Grey4
        val TopBar = BaseColors.White
        val TopBarScrolled = BaseColors.Grey4
        val NavigationBar = BaseColors.White
        val StatusOverlay = BaseColors.Black1
        val Dialogue = BaseColors.White
        val MenuItem = BaseColors.Grey4
        val MenuItemHighlighted = BaseColors.Grey7
        val QrScanner = BaseColors.Black2Alpha30
        val QrScannerPrompt = BaseColors.Black2Alpha50
    }

    object Buttons {
        /**
         * No token is defined here because this colour already exists in M3 as Primary.
         */
        val Primary = BaseColors.Undefined

        /**
         * No token is defined here because this colour already exists in M3 as On Primary.
         */
        val PrimaryTextAndSymbol = BaseColors.Undefined
        val PrimaryHighlighted = BaseColors.Green8
        val FocusState = BaseColors.Yellow1
        val FocusStateTextAndSymbol = BaseColors.Black1
        val FocusStateHighlighted = BaseColors.Yellow4

        /**
         * No token is defined here because this colour already exists in M3 as Secondary.
         */
        val SecondaryTextAndSymbol = BaseColors.Undefined
        val SecondaryTextAndSymbolHighlighted = BaseColors.Green8
        val Disabled = BaseColors.Grey3

        // TODO: Confirm Charcoal 1 or Charcoal 2
        val DisabledTextAndSymbol = BaseColors.Charcoal1

        /**
         * No token is defined here because this colour already exists in M3 as Error.
         */
        val Destructive = BaseColors.Undefined

        /**
         * No token is defined here because this colour already exists in M3 as On Error.
         */
        val DestructiveTextAndSymbol = BaseColors.Undefined
        val DestructiveHighlighted = BaseColors.Red4
        val NativeButtonText = BaseColors.Green1

        /**
         * No token is defined here because this colour already exists in M3 as On Error Container.
         */
        val DestructiveNativeButtonText = BaseColors.Undefined
        val DestructiveNativeButtonTextHighlighted = BaseColors.Red4
        val SecondaryOutlined = BaseColors.White
        val Shadow = BaseColors.Green5
        val DisabledShadow = BaseColors.Grey6
        val FocusStateShadow = BaseColors.Yellow2
        val DestructiveShadow = BaseColors.Red3
    }

    object Borders {
        val Card = BaseColors.Grey3
        val QrScanner = BaseColors.White
    }

    object Dividers {
        val Default = BaseColors.Grey2
        val Card = BaseColors.Grey1
        val Row = BaseColors.Grey3
    }

    object Icons {
        val Default = BaseColors.Black1
        val Success = BaseColors.Green1
        val Error = BaseColors.Black1
        val Destructive = BaseColors.Red1
        val Spinner = BaseColors.Green1
    }

    object Links {
        val Default = BaseColors.Green1
    }

    object Text {
        /**
         * No token is defined here because this colour already exists in M3 as On Background / On Surface.
         */
        val Primary = BaseColors.Undefined

        /**
         * No token is defined here because this colour already exists in M3 as On Surface Variant.
         */
        val Secondary = BaseColors.Undefined
        val QrScanner = BaseColors.White
        val ActionNeededCard = BaseColors.Black1
        val StatusOverlay = BaseColors.White
    }

    object NavigationElements {
        val TopBarTitle = BaseColors.Black1
        val TopBarIcon = BaseColors.Green1
        val NavigationBarIconAndLabel = BaseColors.Black1
        val NavigationBarSelectedState = BaseColors.Green4
    }

    object Radios {
        /**
         * No token is defined here because this colour already exists in M3 as On Surface Variant.
         */
        val UnselectedRadioButton = BaseColors.Undefined
        val SelectedRadioButton = BaseColors.Green1
    }

    @Suppress("MemberNameEqualsClassName")
    object Scrim {
        /**
         * No token is defined here because this colour already exists in M3 as Scrim.
         */
        val Scrim = BaseColors.Undefined
    }

    object Switch {
        val UnselectedBackground = BaseColors.Grey4
        val UnselectedBorderAndHandle = BaseColors.Black1
        val SelectedBackground = BaseColors.Green1
        val SelectedHandle = BaseColors.White
    }
}

/**
 * You can use these tokens to build colour schemes for dark themes.
 *
 * Don't use these tokens directly in your UI. Instead, access colours through the theme like so:
 *
 * ```kotlin
 * // Bad
 * Card(color = DarkTokens.Backgrounds.Card)
 *
 * // Good
 * Card(color = GdsTheme.colorScheme.card)
 * ```
 */
internal object DarkTokens {
    object Backgrounds {
        val ActionNeededCard = BaseColors.Charcoal1

        // TODO: Confirm Green or Grey
        val ActionNeededCardHeader = BaseColors.Grey9

        /**
         * No token is defined here because this colour already exists in M3 as Background / Surface.
         */
        val Screen = BaseColors.Undefined
        val Card = BaseColors.Charcoal1
        val Row = BaseColors.Charcoal1
        val TopBar = BaseColors.Black1
        val TopBarScrolled = BaseColors.Charcoal1
        val NavigationBar = BaseColors.Charcoal1
        val StatusOverlay = BaseColors.White
        val Dialogue = BaseColors.Charcoal1
        val MenuItem = BaseColors.Charcoal1
        val MenuItemHighlighted = BaseColors.Charcoal2
        val QrScanner = BaseColors.Black2Alpha30
        val QrScannerPrompt = BaseColors.Black2Alpha50
    }

    object Buttons {
        /**
         * No token is defined here because this colour already exists in M3 as Primary.
         */
        val Primary = BaseColors.Undefined

        /**
         * No token is defined here because this colour already exists in M3 as On Primary.
         */
        val PrimaryTextAndSymbol = BaseColors.Undefined
        val PrimaryHighlighted = BaseColors.Green7
        val FocusState = BaseColors.Yellow1
        val FocusStateTextAndSymbol = BaseColors.Black1
        val FocusStateHighlighted = BaseColors.Yellow4

        /**
         * No token is defined here because this colour already exists in M3 as Secondary.
         */
        val SecondaryTextAndSymbol = BaseColors.Undefined
        val SecondaryTextAndSymbolHighlighted = BaseColors.Green6
        val Disabled = BaseColors.Grey3

        // TODO: Confirm Charcoal 1 or Charcoal 2
        val DisabledTextAndSymbol = BaseColors.Charcoal1

        /**
         * No token is defined here because this colour already exists in M3 as Error.
         */
        val Destructive = BaseColors.Undefined

        /**
         * No token is defined here because this colour already exists in M3 as On Error.
         */
        val DestructiveTextAndSymbol = BaseColors.Undefined
        val DestructiveHighlighted = BaseColors.Red4
        val NativeButtonText = BaseColors.Green3

        /**
         * No token is defined here because this colour already exists in M3 as On Error Container.
         */
        val DestructiveNativeButtonText = BaseColors.Undefined
        val DestructiveNativeButtonTextHighlighted = BaseColors.Red5
        val SecondaryOutlined = BaseColors.Black1
        val Shadow = BaseColors.Green5
        val DisabledShadow = BaseColors.Grey6
        val FocusStateShadow = BaseColors.Yellow2
        val DestructiveShadow = BaseColors.Red3
    }

    object Borders {
        val Card = BaseColors.Grey3
        val QrScanner = BaseColors.White
    }

    object Dividers {
        val Default = BaseColors.White
        val Card = BaseColors.Grey3
        val Row = BaseColors.Grey1
    }

    object Icons {
        val Default = BaseColors.White
        val Success = BaseColors.Green2
        val Error = BaseColors.White
        val Destructive = BaseColors.Red1
        val Spinner = BaseColors.Green3
    }

    object Links {
        val Default = BaseColors.Green3
    }

    object Text {
        /**
         * No token is defined here because this colour already exists in M3 as On Background / On Surface.
         */
        val Primary = BaseColors.Undefined

        /**
         * No token is defined here because this colour already exists in M3 as On Surface Variant.
         */
        val Secondary = BaseColors.Undefined
        val QrScanner = BaseColors.White
        val ActionNeededCard = BaseColors.Black1
        val StatusOverlay = BaseColors.Black1
    }

    object NavigationElements {
        val TopBarTitle = BaseColors.White
        val TopBarIcon = BaseColors.Green3
        val NavigationBarIconAndLabel = BaseColors.White
        val NavigationBarSelectedState = BaseColors.Green2
    }

    object Radios {
        val UnselectedRadioButton = BaseColors.White
        val SelectedRadioButton = BaseColors.Green3
    }

    @Suppress("MemberNameEqualsClassName")
    object Scrim {
        /**
         * No token is defined here because this colour already exists in M3 as Scrim.
         */
        val Scrim = BaseColors.Undefined
    }

    object Switch {
        val UnselectedBackground = BaseColors.Charcoal1
        val UnselectedBorderAndHandle = BaseColors.White
        val SelectedBackground = BaseColors.Green2
        val SelectedHandle = BaseColors.White
    }
}
