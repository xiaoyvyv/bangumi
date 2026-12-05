package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.DividerDefaults as MaterialDividerDefaults
import androidx.compose.material3.HorizontalDivider as MaterialHorizontalDivider
import androidx.compose.material3.VerticalDivider as MaterialVerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.DividerDefaults as MiuixDividerDefaults
import top.yukonga.miuix.kmp.basic.HorizontalDivider as MiuixHorizontalDivider
import top.yukonga.miuix.kmp.basic.VerticalDivider as MiuixVerticalDivider

/**
 * 分隔线的默认值。
 */
object DividerDefaults {
    /**
     * Material 分隔线的默认厚度，可在非组合代码中访问。
     */
    val Thickness: Dp = MaterialDividerDefaults.Thickness

    /**
     * 当前界面风格的分隔线默认厚度。
     */
    val currentThickness: Dp
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixDividerDefaults.Thickness
        } else {
            MaterialDividerDefaults.Thickness
        }

    /**
     * 当前界面风格的分隔线颜色。
     */
    val color: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixDividerDefaults.DividerColor
        } else {
            MaterialDividerDefaults.color
        }
}

/**
 * 绘制水平分隔线。
 *
 * @param modifier 应用于分隔线的修饰符。
 * @param thickness 分隔线的厚度。
 * @param color 分隔线的颜色。
 */
@Composable
fun HorizontalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = DividerDefaults.currentThickness,
    color: Color = DividerDefaults.color,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixHorizontalDivider(modifier, thickness, color)
    } else {
        MaterialHorizontalDivider(modifier, thickness, color)
    }
}

/**
 * 绘制垂直分隔线。
 *
 * @param modifier 应用于分隔线的修饰符。
 * @param thickness 分隔线的厚度。
 * @param color 分隔线的颜色。
 */
@Composable
fun VerticalDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = DividerDefaults.currentThickness,
    color: Color = DividerDefaults.color,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixVerticalDivider(modifier, thickness, color)
    } else {
        MaterialVerticalDivider(modifier, thickness, color)
    }
}
