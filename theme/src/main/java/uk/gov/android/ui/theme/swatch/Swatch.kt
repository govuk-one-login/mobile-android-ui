package uk.gov.android.ui.theme.swatch

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import kotlin.math.roundToInt
import uk.gov.android.ui.theme.color.BaseColors
import uk.gov.android.ui.theme.ext.fallbackTo
import uk.gov.android.ui.theme.ext.isDark
import uk.gov.android.ui.theme.ext.toHexString
import uk.gov.android.ui.theme.m3.GdsTheme
import uk.gov.android.ui.theme.spacingDouble
import uk.gov.android.ui.theme.swatchSize

internal const val LABEL_TEST_TAG = "Label"
internal const val HEX_TEST_TAG = "ColorHex"
internal const val ALPHA_TEST_TAG = "ColorAlpha"
internal const val ASPECT_RATIO = 1.6f
private const val OPAQUE_ALPHA = 1f
private const val PERCENT = 100

@Composable
fun Swatch(modifier: Modifier = Modifier, data: SwatchColor) {
    with(data) {
        val textColor = color.fallbackTo(backgroundColor.textColor())
        Column(
            modifier = modifier.then(
                Modifier
                    .background(backgroundColor)
                    .width(swatchSize)
                    .heightIn(min = swatchSize / ASPECT_RATIO)
                    .padding(spacingDouble),

            ),
        ) {
            Text(
                modifier = Modifier.testTag(LABEL_TEST_TAG),
                text = label,
                color = textColor,
            )
            Text(
                modifier = Modifier.testTag(HEX_TEST_TAG),
                text = backgroundColor.toHexString(),
                color = textColor,
            )
            if (backgroundColor.alpha < OPAQUE_ALPHA) {
                Text(
                    modifier = Modifier.testTag(ALPHA_TEST_TAG),
                    text = "${(backgroundColor.alpha * PERCENT).roundToInt()}% opacity",
                    color = textColor,
                )
            }
        }
    }
}

@Composable
private fun Color.textColor() = if (this == BaseColors.Undefined) {
    Color.White
} else {
    MaterialTheme.colorScheme.contentColorFor(this).fallbackTo(toBlackOrWhite())
}

private fun Color.toBlackOrWhite() = if (isDark()) Color.White else Color.Black

@Preview(uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
internal fun SwatchPreview() {
    GdsTheme {
        Swatch(
            modifier = Modifier.padding(spacingDouble),
            data = SwatchColor(
                MaterialTheme.colorScheme.primary,
                "Primary",
            ),
        )
    }
}
