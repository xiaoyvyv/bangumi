package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.LocalAbsoluteTonalElevation
import androidx.compose.material3.LocalTonalElevationEnabled
import androidx.compose.material3.Surface as MaterialSurface
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface

/**
 * 显示具有背景、形状和内容插槽的容器。
 *
 * @param modifier 应用于容器的修饰符。
 * @param shape 容器的形状。
 * @param color 容器的背景色。
 * @param contentColor 容器内容的默认颜色。
 * @param tonalElevation 容器的色调高度。
 * @param shadowElevation 容器的阴影高度。
 * @param border 容器边框。
 * @param content 容器内容。
 */
@Composable
fun Surface(
    modifier: Modifier = Modifier,
    shape: Shape = RectangleShape,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(color),
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    border: BorderStroke? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val absoluteElevation = LocalAbsoluteTonalElevation.current + tonalElevation
        val elevatedColor = miuixSurfaceColor(color, absoluteElevation)
        MiuixSurface(
            modifier = modifier,
            shape = shape,
            color = elevatedColor,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalAbsoluteTonalElevation provides absoluteElevation,
                content = preservedContent,
            )
        }
    } else {
        MaterialSurface(
            modifier = modifier,
            shape = shape,
            color = color,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
            border = border,
            content = preservedContent,
        )
    }
}

/**
 * 显示具有背景、形状和内容插槽的容器。
 *
 * @param onClick 点击容器时的回调。
 * @param modifier 应用于容器的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 容器的形状。
 * @param color 容器的背景色。
 * @param contentColor 容器内容的默认颜色。
 * @param tonalElevation 容器的色调高度。
 * @param shadowElevation 容器的阴影高度。
 * @param border 容器边框。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 容器内容。
 */
@Composable
fun Surface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RectangleShape,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(color),
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val absoluteElevation = LocalAbsoluteTonalElevation.current + tonalElevation
        val elevatedColor = miuixSurfaceColor(color, absoluteElevation)
        MiuixSurface(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            color = elevatedColor,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
            interactionSource = interactionSource,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalAbsoluteTonalElevation provides absoluteElevation,
                content = preservedContent,
            )
        }
    } else {
        MaterialSurface(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            color = color,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
            border = border,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示具有背景、形状和内容插槽的容器。
 *
 * @param selected 当前是否选中。
 * @param onClick 点击容器时的回调。
 * @param modifier 应用于容器的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 容器的形状。
 * @param color 容器的背景色。
 * @param contentColor 容器内容的默认颜色。
 * @param tonalElevation 容器的色调高度。
 * @param shadowElevation 容器的阴影高度。
 * @param border 容器边框。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 容器内容。
 */
@Composable
fun Surface(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RectangleShape,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(color),
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val absoluteElevation = LocalAbsoluteTonalElevation.current + tonalElevation
        val elevatedColor = miuixSurfaceColor(color, absoluteElevation)
        MiuixSurface(
            onClick = onClick,
            modifier = modifier.semantics { this.selected = selected },
            enabled = enabled,
            shape = shape,
            color = elevatedColor,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
            interactionSource = interactionSource,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalAbsoluteTonalElevation provides absoluteElevation,
                content = preservedContent,
            )
        }
    } else {
        MaterialSurface(
            selected = selected,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            color = color,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
            border = border,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示具有背景、形状和内容插槽的容器。
 *
 * @param checked 当前是否勾选。
 * @param onCheckedChange 勾选状态变化时的回调。
 * @param modifier 应用于容器的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 容器的形状。
 * @param color 容器的背景色。
 * @param contentColor 容器内容的默认颜色。
 * @param tonalElevation 容器的色调高度。
 * @param shadowElevation 容器的阴影高度。
 * @param border 容器边框。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 容器内容。
 */
@Composable
fun Surface(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RectangleShape,
    color: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = contentColorFor(color),
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val absoluteElevation = LocalAbsoluteTonalElevation.current + tonalElevation
        val elevatedColor = miuixSurfaceColor(color, absoluteElevation)
        MiuixSurface(
            onClick = { onCheckedChange(!checked) },
            modifier = modifier.semantics { toggleableState = ToggleableState(checked) },
            enabled = enabled,
            shape = shape,
            color = elevatedColor,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
            interactionSource = interactionSource,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalAbsoluteTonalElevation provides absoluteElevation,
                content = preservedContent,
            )
        }
    } else {
        MaterialSurface(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            color = color,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
            border = border,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}



@Composable
internal fun miuixSurfaceColor(color: Color, absoluteElevation: Dp): Color {
    val colorScheme = MaterialTheme.colorScheme
    return if (color == colorScheme.surface && LocalTonalElevationEnabled.current) {
        colorScheme.surfaceColorAtElevation(absoluteElevation)
    } else {
        color
    }
}
