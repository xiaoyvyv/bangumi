package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.material3.IconButton as MaterialIconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Interpolatable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import top.yukonga.miuix.kmp.basic.IconButton as MiuixIconButton
import top.yukonga.miuix.kmp.basic.IconButtonDefaults as MiuixIconButtonDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

/**
 * 显示包含图标内容的操作按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun IconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX && interactionSource != null) {
        MiuixStyledIconButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
            shape = CircleShape,
            content = preservedContent,
        )
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        val contentColor = if (enabled) colors.contentColor else colors.disabledContentColor
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            LocalMiuixContentColor provides contentColor,
        ) {
            MiuixIconButton(
                onClick = onClick,
                modifier = modifier.semantics {
                    role = Role.Button
                    if (!enabled) disabled()
                },
                enabled = enabled,
                backgroundColor = if (enabled) colors.containerColor else colors.disabledContainerColor,
                content = preservedContent,
            )
        }
    } else {
        MaterialIconButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示使用指定形状的图标按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param shape 按钮的形状。
 * @param content 按钮内容。
 */
@Composable
fun IconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    shape: Shape = IconButtonDefaults.standardShape,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledIconButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
            shape = shape,
            content = preservedContent,
        )
    } else {
        MaterialIconButton(onClick, modifier, enabled, colors, interactionSource, shape, preservedContent)
    }
}

/**
 * 显示可根据交互状态改变形状的图标按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param shapes 按钮在不同交互状态下使用的形状。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun IconButton(
    onClick: () -> Unit,
    shapes: IconButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val source = interactionSource ?: remember { MutableInteractionSource() }
        val pressed by source.collectIsPressedAsState()
        val progress by animateFloatAsState(
            targetValue = if (pressed) 1f else 0f,
            animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
            label = "iconButtonShape",
        )
        val shape = if (shapes.shape is CornerBasedShape && shapes.pressedShape is CornerBasedShape) {
            Interpolatable.lerp(shapes.shape, shapes.pressedShape, progress) as Shape
        } else if (pressed) {
            shapes.pressedShape
        } else {
            shapes.shape
        }
        MiuixStyledIconButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = source,
            shape = shape,
            content = preservedContent,
        )
    } else {
        MaterialIconButton(onClick, shapes, modifier, enabled, colors, interactionSource, preservedContent)
    }
}

@Composable
private fun MiuixStyledIconButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    colors: IconButtonColors,
    interactionSource: MutableInteractionSource?,
    shape: Shape,
    content: @Composable () -> Unit,
) {
    val contentColor = if (enabled) colors.contentColor else colors.disabledContentColor
    Surface(
        onClick = onClick,
        modifier = modifier
            .defaultMinSize(
                minWidth = MiuixIconButtonDefaults.MinWidth,
                minHeight = MiuixIconButtonDefaults.MinHeight,
            )
            .semantics { role = Role.Button },
        enabled = enabled,
        shape = shape,
        color = if (enabled) colors.containerColor else colors.disabledContainerColor,
        contentColor = contentColor,
        interactionSource = interactionSource,
    ) {
        Box(contentAlignment = Alignment.Center) { content() }
    }
}
