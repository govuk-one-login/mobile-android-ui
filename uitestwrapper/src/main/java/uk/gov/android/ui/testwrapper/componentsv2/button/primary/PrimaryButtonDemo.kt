package uk.gov.android.ui.testwrapper.componentsv2.button.primary

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay
import uk.gov.android.ui.componentsv2.R
import uk.gov.android.ui.componentsv2.button.ButtonIcon
import uk.gov.android.ui.componentsv2.button.ButtonTypeV2
import uk.gov.android.ui.componentsv2.button.ExternalDestination
import uk.gov.android.ui.componentsv2.button.GdsButton
import uk.gov.android.ui.componentsv2.button.GdsButtonDefaults
import uk.gov.android.ui.theme.smallPadding

private const val BUTTON_LOADING_DURATION = 2000L // Milliseconds

@Suppress("LongMethod")
@Composable
fun PrimaryButtonDemo(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(smallPadding),
        verticalArrangement = Arrangement.spacedBy(smallPadding),
    ) {
        var areButtonsLoading by remember { mutableStateOf(false) }

        LaunchedEffect(areButtonsLoading) {
            if (areButtonsLoading) {
                delay(BUTTON_LOADING_DURATION.milliseconds)
                areButtonsLoading = false
            }
        }

        // Primary Button
        GdsButton(
            text = "Primary button",
            buttonType = ButtonTypeV2.Primary(),
            onClick = { },
            enabled = true,
            loading = areButtonsLoading,
            modifier = Modifier.fillMaxWidth(),
        )

        // Primary Button with Icon
        GdsButton(
            text = "With icon",
            icon = ButtonIcon.opensExternalDestination(ExternalDestination.WebBrowser),
            buttonType = ButtonTypeV2.Primary(),
            onClick = { },
            enabled = true,
            loading = areButtonsLoading,
            modifier = Modifier.fillMaxWidth(),
        )

        // Primary in Destructive style
        GdsButton(
            text = "Destructive style",
            buttonType = ButtonTypeV2.Destructive(),
            onClick = { },
            enabled = true,
            loading = areButtonsLoading,
            modifier = Modifier.fillMaxWidth(),
        )

        // Loading button
        GdsButton(
            text = "Show loading",
            buttonType = ButtonTypeV2.Primary(),
            onClick = { areButtonsLoading = true },
            enabled = true,
            loading = areButtonsLoading,
            modifier = Modifier.fillMaxWidth(),
        )

        // Disabled Primary button with Icon
        GdsButton(
            text = "Disabled with icon",
            icon = ButtonIcon.opensExternalDestination(ExternalDestination.WebBrowser),
            buttonType = ButtonTypeV2.Primary(),
            onClick = { },
            enabled = false,
            modifier = Modifier.fillMaxWidth(),
        )

        // Primary Button with  Icon PlayStore
        GdsButton(
            text = stringResource(R.string.go_to_play_store),
            icon = ButtonIcon.opensExternalDestination(
                ExternalDestination.PlayStore,
            ),
            buttonType = ButtonTypeV2.Primary(),
            onClick = { },
            enabled = true,
            modifier = Modifier.fillMaxWidth(),
        )

        ContentPaddingExamples()
    }
}

@Composable
private fun ContentPaddingExamples() {
    // Primary Button with no content padding (wraps content tightly)
    GdsButton(
        text = "No content padding",
        buttonType = ButtonTypeV2.Primary(),
        onClick = {},
        contentPadding = PaddingValues(0.dp),
    )

    // Primary Button overriding individual sides: left 10, top 4, right 6, bottom 8 (LTR)
    GdsButton(
        text = "Custom content padding",
        buttonType = ButtonTypeV2.Primary(),
        onClick = {},
        contentPadding = GdsButtonDefaults.contentPadding(
            start = 10.dp,
            top = 4.dp,
            end = 6.dp,
            bottom = 8.dp,
        ),
    )
}
