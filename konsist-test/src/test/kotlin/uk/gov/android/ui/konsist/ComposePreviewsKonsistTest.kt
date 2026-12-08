package uk.gov.android.ui.konsist

import org.junit.Ignore
import org.junit.Test
import uk.gov.android.ui.konsist.assertions.composablePreviewsAreNotVisible
import uk.gov.android.ui.konsist.assertions.previewsHaveDarkAndLightMode
import uk.gov.android.ui.konsist.scopes.defaultScope

class ComposePreviewsKonsistTest {

    @Test
    fun `Compose previews are not part of public API`() = defaultScope
        .composablePreviewsAreNotVisible()

    @Test
    @Ignore("There are previews which don't check both Light / Dark modes")
    fun `Compose previews have both light and dark versions`() = defaultScope
        .previewsHaveDarkAndLightMode(
        "PreviewLightDark",
        "LightDarkBothLocalesPreviews",
    )
}
