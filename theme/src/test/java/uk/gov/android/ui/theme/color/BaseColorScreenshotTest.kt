package uk.gov.android.ui.theme.color

import androidx.compose.runtime.Composable
import com.android.resources.NightMode
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import uk.gov.android.ui.theme.swatch.Swatch
import uk.gov.android.ui.theme.swatch.SwatchColor
import uk.gov.android.ui.theme.utils.BaseScreenshotTest

@RunWith(Parameterized::class)
internal class BaseColorScreenshotTest(private val param: Param) :
    BaseScreenshotTest(param.nightMode) {

    override val generateComposeLayout: @Composable () -> Unit = {
        Swatch(
            data = param.swatchColor,
        )
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{0}")
        fun values(): List<Param> = baseColorParams()

        private fun baseColorParams(): List<Param> = colorProperties(BaseColors)
            .map { swatch -> Param(swatch, NightMode.NOTNIGHT) }
    }

    internal data class Param(val swatchColor: SwatchColor, val nightMode: NightMode) {
        override fun toString(): String = swatchColor.label
    }
}
