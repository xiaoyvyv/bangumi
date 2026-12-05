package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButtonDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 悬浮操作按钮在不同交互状态下的阴影高度。
 */
@Immutable
class FloatingActionButtonElevation internal constructor(
    internal val defaultElevation: Dp,
    internal val pressedElevation: Dp,
    internal val focusedElevation: Dp,
    internal val hoveredElevation: Dp,
    internal val materialElevation: androidx.compose.material3.FloatingActionButtonElevation,
) {
    override fun equals(other: Any?): Boolean = other is FloatingActionButtonElevation &&
        defaultElevation == other.defaultElevation &&
        pressedElevation == other.pressedElevation &&
        focusedElevation == other.focusedElevation &&
        hoveredElevation == other.hoveredElevation

    override fun hashCode(): Int {
        var result = defaultElevation.hashCode()
        result = 31 * result + pressedElevation.hashCode()
        result = 31 * result + focusedElevation.hashCode()
        return 31 * result + hoveredElevation.hashCode()
    }
}

/**
 * 悬浮操作按钮的默认形状、颜色、尺寸和阴影配置。
 */
object FloatingActionButtonDefaults {
    /**
     * 中号悬浮按钮图标的推荐尺寸。
     */
    val MediumIconSize: Dp = MaterialDefaults.MediumIconSize

    /**
     * 大号悬浮按钮图标的推荐尺寸。
     */
    val LargeIconSize: Dp = MaterialDefaults.LargeIconSize

    /**
     * 默认形状。
     */
    val shape: Shape
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            CircleShape
        } else {
            MaterialDefaults.shape
        }

    /**
     * 小号按钮的默认形状。
     */
    val smallShape: Shape
        @Composable get() = MaterialDefaults.smallShape

    /**
     * 中号按钮的默认形状。
     */
    val mediumShape: Shape
        @Composable get() = MaterialDefaults.mediumShape

    /**
     * 大号按钮的默认形状。
     */
    val largeShape: Shape
        @Composable get() = MaterialDefaults.largeShape

    /**
     * 扩展按钮的默认形状。
     */
    val extendedFabShape: Shape
        @Composable get() = MaterialDefaults.extendedFabShape

    /**
     * 小号扩展按钮的默认形状。
     */
    val smallExtendedFabShape: Shape
        @Composable get() = MaterialDefaults.smallExtendedFabShape

    /**
     * 中号扩展按钮的默认形状。
     */
    val mediumExtendedFabShape: Shape
        @Composable get() = MaterialDefaults.mediumExtendedFabShape

    /**
     * 大号扩展按钮的默认形状。
     */
    val largeExtendedFabShape: Shape
        @Composable get() = MaterialDefaults.largeExtendedFabShape

    /**
     * 默认背景颜色。
     */
    val containerColor: Color
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.primary
        } else {
            MaterialDefaults.containerColor
        }

    /**
     * 创建默认阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按压时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     */
    @Composable
    fun elevation(
        defaultElevation: Dp = 6.dp,
        pressedElevation: Dp = 6.dp,
        focusedElevation: Dp = 6.dp,
        hoveredElevation: Dp = 8.dp,
    ): FloatingActionButtonElevation = FloatingActionButtonElevation(
        defaultElevation,
        pressedElevation,
        focusedElevation,
        hoveredElevation,
        MaterialDefaults.elevation(
            defaultElevation = defaultElevation,
            pressedElevation = pressedElevation,
            focusedElevation = focusedElevation,
            hoveredElevation = hoveredElevation,
        ),
    )

    /**
     * 创建较低的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按压时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     */
    @Composable
    fun loweredElevation(
        defaultElevation: Dp = 1.dp,
        pressedElevation: Dp = 1.dp,
        focusedElevation: Dp = 1.dp,
        hoveredElevation: Dp = 3.dp,
    ): FloatingActionButtonElevation = FloatingActionButtonElevation(
        defaultElevation,
        pressedElevation,
        focusedElevation,
        hoveredElevation,
        MaterialDefaults.loweredElevation(
            defaultElevation = defaultElevation,
            pressedElevation = pressedElevation,
            focusedElevation = focusedElevation,
            hoveredElevation = hoveredElevation,
        ),
    )

    /**
     * 创建底部应用栏中悬浮按钮的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按压时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     */
    fun bottomAppBarFabElevation(
        defaultElevation: Dp = 0.dp,
        pressedElevation: Dp = 0.dp,
        focusedElevation: Dp = 0.dp,
        hoveredElevation: Dp = 0.dp,
    ): FloatingActionButtonElevation = FloatingActionButtonElevation(
        defaultElevation,
        pressedElevation,
        focusedElevation,
        hoveredElevation,
        MaterialDefaults.bottomAppBarFabElevation(
            defaultElevation = defaultElevation,
            pressedElevation = pressedElevation,
            focusedElevation = focusedElevation,
            hoveredElevation = hoveredElevation,
        ),
    )
}
