package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowSizeClass.Companion.HEIGHT_DP_EXPANDED_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.HEIGHT_DP_MEDIUM_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_EXPANDED_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND

/**
 * 窗口宽度分级及各级别的最小宽度。
 *
 * @see DpWidthSizeClasses
 */
internal val WindowSizeClass.Companion.WidthSizeClasses
    get() = DpWidthSizeClasses

/**
 * 窗口高度分级及各级别的最小高度。
 *
 * @see DpHeightSizeClasses
 */
internal val WindowSizeClass.Companion.HeightSizeClasses
    get() = DpHeightSizeClasses

/**
 * 自适应布局使用的窗口宽度分级，所有值均为对应级别的最小宽度。
 *
 * @see WindowSizeClass
 */
@Suppress("PrimitiveInCollection")
internal object DpWidthSizeClasses {
    /**
     * 紧凑宽度级别的下限，小于 [Medium] 的宽度属于此级别。
     */
    val Compact = 0.dp

    /**
     * 中等宽度级别的下限，小于 [Expanded] 的宽度属于此级别。
     *
     * @see WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND
     */
    val Medium = WIDTH_DP_MEDIUM_LOWER_BOUND.dp

    /**
     * 展开宽度级别的下限；在 V2 分级中，小于 [Large] 的宽度属于此级别。
     *
     * @see WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND
     */
    val Expanded = WIDTH_DP_EXPANDED_LOWER_BOUND.dp

    /**
     * V2 分级中大宽度级别的下限，小于 [ExtraLarge] 的宽度属于此级别。
     */
    val Large = 1200.dp

    /**
     * V2 分级中特大宽度级别的下限。
     */
    val ExtraLarge = 1600.dp
}

/**
 * 自适应布局使用的窗口高度分级，所有值均为对应级别的最小高度。
 *
 * @see WindowSizeClass
 */
@Suppress("PrimitiveInCollection")
internal object DpHeightSizeClasses {
    /**
     * 紧凑高度级别的下限，小于 [Medium] 的高度属于此级别。
     */
    val Compact = 0.dp

    /**
     * 中等高度级别的下限，小于 [Expanded] 的高度属于此级别。
     *
     * @see WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND
     */
    val Medium = HEIGHT_DP_MEDIUM_LOWER_BOUND.dp

    /**
     * 展开高度级别的下限。
     *
     * @see WindowSizeClass.HEIGHT_DP_EXPANDED_LOWER_BOUND
     */
    val Expanded = HEIGHT_DP_EXPANDED_LOWER_BOUND.dp
}

/**
 * 此窗口尺寸级别的最小宽度，单位为 [Dp]。
 */
internal val WindowSizeClass.minWidth
    get() = minWidthDp.dp

/**
 * 此窗口尺寸级别的最小高度，单位为 [Dp]。
 */
internal val WindowSizeClass.minHeight
    get() = minHeightDp.dp
