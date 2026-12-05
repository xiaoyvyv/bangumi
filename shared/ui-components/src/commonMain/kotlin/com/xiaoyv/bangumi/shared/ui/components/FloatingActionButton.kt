package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton as MaterialFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import top.yukonga.miuix.kmp.basic.FloatingActionButton as MiuixFloatingActionButton
import top.yukonga.miuix.kmp.basic.FloatingActionButtonDefaults as MiuixFloatingActionButtonDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 显示页面的主要悬浮操作。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param shape 按钮的形状。
 * @param containerColor 按钮的背景色。
 * @param contentColor 按钮内容的默认颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun FloatingActionButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = FloatingActionButtonDefaults.shape,
    containerColor: Color = FloatingActionButtonDefaults.containerColor,
    contentColor: Color = contentColorFor(containerColor),
    elevation: FloatingActionButtonElevation = FloatingActionButtonDefaults.elevation(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        elevation == FloatingActionButtonDefaults.elevation() &&
        interactionSource == null
    ) {
        val isDefaultColor = containerColor == FloatingActionButtonDefaults.containerColor
        val miuixContainerColor = if (isDefaultColor) MiuixTheme.colorScheme.primary else containerColor
        val miuixContentColor = if (isDefaultColor && contentColor == contentColorFor(containerColor)) {
            MiuixTheme.colorScheme.onPrimary
        } else {
            contentColor
        }
        MiuixFloatingActionButton(
            onClick = onClick,
            modifier = modifier,
            shape = if (shape == FloatingActionButtonDefaults.shape) CircleShape else shape,
            containerColor = miuixContainerColor,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides miuixContentColor,
                LocalMiuixContentColor provides miuixContentColor,
                content = preservedContent,
            )
        }
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        val source = interactionSource ?: remember { MutableInteractionSource() }
        val shadow by ButtonDefaults.buttonElevation(
            defaultElevation = elevation.defaultElevation,
            pressedElevation = elevation.pressedElevation,
            focusedElevation = elevation.focusedElevation,
            hoveredElevation = elevation.hoveredElevation,
        ).miuixShadowElevation(enabled = true, interactionSource = source)
        val isDefaultColor = containerColor == FloatingActionButtonDefaults.containerColor
        val resolvedColor = if (isDefaultColor) MiuixTheme.colorScheme.primary else containerColor
        val resolvedContentColor = if (isDefaultColor && contentColor == contentColorFor(containerColor)) {
            MiuixTheme.colorScheme.onPrimary
        } else {
            contentColor
        }
        Surface(
            onClick = onClick,
            modifier = modifier.semantics { role = Role.Button },
            shape = if (shape == FloatingActionButtonDefaults.shape) CircleShape else shape,
            color = resolvedColor,
            contentColor = resolvedContentColor,
            tonalElevation = elevation.defaultElevation,
            shadowElevation = shadow,
            interactionSource = source,
        ) {
            Box(
                modifier = Modifier.defaultMinSize(
                    minWidth = MiuixFloatingActionButtonDefaults.MinWidth,
                    minHeight = MiuixFloatingActionButtonDefaults.MinHeight,
                ),
                contentAlignment = Alignment.Center,
                content = { preservedContent() },
            )
        }
    } else {
        MaterialFloatingActionButton(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            containerColor = containerColor,
            contentColor = contentColor,
            elevation = elevation.materialElevation,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}
