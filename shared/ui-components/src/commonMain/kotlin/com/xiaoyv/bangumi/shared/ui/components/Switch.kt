package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Switch as MaterialSwitch
import androidx.compose.material3.SwitchDefaults as MaterialSwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.toggleableState
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import top.yukonga.miuix.kmp.basic.Switch as MiuixSwitch
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 开关在不同状态下使用的颜色。
 */
typealias SwitchColors = androidx.compose.material3.SwitchColors

/**
 * 开关的默认配置。
 */
object SwitchDefaults {
    /**
     * 开关滑块中图标的默认尺寸。
     */
    val IconSize = MaterialSwitchDefaults.IconSize

    /**
     * 获取当前界面风格的开关默认颜色。
     */
    @Composable
    fun colors(): SwitchColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialSwitchDefaults.colors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialSwitchDefaults.colors(
            checkedThumbColor = scheme.onPrimary,
            checkedTrackColor = scheme.primary,
            checkedBorderColor = Color.Transparent,
            checkedIconColor = scheme.primary,
            uncheckedThumbColor = scheme.onSecondary,
            uncheckedTrackColor = scheme.secondary,
            uncheckedBorderColor = Color.Transparent,
            uncheckedIconColor = scheme.secondary,
            disabledCheckedThumbColor = scheme.disabledOnPrimary,
            disabledCheckedTrackColor = scheme.disabledPrimary,
            disabledCheckedBorderColor = Color.Transparent,
            disabledCheckedIconColor = scheme.disabledPrimary,
            disabledUncheckedThumbColor = scheme.disabledOnSecondary,
            disabledUncheckedTrackColor = scheme.disabledSecondary,
            disabledUncheckedBorderColor = Color.Transparent,
            disabledUncheckedIconColor = scheme.disabledSecondary,
        )
    }

    /**
     * 创建开关颜色配置，未指定的颜色使用当前界面风格的默认值。
     *
     * @param checkedThumbColor 启用且选中时的滑块颜色。
     * @param checkedTrackColor 启用且选中时的轨道颜色。
     * @param checkedBorderColor 启用且选中时的边框颜色。
     * @param checkedIconColor 启用且选中时的图标颜色。
     * @param uncheckedThumbColor 启用且未选中时的滑块颜色。
     * @param uncheckedTrackColor 启用且未选中时的轨道颜色。
     * @param uncheckedBorderColor 启用且未选中时的边框颜色。
     * @param uncheckedIconColor 启用且未选中时的图标颜色。
     * @param disabledCheckedThumbColor 禁用且选中时的滑块颜色。
     * @param disabledCheckedTrackColor 禁用且选中时的轨道颜色。
     * @param disabledCheckedBorderColor 禁用且选中时的边框颜色。
     * @param disabledCheckedIconColor 禁用且选中时的图标颜色。
     * @param disabledUncheckedThumbColor 禁用且未选中时的滑块颜色。
     * @param disabledUncheckedTrackColor 禁用且未选中时的轨道颜色。
     * @param disabledUncheckedBorderColor 禁用且未选中时的边框颜色。
     * @param disabledUncheckedIconColor 禁用且未选中时的图标颜色。
     * @return 开关颜色配置。
     */
    @Composable
    fun colors(
        checkedThumbColor: Color = colors().checkedThumbColor,
        checkedTrackColor: Color = colors().checkedTrackColor,
        checkedBorderColor: Color = colors().checkedBorderColor,
        checkedIconColor: Color = colors().checkedIconColor,
        uncheckedThumbColor: Color = colors().uncheckedThumbColor,
        uncheckedTrackColor: Color = colors().uncheckedTrackColor,
        uncheckedBorderColor: Color = colors().uncheckedBorderColor,
        uncheckedIconColor: Color = colors().uncheckedIconColor,
        disabledCheckedThumbColor: Color = colors().disabledCheckedThumbColor,
        disabledCheckedTrackColor: Color = colors().disabledCheckedTrackColor,
        disabledCheckedBorderColor: Color = colors().disabledCheckedBorderColor,
        disabledCheckedIconColor: Color = colors().disabledCheckedIconColor,
        disabledUncheckedThumbColor: Color = colors().disabledUncheckedThumbColor,
        disabledUncheckedTrackColor: Color = colors().disabledUncheckedTrackColor,
        disabledUncheckedBorderColor: Color = colors().disabledUncheckedBorderColor,
        disabledUncheckedIconColor: Color = colors().disabledUncheckedIconColor,
    ): SwitchColors = MaterialSwitchDefaults.colors(
        checkedThumbColor = checkedThumbColor,
        checkedTrackColor = checkedTrackColor,
        checkedBorderColor = checkedBorderColor,
        checkedIconColor = checkedIconColor,
        uncheckedThumbColor = uncheckedThumbColor,
        uncheckedTrackColor = uncheckedTrackColor,
        uncheckedBorderColor = uncheckedBorderColor,
        uncheckedIconColor = uncheckedIconColor,
        disabledCheckedThumbColor = disabledCheckedThumbColor,
        disabledCheckedTrackColor = disabledCheckedTrackColor,
        disabledCheckedBorderColor = disabledCheckedBorderColor,
        disabledCheckedIconColor = disabledCheckedIconColor,
        disabledUncheckedThumbColor = disabledUncheckedThumbColor,
        disabledUncheckedTrackColor = disabledUncheckedTrackColor,
        disabledUncheckedBorderColor = disabledUncheckedBorderColor,
        disabledUncheckedIconColor = disabledUncheckedIconColor,
    )
}

/**
 * 显示可切换的开关。
 *
 * @param checked 当前是否选中。
 * @param onCheckedChange 状态变化时的回调，为空时开关只展示状态。
 * @param modifier 应用于开关的修饰符。
 * @param thumbContent 滑块内显示的内容。
 * @param enabled 是否允许操作。
 * @param colors 开关在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun Switch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    thumbContent: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
    colors: SwitchColors = SwitchDefaults.colors(),
    interactionSource: MutableInteractionSource? = null,
) {
    val movableThumbContent = rememberMovableOptionalSlot(thumbContent)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        if (thumbContent == null && interactionSource == null && colors == SwitchDefaults.colors()) {
            MiuixSwitch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                modifier = modifier,
                enabled = enabled,
            )
        } else {
            MiuixSwitchWithSlots(
                checked = checked,
                onCheckedChange = onCheckedChange,
                modifier = modifier,
                thumbContent = movableThumbContent,
                enabled = enabled,
                colors = colors,
                interactionSource = interactionSource,
            )
        }
    } else {
        MaterialSwitch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = modifier,
            thumbContent = movableThumbContent,
            enabled = enabled,
            colors = colors,
            interactionSource = interactionSource,
        )
    }
}

@Composable
private fun MiuixSwitchWithSlots(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier,
    thumbContent: (@Composable () -> Unit)?,
    enabled: Boolean,
    colors: SwitchColors,
    interactionSource: MutableInteractionSource?,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val useDefaultColors = colors == SwitchDefaults.colors()
    val scheme = MiuixTheme.colorScheme
    val thumbColor = when {
        useDefaultColors && !enabled && checked -> scheme.disabledOnPrimary
        useDefaultColors && !enabled -> scheme.disabledOnSecondary
        useDefaultColors && checked -> scheme.onPrimary
        useDefaultColors -> scheme.onSecondary
        !enabled && checked -> colors.disabledCheckedThumbColor
        !enabled -> colors.disabledUncheckedThumbColor
        checked -> colors.checkedThumbColor
        else -> colors.uncheckedThumbColor
    }
    val trackColor = when {
        useDefaultColors && !enabled && checked -> scheme.disabledPrimary
        useDefaultColors && !enabled -> scheme.disabledSecondary
        useDefaultColors && checked -> scheme.primary
        useDefaultColors -> scheme.secondary
        !enabled && checked -> colors.disabledCheckedTrackColor
        !enabled -> colors.disabledUncheckedTrackColor
        checked -> colors.checkedTrackColor
        else -> colors.uncheckedTrackColor
    }
    val borderColor = if (useDefaultColors) {
        Color.Transparent
    } else {
        when {
            !enabled && checked -> colors.disabledCheckedBorderColor
            !enabled -> colors.disabledUncheckedBorderColor
            checked -> colors.checkedBorderColor
            else -> colors.uncheckedBorderColor
        }
    }
    val iconColor = when {
        !enabled && checked -> colors.disabledCheckedIconColor
        !enabled -> colors.disabledUncheckedIconColor
        checked -> colors.checkedIconColor
        else -> colors.uncheckedIconColor
    }
    val animatedThumbColor by animateColorAsState(thumbColor, label = "switchThumbColor")
    val animatedTrackColor by animateColorAsState(trackColor, label = "switchTrackColor")
    val animatedBorderColor by animateColorAsState(borderColor, label = "switchBorderColor")
    val animatedPosition by animateFloatAsState(if (checked) 1f else 0f, label = "switchPosition")
    var dragging by remember { mutableStateOf(false) }
    var dragPosition by remember { mutableFloatStateOf(0f) }
    val travelPx = with(LocalDensity.current) { 21.dp.toPx() }
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val hapticFeedback = LocalHapticFeedback.current
    val currentChecked by rememberUpdatedState(checked)
    val currentOnCheckedChange by rememberUpdatedState(onCheckedChange)
    val currentHapticFeedback by rememberUpdatedState(hapticFeedback)
    val dragSource = remember(source) {
        SwitchDragInteractionSource(source) { released ->
            if (dragging) {
                val value = dragPosition >= 0.5f
                dragging = false
                if (released && value != currentChecked) {
                    currentOnCheckedChange?.invoke(value)
                    currentHapticFeedback.performHapticFeedback(
                        if (value) HapticFeedbackType.ToggleOn else HapticFeedbackType.ToggleOff,
                    )
                }
            }
        }
    }
    val draggableState = rememberDraggableState { delta ->
        dragPosition = (dragPosition + delta / travelPx).coerceIn(0f, 1f)
    }
    val toggleModifier = if (onCheckedChange != null) {
        Modifier.toggleable(
            value = checked,
            enabled = enabled,
            role = Role.Switch,
            interactionSource = source,
            indication = LocalIndication.current,
            onValueChange = { value ->
                onCheckedChange(value)
                hapticFeedback.performHapticFeedback(
                    if (value) HapticFeedbackType.ToggleOn else HapticFeedbackType.ToggleOff,
                )
            },
        )
    } else {
        Modifier.semantics {
            role = Role.Switch
            toggleableState = ToggleableState(checked)
            if (!enabled) disabled()
        }
    }
    Box(
        modifier = modifier
            .wrapContentSize(Alignment.Center)
            .size(width = 49.dp, height = 28.dp)
            .clip(CircleShape)
            .background(animatedTrackColor)
            .border(1.dp, animatedBorderColor, CircleShape)
            .then(toggleModifier),
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .align(Alignment.CenterStart)
                .offset {
                    val position = if (dragging) dragPosition else animatedPosition
                    IntOffset((4.dp.toPx() + position * travelPx).roundToInt(), 0)
                }
                .draggable(
                    state = draggableState,
                    orientation = Orientation.Horizontal,
                    enabled = enabled && onCheckedChange != null,
                    interactionSource = dragSource,
                    reverseDirection = isRtl,
                    onDragStarted = {
                        dragPosition = animatedPosition
                        dragging = true
                    },
                )
                .background(animatedThumbColor, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            if (thumbContent != null) {
                CompositionLocalProvider(
                    LocalContentColor provides iconColor,
                    LocalMiuixContentColor provides iconColor,
                    content = thumbContent,
                )
            }
        }
    }
}

private class SwitchDragInteractionSource(
    private val source: MutableInteractionSource,
    private val finishDrag: (Boolean) -> Unit,
) : MutableInteractionSource by source {
    override suspend fun emit(interaction: Interaction) {
        finishIfNeeded(interaction)
        source.emit(interaction)
    }

    override fun tryEmit(interaction: Interaction): Boolean {
        finishIfNeeded(interaction)
        return source.tryEmit(interaction)
    }

    private fun finishIfNeeded(interaction: Interaction) {
        when (interaction) {
            is DragInteraction.Stop -> finishDrag(true)
            is DragInteraction.Cancel -> finishDrag(false)
        }
    }
}
