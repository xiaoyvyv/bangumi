package com.xiaoyv.bangumi.shared.ui.theme

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_invalid_input
import com.xiaoyv.bangumi.shared.core.types.settings.SettingIndication
import com.xiaoyv.bangumi.shared.core.types.settings.SettingTheme
import com.xiaoyv.bangumi.shared.core.types.settings.SettingUiStyle
import com.xiaoyv.bangumi.shared.data.manager.shared.currentSettings
import com.xiaoyv.bangumi.shared.libnative.component.SideEffectForStatusBar
import com.xiaoyv.bangumi.shared.ui.components.LocalContentColor
import com.xiaoyv.bangumi.shared.ui.components.LocalMinimumInteractiveComponentSize
import com.xiaoyv.bangumi.shared.ui.components.LocalTextFieldErrorMessage
import com.xiaoyv.bangumi.shared.ui.components.MaterialTheme
import com.xiaoyv.bangumi.shared.ui.components.ProvideUiStyle
import com.xiaoyv.bangumi.shared.ui.components.UiStyle
import com.xiaoyv.bangumi.shared.ui.components.darkColorScheme
import com.xiaoyv.bangumi.shared.ui.components.lightColorScheme
import org.koin.compose.KoinApplicationPreview
import org.koin.dsl.ModuleDeclaration
import org.koin.dsl.module
import org.jetbrains.compose.resources.stringResource

val BgmIcons = Icons.Rounded
val BgmDefaultIcons = Icons.Default
val BgmIconsMirrored = Icons.AutoMirrored.Rounded

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

@Composable
fun currentInDarkTheme(): Boolean {
    return when (currentSettings().ui.theme) {
        SettingTheme.SYSTEM -> isSystemInDarkTheme()
        SettingTheme.DARK -> true
        SettingTheme.LIGHT -> false
        else -> isSystemInDarkTheme()
    }
}


/**
 * 为应用内容提供主题、界面风格和根容器。
 *
 * @param minWidthDp 页面使用的最小逻辑宽度。
 * @param darkTheme 是否使用深色主题。
 * @param modifier 应用于根容器的修饰符。
 * @param content 应用内容。
 */
@Composable
fun BgmAppTheme(
    minWidthDp: Dp = 375.dp,
    darkTheme: Boolean = currentInDarkTheme(),
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    BgmAppThemeContent(
        minWidthDp = minWidthDp,
        darkTheme = darkTheme,
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        useStyleBackground = true,
        content = content,
    )
}

/**
 * 为应用内容提供主题、界面风格和指定背景的根容器。
 *
 * @param minWidthDp 页面使用的最小逻辑宽度。
 * @param darkTheme 是否使用深色主题。
 * @param modifier 应用于根容器的修饰符。
 * @param containerColor 根容器颜色；为空时不绘制背景。
 * @param content 应用内容。
 */
@Composable
fun BgmAppTheme(
    minWidthDp: Dp = 375.dp,
    darkTheme: Boolean = currentInDarkTheme(),
    modifier: Modifier = Modifier,
    containerColor: Color?,
    content: @Composable BoxScope.() -> Unit,
) {
    BgmAppThemeContent(
        minWidthDp = minWidthDp,
        darkTheme = darkTheme,
        modifier = modifier,
        containerColor = containerColor,
        useStyleBackground = false,
        content = content,
    )
}

@Composable
private fun BgmAppThemeContent(
    minWidthDp: Dp,
    darkTheme: Boolean,
    modifier: Modifier,
    containerColor: Color?,
    useStyleBackground: Boolean,
    content: @Composable BoxScope.() -> Unit,
) = MinWidthDensityProvider(minWidthDp) {
    SideEffectForStatusBar(darkTheme)

    MaterialTheme(
        colorScheme = if (darkTheme) darkScheme else lightScheme,
        typography = rememberAppTypography(),
        content = {
            val rippleIndication = LocalIndication.current
            val contentMargins = rememberContentMargins()
            val settings = currentSettings()

            CompositionLocalProvider(
                LocalContentMargins provides contentMargins,
                LocalTextFieldErrorMessage provides stringResource(Res.string.global_invalid_input),
                LocalMinimumInteractiveComponentSize provides 20.dp,
                LocalContentColor provides if (darkTheme) darkScheme.onSurface else lightScheme.onSurface,
                LocalIndication provides when (settings.ui.indication) {
                    SettingIndication.RIPPLE -> rippleIndication
                    SettingIndication.FADE -> DefaultIndication
                    else -> NoIndication
                }
            ) {
                ProvideUiStyle(
                    style = if (settings.ui.uiStyle == SettingUiStyle.MIUIX) {
                        UiStyle.MIUIX
                    } else {
                        UiStyle.MATERIAL
                    },
                    darkTheme = darkTheme,
                ) {
                    val resolvedContainerColor = if (
                        useStyleBackground && settings.ui.uiStyle == SettingUiStyle.MIUIX
                    ) {
                        MaterialTheme.colorScheme.background
                    } else {
                        containerColor
                    }
                    Box(
                        modifier = if (resolvedContainerColor == null) {
                            modifier
                        } else {
                            modifier.background(resolvedContainerColor)
                        },
                        content = content
                    )
                }
            }
        }
    )
}

/**
 * 某些设备最小宽度逻辑单位会被修改，这里强制恢复
 */
@Composable
fun MinWidthDensityProvider(
    minWidthDp: Dp,
    content: @Composable () -> Unit,
) {
    BoxWithConstraints {
        val currentDensity = LocalDensity.current
        val currentWidthDp = maxWidth
        if (currentWidthDp < minWidthDp) {
            val scale = currentWidthDp.value / minWidthDp.value
            val targetDensity = Density(
                density = currentDensity.density * scale,
                fontScale = currentDensity.fontScale,
            )

            CompositionLocalProvider(LocalDensity provides targetDensity) {
                content()
            }
        } else {
            content()
        }
    }
}

@Composable
fun PreviewColumn(
    modifier: Modifier = Modifier,
    darkTheme: Boolean = isSystemInDarkTheme(),
    module: ModuleDeclaration = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    KoinApplicationPreview(application = { module(moduleDeclaration = module) }) {
        BgmAppTheme(
            minWidthDp = 375.dp,
            darkTheme = darkTheme,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier, content = content)
        }
    }
}
