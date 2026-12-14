package uk.gov.android.ui.theme

import com.android.resources.NightMode

fun NightMode.displayText(): String = when (this) {
    NightMode.NOTNIGHT -> "Light"
    NightMode.NIGHT -> "Dark"
}
