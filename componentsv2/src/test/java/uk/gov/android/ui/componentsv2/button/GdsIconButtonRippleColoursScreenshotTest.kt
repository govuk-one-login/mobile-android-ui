package uk.gov.android.ui.componentsv2.button

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.android.resources.NightMode
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import uk.gov.android.ui.componentsv2.BaseScreenshotTest
import uk.gov.android.ui.theme.swatch.Swatch
import uk.gov.android.ui.theme.swatch.SwatchColor

@RunWith(Parameterized::class)
internal class GdsIconButtonRippleColoursScreenshotTest(private val param: Param) :
    BaseScreenshotTest(param.nightMode) {
    override val generateComposeLayout: @Composable () -> Unit = {
        Column {
            val lightDarkText = when (param.nightMode) {
                NightMode.NOTNIGHT -> "light"
                NightMode.NIGHT -> "dark"
            }
            Swatch(
                data = SwatchColor(
                    backgroundColor = getIconButtonRippleColor(
                        isInFocus = false,
                    ),
                    label = "Icon button ripple / $lightDarkText",
                ),
            )

            Swatch(
                data = SwatchColor(
                    backgroundColor = getIconButtonRippleColor(
                        isInFocus = true,
                    ),
                    label = "Icon button ripple / $lightDarkText / in focus",
                ),
            )
        }
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun values(): List<Param> = listOf(NightMode.NIGHT, NightMode.NOTNIGHT).map {
            Param(it)
        }

        internal data class Param(val nightMode: NightMode) {
            override fun toString(): String = nightMode.shortDisplayValue
        }
    }
}
