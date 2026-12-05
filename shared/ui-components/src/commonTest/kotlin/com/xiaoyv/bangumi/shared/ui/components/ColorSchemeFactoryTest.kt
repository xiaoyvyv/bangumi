package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals

class ColorSchemeFactoryTest {
    @Test
    fun defaultFactoriesMatchMaterial() {
        assertEquals(
            allColors(androidx.compose.material3.lightColorScheme()),
            allColors(lightColorScheme()),
        )
        assertEquals(
            allColors(androidx.compose.material3.darkColorScheme()),
            allColors(darkColorScheme()),
        )
    }

    @Test
    fun customValuesAndDependentTintMatchMaterial() {
        val primary = Color.Red
        val secondary = Color.Green
        val container = Color.Blue
        assertEquals(
            allColors(androidx.compose.material3.lightColorScheme(
                primary = primary,
                secondary = secondary,
                surfaceContainer = container,
            )),
            allColors(lightColorScheme(
                primary = primary,
                secondary = secondary,
                surfaceContainer = container,
            )),
        )
        assertEquals(
            allColors(androidx.compose.material3.darkColorScheme(
                primary = primary,
                secondary = secondary,
                surfaceContainer = container,
            )),
            allColors(darkColorScheme(
                primary = primary,
                secondary = secondary,
                surfaceContainer = container,
            )),
        )
    }

    private fun allColors(scheme: ColorScheme): List<Color> = listOf(
        scheme.primary,
        scheme.onPrimary,
        scheme.primaryContainer,
        scheme.onPrimaryContainer,
        scheme.inversePrimary,
        scheme.secondary,
        scheme.onSecondary,
        scheme.secondaryContainer,
        scheme.onSecondaryContainer,
        scheme.tertiary,
        scheme.onTertiary,
        scheme.tertiaryContainer,
        scheme.onTertiaryContainer,
        scheme.background,
        scheme.onBackground,
        scheme.surface,
        scheme.onSurface,
        scheme.surfaceVariant,
        scheme.onSurfaceVariant,
        scheme.surfaceTint,
        scheme.inverseSurface,
        scheme.inverseOnSurface,
        scheme.error,
        scheme.onError,
        scheme.errorContainer,
        scheme.onErrorContainer,
        scheme.outline,
        scheme.outlineVariant,
        scheme.scrim,
        scheme.surfaceBright,
        scheme.surfaceContainer,
        scheme.surfaceContainerHigh,
        scheme.surfaceContainerHighest,
        scheme.surfaceContainerLow,
        scheme.surfaceContainerLowest,
        scheme.surfaceDim,
        scheme.primaryFixed,
        scheme.primaryFixedDim,
        scheme.onPrimaryFixed,
        scheme.onPrimaryFixedVariant,
        scheme.secondaryFixed,
        scheme.secondaryFixedDim,
        scheme.onSecondaryFixed,
        scheme.onSecondaryFixedVariant,
        scheme.tertiaryFixed,
        scheme.tertiaryFixedDim,
        scheme.onTertiaryFixed,
        scheme.onTertiaryFixedVariant,
    )
}
