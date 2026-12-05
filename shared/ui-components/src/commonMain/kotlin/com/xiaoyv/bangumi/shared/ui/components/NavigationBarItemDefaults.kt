package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults as MaterialDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import top.yukonga.miuix.kmp.basic.NavigationBarDefaults as MiuixNavigationBarDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 底部导航项的默认颜色配置。
 */
object NavigationBarItemDefaults {
    /**
     * 创建当前风格的默认导航项颜色。
     *
     * @return 导航项颜色配置。
     */
    @Composable
    fun colors(): NavigationBarItemColors {
        val material = MaterialDefaults.colors()
        if (LocalUiStyle.current != UiStyle.MIUIX) return material
        val contentColor = MiuixTheme.colorScheme.onSurfaceContainer
        val unselectedColor = contentColor.copy(alpha = contentColor.alpha * MiuixNavigationBarDefaults.UnselectedAlpha)
        val disabledColor = contentColor.copy(alpha = contentColor.alpha * 0.38f)
        return material.copy(
            selectedIconColor = contentColor,
            selectedTextColor = contentColor,
            selectedIndicatorColor = Color.Transparent,
            unselectedIconColor = unselectedColor,
            unselectedTextColor = unselectedColor,
            disabledIconColor = disabledColor,
            disabledTextColor = disabledColor,
        )
    }

    /**
     * 创建支持部分覆盖的导航项颜色。
     *
     * @param selectedIconColor 选中时的图标颜色。
     * @param selectedTextColor 选中时的文字颜色。
     * @param indicatorColor 选中指示器的颜色。
     * @param unselectedIconColor 未选中时的图标颜色。
     * @param unselectedTextColor 未选中时的文字颜色。
     * @param disabledIconColor 禁用时的图标颜色。
     * @param disabledTextColor 禁用时的文字颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun colors(
        selectedIconColor: Color = Color.Unspecified,
        selectedTextColor: Color = Color.Unspecified,
        indicatorColor: Color = Color.Unspecified,
        unselectedIconColor: Color = Color.Unspecified,
        unselectedTextColor: Color = Color.Unspecified,
        disabledIconColor: Color = Color.Unspecified,
        disabledTextColor: Color = Color.Unspecified,
    ): NavigationBarItemColors = colors().copy(
        selectedIconColor = selectedIconColor,
        selectedTextColor = selectedTextColor,
        selectedIndicatorColor = indicatorColor,
        unselectedIconColor = unselectedIconColor,
        unselectedTextColor = unselectedTextColor,
        disabledIconColor = disabledIconColor,
        disabledTextColor = disabledTextColor,
    )
}
