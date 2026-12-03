package uk.gov.android.ui.componentsv2.heading.v2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import uk.gov.android.ui.componentsv2.heading.GdsHeadingAlignment
import uk.gov.android.ui.componentsv2.heading.GdsHeadingStyle
import uk.gov.android.ui.componentsv2.heading.HeadingParameterPreviewProvider
import uk.gov.android.ui.componentsv2.model.GdsContentDescription
import uk.gov.android.ui.componentsv2.model.GdsText
import uk.gov.android.ui.theme.m3.ExtraTypography
import uk.gov.android.ui.theme.m3.GdsTheme
import uk.gov.android.ui.theme.m3.Typography
import uk.gov.android.ui.theme.m3.toMappedColors
import uk.gov.android.ui.theme.meta.ExcludeFromJacocoGeneratedReport

/**
 * GDS Heading (v2)
 *
 * Uses tiny types instead of raw [String]s, so the visible text and its content description
 * can't be swapped, and hardcoded strings stand out as an explicit [GdsText.verbatim] call.
 *
 * @param text The visible heading text to be displayed. Default content description is the same as this text.
 * @param modifier Modifier to be applied to the heading layout.
 * @param customContentDescription Content description for accessibility (TalkBack) in case this needs to be different from the visible text.
 *    If provided, it will override the default content description derived from [text].
 * @param style The visual style of the heading (e.g., large title, section heading).
 * @param textAlign How the text should be aligned within its container.
 * @param textColour The color of the text. Defaults to the theme's `onBackground`.
 * @param textFontWeight Font weight override for the heading text (optional).
 */
@Composable
@Suppress("LongParameterList")
fun GdsHeading(
    text: GdsText,
    modifier: Modifier = Modifier,
    customContentDescription: GdsContentDescription? = null,
    style: GdsHeadingStyle = GdsHeadingStyle.LargeTitle,
    textAlign: GdsHeadingAlignment = GdsHeadingAlignment.CenterAligned,
    textColour: Color = MaterialTheme.colorScheme.onBackground,
    textFontWeight: FontWeight? = null,
) {
    val typography = when (style) {
        GdsHeadingStyle.LargeTitle -> Typography.displaySmall
        GdsHeadingStyle.Title1 -> Typography.headlineLarge
        GdsHeadingStyle.Title2 -> Typography.headlineMedium
        GdsHeadingStyle.Title3 -> Typography.headlineSmall
        GdsHeadingStyle.Body -> ExtraTypography.bodyLargeBold
        is GdsHeadingStyle.Custom -> style.customStyle
    }

    val fontWeight = when (style) {
        GdsHeadingStyle.Body -> FontWeight.Bold
        else -> textFontWeight
    }

    val alignment = when (textAlign) {
        GdsHeadingAlignment.CenterAligned -> TextAlign.Center
        GdsHeadingAlignment.LeftAligned -> TextAlign.Start
        GdsHeadingAlignment.RightAligned -> TextAlign.End
    }

    Text(
        text = text.value,
        color = textColour,
        style = typography,
        fontWeight = fontWeight,
        modifier = modifier
            .fillMaxWidth()
            .semantics {
                contentDescription = customContentDescription?.value ?: text.value
                heading()
            },
        textAlign = alignment,
    )
}

@ExcludeFromJacocoGeneratedReport
@PreviewLightDark
@Preview(showBackground = true)
@Composable
internal fun PreviewTitleV2() {
    val parameters = HeadingParameterPreviewProvider().values.toList()
    GdsTheme {
        Column(
            Modifier.background(MaterialTheme.colorScheme.background),
        ) {
            parameters.forEach {
                GdsHeading(
                    text = GdsText.verbatim(it.text),
                    customContentDescription = it.customContentDescription
                        ?.let(GdsContentDescription::verbatim),
                    style = it.style,
                    textFontWeight = it.fontWeight,
                    textAlign = it.textAlign,
                    textColour = it.textColour.colors.toMappedColors(),
                )
            }
        }
    }
}
