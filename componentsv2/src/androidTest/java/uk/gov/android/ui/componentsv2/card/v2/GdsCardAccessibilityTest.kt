package uk.gov.android.ui.componentsv2.card.v2

import androidx.activity.ComponentActivity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.platform.LocalInputModeManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import uk.gov.android.ui.accessibility.AccessibilityHelper.performAccessibilityCheck
import uk.gov.android.ui.componentsv2.button.ButtonTypeV2
import uk.gov.android.ui.componentsv2.button.GdsButton
import uk.gov.android.ui.componentsv2.button.GdsIconButton
import uk.gov.android.ui.theme.m3.GdsTheme
import uk.gov.android.ui.theme.m3.Typography
import uk.gov.android.ui.theme.smallPadding
import uk.gov.android.ui.theme.spacingDouble

/**
 * Runs the Accessibility Test Framework checks (touch target size, text contrast, labels,
 * duplicate clickable bounds, etc.) against [GdsCard] in its default and focused states.
 *
 * These are instrumentation tests and are skipped below API 34 - see
 * [performAccessibilityCheck].
 */
@RunWith(AndroidJUnit4::class)
class GdsCardAccessibilityTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun nonClickableCardPassesAccessibilityChecks() {
        composeTestRule.performAccessibilityCheck {
            GdsTheme {
                GdsCard(modifier = Modifier.padding(spacingDouble)) {
                    CardText()
                }
            }
        }
    }

    @Test
    fun nonClickableCardWithInteractiveContentPassesAccessibilityChecks() {
        composeTestRule.performAccessibilityCheck {
            GdsTheme {
                GdsCard(modifier = Modifier.padding(spacingDouble)) {
                    GdsIconButton(onClick = {})
                    CardText()
                    GdsButton(
                        text = BUTTON_TEXT,
                        buttonType = ButtonTypeV2.Primary(),
                        onClick = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(smallPadding),
                    )
                }
            }
        }
    }

    @Test
    fun clickableCardPassesAccessibilityChecks() {
        composeTestRule.performAccessibilityCheck {
            GdsTheme {
                GdsCard(onClick = {}, modifier = Modifier.padding(spacingDouble)) {
                    CardText()
                }
            }
        }
    }

    @Test
    fun clickableCardWithBorderPassesAccessibilityChecks() {
        composeTestRule.performAccessibilityCheck {
            GdsTheme {
                GdsCard(
                    onClick = {},
                    modifier = Modifier.padding(spacingDouble),
                    border = GdsCardDefaults.border(),
                ) {
                    CardText()
                }
            }
        }
    }

    @Test
    fun focusedClickableCardPassesAccessibilityChecks() {
        composeTestRule.performAccessibilityCheck {
            GdsTheme {
                FocusedCard()
            }
        }

        composeTestRule.onNodeWithTag(CARD_TAG).assertIsFocused()
    }

    @Test
    fun focusedClickableCardWithCustomFocusStylingPassesAccessibilityChecks() {
        composeTestRule.performAccessibilityCheck {
            GdsTheme {
                FocusedCard(
                    focusedColors = GdsCardDefaults.focusedColors(
                        containerColor = CUSTOM_FOCUSED_CONTAINER,
                        contentColor = Color.White,
                    ),
                    focusedBorder = BorderStroke(4.dp, CUSTOM_FOCUSED_BORDER),
                )
            }
        }

        composeTestRule.onNodeWithTag(CARD_TAG).assertIsFocused()
    }

    /**
     * A clickable card given keyboard focus. Clickable components only take focus outside touch
     * mode, so the input mode is switched to keyboard before focus is requested.
     */
    @Composable
    private fun FocusedCard(
        focusedColors: CardColors = GdsCardDefaults.focusedColors(),
        focusedBorder: BorderStroke? = null,
    ) {
        val focusRequester = remember { FocusRequester() }
        val inputModeManager = LocalInputModeManager.current
        GdsCard(
            onClick = {},
            modifier = Modifier
                .padding(spacingDouble)
                .testTag(CARD_TAG)
                .focusRequester(focusRequester),
            focusedColors = focusedColors,
            focusedBorder = focusedBorder,
        ) {
            CardText()
        }
        LaunchedEffect(Unit) {
            // The switch out of touch mode is asynchronous - focus is refused until it completes
            inputModeManager.requestInputMode(InputMode.Keyboard)
            snapshotFlow { inputModeManager.inputMode }.first { it == InputMode.Keyboard }
            focusRequester.requestFocus()
        }
    }

    @Composable
    private fun CardText() {
        Column(modifier = Modifier.padding(smallPadding)) {
            Text(text = CAPTION_TEXT, style = Typography.bodySmall)
            Text(text = TITLE_TEXT, style = Typography.headlineMedium)
            Text(text = BODY_TEXT, style = Typography.bodyLarge)
        }
    }

    companion object {
        private const val CAPTION_TEXT = "Caption"
        private const val TITLE_TEXT = "Title"
        private const val BODY_TEXT = "Body"
        private const val BUTTON_TEXT = "Continue"
        private const val CARD_TAG = "card"
        private val CUSTOM_FOCUSED_CONTAINER = Color(0xFF003078)
        private val CUSTOM_FOCUSED_BORDER = Color(0xFFFFDD00)
    }
}
