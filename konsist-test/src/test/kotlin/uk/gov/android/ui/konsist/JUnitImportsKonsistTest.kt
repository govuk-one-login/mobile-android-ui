package uk.gov.android.ui.konsist

import com.lemonappdev.konsist.api.verify.assertTrue
import org.junit.Test
import uk.gov.android.ui.konsist.filters.doesNotImportJUnit5
import uk.gov.android.ui.konsist.filters.withTestSourceSet
import uk.gov.android.ui.konsist.scopes.defaultScope

class JUnitImportsKonsistTest {
    @Test
    fun `Doesn't use JUnit 5 for testing`(
    ) = defaultScope.files.withTestSourceSet().assertTrue { it.doesNotImportJUnit5() }
}
