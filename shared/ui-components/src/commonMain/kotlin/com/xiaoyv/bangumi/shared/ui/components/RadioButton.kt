package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.RadioButton as MaterialRadioButton
import androidx.compose.material3.RadioButtonDefaults as MaterialRadioButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.RadioButton as MiuixRadioButton
import top.yukonga.miuix.kmp.basic.RadioButtonDefaults as MiuixRadioButtonDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 单选按钮的颜色配置。
 */
typealias RadioButtonColors = androidx.compose.material3.RadioButtonColors

/**
 * 单选按钮的默认配置。
 */
object RadioButtonDefaults {
    /**
     * 获取当前界面风格的单选按钮默认颜色。
     */
    @Composable
    fun colors(): RadioButtonColors {
        return if (LocalUiStyle.current == UiStyle.MIUIX) {
            MaterialRadioButtonDefaults.colors(
                selectedColor = MiuixTheme.colorScheme.primary,
                unselectedColor = Color.Transparent,
                disabledSelectedColor = MiuixTheme.colorScheme.disabledPrimary,
                disabledUnselectedColor = Color.Transparent,
            )
        } else {
            MaterialRadioButtonDefaults.colors()
        }
    }

    /**
     * 创建单选按钮的颜色配置，未指定的颜色使用当前界面风格的默认值。
     *
     * @param selectedColor 启用且选中时的颜色。
     * @param unselectedColor 启用且未选中时的颜色。
     * @param disabledSelectedColor 禁用且选中时的颜色。
     * @param disabledUnselectedColor 禁用且未选中时的颜色。
     * @return 单选按钮的颜色配置。
     */
    @Composable
    fun colors(
        selectedColor: Color = Color.Unspecified,
        unselectedColor: Color = Color.Unspecified,
        disabledSelectedColor: Color = Color.Unspecified,
        disabledUnselectedColor: Color = Color.Unspecified,
    ): RadioButtonColors = colors().copy(
        selectedColor = selectedColor,
        unselectedColor = unselectedColor,
        disabledSelectedColor = disabledSelectedColor,
        disabledUnselectedColor = disabledUnselectedColor,
    )
}

/**
 * 显示单选按钮。
 *
 * @param selected 当前是否选中。
 * @param onClick 点击按钮时的回调，为空时仅展示状态。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun RadioButton(
    selected: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: RadioButtonColors = RadioButtonDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val useDefaultColors = colors == RadioButtonDefaults.colors()
        val miuixColors = if (useDefaultColors) {
            MiuixRadioButtonDefaults.radioButtonColors()
        } else {
            MiuixRadioButtonDefaults.radioButtonColors(
                selectedColor = colors.selectedColor,
                disabledSelectedColor = colors.disabledSelectedColor,
            )
        }
        val hapticFeedback = LocalHapticFeedback.current
        val interactionModifier = if (interactionSource != null && onClick != null) {
            modifier.selectable(
                selected = selected,
                onClick = {
                    onClick()
                    hapticFeedback.performHapticFeedback(
                        if (selected) HapticFeedbackType.ToggleOff else HapticFeedbackType.ToggleOn,
                    )
                },
                enabled = enabled,
                role = Role.RadioButton,
                interactionSource = interactionSource,
                indication = LocalIndication.current,
            )
        } else {
            modifier
        }
        val unselectedColor = if (enabled) colors.unselectedColor else colors.disabledUnselectedColor
        val decoratedModifier = if (useDefaultColors || selected || unselectedColor == Color.Transparent) {
            interactionModifier
        } else {
            interactionModifier.drawWithContent {
                drawContent()
                val strokeWidth = 2.dp.toPx()
                val diameter = minOf(size.minDimension, 26.dp.toPx())
                drawCircle(
                    color = unselectedColor,
                    radius = ((diameter - strokeWidth) / 2f).coerceAtLeast(0f),
                    style = Stroke(strokeWidth),
                )
            }
        }
        MiuixRadioButton(
            selected = selected,
            onClick = if (interactionSource == null) onClick else null,
            modifier = decoratedModifier,
            colors = miuixColors,
            enabled = enabled,
        )
    } else {
        MaterialRadioButton(selected, onClick, modifier, enabled, colors, interactionSource)
    }
}
