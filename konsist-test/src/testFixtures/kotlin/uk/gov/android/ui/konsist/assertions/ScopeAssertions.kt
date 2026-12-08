package uk.gov.android.ui.konsist.assertions

import com.lemonappdev.konsist.api.container.KoScope
import com.lemonappdev.konsist.api.ext.list.withAnnotationOf
import com.lemonappdev.konsist.api.provider.KoAnnotationProvider
import com.lemonappdev.konsist.api.verify.assertEmpty
import com.lemonappdev.konsist.api.verify.assertTrue
import uk.gov.android.ui.konsist.filters.hasCustomLightDarkPreviewAnnotations
import uk.gov.android.ui.konsist.scopes.classesWithinPackage
import uk.gov.android.ui.konsist.scopes.onComposablePreviewAnnotations
import java.util.Collections.singleton
import kotlin.collections.plus
import kotlin.reflect.KClass

/**
 * Verifies that there's no [annotations] attached to classes within packages matched by the
 * [packageRegex].
 *
 * @param annotations The [Collection] of annotation classes that shouldn't be on the
 * [filter]ed results.
 * @param additionalMessage The additional message for the assertion, such as the reason
 * for enforcing the `konsist` rule. Defaults to `null`, meaning that there's no additional
 * message.
 * @param testName The name of the test for `kotest` purposes. Defaults to `null`, meaning
 * that test names are automatically generated from the test function's context.
 * @param packageRegex The [Regex] package filter containing the interested classes.
 *
 * @see assertEmpty
 * @sample classesDoNotUseProvidedAnnotations
 */
fun KoScope.classesDoNotUseProvidedAnnotations(
    packageRegex: Regex,
    annotations: Collection<KClass<*>>,
    additionalMessage: String? = null,
    testName: String? = null,
) = doesNotUseProvidedAnnotations(
    annotations = annotations,
    additionalMessage = additionalMessage,
    testName = testName,
) { classesWithinPackage(packageRegex) }

/**
 * Verifies that all Jetpack Compose `Preview` functions are invisible to consumers of the
 * library.
 *
 * @see onComposablePreviewAnnotations
 * @see areNotVisible
 */
fun KoScope.composablePreviewsAreNotVisible() = onComposablePreviewAnnotations()
    .areNotVisible(
        additionalMessage =
            """
            Compose preview functions shouldn't be considered part of the public-facing API
            within a given module, as they aren't useful to consuming projects. 
            """.trimIndent(),
        testName = "Composable previews aren't visible",
    )

/**
 * Verifies that there's no [annotations] attached on the return value of [filter].
 *
 * @param annotations The [Collection] of annotation classes that shouldn't be on the
 * [filter]ed results.
 * @param additionalMessage The additional message for the assertion, such as the reason
 * for enforcing the `konsist` rule. Defaults to `null`, meaning that there's no additional
 * message.
 * @param testName The name of the test for `kotest` purposes. Defaults to `null`, meaning
 * that test names are automatically generated from the test function's context.
 * @param filter Converts the current [KoScope] instance into a List of annotatable
 * objects.
 *
 * @see assertEmpty
 * @sample classesDoNotUseProvidedAnnotations
 */
fun KoScope.doesNotUseProvidedAnnotations(
    annotations: Collection<KClass<*>>,
    additionalMessage: String? = null,
    testName: String? = null,
    filter: KoScope.() -> List<KoAnnotationProvider>,
) = filter(this)
    .withAnnotationOf(annotations)
    .assertEmpty(
        testName = testName,
        additionalMessage = additionalMessage,
    )

/**
 * Verifies that all Jetpack Compose `Preview` functions contain both a dark and light mode
 * preview.
 *
 * Initially checks [previewAnnotationNames] for associated previews that provide this
 * information. Otherwise, `konsist` checks the `uiMode` property for `UI_MODE_NIGHT_YES`.
 *
 * @param previewAnnotationNames The custom annotations handling dark/light mode that the code
 * base uses. Defaults to `["PreviewLightDark"]` from the android tooling dependency's
 * `MultiPreviews` file.
 * @see hasCustomLightDarkPreviewAnnotations
 */
fun KoScope.previewsHaveDarkAndLightMode(
    previewAnnotationNames: Iterable<String> = listOf(
        "PreviewLightDark",
    ),
) = onComposablePreviewAnnotations()
    .assertTrue(
        additionalMessage =
            """
                Compose preview functions should contain variants that visualise differences
                between dark and light UI modes.
            """.trimIndent(),
        testName = "Composable previews have dark/light mode variants",
    ) { function ->
        previewAnnotationNames
            .map(function::hasAnnotationWithName)
            .fold(false, Boolean::or) ||
            function.hasCustomLightDarkPreviewAnnotations()
    }

/**
 * Verifies that all Jetpack Compose `Preview` functions contain both a dark and light mode
 * preview.
 *
 * Initially checks [previewAnnotationNames] for associated previews that provide this
 * information. Otherwise, `konsist` checks the `uiMode` property for `UI_MODE_NIGHT_YES`.
 *
 * @param previewAnnotationNames The custom annotations handling dark/light mode that the code
 * base uses.
 * @see hasCustomLightDarkPreviewAnnotations
 */
fun KoScope.previewsHaveDarkAndLightMode(previewAnnotationName: String, vararg previewAnnotationNames: String) =
    previewsHaveDarkAndLightMode(
        singleton(previewAnnotationName) + previewAnnotationNames.toList(),
    )
