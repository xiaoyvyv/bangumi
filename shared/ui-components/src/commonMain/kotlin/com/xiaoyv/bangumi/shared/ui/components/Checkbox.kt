package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.selection.triStateToggleable
import androidx.compose.material3.Checkbox as MaterialCheckbox
import androidx.compose.material3.CheckboxDefaults as MaterialCheckboxDefaults
import androidx.compose.material3.TriStateCheckbox as MaterialTriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Checkbox as MiuixCheckbox
import top.yukonga.miuix.kmp.basic.CheckboxDefaults as MiuixCheckboxDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 复选框的颜色配置。
 */
typealias CheckboxColors = androidx.compose.material3.CheckboxColors

/**
 * 复选框的默认配置。
 */
object CheckboxDefaults {
    /**
     * 获取当前界面风格的复选框默认颜色。
     */
    @Composable
    fun colors(): CheckboxColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialCheckboxDefaults.colors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialCheckboxDefaults.colors(
            checkedCheckmarkColor = scheme.onPrimary,
            uncheckedCheckmarkColor = scheme.secondary,
            disabledCheckmarkColor = scheme.disabledOnPrimary,
            checkedBoxColor = scheme.primary,
            uncheckedBoxColor = scheme.secondary,
            disabledCheckedBoxColor = scheme.disabledPrimary,
            disabledUncheckedBoxColor = scheme.disabledSecondary,
            disabledIndeterminateBoxColor = scheme.disabledPrimary,
            checkedBorderColor = Color.Transparent,
            uncheckedBorderColor = Color.Transparent,
            disabledBorderColor = Color.Transparent,
            disabledUncheckedBorderColor = Color.Transparent,
            disabledIndeterminateBorderColor = Color.Transparent,
        )
    }

    /**
     * 使用常用颜色创建复选框配置，未指定的颜色使用当前界面风格的默认值。
     *
     * @param checkedColor 启用且选中时的背景和边框颜色。
     * @param uncheckedColor 启用且未选中时的边框颜色。
     * @param checkmarkColor 选中标记的颜色。
     * @param disabledCheckedColor 禁用且选中时的背景和边框颜色。
     * @param disabledUncheckedColor 禁用且未选中时的边框颜色。
     * @param disabledIndeterminateColor 禁用且状态不确定时的背景和边框颜色。
     * @return 复选框的颜色配置。
     */
    @Composable
    fun colors(
        checkedColor: Color = Color.Unspecified,
        uncheckedColor: Color = Color.Unspecified,
        checkmarkColor: Color = Color.Unspecified,
        disabledCheckedColor: Color = Color.Unspecified,
        disabledUncheckedColor: Color = Color.Unspecified,
        disabledIndeterminateColor: Color = Color.Unspecified,
    ): CheckboxColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialCheckboxDefaults.colors(
                checkedColor = checkedColor,
                uncheckedColor = uncheckedColor,
                checkmarkColor = checkmarkColor,
                disabledCheckedColor = disabledCheckedColor,
                disabledUncheckedColor = disabledUncheckedColor,
                disabledIndeterminateColor = disabledIndeterminateColor,
            )
        }
        return colors().copy(
            checkedCheckmarkColor = checkmarkColor,
            disabledCheckmarkColor = checkmarkColor,
            checkedBoxColor = checkedColor,
            disabledCheckedBoxColor = disabledCheckedColor,
            disabledIndeterminateBoxColor = disabledIndeterminateColor,
            checkedBorderColor = checkedColor,
            uncheckedBorderColor = uncheckedColor,
            disabledBorderColor = disabledCheckedColor,
            disabledUncheckedBorderColor = disabledUncheckedColor,
            disabledIndeterminateBorderColor = disabledIndeterminateColor,
        )
    }

    /**
     * 分别指定复选框各状态的标记、背景和边框颜色。
     *
     * @param checkedCheckmarkColor 启用且选中时的标记颜色。
     * @param uncheckedCheckmarkColor 启用且未选中时的标记颜色。
     * @param disabledCheckmarkColor 禁用时的标记颜色。
     * @param checkedBoxColor 启用且选中时的背景颜色。
     * @param uncheckedBoxColor 启用且未选中时的背景颜色。
     * @param disabledCheckedBoxColor 禁用且选中时的背景颜色。
     * @param disabledUncheckedBoxColor 禁用且未选中时的背景颜色。
     * @param disabledIndeterminateBoxColor 禁用且状态不确定时的背景颜色。
     * @param checkedBorderColor 启用且选中时的边框颜色。
     * @param uncheckedBorderColor 启用且未选中时的边框颜色。
     * @param disabledBorderColor 禁用且选中时的边框颜色。
     * @param disabledUncheckedBorderColor 禁用且未选中时的边框颜色。
     * @param disabledIndeterminateBorderColor 禁用且状态不确定时的边框颜色。
     * @return 复选框的颜色配置。
     */
    @Composable
    fun colors(
        checkedCheckmarkColor: Color = Color.Unspecified,
        uncheckedCheckmarkColor: Color = Color.Unspecified,
        disabledCheckmarkColor: Color = Color.Unspecified,
        checkedBoxColor: Color = Color.Unspecified,
        uncheckedBoxColor: Color = Color.Unspecified,
        disabledCheckedBoxColor: Color = Color.Unspecified,
        disabledUncheckedBoxColor: Color = Color.Unspecified,
        disabledIndeterminateBoxColor: Color = Color.Unspecified,
        checkedBorderColor: Color = Color.Unspecified,
        uncheckedBorderColor: Color = Color.Unspecified,
        disabledBorderColor: Color = Color.Unspecified,
        disabledUncheckedBorderColor: Color = Color.Unspecified,
        disabledIndeterminateBorderColor: Color = Color.Unspecified,
    ): CheckboxColors = colors().copy(
        checkedCheckmarkColor = checkedCheckmarkColor,
        uncheckedCheckmarkColor = uncheckedCheckmarkColor,
        disabledCheckmarkColor = disabledCheckmarkColor,
        checkedBoxColor = checkedBoxColor,
        uncheckedBoxColor = uncheckedBoxColor,
        disabledCheckedBoxColor = disabledCheckedBoxColor,
        disabledUncheckedBoxColor = disabledUncheckedBoxColor,
        disabledIndeterminateBoxColor = disabledIndeterminateBoxColor,
        checkedBorderColor = checkedBorderColor,
        uncheckedBorderColor = uncheckedBorderColor,
        disabledBorderColor = disabledBorderColor,
        disabledUncheckedBorderColor = disabledUncheckedBorderColor,
        disabledIndeterminateBorderColor = disabledIndeterminateBorderColor,
    )
}

/**
 * 显示二态复选框。
 *
 * @param checked 当前是否选中。
 * @param onCheckedChange 状态变化时的回调，为空时复选框只展示状态。
 * @param modifier 应用于复选框的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 复选框在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun Checkbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckboxDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTriStateCheckbox(
            state = ToggleableState(checked),
            onClick = onCheckedChange?.let { { it(!checked) } },
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
        )
    } else {
        MaterialCheckbox(checked, onCheckedChange, modifier, enabled, colors, interactionSource)
    }
}

/**
 * 显示使用指定线条样式的二态复选框。
 *
 * @param checked 当前是否选中。
 * @param onCheckedChange 状态变化时的回调，为空时复选框只展示状态。
 * @param checkmarkStroke 选中标记的线条样式。
 * @param outlineStroke 复选框轮廓的线条样式。
 * @param modifier 应用于复选框的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 复选框在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun Checkbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    checkmarkStroke: Stroke,
    outlineStroke: Stroke,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckboxDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTriStateCheckbox(
            state = ToggleableState(checked),
            onClick = onCheckedChange?.let { { it(!checked) } },
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
            checkmarkStroke = checkmarkStroke,
            outlineStroke = outlineStroke,
        )
    } else {
        MaterialCheckbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            checkmarkStroke = checkmarkStroke,
            outlineStroke = outlineStroke,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
        )
    }
}

/**
 * 显示可包含不确定状态的复选框。
 *
 * @param state 当前选中状态。
 * @param onClick 点击复选框时的回调，为空时仅展示状态。
 * @param modifier 应用于复选框的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 复选框在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun TriStateCheckbox(
    state: ToggleableState,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckboxDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTriStateCheckbox(
            state = state,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
        )
    } else {
        MaterialTriStateCheckbox(state, onClick, modifier, enabled, colors, interactionSource)
    }
}

/**
 * 显示使用指定线条样式的三态复选框。
 *
 * @param state 当前选中状态。
 * @param onClick 点击复选框时的回调，为空时仅展示状态。
 * @param checkmarkStroke 选中标记的线条样式。
 * @param outlineStroke 复选框轮廓的线条样式。
 * @param modifier 应用于复选框的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 复选框在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun TriStateCheckbox(
    state: ToggleableState,
    onClick: (() -> Unit)?,
    checkmarkStroke: Stroke,
    outlineStroke: Stroke,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: CheckboxColors = CheckboxDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTriStateCheckbox(
            state = state,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
            checkmarkStroke = checkmarkStroke,
            outlineStroke = outlineStroke,
        )
    } else {
        MaterialTriStateCheckbox(
            state = state,
            onClick = onClick,
            checkmarkStroke = checkmarkStroke,
            outlineStroke = outlineStroke,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
        )
    }
}


@Composable
private fun MiuixTriStateCheckbox(
    state: ToggleableState,
    onClick: (() -> Unit)?,
    modifier: Modifier,
    enabled: Boolean,
    colors: CheckboxColors,
    interactionSource: MutableInteractionSource?,
    checkmarkStroke: Stroke? = null,
    outlineStroke: Stroke? = null,
) {
    val useDefaultColors = colors == CheckboxDefaults.colors()
    val isIndeterminate = state == ToggleableState.Indeterminate
    val miuixColors = if (checkmarkStroke != null && useDefaultColors) {
        MiuixCheckboxDefaults.checkboxColors(
            checkedForegroundColor = Color.Transparent,
            uncheckedForegroundColor = Color.Transparent,
            disabledCheckedForegroundColor = Color.Transparent,
            disabledUncheckedForegroundColor = Color.Transparent,
        )
    } else if (useDefaultColors) {
        MiuixCheckboxDefaults.checkboxColors()
    } else {
        MiuixCheckboxDefaults.checkboxColors(
            checkedForegroundColor = if (checkmarkStroke == null) {
                colors.checkedCheckmarkColor
            } else {
                Color.Transparent
            },
            uncheckedForegroundColor = if (checkmarkStroke == null) {
                colors.uncheckedCheckmarkColor
            } else {
                Color.Transparent
            },
            disabledCheckedForegroundColor = if (checkmarkStroke == null) {
                colors.disabledCheckmarkColor
            } else {
                Color.Transparent
            },
            disabledUncheckedForegroundColor = if (checkmarkStroke == null) {
                colors.disabledCheckmarkColor
            } else {
                Color.Transparent
            },
            checkedBackgroundColor = colors.checkedBoxColor,
            uncheckedBackgroundColor = colors.uncheckedBoxColor,
            disabledCheckedBackgroundColor = if (isIndeterminate) {
                colors.disabledIndeterminateBoxColor
            } else {
                colors.disabledCheckedBoxColor
            },
            disabledUncheckedBackgroundColor = colors.disabledUncheckedBoxColor,
        )
    }
    val borderColor = when {
        enabled && state == ToggleableState.Off -> colors.uncheckedBorderColor
        enabled -> colors.checkedBorderColor
        isIndeterminate -> colors.disabledIndeterminateBorderColor
        state == ToggleableState.Off -> colors.disabledUncheckedBorderColor
        else -> colors.disabledBorderColor
    }
    val hapticFeedback = LocalHapticFeedback.current
    val interactionModifier = if (interactionSource != null && onClick != null) {
        modifier.triStateToggleable(
            state = state,
            enabled = enabled,
            role = Role.Checkbox,
            interactionSource = interactionSource,
            indication = LocalIndication.current,
            onClick = {
                onClick()
                hapticFeedback.performHapticFeedback(
                    when (state) {
                        ToggleableState.Off -> HapticFeedbackType.ToggleOn
                        ToggleableState.On -> HapticFeedbackType.ToggleOff
                        ToggleableState.Indeterminate -> HapticFeedbackType.SegmentTick
                    },
                )
            },
        )
    } else {
        modifier
    }
    val markColor = if (useDefaultColors) {
        if (enabled) MiuixTheme.colorScheme.onPrimary else MiuixTheme.colorScheme.disabledOnPrimary
    } else if (enabled) {
        colors.checkedCheckmarkColor
    } else {
        colors.disabledCheckmarkColor
    }
    val decoratedModifier = if (
        checkmarkStroke == null && (useDefaultColors || borderColor == Color.Transparent)
    ) {
        interactionModifier
    } else {
        interactionModifier.drawWithContent {
            drawContent()
            val diameter = minOf(size.minDimension, 26.dp.toPx())
            val center = Offset(size.width / 2f, size.height / 2f)
            val stroke = outlineStroke ?: Stroke(2.dp.toPx())
            if (!useDefaultColors && borderColor != Color.Transparent) {
                drawCircle(
                    color = borderColor,
                    radius = ((diameter - stroke.width) / 2f).coerceAtLeast(0f),
                    center = center,
                    style = stroke,
                )
            }
            if (checkmarkStroke != null && state != ToggleableState.Off) {
                val left = center.x - diameter / 2f
                val top = center.y - diameter / 2f
                val path = Path().apply {
                    if (isIndeterminate) {
                        moveTo(left + diameter * 0.25f, center.y)
                        lineTo(left + diameter * 0.75f, center.y)
                    } else {
                        moveTo(left + diameter * 0.22f, top + diameter * 0.41f)
                        lineTo(left + diameter * 0.45f, top + diameter * 0.65f)
                        lineTo(left + diameter * 0.78f, top + diameter * 0.22f)
                    }
                }
                drawPath(path = path, color = markColor, style = checkmarkStroke)
            }
        }
    }
    MiuixCheckbox(
        state = state,
        onClick = if (interactionSource == null) onClick else null,
        modifier = decoratedModifier,
        colors = miuixColors,
        enabled = enabled,
    )
}
