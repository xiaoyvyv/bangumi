package com.xiaoyv.bangumi.shared.ui.components

import androidx.annotation.IntRange
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsDraggedAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Slider as MaterialSlider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Slider as MiuixSlider
import top.yukonga.miuix.kmp.basic.SliderDefaults as MiuixSliderDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 滑块的颜色配置。
 */
typealias SliderColors = androidx.compose.material3.SliderColors

/**
 * 滑块状态。
 */
typealias SliderState = androidx.compose.material3.SliderState

/**
 * 显示用于选择范围内数值的滑块。
 *
 * @param value 当前数值。
 * @param onValueChange 数值变化时的回调。
 * @param modifier 应用于滑块的修饰符。
 * @param enabled 是否允许操作。
 * @param valueRange 可选数值的范围。
 * @param steps 范围端点之间的离散步数。
 * @param onValueChangeFinished 用户结束操作时的回调。
 * @param colors 滑块在不同状态下使用的颜色。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun Slider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
    @IntRange(from = 0) steps: Int = 0,
    onValueChangeFinished: (() -> Unit)? = null,
    colors: SliderColors = SliderDefaults.colors(),
    interactionSource: MutableInteractionSource = remember { DefaultSliderInteractionSource() },
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        interactionSource is DefaultSliderInteractionSource &&
        valueRange.start < valueRange.endInclusive
    ) {
        val miuixColors = if (colors == SliderDefaults.colors()) {
            MiuixSliderDefaults.sliderColors()
        } else {
            MiuixSliderDefaults.sliderColors(
                foregroundColor = colors.activeTrackColor,
                disabledForegroundColor = colors.disabledActiveTrackColor,
                backgroundColor = colors.inactiveTrackColor,
                disabledBackgroundColor = colors.disabledInactiveTrackColor,
                thumbColor = colors.thumbColor,
                disabledThumbColor = colors.disabledThumbColor,
                keyPointColor = colors.inactiveTickColor,
                keyPointForegroundColor = colors.activeTickColor,
            )
        }
        MiuixSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            enabled = enabled,
            valueRange = valueRange,
            steps = steps,
            onValueChangeFinished = onValueChangeFinished,
            colors = miuixColors,
        )
    } else if (LocalUiStyle.current == UiStyle.MIUIX && valueRange.start < valueRange.endInclusive) {
        PlatformSlotSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            enabled = enabled,
            onValueChangeFinished = onValueChangeFinished,
            colors = colors,
            interactionSource = interactionSource,
            steps = steps,
            thumb = { MiuixSliderThumb(enabled, colors, interactionSource) },
            track = { MiuixSliderTrack(it, enabled, colors) },
            valueRange = valueRange,
        )
    } else {
        MaterialSlider(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            enabled = enabled,
            valueRange = valueRange,
            steps = steps,
            onValueChangeFinished = onValueChangeFinished,
            colors = colors,
            interactionSource = interactionSource,
        )
    }
}

/**
 * 显示具有自定义手柄和轨道的数值滑块。
 *
 * @param value 当前数值。
 * @param onValueChange 数值变化时的回调。
 * @param modifier 应用于滑块的修饰符。
 * @param enabled 是否允许操作。
 * @param onValueChangeFinished 用户结束操作时的回调。
 * @param colors 滑块的颜色配置。
 * @param interactionSource 用于观察交互状态的交互源。
 * @param steps 范围端点之间的离散步数。
 * @param thumb 手柄插槽。
 * @param track 轨道插槽。
 * @param valueRange 可选数值的范围。
 */
@Composable
fun Slider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    onValueChangeFinished: (() -> Unit)? = null,
    colors: SliderColors = SliderDefaults.colors(),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    @IntRange(from = 0) steps: Int = 0,
    thumb: @Composable (SliderState) -> Unit = {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSliderThumb(enabled, colors, interactionSource)
        } else {
            SliderDefaults.Thumb(interactionSource = interactionSource, colors = colors, enabled = enabled)
        }
    },
    track: @Composable (SliderState) -> Unit = {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSliderTrack(it, enabled, colors)
        } else {
            SliderDefaults.Track(colors = colors, enabled = enabled, sliderState = it)
        }
    },
    valueRange: ClosedFloatingPointRange<Float> = 0f..1f,
) {
    PlatformSlotSlider(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        onValueChangeFinished = onValueChangeFinished,
        colors = colors,
        interactionSource = interactionSource,
        steps = steps,
        thumb = thumb,
        track = track,
        valueRange = valueRange,
    )
}

/**
 * 显示遵循 Miuix 样式的默认滑块手柄。
 *
 * @param enabled 是否允许操作。
 * @param colors 手柄使用的颜色配置。
 * @param interactionSource 用于观察手柄交互状态的交互源。
 * @param modifier 应用于手柄的修饰符。
 */
@Composable
internal fun MiuixSliderThumb(
    enabled: Boolean,
    colors: SliderColors,
    interactionSource: MutableInteractionSource,
    modifier: Modifier = Modifier,
) {
    val useDefaultColors = colors == SliderDefaults.colors()
    val color = when {
        useDefaultColors && enabled -> MiuixTheme.colorScheme.onPrimary
        useDefaultColors -> MiuixTheme.colorScheme.disabledOnPrimary
        enabled -> colors.thumbColor
        else -> colors.disabledThumbColor
    }
    val pressed by interactionSource.collectIsPressedAsState()
    val dragged by interactionSource.collectIsDraggedAsState()
    val scale by animateFloatAsState(if (pressed || dragged) 1.127f else 1f)
    androidx.compose.foundation.layout.Box(
        modifier.size(20.16.dp).scale(scale).background(color, CircleShape),
    )
}

@Composable
private fun MiuixSliderTrack(
    state: SliderState,
    enabled: Boolean,
    colors: SliderColors,
) {
    val useDefaultColors = colors == SliderDefaults.colors()
    val foreground = when {
        useDefaultColors && enabled -> MiuixTheme.colorScheme.primary
        useDefaultColors -> MiuixTheme.colorScheme.disabledPrimarySlider
        enabled -> colors.activeTrackColor
        else -> colors.disabledActiveTrackColor
    }
    val background = when {
        useDefaultColors && enabled -> MiuixTheme.colorScheme.sliderBackground
        useDefaultColors -> MiuixTheme.colorScheme.disabledSecondary
        enabled -> colors.inactiveTrackColor
        else -> colors.disabledInactiveTrackColor
    }
    val range = state.trackRange
    val fraction = if (range.endInclusive > range.start) {
        ((state.value - range.start) / (range.endInclusive - range.start)).coerceIn(0f, 1f)
    } else {
        0f
    }
    Canvas(Modifier.fillMaxWidth().height(28.dp).clip(CircleShape).background(background)) {
        val center = size.height / 2f
        val travel = (size.width - size.height).coerceAtLeast(0f)
        val position = center + travel * fraction
        val isRtl = layoutDirection == LayoutDirection.Rtl
        drawLine(
            color = foreground,
            start = Offset(if (isRtl) size.width else 0f, center),
            end = Offset(if (isRtl) size.width - position else position, center),
            strokeWidth = size.height,
            cap = StrokeCap.Round,
        )
    }
}

@Composable
internal expect fun PlatformSlotSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    onValueChangeFinished: (() -> Unit)?,
    colors: SliderColors,
    interactionSource: MutableInteractionSource,
    steps: Int,
    thumb: @Composable (SliderState) -> Unit,
    track: @Composable (SliderState) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
)

private class DefaultSliderInteractionSource : MutableInteractionSource by MutableInteractionSource()
