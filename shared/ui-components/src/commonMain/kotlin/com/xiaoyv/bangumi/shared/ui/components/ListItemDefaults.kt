package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ListItemDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 列表项的默认颜色、形状和布局配置。
 */
object ListItemDefaults {
    /**
     * 列表项内容的默认内边距。
     */
    val ContentPadding: PaddingValues
        get() = MaterialDefaults.ContentPadding

    /**
     * 列表项的默认阴影高度。
     */
    @Deprecated("请使用 elevation。")
    @Suppress("DEPRECATION")
    val Elevation: Dp = MaterialDefaults.Elevation

    /**
     * 列表项的默认形状。
     */
    @Deprecated("请使用 shapes。")
    val shape: Shape
        @Suppress("DEPRECATION")
        @Composable
        get() = MaterialDefaults.shape

    /**
     * 列表项的默认背景色。
     */
    val containerColor: Color
        @Composable
        get() = colors().containerColor

    /**
     * 列表项的默认内容颜色。
     */
    val contentColor: Color
        @Composable
        get() = colors().contentColor

    /**
     * 创建当前风格的列表项颜色。
     *
     * @return 列表项颜色配置。
     */
    @Composable
    fun colors(): ListItemColors = styleColors(MaterialDefaults.colors(), segmented = false)

    /**
     * 创建当前风格的分组列表项颜色。
     *
     * @return 分组列表项颜色配置。
     */
    @Composable
    fun segmentedColors(): ListItemColors = styleColors(MaterialDefaults.segmentedColors(), segmented = true)

    @Composable
    private fun styleColors(material: ListItemColors, segmented: Boolean): ListItemColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) return material
        val scheme = MiuixTheme.colorScheme
        val background = if (segmented) scheme.surfaceContainer else Color.Transparent
        val foreground = scheme.onBackground
        val summary = scheme.onSurfaceVariantSummary
        val disabled = scheme.disabledOnSecondaryVariant
        return material.copy(
            containerColor = background,
            contentColor = foreground,
            leadingContentColor = foreground,
            trailingContentColor = summary,
            overlineContentColor = summary,
            supportingContentColor = summary,
            disabledContainerColor = background,
            disabledContentColor = disabled,
            disabledLeadingContentColor = disabled,
            disabledTrailingContentColor = disabled,
            disabledOverlineContentColor = disabled,
            disabledSupportingContentColor = disabled,
            selectedContainerColor = background,
            selectedContentColor = foreground,
            selectedLeadingContentColor = foreground,
            selectedTrailingContentColor = summary,
            selectedOverlineContentColor = summary,
            selectedSupportingContentColor = summary,
            draggedContainerColor = background,
            draggedContentColor = foreground,
            draggedLeadingContentColor = foreground,
            draggedTrailingContentColor = summary,
            draggedOverlineContentColor = summary,
            draggedSupportingContentColor = summary,
        )
    }

    /**
     * 创建支持部分覆盖的列表项颜色。
     *
     * @param containerColor 默认背景颜色。
     * @param contentColor 默认主要内容颜色。
     * @param leadingContentColor 默认前置内容颜色。
     * @param trailingContentColor 默认后置内容颜色。
     * @param overlineContentColor 默认上方内容颜色。
     * @param supportingContentColor 默认辅助内容颜色。
     * @param disabledContainerColor 禁用时的背景颜色。
     * @param disabledContentColor 禁用时的主要内容颜色。
     * @param disabledLeadingContentColor 禁用时的前置内容颜色。
     * @param disabledTrailingContentColor 禁用时的后置内容颜色。
     * @param disabledOverlineContentColor 禁用时的上方内容颜色。
     * @param disabledSupportingContentColor 禁用时的辅助内容颜色。
     * @param selectedContainerColor 选中时的背景颜色。
     * @param selectedContentColor 选中时的主要内容颜色。
     * @param selectedLeadingContentColor 选中时的前置内容颜色。
     * @param selectedTrailingContentColor 选中时的后置内容颜色。
     * @param selectedOverlineContentColor 选中时的上方内容颜色。
     * @param selectedSupportingContentColor 选中时的辅助内容颜色。
     * @param draggedContainerColor 拖动时的背景颜色。
     * @param draggedContentColor 拖动时的主要内容颜色。
     * @param draggedLeadingContentColor 拖动时的前置内容颜色。
     * @param draggedTrailingContentColor 拖动时的后置内容颜色。
     * @param draggedOverlineContentColor 拖动时的上方内容颜色。
     * @param draggedSupportingContentColor 拖动时的辅助内容颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun colors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        leadingContentColor: Color = Color.Unspecified,
        trailingContentColor: Color = Color.Unspecified,
        overlineContentColor: Color = Color.Unspecified,
        supportingContentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
        disabledLeadingContentColor: Color = Color.Unspecified,
        disabledTrailingContentColor: Color = Color.Unspecified,
        disabledOverlineContentColor: Color = Color.Unspecified,
        disabledSupportingContentColor: Color = Color.Unspecified,
        selectedContainerColor: Color = Color.Unspecified,
        selectedContentColor: Color = Color.Unspecified,
        selectedLeadingContentColor: Color = Color.Unspecified,
        selectedTrailingContentColor: Color = Color.Unspecified,
        selectedOverlineContentColor: Color = Color.Unspecified,
        selectedSupportingContentColor: Color = Color.Unspecified,
        draggedContainerColor: Color = Color.Unspecified,
        draggedContentColor: Color = Color.Unspecified,
        draggedLeadingContentColor: Color = Color.Unspecified,
        draggedTrailingContentColor: Color = Color.Unspecified,
        draggedOverlineContentColor: Color = Color.Unspecified,
        draggedSupportingContentColor: Color = Color.Unspecified,
    ): ListItemColors = colors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        leadingContentColor = leadingContentColor,
        trailingContentColor = trailingContentColor,
        overlineContentColor = overlineContentColor,
        supportingContentColor = supportingContentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        disabledLeadingContentColor = disabledLeadingContentColor,
        disabledTrailingContentColor = disabledTrailingContentColor,
        disabledOverlineContentColor = disabledOverlineContentColor,
        disabledSupportingContentColor = disabledSupportingContentColor,
        selectedContainerColor = selectedContainerColor,
        selectedContentColor = selectedContentColor,
        selectedLeadingContentColor = selectedLeadingContentColor,
        selectedTrailingContentColor = selectedTrailingContentColor,
        selectedOverlineContentColor = selectedOverlineContentColor,
        selectedSupportingContentColor = selectedSupportingContentColor,
        draggedContainerColor = draggedContainerColor,
        draggedContentColor = draggedContentColor,
        draggedLeadingContentColor = draggedLeadingContentColor,
        draggedTrailingContentColor = draggedTrailingContentColor,
        draggedOverlineContentColor = draggedOverlineContentColor,
        draggedSupportingContentColor = draggedSupportingContentColor,
    )

    /**
     * 创建支持部分覆盖的列表项颜色。
     *
     * @param containerColor 默认背景颜色。
     * @param contentColor 默认主要内容颜色。
     * @param leadingContentColor 默认前置内容颜色。
     * @param trailingContentColor 默认后置内容颜色。
     * @param overlineContentColor 默认上方内容颜色。
     * @param supportingContentColor 默认辅助内容颜色。
     * @param disabledContainerColor 禁用时的背景颜色。
     * @param disabledContentColor 禁用时的主要内容颜色。
     * @param disabledLeadingContentColor 禁用时的前置内容颜色。
     * @param disabledTrailingContentColor 禁用时的后置内容颜色。
     * @param disabledOverlineContentColor 禁用时的上方内容颜色。
     * @param disabledSupportingContentColor 禁用时的辅助内容颜色。
     * @param selectedContainerColor 选中时的背景颜色。
     * @param selectedContentColor 选中时的主要内容颜色。
     * @param selectedLeadingContentColor 选中时的前置内容颜色。
     * @param selectedTrailingContentColor 选中时的后置内容颜色。
     * @param selectedOverlineContentColor 选中时的上方内容颜色。
     * @param selectedSupportingContentColor 选中时的辅助内容颜色。
     * @param draggedContainerColor 拖动时的背景颜色。
     * @param draggedContentColor 拖动时的主要内容颜色。
     * @param draggedLeadingContentColor 拖动时的前置内容颜色。
     * @param draggedTrailingContentColor 拖动时的后置内容颜色。
     * @param draggedOverlineContentColor 拖动时的上方内容颜色。
     * @param draggedSupportingContentColor 拖动时的辅助内容颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun segmentedColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        leadingContentColor: Color = Color.Unspecified,
        trailingContentColor: Color = Color.Unspecified,
        overlineContentColor: Color = Color.Unspecified,
        supportingContentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
        disabledLeadingContentColor: Color = Color.Unspecified,
        disabledTrailingContentColor: Color = Color.Unspecified,
        disabledOverlineContentColor: Color = Color.Unspecified,
        disabledSupportingContentColor: Color = Color.Unspecified,
        selectedContainerColor: Color = Color.Unspecified,
        selectedContentColor: Color = Color.Unspecified,
        selectedLeadingContentColor: Color = Color.Unspecified,
        selectedTrailingContentColor: Color = Color.Unspecified,
        selectedOverlineContentColor: Color = Color.Unspecified,
        selectedSupportingContentColor: Color = Color.Unspecified,
        draggedContainerColor: Color = Color.Unspecified,
        draggedContentColor: Color = Color.Unspecified,
        draggedLeadingContentColor: Color = Color.Unspecified,
        draggedTrailingContentColor: Color = Color.Unspecified,
        draggedOverlineContentColor: Color = Color.Unspecified,
        draggedSupportingContentColor: Color = Color.Unspecified,
    ): ListItemColors = segmentedColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        leadingContentColor = leadingContentColor,
        trailingContentColor = trailingContentColor,
        overlineContentColor = overlineContentColor,
        supportingContentColor = supportingContentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
        disabledLeadingContentColor = disabledLeadingContentColor,
        disabledTrailingContentColor = disabledTrailingContentColor,
        disabledOverlineContentColor = disabledOverlineContentColor,
        disabledSupportingContentColor = disabledSupportingContentColor,
        selectedContainerColor = selectedContainerColor,
        selectedContentColor = selectedContentColor,
        selectedLeadingContentColor = selectedLeadingContentColor,
        selectedTrailingContentColor = selectedTrailingContentColor,
        selectedOverlineContentColor = selectedOverlineContentColor,
        selectedSupportingContentColor = selectedSupportingContentColor,
        draggedContainerColor = draggedContainerColor,
        draggedContentColor = draggedContentColor,
        draggedLeadingContentColor = draggedLeadingContentColor,
        draggedTrailingContentColor = draggedTrailingContentColor,
        draggedOverlineContentColor = draggedOverlineContentColor,
        draggedSupportingContentColor = draggedSupportingContentColor,
    )

    /**
     * 按兼容旧版的参数创建列表项颜色。
     *
     * @param containerColor 背景颜色。
     * @param headlineColor 主要内容颜色。
     * @param leadingIconColor 前置图标颜色。
     * @param overlineColor 上方内容颜色。
     * @param supportingColor 辅助内容颜色。
     * @param trailingIconColor 后置图标颜色。
     * @param disabledHeadlineColor 禁用的主要内容颜色。
     * @param disabledLeadingIconColor 禁用的前置图标颜色。
     * @param disabledTrailingIconColor 禁用的后置图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun colors(
        containerColor: Color = Color.Unspecified,
        headlineColor: Color = Color.Unspecified,
        leadingIconColor: Color = Color.Unspecified,
        overlineColor: Color = Color.Unspecified,
        supportingColor: Color = Color.Unspecified,
        trailingIconColor: Color = Color.Unspecified,
        disabledHeadlineColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingIconColor: Color = Color.Unspecified,
    ): ListItemColors = colors().copy(
        containerColor = containerColor,
        contentColor = headlineColor,
        leadingContentColor = leadingIconColor,
        overlineContentColor = overlineColor,
        supportingContentColor = supportingColor,
        trailingContentColor = trailingIconColor,
        disabledContentColor = disabledHeadlineColor,
        disabledLeadingContentColor = disabledLeadingIconColor,
        disabledTrailingContentColor = disabledTrailingIconColor,
    )

    /**
     * 创建列表项的交互形状。
     *
     * @param shape 默认形状。
     * @param selectedShape 选中时的形状。
     * @param pressedShape 按下时的形状。
     * @param focusedShape 聚焦时的形状。
     * @param hoveredShape 悬停时的形状。
     * @param draggedShape 拖动时的形状。
     * @return 列表项形状配置。
     */
    @Composable
    fun shapes(
        shape: Shape? = null,
        selectedShape: Shape? = null,
        pressedShape: Shape? = null,
        focusedShape: Shape? = null,
        hoveredShape: Shape? = null,
        draggedShape: Shape? = null,
    ): ListItemShapes = MaterialDefaults.shapes(
        shape = shape,
        selectedShape = selectedShape,
        pressedShape = pressedShape,
        focusedShape = focusedShape,
        hoveredShape = hoveredShape,
        draggedShape = draggedShape,
    )

    /**
     * 根据位置创建分组列表项形状。
     *
     * @param index 当前列表项的位置，从零开始。
     * @param count 列表项总数。
     * @param defaultShapes 未调整位置时的形状。
     * @return 适用于当前位置的形状配置。
     */
    @Composable
    fun segmentedShapes(
        index: Int,
        count: Int,
        defaultShapes: ListItemShapes = shapes(),
    ): ListItemShapes = MaterialDefaults.segmentedShapes(index, count, defaultShapes)

    /**
     * 创建列表项的阴影配置。
     *
     * @param elevation 默认阴影高度。
     * @param draggedElevation 拖动时的阴影高度。
     * @return 列表项阴影配置。
     */
    fun elevation(
        elevation: Dp = MaterialDefaults.elevation().elevation,
        draggedElevation: Dp = MaterialDefaults.elevation().draggedElevation,
    ): ListItemElevation = MaterialDefaults.elevation(elevation, draggedElevation)

    /**
     * 分组列表项之间的默认间距。
     */
    val SegmentedGap: Dp = MaterialDefaults.SegmentedGap

    /**
     * 获取列表项内容的默认垂直对齐方式。
     *
     * @return 随列表项高度变化的对齐方式。
     */
    @Composable
    fun verticalAlignment(): Alignment.Vertical = MaterialDefaults.verticalAlignment()
}
