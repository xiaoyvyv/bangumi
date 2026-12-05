package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.MaterialTheme as MaterialThemeImpl
import androidx.compose.material3.contentColorFor as materialContentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * 当前主题提供的颜色、形状和文字样式。
 */
typealias MaterialTheme = androidx.compose.material3.MaterialTheme

/**
 * 主题颜色配置。
 */
typealias ColorScheme = androidx.compose.material3.ColorScheme

/**
 * 主题形状配置。
 */
typealias Shapes = androidx.compose.material3.Shapes

/**
 * 主题文字样式配置。
 */
typealias Typography = androidx.compose.material3.Typography

/**
 * 主题动效配置。
 */
typealias MotionScheme = androidx.compose.material3.MotionScheme

/**
 * 当前内容的默认颜色。
 */
val LocalContentColor = androidx.compose.material3.LocalContentColor

/**
 * 当前内容的默认文字样式。
 */
val LocalTextStyle = androidx.compose.material3.LocalTextStyle

/**
 * 查询背景颜色对应的内容颜色。
 *
 * @param backgroundColor 内容所在的背景颜色。
 */
@Composable
fun contentColorFor(backgroundColor: Color): Color = materialContentColorFor(backgroundColor)

/**
 * 为内容提供颜色、形状和文字样式。
 *
 * @param colorScheme 内容使用的颜色配置。
 * @param shapes 内容使用的形状配置。
 * @param typography 内容使用的文字样式配置。
 * @param content 使用主题的内容。
 */
@Composable
fun MaterialTheme(
    colorScheme: ColorScheme = MaterialTheme.colorScheme,
    shapes: Shapes = MaterialTheme.shapes,
    typography: Typography = MaterialTheme.typography,
    content: @Composable () -> Unit,
) {
    MaterialThemeImpl(
        colorScheme = colorScheme,
        shapes = shapes,
        typography = typography,
        content = content,
    )
}

/**
 * 为内容提供颜色、动效、形状和文字样式。
 *
 * @param colorScheme 内容使用的颜色配置。
 * @param motionScheme 内容使用的动效配置。
 * @param shapes 内容使用的形状配置。
 * @param typography 内容使用的文字样式配置。
 * @param content 使用主题的内容。
 */
@Composable
fun MaterialTheme(
    colorScheme: ColorScheme = MaterialTheme.colorScheme,
    motionScheme: MotionScheme = MaterialTheme.motionScheme,
    shapes: Shapes = MaterialTheme.shapes,
    typography: Typography = MaterialTheme.typography,
    content: @Composable () -> Unit,
) {
    MaterialThemeImpl(
        colorScheme = colorScheme,
        motionScheme = motionScheme,
        shapes = shapes,
        typography = typography,
        content = content,
    )
}

/**
 * 交互控件的最小触摸区域尺寸。
 */
val LocalMinimumInteractiveComponentSize = androidx.compose.material3.LocalMinimumInteractiveComponentSize
