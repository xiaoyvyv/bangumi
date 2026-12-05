package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.darkColorScheme
import top.yukonga.miuix.kmp.theme.lightColorScheme

/**
 * 公共组件使用的视觉风格。
 */
@Immutable
enum class UiStyle {
    MATERIAL,
    MIUIX,
}

/**
 * 当前组件实现使用的界面风格。
 */
val LocalUiStyle = staticCompositionLocalOf { UiStyle.MATERIAL }

/**
 * 为子组件提供界面风格。
 *
 * @param style 需要使用的界面风格。
 * @param darkTheme 是否使用深色配色。
 * @param content 使用该风格的界面内容。
 */
@Composable
fun ProvideUiStyle(
    style: UiStyle,
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val currentContent by rememberUpdatedState(content)
    val movableContent = remember { movableContentOf { currentContent() } }
    CompositionLocalProvider(LocalUiStyle provides style) {
        if (style == UiStyle.MIUIX) {
            val indication = LocalIndication.current
            MiuixTheme(colors = if (darkTheme) darkColorScheme() else lightColorScheme()) {
                val colors = MiuixTheme.colorScheme
                val textStyles = MiuixTheme.textStyles
                val materialColors = MaterialTheme.colorScheme.copy(
                    primary = colors.primary,
                    onPrimary = colors.onPrimary,
                    primaryContainer = colors.primaryContainer,
                    onPrimaryContainer = colors.onPrimaryContainer,
                    secondary = colors.secondary,
                    onSecondary = colors.onSecondary,
                    secondaryContainer = colors.secondaryContainer,
                    onSecondaryContainer = colors.onSecondaryContainer,
                    tertiaryContainer = colors.tertiaryContainer,
                    onTertiaryContainer = colors.onTertiaryContainer,
                    background = colors.background,
                    onBackground = colors.onBackground,
                    surface = colors.surface,
                    onSurface = colors.onSurface,
                    surfaceTint = colors.primary,
                    surfaceVariant = colors.surfaceVariant,
                    onSurfaceVariant = colors.onSurfaceVariantSummary,
                    error = colors.error,
                    onError = colors.onError,
                    errorContainer = colors.errorContainer,
                    onErrorContainer = colors.onErrorContainer,
                    outline = colors.outline,
                    outlineVariant = colors.dividerLine,
                    surfaceContainer = colors.surfaceContainer,
                    surfaceContainerHigh = colors.surfaceContainerHigh,
                    surfaceContainerHighest = colors.surfaceContainerHighest,
                )
                val typography = MaterialTheme.typography.copy(
                    headlineLarge = textStyles.headline1,
                    headlineMedium = textStyles.headline2,
                    titleLarge = textStyles.title1,
                    titleMedium = textStyles.title2,
                    titleSmall = textStyles.title3,
                    bodyLarge = textStyles.main,
                    bodyMedium = textStyles.body1,
                    bodySmall = textStyles.body2,
                    labelLarge = textStyles.button,
                    labelMedium = textStyles.footnote1,
                    labelSmall = textStyles.footnote2,
                )
                val shapes = MaterialTheme.shapes.copy(
                    extraSmall = RoundedCornerShape(8.dp),
                    small = RoundedCornerShape(12.dp),
                    medium = RoundedCornerShape(16.dp),
                    large = RoundedCornerShape(20.dp),
                    extraLarge = RoundedCornerShape(28.dp),
                )
                MaterialTheme(
                    colorScheme = materialColors,
                    shapes = shapes,
                    typography = typography,
                ) {
                    CompositionLocalProvider(
                        LocalContentColor provides colors.onSurface,
                        LocalMiuixContentColor provides colors.onSurface,
                        LocalIndication provides indication,
                    ) {
                        movableContent()
                    }
                }
            }
        } else {
            movableContent()
        }
    }
}
