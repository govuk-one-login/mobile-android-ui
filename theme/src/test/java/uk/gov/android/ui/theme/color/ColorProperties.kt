package uk.gov.android.ui.theme.color

import androidx.compose.ui.graphics.Color
import kotlin.reflect.full.declaredMemberProperties
import uk.gov.android.ui.theme.swatch.SwatchColor

/**
 * Read all [Color] properties and convert to [SwatchColor]
 */
internal fun colorProperties(instance: Any): List<SwatchColor> =
    instance::class.declaredMemberProperties
        .filter {
            it.returnType.classifier == Color::class
        }
        .map {
            SwatchColor(
                label = it.name,
                backgroundColor = (it.getter.call(instance) as Color),
            )
        }
        .sortedBy { it.label }
