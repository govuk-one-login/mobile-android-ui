package uk.gov.android.ui.componentsv2.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.res.stringResource

/**
 * Visible text shown by a GDS component.
 *
 * The constructor is private so callers can't pass a raw [String] by accident. Use [resource] for
 * localised text, or [verbatim] when the string is already resolved (e.g. server or user data).
 */
@JvmInline
value class GdsText private constructor(internal val value: String) {
    companion object {
        /** Text that has already been resolved and must be displayed exactly as given. */
        fun verbatim(value: String): GdsText = GdsText(value)

        /** Localised text from a string resource. */
        @Composable
        @ReadOnlyComposable
        fun resource(@StringRes id: Int): GdsText = GdsText(stringResource(id))

        /** Localised text from a formatted string resource. */
        @Composable
        @ReadOnlyComposable
        fun resource(@StringRes id: Int, vararg formatArgs: Any): GdsText =
            GdsText(stringResource(id, *formatArgs))
    }
}

/**
 * Accessibility (TalkBack) description for a GDS component.
 *
 * A separate type from [GdsText] so the visible text and its content description can't be swapped.
 */
@JvmInline
value class GdsContentDescription private constructor(internal val value: String) {
    companion object {
        /** A content description that has already been resolved. */
        fun verbatim(value: String): GdsContentDescription = GdsContentDescription(value)

        /** A localised content description from a string resource. */
        @Composable
        fun resource(@StringRes id: Int): GdsContentDescription =
            GdsContentDescription(stringResource(id))

        /** A localised content description from a formatted string resource. */
        @Composable
        fun resource(@StringRes id: Int, vararg formatArgs: Any): GdsContentDescription =
            GdsContentDescription(stringResource(id, *formatArgs))
    }
}
