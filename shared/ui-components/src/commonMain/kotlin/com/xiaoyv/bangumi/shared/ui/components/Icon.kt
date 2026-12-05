package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.Icon as MaterialIcon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorProducer
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import top.yukonga.miuix.kmp.basic.Icon as MiuixIcon

/**
 * 绘制矢量图标，并使用当前界面风格。
 *
 * @param imageVector 图标的矢量图像。
 * @param contentDescription 供无障碍服务使用的图标描述。
 * @param modifier 应用于图标的修饰符。
 * @param tint 应用于图标的颜色。
 */
@Composable
fun Icon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixIcon(imageVector, contentDescription, modifier, tint)
    } else {
        MaterialIcon(imageVector, contentDescription, modifier, tint)
    }
}

/**
 * 绘制位图图标，并使用当前界面风格。
 *
 * @param bitmap 图标的位图。
 * @param contentDescription 供无障碍服务使用的图标描述。
 * @param modifier 应用于图标的修饰符。
 * @param tint 应用于图标的颜色。
 */
@Composable
fun Icon(
    bitmap: ImageBitmap,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixIcon(bitmap, contentDescription, modifier, tint)
    } else {
        MaterialIcon(bitmap, contentDescription, modifier, tint)
    }
}

/**
 * 绘制画笔图标，并使用当前界面风格。
 *
 * @param painter 绘制图标的画笔。
 * @param contentDescription 供无障碍服务使用的图标描述。
 * @param modifier 应用于图标的修饰符。
 * @param tint 应用于图标的颜色。
 */
@Composable
fun Icon(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    tint: Color = LocalContentColor.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixIcon(painter, contentDescription, modifier, tint)
    } else {
        MaterialIcon(painter, contentDescription, modifier, tint)
    }
}

/**
 * 使用动态颜色绘制画笔图标。
 *
 * @param painter 绘制图标的画笔。
 * @param tint 提供图标颜色的函数，为空时保留原始颜色。
 * @param contentDescription 供无障碍服务使用的图标描述。
 * @param modifier 应用于图标的修饰符。
 */
@Composable
fun Icon(
    painter: Painter,
    tint: ColorProducer?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixIcon(painter, tint, contentDescription, modifier)
    } else {
        MaterialIcon(painter, tint, contentDescription, modifier)
    }
}
