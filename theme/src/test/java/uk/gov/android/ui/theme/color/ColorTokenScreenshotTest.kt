package uk.gov.android.ui.theme.color

import androidx.compose.runtime.Composable
import com.android.resources.NightMode
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import uk.gov.android.ui.theme.swatch.Swatch
import uk.gov.android.ui.theme.swatch.SwatchColor
import uk.gov.android.ui.theme.utils.BaseScreenshotTest

@RunWith(Parameterized::class)
internal class ColorTokenScreenshotTest(private val param: Param) :
    BaseScreenshotTest(param.nightMode) {

    override val generateComposeLayout: @Composable () -> Unit = {
        Swatch(
            data = param.swatchColor,
        )
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun values(): List<Param> = tokenParams(LightTokens, NightMode.NOTNIGHT) +
            tokenParams(DarkTokens, NightMode.NIGHT)

        private fun tokenParams(container: Any, nightMode: NightMode): List<Param> =
            container::class.nestedClasses
                .mapNotNull { it.objectInstance }
                .flatMap { group ->
                    colorProperties(group).map { (color, label) ->
                        Param(
                            swatchColor = SwatchColor(
                                backgroundColor = color,
                                label = (if (nightMode == NightMode.NIGHT) "Dark" else "Light") +
                                    ".${group::class.simpleName}" +
                                    ".$label",
                            ),
                            nightMode = nightMode,
                        )
                    }
                }
                .sortedBy { it.swatchColor.label }
    }

    internal data class Param(val swatchColor: SwatchColor, val nightMode: NightMode) {
        override fun toString(): String = swatchColor.label
    }
}
