package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.CardDefaults as MaterialCardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.CardDefaults as MiuixCardDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 卡片在不同交互状态下的阴影配置。
 *
 * @param defaultElevation 默认阴影高度。
 * @param pressedElevation 按下时的阴影高度。
 * @param focusedElevation 获得焦点时的阴影高度。
 * @param hoveredElevation 鼠标悬停时的阴影高度。
 * @param draggedElevation 拖动时的阴影高度。
 * @param disabledElevation 禁用时的阴影高度。
 * @param materialElevation Material 组件使用的原始阴影配置。
 */
@Immutable
class CardElevation internal constructor(
    internal val defaultElevation: Dp,
    internal val pressedElevation: Dp,
    internal val focusedElevation: Dp,
    internal val hoveredElevation: Dp,
    internal val draggedElevation: Dp,
    internal val disabledElevation: Dp,
    internal val materialElevation: androidx.compose.material3.CardElevation,
) {
    override fun equals(other: Any?): Boolean = other is CardElevation &&
        defaultElevation == other.defaultElevation &&
        pressedElevation == other.pressedElevation &&
        focusedElevation == other.focusedElevation &&
        hoveredElevation == other.hoveredElevation &&
        draggedElevation == other.draggedElevation &&
        disabledElevation == other.disabledElevation

    override fun hashCode(): Int {
        var result = defaultElevation.hashCode()
        result = 31 * result + pressedElevation.hashCode()
        result = 31 * result + focusedElevation.hashCode()
        result = 31 * result + hoveredElevation.hashCode()
        result = 31 * result + draggedElevation.hashCode()
        return 31 * result + disabledElevation.hashCode()
    }
}

/**
 * 卡片的默认形状、颜色和阴影配置。
 */
object CardDefaults {
    /**
     * 填充卡片的默认形状。
     */
    val shape: Shape
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixCardDefaults.CornerRadius)
        } else {
            MaterialCardDefaults.shape
        }

    /**
     * 阴影卡片的默认形状。
     */
    val elevatedShape: Shape
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixCardDefaults.CornerRadius)
        } else {
            MaterialCardDefaults.elevatedShape
        }

    /**
     * 描边卡片的默认形状。
     */
    val outlinedShape: Shape
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixCardDefaults.CornerRadius)
        } else {
            MaterialCardDefaults.outlinedShape
        }

    /**
     * 创建填充卡片的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     */
    @Composable
    fun cardElevation(
        defaultElevation: Dp = 0.dp,
        pressedElevation: Dp = 0.dp,
        focusedElevation: Dp = 0.dp,
        hoveredElevation: Dp = 1.dp,
        draggedElevation: Dp = 6.dp,
        disabledElevation: Dp = 0.dp,
    ): CardElevation = CardElevation(
        defaultElevation = defaultElevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
        materialElevation = MaterialCardDefaults.cardElevation(
            defaultElevation, pressedElevation, focusedElevation,
            hoveredElevation, draggedElevation, disabledElevation,
        ),
    )

    /**
     * 创建阴影卡片的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     */
    @Composable
    fun elevatedCardElevation(
        defaultElevation: Dp = 1.dp,
        pressedElevation: Dp = 1.dp,
        focusedElevation: Dp = 1.dp,
        hoveredElevation: Dp = 3.dp,
        draggedElevation: Dp = 8.dp,
        disabledElevation: Dp = 1.dp,
    ): CardElevation = CardElevation(
        defaultElevation = defaultElevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
        materialElevation = MaterialCardDefaults.elevatedCardElevation(
            defaultElevation, pressedElevation, focusedElevation,
            hoveredElevation, draggedElevation, disabledElevation,
        ),
    )

    /**
     * 创建描边卡片的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     */
    @Composable
    fun outlinedCardElevation(
        defaultElevation: Dp = 0.dp,
        pressedElevation: Dp = defaultElevation,
        focusedElevation: Dp = defaultElevation,
        hoveredElevation: Dp = defaultElevation,
        draggedElevation: Dp = 6.dp,
        disabledElevation: Dp = 0.dp,
    ): CardElevation = CardElevation(
        defaultElevation = defaultElevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
        materialElevation = MaterialCardDefaults.outlinedCardElevation(
            defaultElevation, pressedElevation, focusedElevation,
            hoveredElevation, draggedElevation, disabledElevation,
        ),
    )

    /**
     * 创建填充卡片的默认颜色配置。
     */
    @Composable
    fun cardColors(): CardColors {
        val materialColors = MaterialCardDefaults.cardColors()
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return materialColors
        }
        val miuixColors = MiuixCardDefaults.defaultColors()
        return materialColors.copy(
            containerColor = miuixColors.color,
            contentColor = miuixColors.contentColor,
        )
    }

    /**
     * 创建填充卡片的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun cardColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = contentColorFor(containerColor),
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = contentColor.copy(alpha = 0.38f),
    ): CardColors = cardColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建阴影卡片的默认颜色配置。
     */
    @Composable
    fun elevatedCardColors(): CardColors {
        val materialColors = MaterialCardDefaults.elevatedCardColors()
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return materialColors
        }
        val miuixColors = MiuixCardDefaults.defaultColors()
        return materialColors.copy(
            containerColor = miuixColors.color,
            contentColor = miuixColors.contentColor,
        )
    }

    /**
     * 创建阴影卡片的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun elevatedCardColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = contentColorFor(containerColor),
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = contentColor.copy(alpha = 0.38f),
    ): CardColors = elevatedCardColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建描边卡片的默认颜色配置。
     */
    @Composable
    fun outlinedCardColors(): CardColors {
        val materialColors = MaterialCardDefaults.outlinedCardColors()
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return materialColors
        }
        val miuixColors = MiuixCardDefaults.defaultColors()
        return materialColors.copy(
            containerColor = miuixColors.color,
            contentColor = miuixColors.contentColor,
        )
    }

    /**
     * 创建描边卡片的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun outlinedCardColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = contentColorFor(containerColor),
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = contentColorFor(containerColor).copy(alpha = 0.38f),
    ): CardColors = outlinedCardColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建描边卡片的默认边框。
     *
     * @param enabled 卡片是否启用。
     */
    @Composable
    fun outlinedCardBorder(enabled: Boolean = true): BorderStroke {
        return if (LocalUiStyle.current == UiStyle.MIUIX && enabled) {
            BorderStroke(1.dp, MiuixTheme.colorScheme.outline)
        } else {
            MaterialCardDefaults.outlinedCardBorder(enabled)
        }
    }
}
