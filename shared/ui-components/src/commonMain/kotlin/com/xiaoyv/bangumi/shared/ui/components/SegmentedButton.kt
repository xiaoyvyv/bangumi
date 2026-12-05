package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SegmentedButton as MaterialSegmentedButton
import androidx.compose.material3.SingleChoiceSegmentedButtonRow as MaterialSingleChoiceSegmentedButtonRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

/**
 * 单选分段按钮容器的内容作用域。
 */
typealias SingleChoiceSegmentedButtonRowScope = androidx.compose.material3.SingleChoiceSegmentedButtonRowScope

/**
 * 分段按钮的颜色配置。
 */
typealias SegmentedButtonColors = androidx.compose.material3.SegmentedButtonColors

/**
 * 显示一组只能选择一项的分段按钮。
 *
 * @param modifier 应用于容器的修饰符。
 * @param space 相邻按钮边框的重叠宽度。
 * @param content 分段按钮内容。
 */
@Composable
fun SingleChoiceSegmentedButtonRow(
    modifier: Modifier = Modifier,
    space: Dp = SegmentedButtonDefaults.BorderWidth,
    content: @Composable SingleChoiceSegmentedButtonRowScope.() -> Unit,
) {
    MaterialSingleChoiceSegmentedButtonRow(modifier = modifier, space = space, content = content)
}

/**
 * 显示单选分段按钮。
 *
 * @param selected 当前按钮是否选中。
 * @param onClick 用户点击按钮时的回调。
 * @param shape 按钮的形状。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 不同状态下的颜色。
 * @param border 按钮的边框。
 * @param contentPadding 内容的内边距。
 * @param interactionSource 用于观察交互状态的交互源。
 * @param icon 按钮的图标插槽。
 * @param label 按钮的文本插槽。
 */
@Composable
fun SingleChoiceSegmentedButtonRowScope.SegmentedButton(
    selected: Boolean,
    onClick: () -> Unit,
    shape: Shape,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: SegmentedButtonColors = SegmentedButtonDefaults.colors(),
    border: BorderStroke = SegmentedButtonDefaults.borderStroke(segmentedBorderColor(colors, enabled, selected)),
    contentPadding: PaddingValues = SegmentedButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    icon: @Composable () -> Unit = { SegmentedButtonDefaults.Icon(selected) },
    label: @Composable () -> Unit,
) {

    val preservedIcon = rememberMovableSlot(icon)
    val preservedLabel = rememberMovableSlot(label)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val contentColor = segmentedContentColor(colors, enabled, selected)
        val containerColor = segmentedContainerColor(colors, enabled, selected)
        MiuixSurface(
            onClick = onClick,
            modifier = modifier
                .weight(1f)
                .defaultMinSize(minWidth = 48.dp, minHeight = 40.dp)
                .semantics {
                    this.selected = selected
                    role = Role.RadioButton
                },
            enabled = enabled,
            shape = shape,
            color = containerColor,
            contentColor = contentColor,
            border = border,
            interactionSource = interactionSource,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalMiuixContentColor provides contentColor,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(contentPadding),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    preservedIcon()
                    preservedLabel()
                }
            }
        }
    } else {
        MaterialSegmentedButton(
            selected = selected,
            onClick = onClick,
            shape = shape,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            icon = preservedIcon,
            label = preservedLabel,
        )
    }
}

private fun segmentedBorderColor(colors: SegmentedButtonColors, enabled: Boolean, selected: Boolean): Color =
    when {
        enabled && selected -> colors.activeBorderColor
        enabled -> colors.inactiveBorderColor
        selected -> colors.disabledActiveBorderColor
        else -> colors.disabledInactiveBorderColor
    }

private fun segmentedContentColor(colors: SegmentedButtonColors, enabled: Boolean, selected: Boolean): Color =
    when {
        enabled && selected -> colors.activeContentColor
        enabled -> colors.inactiveContentColor
        selected -> colors.disabledActiveContentColor
        else -> colors.disabledInactiveContentColor
    }

private fun segmentedContainerColor(colors: SegmentedButtonColors, enabled: Boolean, selected: Boolean): Color =
    when {
        enabled && selected -> colors.activeContainerColor
        enabled -> colors.inactiveContainerColor
        selected -> colors.disabledActiveContainerColor
        else -> colors.disabledInactiveContainerColor
    }
