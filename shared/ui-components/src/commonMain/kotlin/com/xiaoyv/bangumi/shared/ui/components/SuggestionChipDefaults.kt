package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.SuggestionChipDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults

/**
 * 建议标签的默认形状、颜色、边框和阴影配置。
 */
object SuggestionChipDefaults {
    /**
     * 标签的默认高度。
     */
    val Height: Dp = MaterialDefaults.Height

    /**
     * 标签图标的默认尺寸。
     */
    val IconSize: Dp = MaterialDefaults.IconSize

    /**
     * 标签内容的默认内边距。
     */
    val ContentPadding: PaddingValues = MaterialDefaults.ContentPadding

    /**
     * 图标和标签之间的默认间距。
     */
    val HorizontalSpacing: Dp = MaterialDefaults.HorizontalSpacing

    /**
     * 标签的默认形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialDefaults.shape
        }

    /**
     * 创建默认的水平排列方式。
     *
     * @return 标签内容的水平排列方式。
     */
    fun horizontalArrangement(): Arrangement.Horizontal = MaterialDefaults.horizontalArrangement()

    /**
     * 创建指定间距的水平排列方式。
     *
     * @param spacing 内容之间的间距。
     * @return 标签内容的水平排列方式。
     */
    fun horizontalArrangement(spacing: Dp): Arrangement.Horizontal =
        MaterialDefaults.horizontalArrangement(spacing)

    /**
     * 创建当前风格的默认标签颜色。
     *
     * @return 标签颜色配置。
     */
    @Composable
    fun suggestionChipColors(): ChipColors {
        val material = MaterialDefaults.suggestionChipColors()
        if (LocalUiStyle.current != UiStyle.MIUIX) return material
        val colors = MiuixButtonDefaults.buttonColors()
        return material.copy(
            containerColor = colors.color,
            labelColor = colors.contentColor,
            leadingIconContentColor = colors.contentColor,
            trailingIconContentColor = colors.contentColor,
            disabledContainerColor = colors.disabledColor,
            disabledLabelColor = colors.disabledContentColor,
            disabledLeadingIconContentColor = colors.disabledContentColor,
            disabledTrailingIconContentColor = colors.disabledContentColor,
        )
    }

    /**
     * 创建支持部分覆盖的标签颜色。
     *
     * @param containerColor 启用时的背景色。
     * @param labelColor 启用时的文字颜色。
     * @param iconContentColor 启用时的图标颜色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledLabelColor 禁用时的文字颜色。
     * @param disabledIconContentColor 禁用时的图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun suggestionChipColors(
        containerColor: Color = Color.Unspecified,
        labelColor: Color = Color.Unspecified,
        iconContentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledLabelColor: Color = Color.Unspecified,
        disabledIconContentColor: Color = Color.Unspecified,
    ): ChipColors = suggestionChipColors().copy(
        containerColor = containerColor,
        labelColor = labelColor,
        leadingIconContentColor = iconContentColor,
        disabledContainerColor = disabledContainerColor,
        disabledLabelColor = disabledLabelColor,
        disabledLeadingIconContentColor = disabledIconContentColor,
    )

    /**
     * 创建带阴影标签的默认颜色。
     *
     * @return 标签颜色配置。
     */
    @Composable
    fun elevatedSuggestionChipColors(): ChipColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        suggestionChipColors()
    } else {
        MaterialDefaults.elevatedSuggestionChipColors()
    }

    /**
     * 创建支持部分覆盖的带阴影标签颜色。
     *
     * @param containerColor 启用时的背景色。
     * @param labelColor 启用时的文字颜色。
     * @param iconContentColor 启用时的图标颜色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledLabelColor 禁用时的文字颜色。
     * @param disabledIconContentColor 禁用时的图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun elevatedSuggestionChipColors(
        containerColor: Color = Color.Unspecified,
        labelColor: Color = Color.Unspecified,
        iconContentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledLabelColor: Color = Color.Unspecified,
        disabledIconContentColor: Color = Color.Unspecified,
    ): ChipColors = elevatedSuggestionChipColors().copy(
        containerColor = containerColor,
        labelColor = labelColor,
        leadingIconContentColor = iconContentColor,
        disabledContainerColor = disabledContainerColor,
        disabledLabelColor = disabledLabelColor,
        disabledLeadingIconContentColor = disabledIconContentColor,
    )

    /**
     * 创建标签的交互阴影配置。
     *
     * @param elevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 聚焦时的阴影高度。
     * @param hoveredElevation 悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     * @return 标签阴影配置。
     */
    @Composable
    fun suggestionChipElevation(
        elevation: Dp = MaterialDefaults.suggestionChipElevation().elevation,
        pressedElevation: Dp = elevation,
        focusedElevation: Dp = elevation,
        hoveredElevation: Dp = elevation,
        draggedElevation: Dp = MaterialDefaults.suggestionChipElevation().draggedElevation,
        disabledElevation: Dp = elevation,
    ): ChipElevation = MaterialDefaults.suggestionChipElevation(
        elevation = elevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
    )

    /**
     * 创建带阴影标签的交互阴影配置。
     *
     * @param elevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 聚焦时的阴影高度。
     * @param hoveredElevation 悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     * @return 标签阴影配置。
     */
    @Composable
    fun elevatedSuggestionChipElevation(
        elevation: Dp = MaterialDefaults.elevatedSuggestionChipElevation().elevation,
        pressedElevation: Dp = MaterialDefaults.elevatedSuggestionChipElevation().pressedElevation,
        focusedElevation: Dp = MaterialDefaults.elevatedSuggestionChipElevation().focusedElevation,
        hoveredElevation: Dp = MaterialDefaults.elevatedSuggestionChipElevation().hoveredElevation,
        draggedElevation: Dp = MaterialDefaults.elevatedSuggestionChipElevation().draggedElevation,
        disabledElevation: Dp = MaterialDefaults.elevatedSuggestionChipElevation().disabledElevation,
    ): ChipElevation = MaterialDefaults.elevatedSuggestionChipElevation(
        elevation = elevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
    )

    /**
     * 创建标签边框。
     *
     * @param enabled 标签是否启用。
     * @param borderColor 启用时的边框颜色。
     * @param disabledBorderColor 禁用时的边框颜色。
     * @param borderWidth 边框宽度。
     * @return 对应启用状态的边框。
     */
    @Composable
    fun suggestionChipBorder(
        enabled: Boolean,
        borderColor: Color = (MaterialDefaults.suggestionChipBorder(true).brush as SolidColor).value,
        disabledBorderColor: Color = (MaterialDefaults.suggestionChipBorder(false).brush as SolidColor).value,
        borderWidth: Dp = MaterialDefaults.suggestionChipBorder(true).width,
    ): BorderStroke = MaterialDefaults.suggestionChipBorder(
        enabled = enabled,
        borderColor = borderColor,
        disabledBorderColor = disabledBorderColor,
        borderWidth = borderWidth,
    )

    /**
     * 创建兼容旧版调用方式的标签边框。
     *
     * @param borderColor 启用时的边框颜色。
     * @param disabledBorderColor 禁用时的边框颜色。
     * @param borderWidth 边框宽度。
     * @return 标签边框配置。
     */
    @Deprecated("请使用接收 enabled 参数的 suggestionChipBorder。")
    @Suppress("DEPRECATION")
    @Composable
    fun suggestionChipBorder(
        borderColor: Color = (MaterialDefaults.suggestionChipBorder(true).brush as SolidColor).value,
        disabledBorderColor: Color = (MaterialDefaults.suggestionChipBorder(false).brush as SolidColor).value,
        borderWidth: Dp = MaterialDefaults.suggestionChipBorder(true).width,
    ): androidx.compose.material3.ChipBorder = MaterialDefaults.suggestionChipBorder(
        borderColor = borderColor,
        disabledBorderColor = disabledBorderColor,
        borderWidth = borderWidth,
    )
}
