package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.FilterChipDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults

/**
 * 筛选标签的默认形状、颜色、边框和阴影配置。
 */
object FilterChipDefaults {

    /**
     * 标签的默认高度。
     */
    val Height: Dp = MaterialDefaults.Height

    /**
     * 标签的图标默认尺寸。
     */
    val IconSize: Dp = MaterialDefaults.IconSize

    /**
     * 标签的默认水平间距。
     */
    val HorizontalSpacing: Dp = MaterialDefaults.HorizontalSpacing

    /**
     * 标签的紧凑水平间距。
     */
    val CompactHorizontalSpacing: Dp = MaterialDefaults.CompactHorizontalSpacing

    /**
     * 标签的内容默认内边距。
     */
    val ContentPadding: PaddingValues = MaterialDefaults.ContentPadding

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
     * 创建默认水平排列方式。
     *
     * @return 标签内容的排列方式。
     */
    fun horizontalArrangement(): Arrangement.Horizontal = MaterialDefaults.horizontalArrangement()

    /**
     * 按图标位置创建水平排列方式。
     *
     * @param hasLeadingIcon 是否包含前置图标。
     * @param hasTrailingIcon 是否包含后置图标。
     * @return 标签内容的排列方式。
     */
    fun horizontalArrangement(hasLeadingIcon: Boolean, hasTrailingIcon: Boolean): Arrangement.Horizontal =
        MaterialDefaults.horizontalArrangement(hasLeadingIcon, hasTrailingIcon)

    /**
     * 创建指定间距的水平排列方式。
     *
     * @param spacing 内容之间的间距。
     * @return 标签内容的排列方式。
     */
    fun horizontalArrangement(spacing: Dp): Arrangement.Horizontal =
        MaterialDefaults.horizontalArrangement(spacing)

    /**
     * 创建默认的筛选标签颜色。
     *
     * @return 当前风格的颜色配置。
     */
    @Composable
    fun filterChipColors(): SelectableChipColors {
        val material = MaterialDefaults.filterChipColors()
        if (LocalUiStyle.current != UiStyle.MIUIX) return material
        val normal = MiuixButtonDefaults.buttonColors()
        val selected = MiuixButtonDefaults.buttonColorsPrimary()
        return material.copy(
            containerColor = normal.color,
            labelColor = normal.contentColor,
            leadingIconColor = normal.contentColor,
            trailingIconColor = normal.contentColor,
            disabledContainerColor = normal.disabledColor,
            disabledLabelColor = normal.disabledContentColor,
            disabledLeadingIconColor = normal.disabledContentColor,
            disabledTrailingIconColor = normal.disabledContentColor,
            selectedContainerColor = selected.color,
            disabledSelectedContainerColor = selected.disabledColor,
            selectedLabelColor = selected.contentColor,
            selectedLeadingIconColor = selected.contentColor,
            selectedTrailingIconColor = selected.contentColor,
        )
    }

    /**
     * 创建筛选标签的默认颜色。
     *
     * @return 当前风格的颜色配置。
     */
    @Composable
    fun tonalFilterChipColors(): SelectableChipColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        filterChipColors()
    } else {
        MaterialDefaults.tonalFilterChipColors()
    }

    /**
     * 创建筛选标签的默认颜色。
     *
     * @return 当前风格的颜色配置。
     */
    @Composable
    fun elevatedFilterChipColors(): SelectableChipColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        filterChipColors()
    } else {
        MaterialDefaults.elevatedFilterChipColors()
    }

    /**
     * 创建筛选标签的默认颜色。
     *
     * @return 当前风格的颜色配置。
     */
    @Composable
    fun tonalElevatedFilterChipColors(): SelectableChipColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        filterChipColors()
    } else {
        MaterialDefaults.tonalElevatedFilterChipColors()
    }

    /**
     * 创建支持部分覆盖的筛选标签颜色。
     *
     * @param containerColor 启用时的背景色。
     * @param labelColor 启用时的文字颜色。
     * @param iconColor 启用时的图标颜色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledLabelColor 禁用时的文字颜色。
     * @param disabledLeadingIconColor 禁用时的前置图标颜色。
     * @param disabledTrailingIconColor 禁用时的后置图标颜色。
     * @param selectedContainerColor 选中时的背景色。
     * @param disabledSelectedContainerColor 禁用且选中时的背景色。
     * @param selectedLabelColor 选中时的文字颜色。
     * @param selectedLeadingIconColor 选中时的前置图标颜色。
     * @param selectedTrailingIconColor 选中时的后置图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun filterChipColors(
        containerColor: Color = Color.Unspecified,
        labelColor: Color = Color.Unspecified,
        iconColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledLabelColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingIconColor: Color = Color.Unspecified,
        selectedContainerColor: Color = Color.Unspecified,
        disabledSelectedContainerColor: Color = Color.Unspecified,
        selectedLabelColor: Color = Color.Unspecified,
        selectedLeadingIconColor: Color = Color.Unspecified,
        selectedTrailingIconColor: Color = Color.Unspecified,
    ): SelectableChipColors = filterChipColors().copy(
        containerColor = containerColor,
        labelColor = labelColor,
        leadingIconColor = iconColor,
        trailingIconColor = iconColor,
        disabledContainerColor = disabledContainerColor,
        disabledLabelColor = disabledLabelColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        disabledTrailingIconColor = disabledTrailingIconColor,
        selectedContainerColor = selectedContainerColor,
        disabledSelectedContainerColor = disabledSelectedContainerColor,
        selectedLabelColor = selectedLabelColor,
        selectedLeadingIconColor = selectedLeadingIconColor,
        selectedTrailingIconColor = selectedTrailingIconColor,
    )

    /**
     * 创建支持部分覆盖的筛选标签颜色。
     *
     * @param containerColor 启用时的背景色。
     * @param labelColor 启用时的文字颜色。
     * @param iconColor 启用时的图标颜色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledLabelColor 禁用时的文字颜色。
     * @param disabledLeadingIconColor 禁用时的前置图标颜色。
     * @param disabledTrailingIconColor 禁用时的后置图标颜色。
     * @param selectedContainerColor 选中时的背景色。
     * @param disabledSelectedContainerColor 禁用且选中时的背景色。
     * @param selectedLabelColor 选中时的文字颜色。
     * @param selectedLeadingIconColor 选中时的前置图标颜色。
     * @param selectedTrailingIconColor 选中时的后置图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun elevatedFilterChipColors(
        containerColor: Color = Color.Unspecified,
        labelColor: Color = Color.Unspecified,
        iconColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledLabelColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingIconColor: Color = Color.Unspecified,
        selectedContainerColor: Color = Color.Unspecified,
        disabledSelectedContainerColor: Color = Color.Unspecified,
        selectedLabelColor: Color = Color.Unspecified,
        selectedLeadingIconColor: Color = Color.Unspecified,
        selectedTrailingIconColor: Color = Color.Unspecified,
    ): SelectableChipColors = elevatedFilterChipColors().copy(
        containerColor = containerColor,
        labelColor = labelColor,
        leadingIconColor = iconColor,
        trailingIconColor = iconColor,
        disabledContainerColor = disabledContainerColor,
        disabledLabelColor = disabledLabelColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        disabledTrailingIconColor = disabledTrailingIconColor,
        selectedContainerColor = selectedContainerColor,
        disabledSelectedContainerColor = disabledSelectedContainerColor,
        selectedLabelColor = selectedLabelColor,
        selectedLeadingIconColor = selectedLeadingIconColor,
        selectedTrailingIconColor = selectedTrailingIconColor,
    )

    /**
     * 创建筛选标签的交互阴影配置。
     *
     * @param elevation 默认的阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 聚焦时的阴影高度。
     * @param hoveredElevation 悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     * @return 标签阴影配置。
     */
    @Composable
    fun filterChipElevation(
        elevation: Dp = MaterialDefaults.filterChipElevation().elevation,
        pressedElevation: Dp = MaterialDefaults.filterChipElevation().pressedElevation,
        focusedElevation: Dp = MaterialDefaults.filterChipElevation().focusedElevation,
        hoveredElevation: Dp = MaterialDefaults.filterChipElevation().hoveredElevation,
        draggedElevation: Dp = MaterialDefaults.filterChipElevation().draggedElevation,
        disabledElevation: Dp = elevation,
    ): SelectableChipElevation = MaterialDefaults.filterChipElevation(
        elevation = elevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
    )

    /**
     * 创建筛选标签的交互阴影配置。
     *
     * @param elevation 默认的阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 聚焦时的阴影高度。
     * @param hoveredElevation 悬停时的阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     * @return 标签阴影配置。
     */
    @Composable
    fun elevatedFilterChipElevation(
        elevation: Dp = MaterialDefaults.elevatedFilterChipElevation().elevation,
        pressedElevation: Dp = MaterialDefaults.elevatedFilterChipElevation().pressedElevation,
        focusedElevation: Dp = MaterialDefaults.elevatedFilterChipElevation().focusedElevation,
        hoveredElevation: Dp = MaterialDefaults.elevatedFilterChipElevation().hoveredElevation,
        draggedElevation: Dp = MaterialDefaults.elevatedFilterChipElevation().draggedElevation,
        disabledElevation: Dp = MaterialDefaults.elevatedFilterChipElevation().disabledElevation,
    ): SelectableChipElevation = MaterialDefaults.elevatedFilterChipElevation(
        elevation = elevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        draggedElevation = draggedElevation,
        disabledElevation = disabledElevation,
    )

    /**
     * 创建筛选标签边框。
     *
     * @param enabled 标签是否启用。
     * @param selected 标签是否选中。
     * @param borderColor 未选中时的边框颜色。
     * @param selectedBorderColor 选中时的边框颜色。
     * @param disabledBorderColor 禁用时的边框颜色。
     * @param disabledSelectedBorderColor 禁用且选中时的边框颜色。
     * @param borderWidth 未选中时的边框宽度。
     * @param selectedBorderWidth 选中时的边框宽度。
     * @return 对应状态的边框。
     */
    @Composable
    fun filterChipBorder(
        enabled: Boolean,
        selected: Boolean,
        borderColor: Color = (MaterialDefaults.filterChipBorder(true, false).brush as SolidColor).value,
        selectedBorderColor: Color = (MaterialDefaults.filterChipBorder(true, true).brush as SolidColor).value,
        disabledBorderColor: Color = (MaterialDefaults.filterChipBorder(false, false).brush as SolidColor).value,
        disabledSelectedBorderColor: Color = (MaterialDefaults.filterChipBorder(false, true).brush as SolidColor).value,
        borderWidth: Dp = MaterialDefaults.filterChipBorder(true, false).width,
        selectedBorderWidth: Dp = MaterialDefaults.filterChipBorder(true, true).width,
    ): BorderStroke = MaterialDefaults.filterChipBorder(
        enabled = enabled,
        selected = selected,
        borderColor = borderColor,
        selectedBorderColor = selectedBorderColor,
        disabledBorderColor = disabledBorderColor,
        disabledSelectedBorderColor = disabledSelectedBorderColor,
        borderWidth = borderWidth,
        selectedBorderWidth = selectedBorderWidth,
    )

    /**
     * 创建筛选标签的默认交互形状。
     *
     * @return 默认交互形状配置。
     */
    @Composable
    fun shapes(): androidx.compose.material3.ChipShapes = if (LocalUiStyle.current == UiStyle.MIUIX) {
        val defaultShape = shape
        MaterialDefaults.shapes(defaultShape, defaultShape, defaultShape)
    } else {
        MaterialDefaults.shapes()
    }

    /**
     * 创建支持部分覆盖的交互形状。
     *
     * @param shape 未选中时的形状。
     * @param selectedShape 选中时的形状。
     * @param pressedShape 按下时的形状。
     * @return 合并后的交互形状配置。
     */
    @Composable
    fun shapes(
        shape: Shape? = null,
        selectedShape: Shape? = null,
        pressedShape: Shape? = null,
    ): androidx.compose.material3.ChipShapes {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialDefaults.shapes(shape, selectedShape, pressedShape)
        }
        val defaultShape = this.shape
        return MaterialDefaults.shapes(
            shape = shape ?: defaultShape,
            selectedShape = selectedShape ?: defaultShape,
            pressedShape = pressedShape ?: defaultShape,
        )
    }
}
