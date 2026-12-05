package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.darkColorScheme as materialDarkColorScheme
import androidx.compose.material3.lightColorScheme as materialLightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * 默认亮色配置，用于保留 Material 颜色工厂的默认参数。
 */
private val lightColorSchemeDefaults = materialLightColorScheme()

/**
 * 默认深色配置，用于保留 Material 颜色工厂的默认参数。
 */
private val darkColorSchemeDefaults = materialDarkColorScheme()

/**
 * 创建 Material 主题使用的亮色颜色配置。
 *
 * @param primary 主要颜色。
 * @param onPrimary 主要颜色上的内容色。
 * @param primaryContainer 主要容器颜色。
 * @param onPrimaryContainer 主要容器上的内容色。
 * @param inversePrimary 反转主题的主要颜色。
 * @param secondary 次要颜色。
 * @param onSecondary 次要颜色上的内容色。
 * @param secondaryContainer 次要容器颜色。
 * @param onSecondaryContainer 次要容器上的内容色。
 * @param tertiary 第三强调色。
 * @param onTertiary 第三强调色上的内容色。
 * @param tertiaryContainer 第三强调容器颜色。
 * @param onTertiaryContainer 第三强调容器上的内容色。
 * @param background 背景颜色。
 * @param onBackground 背景上的内容色。
 * @param surface 表面颜色。
 * @param onSurface 表面上的内容色。
 * @param surfaceVariant 表面变体颜色。
 * @param onSurfaceVariant 表面变体上的内容色。
 * @param surfaceTint 表面色调颜色。
 * @param inverseSurface 反转表面颜色。
 * @param inverseOnSurface 反转表面上的内容色。
 * @param error 错误颜色。
 * @param onError 错误颜色上的内容色。
 * @param errorContainer 错误容器颜色。
 * @param onErrorContainer 错误容器上的内容色。
 * @param outline 轮廓颜色。
 * @param outlineVariant 轮廓变体颜色。
 * @param scrim 遮罩颜色。
 * @param surfaceBright 明亮表面颜色。
 * @param surfaceContainer 表面容器颜色。
 * @param surfaceContainerHigh 高层级表面容器颜色。
 * @param surfaceContainerHighest 最高层级表面容器颜色。
 * @param surfaceContainerLow 低层级表面容器颜色。
 * @param surfaceContainerLowest 最低层级表面容器颜色。
 * @param surfaceDim 暗表面颜色。
 * @param primaryFixed 固定主要颜色。
 * @param primaryFixedDim 固定主要暗色。
 * @param onPrimaryFixed 固定主要颜色上的内容色。
 * @param onPrimaryFixedVariant 固定主要颜色上的次级内容色。
 * @param secondaryFixed 固定次要颜色。
 * @param secondaryFixedDim 固定次要暗色。
 * @param onSecondaryFixed 固定次要颜色上的内容色。
 * @param onSecondaryFixedVariant 固定次要颜色上的次级内容色。
 * @param tertiaryFixed 固定第三强调色。
 * @param tertiaryFixedDim 固定第三强调暗色。
 * @param onTertiaryFixed 固定第三强调色上的内容色。
 * @param onTertiaryFixedVariant 固定第三强调色上的次级内容色。
 * @return 主题颜色配置。
 */
fun lightColorScheme(
    primary: Color = lightColorSchemeDefaults.primary,
    onPrimary: Color = lightColorSchemeDefaults.onPrimary,
    primaryContainer: Color = lightColorSchemeDefaults.primaryContainer,
    onPrimaryContainer: Color = lightColorSchemeDefaults.onPrimaryContainer,
    inversePrimary: Color = lightColorSchemeDefaults.inversePrimary,
    secondary: Color = lightColorSchemeDefaults.secondary,
    onSecondary: Color = lightColorSchemeDefaults.onSecondary,
    secondaryContainer: Color = lightColorSchemeDefaults.secondaryContainer,
    onSecondaryContainer: Color = lightColorSchemeDefaults.onSecondaryContainer,
    tertiary: Color = lightColorSchemeDefaults.tertiary,
    onTertiary: Color = lightColorSchemeDefaults.onTertiary,
    tertiaryContainer: Color = lightColorSchemeDefaults.tertiaryContainer,
    onTertiaryContainer: Color = lightColorSchemeDefaults.onTertiaryContainer,
    background: Color = lightColorSchemeDefaults.background,
    onBackground: Color = lightColorSchemeDefaults.onBackground,
    surface: Color = lightColorSchemeDefaults.surface,
    onSurface: Color = lightColorSchemeDefaults.onSurface,
    surfaceVariant: Color = lightColorSchemeDefaults.surfaceVariant,
    onSurfaceVariant: Color = lightColorSchemeDefaults.onSurfaceVariant,
    surfaceTint: Color = primary,
    inverseSurface: Color = lightColorSchemeDefaults.inverseSurface,
    inverseOnSurface: Color = lightColorSchemeDefaults.inverseOnSurface,
    error: Color = lightColorSchemeDefaults.error,
    onError: Color = lightColorSchemeDefaults.onError,
    errorContainer: Color = lightColorSchemeDefaults.errorContainer,
    onErrorContainer: Color = lightColorSchemeDefaults.onErrorContainer,
    outline: Color = lightColorSchemeDefaults.outline,
    outlineVariant: Color = lightColorSchemeDefaults.outlineVariant,
    scrim: Color = lightColorSchemeDefaults.scrim,
    surfaceBright: Color = lightColorSchemeDefaults.surfaceBright,
    surfaceContainer: Color = lightColorSchemeDefaults.surfaceContainer,
    surfaceContainerHigh: Color = lightColorSchemeDefaults.surfaceContainerHigh,
    surfaceContainerHighest: Color = lightColorSchemeDefaults.surfaceContainerHighest,
    surfaceContainerLow: Color = lightColorSchemeDefaults.surfaceContainerLow,
    surfaceContainerLowest: Color = lightColorSchemeDefaults.surfaceContainerLowest,
    surfaceDim: Color = lightColorSchemeDefaults.surfaceDim,
    primaryFixed: Color = lightColorSchemeDefaults.primaryFixed,
    primaryFixedDim: Color = lightColorSchemeDefaults.primaryFixedDim,
    onPrimaryFixed: Color = lightColorSchemeDefaults.onPrimaryFixed,
    onPrimaryFixedVariant: Color = lightColorSchemeDefaults.onPrimaryFixedVariant,
    secondaryFixed: Color = lightColorSchemeDefaults.secondaryFixed,
    secondaryFixedDim: Color = lightColorSchemeDefaults.secondaryFixedDim,
    onSecondaryFixed: Color = lightColorSchemeDefaults.onSecondaryFixed,
    onSecondaryFixedVariant: Color = lightColorSchemeDefaults.onSecondaryFixedVariant,
    tertiaryFixed: Color = lightColorSchemeDefaults.tertiaryFixed,
    tertiaryFixedDim: Color = lightColorSchemeDefaults.tertiaryFixedDim,
    onTertiaryFixed: Color = lightColorSchemeDefaults.onTertiaryFixed,
    onTertiaryFixedVariant: Color = lightColorSchemeDefaults.onTertiaryFixedVariant,
): ColorScheme = materialLightColorScheme(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    inversePrimary = inversePrimary,
    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondaryContainer,
    onSecondaryContainer = onSecondaryContainer,
    tertiary = tertiary,
    onTertiary = onTertiary,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,
    background = background,
    onBackground = onBackground,
    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,
    surfaceTint = surfaceTint,
    inverseSurface = inverseSurface,
    inverseOnSurface = inverseOnSurface,
    error = error,
    onError = onError,
    errorContainer = errorContainer,
    onErrorContainer = onErrorContainer,
    outline = outline,
    outlineVariant = outlineVariant,
    scrim = scrim,
    surfaceBright = surfaceBright,
    surfaceContainer = surfaceContainer,
    surfaceContainerHigh = surfaceContainerHigh,
    surfaceContainerHighest = surfaceContainerHighest,
    surfaceContainerLow = surfaceContainerLow,
    surfaceContainerLowest = surfaceContainerLowest,
    surfaceDim = surfaceDim,
    primaryFixed = primaryFixed,
    primaryFixedDim = primaryFixedDim,
    onPrimaryFixed = onPrimaryFixed,
    onPrimaryFixedVariant = onPrimaryFixedVariant,
    secondaryFixed = secondaryFixed,
    secondaryFixedDim = secondaryFixedDim,
    onSecondaryFixed = onSecondaryFixed,
    onSecondaryFixedVariant = onSecondaryFixedVariant,
    tertiaryFixed = tertiaryFixed,
    tertiaryFixedDim = tertiaryFixedDim,
    onTertiaryFixed = onTertiaryFixed,
    onTertiaryFixedVariant = onTertiaryFixedVariant,
)

/**
 * 创建 Material 主题使用的深色颜色配置。
 *
 * @param primary 主要颜色。
 * @param onPrimary 主要颜色上的内容色。
 * @param primaryContainer 主要容器颜色。
 * @param onPrimaryContainer 主要容器上的内容色。
 * @param inversePrimary 反转主题的主要颜色。
 * @param secondary 次要颜色。
 * @param onSecondary 次要颜色上的内容色。
 * @param secondaryContainer 次要容器颜色。
 * @param onSecondaryContainer 次要容器上的内容色。
 * @param tertiary 第三强调色。
 * @param onTertiary 第三强调色上的内容色。
 * @param tertiaryContainer 第三强调容器颜色。
 * @param onTertiaryContainer 第三强调容器上的内容色。
 * @param background 背景颜色。
 * @param onBackground 背景上的内容色。
 * @param surface 表面颜色。
 * @param onSurface 表面上的内容色。
 * @param surfaceVariant 表面变体颜色。
 * @param onSurfaceVariant 表面变体上的内容色。
 * @param surfaceTint 表面色调颜色。
 * @param inverseSurface 反转表面颜色。
 * @param inverseOnSurface 反转表面上的内容色。
 * @param error 错误颜色。
 * @param onError 错误颜色上的内容色。
 * @param errorContainer 错误容器颜色。
 * @param onErrorContainer 错误容器上的内容色。
 * @param outline 轮廓颜色。
 * @param outlineVariant 轮廓变体颜色。
 * @param scrim 遮罩颜色。
 * @param surfaceBright 明亮表面颜色。
 * @param surfaceContainer 表面容器颜色。
 * @param surfaceContainerHigh 高层级表面容器颜色。
 * @param surfaceContainerHighest 最高层级表面容器颜色。
 * @param surfaceContainerLow 低层级表面容器颜色。
 * @param surfaceContainerLowest 最低层级表面容器颜色。
 * @param surfaceDim 暗表面颜色。
 * @param primaryFixed 固定主要颜色。
 * @param primaryFixedDim 固定主要暗色。
 * @param onPrimaryFixed 固定主要颜色上的内容色。
 * @param onPrimaryFixedVariant 固定主要颜色上的次级内容色。
 * @param secondaryFixed 固定次要颜色。
 * @param secondaryFixedDim 固定次要暗色。
 * @param onSecondaryFixed 固定次要颜色上的内容色。
 * @param onSecondaryFixedVariant 固定次要颜色上的次级内容色。
 * @param tertiaryFixed 固定第三强调色。
 * @param tertiaryFixedDim 固定第三强调暗色。
 * @param onTertiaryFixed 固定第三强调色上的内容色。
 * @param onTertiaryFixedVariant 固定第三强调色上的次级内容色。
 * @return 主题颜色配置。
 */
fun darkColorScheme(
    primary: Color = darkColorSchemeDefaults.primary,
    onPrimary: Color = darkColorSchemeDefaults.onPrimary,
    primaryContainer: Color = darkColorSchemeDefaults.primaryContainer,
    onPrimaryContainer: Color = darkColorSchemeDefaults.onPrimaryContainer,
    inversePrimary: Color = darkColorSchemeDefaults.inversePrimary,
    secondary: Color = darkColorSchemeDefaults.secondary,
    onSecondary: Color = darkColorSchemeDefaults.onSecondary,
    secondaryContainer: Color = darkColorSchemeDefaults.secondaryContainer,
    onSecondaryContainer: Color = darkColorSchemeDefaults.onSecondaryContainer,
    tertiary: Color = darkColorSchemeDefaults.tertiary,
    onTertiary: Color = darkColorSchemeDefaults.onTertiary,
    tertiaryContainer: Color = darkColorSchemeDefaults.tertiaryContainer,
    onTertiaryContainer: Color = darkColorSchemeDefaults.onTertiaryContainer,
    background: Color = darkColorSchemeDefaults.background,
    onBackground: Color = darkColorSchemeDefaults.onBackground,
    surface: Color = darkColorSchemeDefaults.surface,
    onSurface: Color = darkColorSchemeDefaults.onSurface,
    surfaceVariant: Color = darkColorSchemeDefaults.surfaceVariant,
    onSurfaceVariant: Color = darkColorSchemeDefaults.onSurfaceVariant,
    surfaceTint: Color = primary,
    inverseSurface: Color = darkColorSchemeDefaults.inverseSurface,
    inverseOnSurface: Color = darkColorSchemeDefaults.inverseOnSurface,
    error: Color = darkColorSchemeDefaults.error,
    onError: Color = darkColorSchemeDefaults.onError,
    errorContainer: Color = darkColorSchemeDefaults.errorContainer,
    onErrorContainer: Color = darkColorSchemeDefaults.onErrorContainer,
    outline: Color = darkColorSchemeDefaults.outline,
    outlineVariant: Color = darkColorSchemeDefaults.outlineVariant,
    scrim: Color = darkColorSchemeDefaults.scrim,
    surfaceBright: Color = darkColorSchemeDefaults.surfaceBright,
    surfaceContainer: Color = darkColorSchemeDefaults.surfaceContainer,
    surfaceContainerHigh: Color = darkColorSchemeDefaults.surfaceContainerHigh,
    surfaceContainerHighest: Color = darkColorSchemeDefaults.surfaceContainerHighest,
    surfaceContainerLow: Color = darkColorSchemeDefaults.surfaceContainerLow,
    surfaceContainerLowest: Color = darkColorSchemeDefaults.surfaceContainerLowest,
    surfaceDim: Color = darkColorSchemeDefaults.surfaceDim,
    primaryFixed: Color = darkColorSchemeDefaults.primaryFixed,
    primaryFixedDim: Color = darkColorSchemeDefaults.primaryFixedDim,
    onPrimaryFixed: Color = darkColorSchemeDefaults.onPrimaryFixed,
    onPrimaryFixedVariant: Color = darkColorSchemeDefaults.onPrimaryFixedVariant,
    secondaryFixed: Color = darkColorSchemeDefaults.secondaryFixed,
    secondaryFixedDim: Color = darkColorSchemeDefaults.secondaryFixedDim,
    onSecondaryFixed: Color = darkColorSchemeDefaults.onSecondaryFixed,
    onSecondaryFixedVariant: Color = darkColorSchemeDefaults.onSecondaryFixedVariant,
    tertiaryFixed: Color = darkColorSchemeDefaults.tertiaryFixed,
    tertiaryFixedDim: Color = darkColorSchemeDefaults.tertiaryFixedDim,
    onTertiaryFixed: Color = darkColorSchemeDefaults.onTertiaryFixed,
    onTertiaryFixedVariant: Color = darkColorSchemeDefaults.onTertiaryFixedVariant,
): ColorScheme = materialDarkColorScheme(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,
    inversePrimary = inversePrimary,
    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondaryContainer,
    onSecondaryContainer = onSecondaryContainer,
    tertiary = tertiary,
    onTertiary = onTertiary,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,
    background = background,
    onBackground = onBackground,
    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,
    surfaceTint = surfaceTint,
    inverseSurface = inverseSurface,
    inverseOnSurface = inverseOnSurface,
    error = error,
    onError = onError,
    errorContainer = errorContainer,
    onErrorContainer = onErrorContainer,
    outline = outline,
    outlineVariant = outlineVariant,
    scrim = scrim,
    surfaceBright = surfaceBright,
    surfaceContainer = surfaceContainer,
    surfaceContainerHigh = surfaceContainerHigh,
    surfaceContainerHighest = surfaceContainerHighest,
    surfaceContainerLow = surfaceContainerLow,
    surfaceContainerLowest = surfaceContainerLowest,
    surfaceDim = surfaceDim,
    primaryFixed = primaryFixed,
    primaryFixedDim = primaryFixedDim,
    onPrimaryFixed = onPrimaryFixed,
    onPrimaryFixedVariant = onPrimaryFixedVariant,
    secondaryFixed = secondaryFixed,
    secondaryFixedDim = secondaryFixedDim,
    onSecondaryFixed = onSecondaryFixed,
    onSecondaryFixedVariant = onSecondaryFixedVariant,
    tertiaryFixed = tertiaryFixed,
    tertiaryFixedDim = tertiaryFixedDim,
    onTertiaryFixed = onTertiaryFixed,
    onTertiaryFixedVariant = onTertiaryFixedVariant,
)
