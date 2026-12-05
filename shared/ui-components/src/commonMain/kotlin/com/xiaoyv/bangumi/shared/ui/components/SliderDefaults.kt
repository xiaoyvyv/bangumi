@file:Suppress("DEPRECATION")

package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.RangeSliderState
import androidx.compose.material3.SliderDefaults as MaterialSliderDefaults
import androidx.compose.material3.SliderPositions
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 滑块的默认颜色、手柄和轨道。
 */
object SliderDefaults {
    /**
     * 轨道端点标记的默认尺寸。
     */
    val TrackStopIndicatorSize: Dp = MaterialSliderDefaults.TrackStopIndicatorSize

    /**
     * 离散刻度的默认尺寸。
     */
    val TickSize: Dp = MaterialSliderDefaults.TickSize

    /**
     * 获取当前界面风格的滑块默认颜色。
     */
    @Composable
    fun colors(): SliderColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialSliderDefaults.colors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialSliderDefaults.colors(
            thumbColor = scheme.onPrimary,
            activeTrackColor = scheme.primary,
            activeTickColor = scheme.sliderKeyPointForeground,
            inactiveTrackColor = scheme.sliderBackground,
            inactiveTickColor = scheme.sliderKeyPoint,
            disabledThumbColor = scheme.disabledOnPrimary,
            disabledActiveTrackColor = scheme.disabledPrimarySlider,
            disabledActiveTickColor = scheme.sliderKeyPointForeground,
            disabledInactiveTrackColor = scheme.disabledSecondary,
            disabledInactiveTickColor = scheme.sliderKeyPoint,
        )
    }

    /**
     * 创建滑块颜色配置，未指定的颜色使用当前界面风格的默认值。
     *
     * @param thumbColor 启用时的手柄颜色。
     * @param activeTrackColor 启用时已选中轨道的颜色。
     * @param activeTickColor 启用时已选中轨道的刻度颜色。
     * @param inactiveTrackColor 启用时未选中轨道的颜色。
     * @param inactiveTickColor 启用时未选中轨道的刻度颜色。
     * @param disabledThumbColor 禁用时的手柄颜色。
     * @param disabledActiveTrackColor 禁用时已选中轨道的颜色。
     * @param disabledActiveTickColor 禁用时已选中轨道的刻度颜色。
     * @param disabledInactiveTrackColor 禁用时未选中轨道的颜色。
     * @param disabledInactiveTickColor 禁用时未选中轨道的刻度颜色。
     * @return 滑块颜色配置。
     */
    @Composable
    fun colors(
        thumbColor: Color = Color.Unspecified,
        activeTrackColor: Color = Color.Unspecified,
        activeTickColor: Color = Color.Unspecified,
        inactiveTrackColor: Color = Color.Unspecified,
        inactiveTickColor: Color = Color.Unspecified,
        disabledThumbColor: Color = Color.Unspecified,
        disabledActiveTrackColor: Color = Color.Unspecified,
        disabledActiveTickColor: Color = Color.Unspecified,
        disabledInactiveTrackColor: Color = Color.Unspecified,
        disabledInactiveTickColor: Color = Color.Unspecified,
    ): SliderColors = colors().copy(
        thumbColor = thumbColor,
        activeTrackColor = activeTrackColor,
        activeTickColor = activeTickColor,
        inactiveTrackColor = inactiveTrackColor,
        inactiveTickColor = inactiveTickColor,
        disabledThumbColor = disabledThumbColor,
        disabledActiveTrackColor = disabledActiveTrackColor,
        disabledActiveTickColor = disabledActiveTickColor,
        disabledInactiveTrackColor = disabledInactiveTrackColor,
        disabledInactiveTickColor = disabledInactiveTickColor,
    )

    /**
     * 显示默认的水平滑块手柄。
     *
     * @param interactionSource 用于观察手柄交互状态的交互源。
     * @param modifier 应用于手柄的修饰符。
     * @param colors 手柄使用的颜色配置。
     * @param enabled 是否允许操作。
     * @param thumbSize 手柄尺寸。
     */
    @Composable
    fun Thumb(
        interactionSource: MutableInteractionSource,
        modifier: Modifier = Modifier,
        colors: SliderColors = colors(),
        enabled: Boolean = true,
        thumbSize: DpSize = HorizontalThumbSize,
    ) {
        if (LocalUiStyle.current == UiStyle.MIUIX && thumbSize == HorizontalThumbSize) {
            MiuixSliderThumb(enabled, colors, interactionSource, modifier)
        } else {
            MaterialSliderDefaults.Thumb(interactionSource, modifier, colors, enabled, thumbSize)
        }
    }

    /**
     * 显示指定方向的默认滑块手柄。
     *
     * @param interactionSource 用于观察手柄交互状态的交互源。
     * @param isVertical 手柄是否用于竖直滑块。
     * @param modifier 应用于手柄的修饰符。
     * @param colors 手柄使用的颜色配置。
     * @param enabled 是否允许操作。
     * @param thumbSize 手柄尺寸。
     */
    @Composable
    fun Thumb(
        interactionSource: MutableInteractionSource,
        isVertical: Boolean,
        modifier: Modifier = Modifier,
        colors: SliderColors = colors(),
        enabled: Boolean = true,
        thumbSize: DpSize = if (isVertical) VerticalThumbSize else HorizontalThumbSize,
    ) {
        val defaultSize = if (isVertical) VerticalThumbSize else HorizontalThumbSize
        if (LocalUiStyle.current == UiStyle.MIUIX && thumbSize == defaultSize) {
            MiuixSliderThumb(enabled, colors, interactionSource, modifier)
        } else {
            MaterialSliderDefaults.Thumb(interactionSource, isVertical, modifier, colors, enabled, thumbSize)
        }
    }

    /**
     * 根据旧版滑块位置信息显示轨道。
     *
     * @param sliderPositions 轨道和刻度的位置信息。
     * @param modifier 应用于轨道的修饰符。
     * @param colors 轨道使用的颜色配置。
     * @param enabled 是否允许操作。
     */
    @Deprecated("请使用接受 SliderState 的重载。")
    @Composable
    fun Track(
        sliderPositions: SliderPositions,
        modifier: Modifier = Modifier,
        colors: SliderColors = colors(),
        enabled: Boolean = true,
    ) {
        MaterialSliderDefaults.Track(sliderPositions, modifier, colors, enabled)
    }

    /**
     * 显示滑块轨道。
     *
     * @param sliderState 滑块的当前状态。
     * @param modifier 应用于轨道的修饰符。
     * @param enabled 是否允许操作。
     * @param colors 轨道使用的颜色配置。
     * @param drawStopIndicator 绘制轨道端点标记的插槽；为空时不绘制。
     * @param drawTick 绘制离散刻度的插槽。
     * @param thumbTrackGapSize 手柄与轨道之间的间距。
     * @param trackInsideCornerSize 靠近手柄的轨道内侧圆角尺寸。
     */
    @Composable
    fun Track(
        sliderState: SliderState,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        colors: SliderColors = colors(),
        drawStopIndicator: (DrawScope.(Offset) -> Unit)? = {
            drawStopIndicator(
                offset = it,
                size = TrackStopIndicatorSize,
                color = if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor,
            )
        },
        drawTick: DrawScope.(Offset, Color) -> Unit = { offset, color ->
            drawStopIndicator(offset = offset, size = TickSize, color = color)
        },
        thumbTrackGapSize: Dp = DefaultThumbTrackGap,
        trackInsideCornerSize: Dp = DefaultTrackInsideCorner,
    ) {
        MaterialSliderDefaults.Track(
            sliderState = sliderState,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            drawStopIndicator = drawStopIndicator,
            drawTick = drawTick,
            thumbTrackGapSize = thumbTrackGapSize,
            trackInsideCornerSize = trackInsideCornerSize,
        )
    }

    /**
     * 显示滑块轨道。
     *
     * @param sliderState 滑块的当前状态。
     * @param trackCornerSize 轨道外侧圆角尺寸。
     * @param modifier 应用于轨道的修饰符。
     * @param enabled 是否允许操作。
     * @param colors 轨道使用的颜色配置。
     * @param drawStopIndicator 绘制轨道端点标记的插槽；为空时不绘制。
     * @param drawTick 绘制离散刻度的插槽。
     * @param thumbTrackGapSize 手柄与轨道之间的间距。
     * @param trackInsideCornerSize 靠近手柄的轨道内侧圆角尺寸。
     */
    @Composable
    fun Track(
        sliderState: SliderState,
        trackCornerSize: Dp,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        colors: SliderColors = colors(),
        drawStopIndicator: (DrawScope.(Offset) -> Unit)? = {
            drawStopIndicator(
                offset = it,
                size = TrackStopIndicatorSize,
                color = if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor,
            )
        },
        drawTick: DrawScope.(Offset, Color) -> Unit = { offset, color ->
            drawStopIndicator(offset = offset, size = TickSize, color = color)
        },
        thumbTrackGapSize: Dp = DefaultThumbTrackGap,
        trackInsideCornerSize: Dp = DefaultTrackInsideCorner,
    ) {
        MaterialSliderDefaults.Track(
            sliderState = sliderState,
            trackCornerSize = trackCornerSize,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            drawStopIndicator = drawStopIndicator,
            drawTick = drawTick,
            thumbTrackGapSize = thumbTrackGapSize,
            trackInsideCornerSize = trackInsideCornerSize,
        )
    }

    /**
     * 显示居中滑块轨道。
     *
     * @param sliderState 滑块的当前状态。
     * @param modifier 应用于轨道的修饰符。
     * @param enabled 是否允许操作。
     * @param colors 轨道使用的颜色配置。
     * @param drawStopIndicator 绘制轨道端点标记的插槽；为空时不绘制。
     * @param drawTick 绘制离散刻度的插槽。
     * @param thumbTrackGapSize 手柄与轨道之间的间距。
     * @param trackInsideCornerSize 靠近手柄的轨道内侧圆角尺寸。
     * @param trackCornerSize 轨道外侧圆角尺寸。
     */
    @Composable
    fun CenteredTrack(
        sliderState: SliderState,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        colors: SliderColors = colors(),
        drawStopIndicator: (DrawScope.(Offset) -> Unit)? = {
            drawStopIndicator(
                offset = it,
                size = TrackStopIndicatorSize,
                color = if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor,
            )
        },
        drawTick: DrawScope.(Offset, Color) -> Unit = { offset, color ->
            drawStopIndicator(offset = offset, size = TickSize, color = color)
        },
        thumbTrackGapSize: Dp = DefaultThumbTrackGap,
        trackInsideCornerSize: Dp = DefaultTrackInsideCorner,
        trackCornerSize: Dp = Dp.Unspecified,
    ) {
        MaterialSliderDefaults.CenteredTrack(
            sliderState = sliderState,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            drawStopIndicator = drawStopIndicator,
            drawTick = drawTick,
            thumbTrackGapSize = thumbTrackGapSize,
            trackInsideCornerSize = trackInsideCornerSize,
            trackCornerSize = trackCornerSize,
        )
    }

    /**
     * 显示滑块轨道。
     *
     * @param rangeSliderState 滑块的当前状态。
     * @param modifier 应用于轨道的修饰符。
     * @param enabled 是否允许操作。
     * @param colors 轨道使用的颜色配置。
     * @param drawStopIndicator 绘制轨道端点标记的插槽；为空时不绘制。
     * @param drawTick 绘制离散刻度的插槽。
     * @param thumbTrackGapSize 手柄与轨道之间的间距。
     * @param trackInsideCornerSize 靠近手柄的轨道内侧圆角尺寸。
     */
    @Composable
    fun Track(
        rangeSliderState: RangeSliderState,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        colors: SliderColors = colors(),
        drawStopIndicator: (DrawScope.(Offset) -> Unit)? = {
            drawStopIndicator(
                offset = it,
                size = TrackStopIndicatorSize,
                color = if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor,
            )
        },
        drawTick: DrawScope.(Offset, Color) -> Unit = { offset, color ->
            drawStopIndicator(offset = offset, size = TickSize, color = color)
        },
        thumbTrackGapSize: Dp = DefaultThumbTrackGap,
        trackInsideCornerSize: Dp = DefaultTrackInsideCorner,
    ) {
        MaterialSliderDefaults.Track(
            rangeSliderState = rangeSliderState,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            drawStopIndicator = drawStopIndicator,
            drawTick = drawTick,
            thumbTrackGapSize = thumbTrackGapSize,
            trackInsideCornerSize = trackInsideCornerSize,
        )
    }

    /**
     * 显示滑块轨道。
     *
     * @param rangeSliderState 滑块的当前状态。
     * @param trackCornerSize 轨道外侧圆角尺寸。
     * @param modifier 应用于轨道的修饰符。
     * @param enabled 是否允许操作。
     * @param colors 轨道使用的颜色配置。
     * @param drawStopIndicator 绘制轨道端点标记的插槽；为空时不绘制。
     * @param drawTick 绘制离散刻度的插槽。
     * @param thumbTrackGapSize 手柄与轨道之间的间距。
     * @param trackInsideCornerSize 靠近手柄的轨道内侧圆角尺寸。
     */
    @Composable
    fun Track(
        rangeSliderState: RangeSliderState,
        trackCornerSize: Dp,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        colors: SliderColors = colors(),
        drawStopIndicator: (DrawScope.(Offset) -> Unit)? = {
            drawStopIndicator(
                offset = it,
                size = TrackStopIndicatorSize,
                color = if (enabled) colors.activeTrackColor else colors.disabledActiveTrackColor,
            )
        },
        drawTick: DrawScope.(Offset, Color) -> Unit = { offset, color ->
            drawStopIndicator(offset = offset, size = TickSize, color = color)
        },
        thumbTrackGapSize: Dp = DefaultThumbTrackGap,
        trackInsideCornerSize: Dp = DefaultTrackInsideCorner,
    ) {
        MaterialSliderDefaults.Track(
            rangeSliderState = rangeSliderState,
            trackCornerSize = trackCornerSize,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            drawStopIndicator = drawStopIndicator,
            drawTick = drawTick,
            thumbTrackGapSize = thumbTrackGapSize,
            trackInsideCornerSize = trackInsideCornerSize,
        )
    }

    /**
     * 绘制轨道端点或刻度标记。
     *
     * @param offset 标记的中心位置。
     * @param size 标记的尺寸。
     * @param color 标记的颜色。
     */
    fun DrawScope.drawStopIndicator(offset: Offset, size: Dp, color: Color) {
        with(MaterialSliderDefaults) {
            drawStopIndicator(offset = offset, size = size, color = color)
        }
    }
}

/**
 * 以下尺寸与当前 Material 滑块内部默认值一致，用于保留默认参数的行为。
 */
private val HorizontalThumbSize = DpSize(4.dp, 44.dp)
private val VerticalThumbSize = DpSize(44.dp, 4.dp)
private val DefaultThumbTrackGap = 6.dp
private val DefaultTrackInsideCorner = 2.dp
