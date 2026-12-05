package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TabPosition
import androidx.compose.material3.TabRowDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 标签栏的默认颜色、尺寸和指示器配置。
 */
object TabRowDefaults {
    /**
     * 可滚动标签的默认最小宽度。
     */
    val ScrollableTabRowMinTabWidth: Dp = MaterialDefaults.ScrollableTabRowMinTabWidth

    /**
     * 可滚动标签栏起始边缘的默认留白。
     */
    val ScrollableTabRowEdgeStartPadding: Dp = MaterialDefaults.ScrollableTabRowEdgeStartPadding

    /**
     * 主标签栏的默认背景色。
     */
    val primaryContainerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.surface
        } else {
            MaterialDefaults.primaryContainerColor
        }

    /**
     * 次级标签栏的默认背景色。
     */
    val secondaryContainerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.surface
        } else {
            MaterialDefaults.secondaryContainerColor
        }

    /**
     * 主标签栏的默认内容颜色。
     */
    val primaryContentColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.onBackground
        } else {
            MaterialDefaults.primaryContentColor
        }

    /**
     * 次级标签栏的默认内容颜色。
     */
    val secondaryContentColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.onSurfaceVariantSummary
        } else {
            MaterialDefaults.secondaryContentColor
        }

    /**
     * 标签栏的默认背景色。
     */
    @Deprecated("请使用 primaryContainerColor。")
    val containerColor: Color
        @Composable
        get() = primaryContainerColor

    /**
     * 标签栏的默认内容颜色。
     */
    @Deprecated("请使用 primaryContentColor。")
    val contentColor: Color
        @Composable
        get() = primaryContentColor

    /**
     * 显示主标签栏指示器。
     *
     * @param modifier 应用于指示器的修饰符。
     * @param width 指示器宽度。
     * @param height 指示器高度。
     * @param color 指示器颜色。
     * @param shape 指示器形状。
     */
    @Composable
    fun PrimaryIndicator(
        modifier: Modifier = Modifier,
        width: Dp = 24.dp,
        height: Dp = 3.dp,
        color: Color = MaterialTheme.colorScheme.primary,
        shape: Shape = RoundedCornerShape(3.dp),
    ) {
        MaterialDefaults.PrimaryIndicator(modifier, width, height, color, shape)
    }

    /**
     * 显示次级标签栏指示器。
     *
     * @param modifier 应用于指示器的修饰符。
     * @param height 指示器高度。
     * @param color 指示器颜色。
     */
    @Composable
    fun SecondaryIndicator(
        modifier: Modifier = Modifier,
        height: Dp = 3.dp,
        color: Color = MaterialTheme.colorScheme.primary,
    ) {
        MaterialDefaults.SecondaryIndicator(modifier, height, color)
    }

    /**
     * 显示兼容旧版调用方式的标签栏指示器。
     *
     * @param modifier 应用于指示器的修饰符。
     * @param height 指示器高度。
     * @param color 指示器颜色。
     */
    @Deprecated("请使用 SecondaryIndicator。")
    @Suppress("DEPRECATION")
    @Composable
    fun Indicator(
        modifier: Modifier = Modifier,
        height: Dp = 3.dp,
        color: Color = MaterialTheme.colorScheme.primary,
    ) {
        MaterialDefaults.Indicator(modifier, height, color)
    }

    /**
     * 根据选中标签的位置设置旧版指示器偏移。
     *
     * @param currentTabPosition 当前选中标签的位置。
     * @return 带有指示器位置的修饰符。
     */
    @Deprecated("请使用 TabIndicatorScope.tabIndicatorOffset。")
    @Suppress("DEPRECATION")
    fun Modifier.tabIndicatorOffset(currentTabPosition: TabPosition): Modifier =
        with(MaterialDefaults) { this@tabIndicatorOffset.tabIndicatorOffset(currentTabPosition) }
}
