package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SegmentedButtonDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 分段按钮的默认颜色、形状和图标配置。
 */
object SegmentedButtonDefaults {
    /**
     * 创建当前风格的默认颜色。
     *
     * @return 分段按钮颜色配置。
     */
    @Composable
    fun colors(): SegmentedButtonColors {
        val material = MaterialDefaults.colors()
        if (LocalUiStyle.current != UiStyle.MIUIX) return material
        val scheme = MiuixTheme.colorScheme
        return material.copy(
            activeContainerColor = scheme.secondaryVariant,
            activeContentColor = scheme.onSurface,
            activeBorderColor = Color.Transparent,
            inactiveContainerColor = scheme.surfaceContainer,
            inactiveContentColor = scheme.onSurface,
            inactiveBorderColor = Color.Transparent,
            disabledActiveContainerColor = scheme.secondaryVariant,
            disabledActiveContentColor = scheme.disabledOnSecondaryVariant,
            disabledActiveBorderColor = Color.Transparent,
            disabledInactiveContainerColor = scheme.surfaceContainer,
            disabledInactiveContentColor = scheme.disabledOnSecondaryVariant,
            disabledInactiveBorderColor = Color.Transparent,
        )
    }

    /**
     * 创建支持部分覆盖的分段按钮颜色。
     *
     * @param activeContainerColor 启用且选中时的背景色。
     * @param activeContentColor 启用且选中时的内容颜色。
     * @param activeBorderColor 启用且选中时的边框颜色。
     * @param inactiveContainerColor 启用且未选中时的背景色。
     * @param inactiveContentColor 启用且未选中时的内容颜色。
     * @param inactiveBorderColor 启用且未选中时的边框颜色。
     * @param disabledActiveContainerColor 禁用且选中时的背景色。
     * @param disabledActiveContentColor 禁用且选中时的内容颜色。
     * @param disabledActiveBorderColor 禁用且选中时的边框颜色。
     * @param disabledInactiveContainerColor 禁用且未选中时的背景色。
     * @param disabledInactiveContentColor 禁用且未选中时的内容颜色。
     * @param disabledInactiveBorderColor 禁用且未选中时的边框颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun colors(
        activeContainerColor: Color = Color.Unspecified,
        activeContentColor: Color = Color.Unspecified,
        activeBorderColor: Color = Color.Unspecified,
        inactiveContainerColor: Color = Color.Unspecified,
        inactiveContentColor: Color = Color.Unspecified,
        inactiveBorderColor: Color = Color.Unspecified,
        disabledActiveContainerColor: Color = Color.Unspecified,
        disabledActiveContentColor: Color = Color.Unspecified,
        disabledActiveBorderColor: Color = Color.Unspecified,
        disabledInactiveContainerColor: Color = Color.Unspecified,
        disabledInactiveContentColor: Color = Color.Unspecified,
        disabledInactiveBorderColor: Color = Color.Unspecified,
    ): SegmentedButtonColors = colors().copy(
        activeContainerColor = activeContainerColor,
        activeContentColor = activeContentColor,
        activeBorderColor = activeBorderColor,
        inactiveContainerColor = inactiveContainerColor,
        inactiveContentColor = inactiveContentColor,
        inactiveBorderColor = inactiveBorderColor,
        disabledActiveContainerColor = disabledActiveContainerColor,
        disabledActiveContentColor = disabledActiveContentColor,
        disabledActiveBorderColor = disabledActiveBorderColor,
        disabledInactiveContainerColor = disabledInactiveContainerColor,
        disabledInactiveContentColor = disabledInactiveContentColor,
        disabledInactiveBorderColor = disabledInactiveBorderColor,
    )

    /**
     * 分段按钮容器的基础形状。
     */
    val baseShape: CornerBasedShape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            RoundedCornerShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialDefaults.baseShape
        }

    /**
     * 默认边框宽度。
     */
    val BorderWidth: Dp = MaterialDefaults.BorderWidth

    /**
     * 默认图标尺寸。
     */
    val IconSize: Dp = MaterialDefaults.IconSize

    /**
     * 默认内容内边距。
     */
    val ContentPadding: PaddingValues = MaterialDefaults.ContentPadding

    /**
     * 创建指定位置的分段按钮形状。
     *
     * @param index 当前按钮位置，从零开始。
     * @param count 分段按钮总数。
     * @param baseShape 容器的基础圆角形状。
     * @return 适用于当前位置的形状。
     */
    @Composable
    fun itemShape(index: Int, count: Int, baseShape: CornerBasedShape = this.baseShape): Shape =
        MaterialDefaults.itemShape(index, count, baseShape)

    /**
     * 显示默认的选中图标。
     */
    @Composable
    fun ActiveIcon() {
        MaterialDefaults.ActiveIcon()
    }

    /**
     * 显示选中或未选中状态的图标。
     *
     * @param active 当前按钮是否选中。
     * @param activeContent 选中时的图标内容。
     * @param inactiveContent 未选中时的图标内容。
     */
    @Composable
    fun Icon(
        active: Boolean,
        activeContent: @Composable () -> Unit = { ActiveIcon() },
        inactiveContent: (@Composable () -> Unit)? = null,
    ) {
        MaterialDefaults.Icon(active, activeContent, inactiveContent)
    }

    /**
     * 创建分段按钮边框。
     *
     * @param color 边框颜色。
     * @param width 边框宽度。
     * @return 分段按钮边框。
     */
    fun borderStroke(color: Color, width: Dp = BorderWidth): BorderStroke =
        MaterialDefaults.borderStroke(color, width)
}
