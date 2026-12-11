package uk.gov.android.ui.componentsv2.button

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import org.jetbrains.annotations.VisibleForTesting
import uk.gov.android.ui.componentsv2.R
import uk.gov.android.ui.componentsv2.button.buttonparameters.ButtonParametersV2
import uk.gov.android.ui.componentsv2.button.previewparameterprovider.ButtonParameterPreviewProviderV2
import uk.gov.android.ui.componentsv2.text.GdsAnnotatedString
import uk.gov.android.ui.componentsv2.utils.customBottomBorder
import uk.gov.android.ui.theme.m3.GdsLocalColorScheme
import uk.gov.android.ui.theme.m3.GdsTheme
import uk.gov.android.ui.theme.minimumTouchTarget
import uk.gov.android.ui.theme.xsmallPadding

/**
 * Gds Button that meets Design System specs
 *
 * @param text - text to be displayed
 * @param buttonType - allows for pre-defined and custom states
 * @param onClick - action when click/ tap is performed
 * @param modifier - default: Modifier that takes the whole width and adds padding horizontally and top of 16.dp - Modifier applied to the button
 * @param contentModifier - default: plain Modifier - Modifier applied to the Text composable within the button container
 * @param contentPosition - default: Absolute Centre - position of content inside the button
 * @param enabled - controls the UI state allowing the button to be tapped or when disabled to not be tappable
 * @param loading - controls if the content should display a Loading Spinner and disable the button
 * @param textAlign - default: Centre - controls the text alignment
 * @param shape - default: Rectangle - controls the button shape
 * @param icon - default: None (null) - the icon to display alongside the text
 * @param interactionSource - default: remember { MutableInteractionSource() } - allows controlling interaction states for testing
 * @param contentPadding - default: [GdsButtonDefaults.contentPadding] for the given [contentPosition] - padding applied between the button container and its content. Pass `PaddingValues(0.dp)` to remove all padding, or `GdsButtonDefaults.contentPadding(top = 12.dp, end = 4.dp)` to override individual sides while keeping the defaults for the rest
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GdsButton(
    text: String,
    buttonType: ButtonTypeV2,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentModifier: Modifier = Modifier,
    contentPosition: Arrangement.Horizontal = Arrangement.Absolute.Center,
    enabled: Boolean = true,
    loading: Boolean = false,
    textAlign: TextAlign = TextAlign.Center,
    shape: Shape = GdsButtonDefaults.defaultShape,
    icon: ButtonIcon? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    contentPadding: PaddingValues = GdsButtonDefaults.contentPadding(contentPosition),
) {
    val isFocused by interactionSource.collectIsFocusedAsState()

    val colors = setFocusStateColors(isFocused, buttonType)
    val checkIfDisabled = !(!enabled || loading)
    val shadowColor = setShadowColors(buttonType, checkIfDisabled, isFocused)
    val loadingContentDescription = stringResource(R.string.loading_content_desc)
    val rippleColour = getRippleColour(buttonType, isFocused)
    CompositionLocalProvider(
        LocalRippleConfiguration provides GdsButtonDefaults.gdsRippleConfig(rippleColour),
    ) {
        val borderModifier = if (buttonType is ButtonTypeV2.SecondaryOutlined) {
            val borderColor = if (isFocused) {
                GdsLocalColorScheme.current.focusStateContent
            } else if (!checkIfDisabled) {
                GdsLocalColorScheme.current.disabledButtonContent
            } else {
                buttonType.borderColor ?: colorScheme.secondary
            }
            Modifier.border(width = buttonType.borderWidth, color = borderColor, shape = shape)
        } else {
            Modifier
        }
        Button(
            colors = colors,
            modifier = modifier
                .then(borderModifier)
                .customBottomBorder(shadowColor, shape, GdsButtonDefaults.borderStrokeWidthDefault)
                .minimumInteractiveComponentSize()
                .heightIn(min = minimumTouchTarget)
                .semantics(mergeDescendants = true) {
                    if (loading) {
                        contentDescription = loadingContentDescription
                    }
                },
            onClick = onClick,
            shape = shape,
            enabled = checkIfDisabled,
            interactionSource = interactionSource,
            contentPadding = contentPadding,
        ) {
            Content(
                text = text,
                icon = icon,
                buttonType = buttonType,
                loading = loading,
                buttonColors = colors,
                modifier = contentModifier,
                enabled = enabled,
                contentPosition = contentPosition,
                textAlign = textAlign,
            )
        }
    }
}

@Composable
private fun setFocusStateColors(focusStateEnabled: Boolean, buttonType: ButtonTypeV2) =
    if (focusStateEnabled) GdsButtonDefaults.defaultFocusColors() else buttonType.buttonColors()

@Composable
private fun setShadowColors(
    buttonType: ButtonTypeV2,
    isEnabled: Boolean,
    isInFocus: Boolean,
): Color = when {
    buttonType is ButtonTypeV2.Secondary -> Color.Transparent
    buttonType is ButtonTypeV2.SecondaryOutlined -> Color.Transparent
    !isEnabled -> GdsLocalColorScheme.current.disabledButtonShadow
    isInFocus -> GdsLocalColorScheme.current.focusStateShadow
    buttonType is ButtonTypeV2.Primary -> GdsLocalColorScheme.current.buttonShadow
    buttonType is ButtonTypeV2.Destructive -> GdsLocalColorScheme.current.destructiveButtonShadow
    buttonType is ButtonTypeV2.Icon -> buttonType.shadowColor
    else -> Color.Transparent
}

@Suppress("LongMethod")
@Composable
private fun Content(
    text: String,
    icon: ButtonIcon?,
    buttonType: ButtonTypeV2,
    buttonColors: ButtonColors,
    loading: Boolean,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    contentPosition: Arrangement.Horizontal = Arrangement.Absolute.Center,
    textAlign: TextAlign = TextAlign.Center,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = contentPosition,
    ) {
        if (loading) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = text,
                    fontWeight = buttonType.textStyle.fontWeight,
                    style = buttonType.textStyle,
                    textAlign = textAlign,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .alpha(0f),
                )
                CircularProgressIndicator(
                    modifier = Modifier.size(
                        size = GdsButtonDefaults.spinnerDefaultSize,
                    ),
                    color = buttonColors.disabledContentColor,
                    strokeWidth = GdsButtonDefaults.spinnerDefaultStrokeWidth,
                )
            }
        } else if (icon != null) {
            GdsAnnotatedString(
                text = text,
                fontWeight = buttonType.textStyle.fontWeight ?: FontWeight.Bold,
                icon = icon.icon,
                iconContentDescription = icon.contentDescription,
                isIconTrailing = icon.position.isTrailing(),
                color = if (enabled) {
                    buttonColors.contentColor
                } else {
                    buttonColors.disabledContentColor
                },
                iconBackgroundColor = Color.Transparent,
                textAlign = textAlign,
                textStyle = buttonType.textStyle,
            )
        } else if (buttonType is ButtonTypeV2.Icon) {
            GdsAnnotatedString(
                text = text,
                fontWeight = buttonType.textStyle.fontWeight ?: FontWeight.Bold,
                icon = buttonType.icon ?: ImageVector.vectorResource(R.drawable.ic_external_site),
                iconContentDescription = buttonType.icon?.let { buttonType.contentDescription }
                    ?: stringResource(R.string.opens_in_external_browser),
                isIconTrailing = buttonType.isIconTrailing,
                color = if (enabled) {
                    buttonColors.contentColor
                } else {
                    buttonColors.disabledContentColor
                },
                iconBackgroundColor = Color.Transparent,
                textAlign = textAlign,
                textStyle = buttonType.textStyle,
            )
        } else {
            Text(
                text = text,
                fontWeight = buttonType.textStyle.fontWeight,
                style = buttonType.textStyle,
                textAlign = textAlign,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
@Deprecated(
    message = "Use GdsButton with contentPadding parameter instead. " +
        "Will be removed on 12th January 2027.",
    level = DeprecationLevel.HIDDEN,
)
fun GdsButton(
    text: String,
    buttonType: ButtonTypeV2,
    onClick: () -> Unit,
    @SuppressLint("ModifierParameter")
    modifier: Modifier = Modifier,
    contentModifier: Modifier = Modifier,
    contentPosition: Arrangement.Horizontal = Arrangement.Absolute.Center,
    enabled: Boolean = true,
    loading: Boolean = false,
    textAlign: TextAlign = TextAlign.Center,
    shape: Shape = GdsButtonDefaults.defaultShape,
    icon: ButtonIcon? = null,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    GdsButton(
        text = text,
        buttonType = buttonType,
        onClick = onClick,
        modifier = modifier,
        contentModifier = contentModifier,
        contentPosition = contentPosition,
        enabled = enabled,
        loading = loading,
        textAlign = textAlign,
        shape = shape,
        icon = icon,
        interactionSource = interactionSource,
        contentPadding = GdsButtonDefaults.contentPadding(contentPosition),
    )
}

@Composable
@Deprecated(
    message = "Use GdsButton with icon and interactionSource parameters instead. " +
        "Will be removed on 8th November 2026 (DCMAW-23114).",
    level = DeprecationLevel.HIDDEN,
)
fun GdsButton(
    text: String,
    buttonType: ButtonTypeV2,
    onClick: () -> Unit,
    @SuppressLint("ModifierParameter")
    modifier: Modifier = Modifier,
    contentModifier: Modifier = Modifier,
    contentPosition: Arrangement.Horizontal = Arrangement.Absolute.Center,
    enabled: Boolean = true,
    loading: Boolean = false,
    textAlign: TextAlign = TextAlign.Center,
    shape: Shape = GdsButtonDefaults.defaultShape,
) {
    GdsButton(
        text = text,
        buttonType = buttonType,
        onClick = onClick,
        modifier = modifier,
        contentModifier = contentModifier,
        contentPosition = contentPosition,
        enabled = enabled,
        loading = loading,
        textAlign = textAlign,
        shape = shape,
        icon = null,
    )
}

@Composable
@Deprecated(
    message = "Use GdsButton with interactionSource parameter instead. " +
        "Will be removed on 8th November 2026 (DCMAW-23114).",
    level = DeprecationLevel.HIDDEN,
)
fun GdsButton(
    text: String,
    buttonType: ButtonTypeV2,
    onClick: () -> Unit,
    icon: ButtonIcon?,
    modifier: Modifier = Modifier,
    contentModifier: Modifier = Modifier,
    contentPosition: Arrangement.Horizontal = Arrangement.Absolute.Center,
    enabled: Boolean = true,
    loading: Boolean = false,
    textAlign: TextAlign = TextAlign.Center,
    shape: Shape = GdsButtonDefaults.defaultShape,
) {
    GdsButton(
        text = text,
        buttonType = buttonType,
        onClick = onClick,
        modifier = modifier,
        contentModifier = contentModifier,
        contentPosition = contentPosition,
        enabled = enabled,
        loading = loading,
        textAlign = textAlign,
        shape = shape,
        icon = icon,
    )
}

internal enum class ButtonTypePreview {
    Primary,
    Secondary,
    SecondaryOutlined,
    Tertiary,
    Quaternary,
    Admin,
    Error,
    ErrorSecondary,
    Custom,
}

internal fun ButtonTypePreview.toButtonTypeV2(): ButtonTypeV2 = when (this) {
    ButtonTypePreview.Primary -> ButtonTypeV2.Primary()

    ButtonTypePreview.Secondary -> ButtonTypeV2.Secondary()

    ButtonTypePreview.SecondaryOutlined -> ButtonTypeV2.SecondaryOutlined()

    ButtonTypePreview.Tertiary -> ButtonTypeV2.Tertiary()

    ButtonTypePreview.Quaternary -> ButtonTypeV2.Quaternary()

    ButtonTypePreview.Admin -> ButtonTypeV2.Admin()

    ButtonTypePreview.Error -> ButtonTypeV2.Destructive()

    ButtonTypePreview.ErrorSecondary -> ButtonTypeV2.SecondaryDestructive()

    ButtonTypePreview.Custom -> ButtonTypeV2.Custom(
        contentColor = Color.Red,
        containerColor = Color.Cyan,
    )
}

@Composable
@PreviewLightDark
internal fun ButtonPreviewV2(
    @PreviewParameter(ButtonParameterPreviewProviderV2::class)
    parameters: ButtonParametersV2,
) {
    GdsTheme {
        // Display buttons in a full width container with visible background to help distinguish
        // full width from non-full width variants and light mode from dark mode variants
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(xsmallPadding),
            contentAlignment = Alignment.Center,
        ) {
            GdsButton(
                text = parameters.text,
                buttonType = parameters.buttonType.toButtonTypeV2(),
                icon = parameters.icon?.toButtonIcon(),
                modifier = parameters.modifier,
                contentPosition = parameters.contentPosition,
                textAlign = parameters.textAlign,
                contentModifier = parameters.contentModifier,
                enabled = parameters.enabled,
                loading = parameters.loading,
                onClick = {},
                shape = parameters.shape,
                contentPadding = parameters.contentPadding,
            )
        }
    }
}

@VisibleForTesting
@Composable
@ReadOnlyComposable
internal fun getRippleColour(buttonType: ButtonTypeV2, isInFocus: Boolean): Color = when {
    isInFocus -> GdsLocalColorScheme.current.focusButtonHighlighted

    buttonType is ButtonTypeV2.Primary -> GdsLocalColorScheme.current.primaryButtonHighlighted

    buttonType is ButtonTypeV2.Secondary ->
        GdsLocalColorScheme.current.secondaryTextAndSymbolButtonHighlighted

    buttonType is ButtonTypeV2.SecondaryOutlined ->
        GdsLocalColorScheme.current.secondaryTextAndSymbolButtonHighlighted

    buttonType is ButtonTypeV2.Destructive ->
        GdsLocalColorScheme.current.destructiveButtonHighlighted

    buttonType is ButtonTypeV2.SecondaryDestructive ->
        GdsLocalColorScheme.current.destructiveNativeButtonTextHighlighted

    buttonType is ButtonTypeV2.Icon -> GdsLocalColorScheme.current.primaryButtonHighlighted

    else -> LocalRippleConfiguration.current?.color ?: Color.Unspecified
}
