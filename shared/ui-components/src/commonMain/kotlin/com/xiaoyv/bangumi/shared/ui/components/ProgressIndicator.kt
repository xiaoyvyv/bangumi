package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.progressSemantics
import androidx.compose.material3.CircularProgressIndicator as MaterialCircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator as MaterialLinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults as MaterialProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.PI
import top.yukonga.miuix.kmp.basic.CircularProgressIndicator as MiuixCircularProgressIndicator
import top.yukonga.miuix.kmp.basic.LinearProgressIndicator as MiuixLinearProgressIndicator
import top.yukonga.miuix.kmp.basic.ProgressIndicatorDefaults as MiuixProgressIndicatorDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 进度指示器的默认配置。
 */
object ProgressIndicatorDefaults {
    /**
     * 水平进度的默认颜色。
     */
    val linearColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.primary
        } else {
            MaterialProgressIndicatorDefaults.linearColor
        }

    /**
     * 圆形进度的默认颜色。
     */
    val circularColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.primary
        } else {
            MaterialProgressIndicatorDefaults.circularColor
        }

    /**
     * 水平进度轨道的默认颜色。
     */
    val linearTrackColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.secondaryContainer
        } else {
            MaterialProgressIndicatorDefaults.linearTrackColor
        }

    /**
     * 圆形进度轨道的默认颜色。
     */
    @Deprecated("请使用 circularDeterminateTrackColor 或 circularIndeterminateTrackColor。")
    val circularTrackColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.secondaryContainer
        } else {
            @Suppress("DEPRECATION")
            MaterialProgressIndicatorDefaults.circularTrackColor
        }

    /**
     * 确定进度圆形轨道的默认颜色。
     */
    val circularDeterminateTrackColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.secondaryContainer
        } else {
            MaterialProgressIndicatorDefaults.circularDeterminateTrackColor
        }

    /**
     * 不确定进度圆形轨道的默认颜色。
     */
    val circularIndeterminateTrackColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.secondaryContainer
        } else {
            MaterialProgressIndicatorDefaults.circularIndeterminateTrackColor
        }

    /**
     * 圆形进度的默认线宽。
     */
    val CircularStrokeWidth: Dp = MaterialProgressIndicatorDefaults.CircularStrokeWidth

    /**
     * 水平进度的默认端点形状。
     */
    val LinearStrokeCap: StrokeCap = MaterialProgressIndicatorDefaults.LinearStrokeCap

    /**
     * 确定圆形进度的默认端点形状。
     */
    val CircularDeterminateStrokeCap: StrokeCap = MaterialProgressIndicatorDefaults.CircularDeterminateStrokeCap

    /**
     * 不确定圆形进度的默认端点形状。
     */
    val CircularIndeterminateStrokeCap: StrokeCap = MaterialProgressIndicatorDefaults.CircularIndeterminateStrokeCap

    /**
     * 水平轨道末端标记的默认尺寸。
     */
    val LinearTrackStopIndicatorSize: Dp = MaterialProgressIndicatorDefaults.LinearTrackStopIndicatorSize

    /**
     * 水平进度与轨道之间的默认间距。
     */
    val LinearIndicatorTrackGapSize: Dp = MaterialProgressIndicatorDefaults.LinearIndicatorTrackGapSize

    /**
     * 圆形进度与轨道之间的默认间距。
     */
    val CircularIndicatorTrackGapSize: Dp = MaterialProgressIndicatorDefaults.CircularIndicatorTrackGapSize

    /**
     * 确定进度变化时的默认动画。
     */
    val ProgressAnimationSpec: SpringSpec<Float> = MaterialProgressIndicatorDefaults.ProgressAnimationSpec

    /**
     * 绘制轨道末端的标记。
     *
     * @param drawScope 绘制标记的画布作用域。
     * @param stopSize 标记尺寸。
     * @param color 标记颜色。
     * @param strokeCap 标记端点形状。
     */
    fun drawStopIndicator(drawScope: DrawScope, stopSize: Dp, color: Color, strokeCap: StrokeCap) {
        MaterialProgressIndicatorDefaults.drawStopIndicator(drawScope, stopSize, color, strokeCap)
    }
}

/**
 * 显示确定进度的水平指示器。
 *
 * @param progress 提供当前进度的函数，值的范围为 0 到 1。
 * @param modifier 应用于指示器的修饰符。
 * @param color 进度颜色。
 * @param trackColor 进度轨道的颜色。
 * @param strokeCap 进度端点的形状。
 * @param gapSize 进度与轨道之间的间距。
 * @param drawStopIndicator 绘制轨道末端标记的内容。
 */
@Composable
fun LinearProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.linearColor,
    trackColor: Color = ProgressIndicatorDefaults.linearTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
    gapSize: Dp = ProgressIndicatorDefaults.LinearIndicatorTrackGapSize,
    drawStopIndicator: DrawScope.() -> Unit = DefaultStopIndicator(color, strokeCap),
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        strokeCap == ProgressIndicatorDefaults.LinearStrokeCap &&
        gapSize == ProgressIndicatorDefaults.LinearIndicatorTrackGapSize &&
        drawStopIndicator is DefaultStopIndicator
    ) {
        MiuixLinearProgressIndicator(
            progress = progress,
            modifier = modifier,
            colors = MiuixProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = color,
                backgroundColor = trackColor,
            ),
        )
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixCustomLinearProgressIndicator(
            progress = progress,
            modifier = modifier,
            color = color,
            trackColor = trackColor,
            strokeCap = strokeCap,
            gapSize = gapSize,
            drawStopIndicator = drawStopIndicator,
        )
    } else {
        MaterialLinearProgressIndicator(
            progress = progress,
            modifier = modifier,
            color = color,
            trackColor = trackColor,
            strokeCap = strokeCap,
            gapSize = gapSize,
            drawStopIndicator = drawStopIndicator,
        )
    }
}

@Composable
private fun MiuixIndeterminateLinearProgressIndicator(
    modifier: Modifier,
    color: Color,
    trackColor: Color,
    strokeCap: StrokeCap,
    gapSize: Dp,
) {
    val transition = rememberInfiniteTransition(label = "linearProgress")
    val position by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1250, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "linearProgressPosition",
    )
    Canvas(
        modifier = modifier
            .progressSemantics()
            .fillMaxWidth()
            .height(MiuixProgressIndicatorDefaults.DefaultLinearProgressIndicatorHeight),
    ) {
        val start = position * size.width
        val end = start + size.width * 0.45f
        val segments = if (end <= size.width) {
            listOf(start to end)
        } else {
            listOf(0f to end - size.width, start to size.width)
        }
        val capWidth = if (strokeCap == StrokeCap.Butt) 0f else size.height
        val gap = gapSize.toPx().coerceAtLeast(0f) + capWidth
        val isRtl = layoutDirection == LayoutDirection.Rtl
        fun coordinate(value: Float) = if (isRtl) size.width - value else value
        fun drawSegment(startX: Float, endX: Float, segmentColor: Color) {
            if (endX <= startX) return
            drawLine(
                color = segmentColor,
                start = Offset(coordinate(startX), size.height / 2f),
                end = Offset(coordinate(endX), size.height / 2f),
                strokeWidth = size.height,
                cap = strokeCap,
            )
        }
        var cursor = 0f
        for ((segmentStart, segmentEnd) in segments) {
            drawSegment(cursor, (segmentStart - gap).coerceAtLeast(cursor), trackColor)
            cursor = (segmentEnd + gap).coerceAtMost(size.width)
        }
        drawSegment(cursor, size.width, trackColor)
        for ((segmentStart, segmentEnd) in segments) {
            drawSegment(segmentStart, segmentEnd, color)
        }
    }
}

@Composable
private fun MiuixCustomLinearProgressIndicator(
    progress: () -> Float,
    modifier: Modifier,
    color: Color,
    trackColor: Color,
    strokeCap: StrokeCap,
    gapSize: Dp,
    drawStopIndicator: DrawScope.() -> Unit,
) {
    Canvas(
        modifier = modifier
            .progressSemantics(progress().coerceIn(0f, 1f).takeUnless { it.isNaN() } ?: 0f)
            .fillMaxWidth()
            .height(MiuixProgressIndicatorDefaults.DefaultLinearProgressIndicatorHeight),
    ) {
        val fraction = progress().coerceIn(0f, 1f).takeUnless { it.isNaN() } ?: 0f
        val isRtl = layoutDirection == LayoutDirection.Rtl
        val progressEnd = size.width * fraction
        val capWidth = if (strokeCap == StrokeCap.Butt) 0f else size.height
        val gap = minOf(progressEnd, gapSize.toPx().coerceAtLeast(0f) + capWidth)
        val trackStart = (progressEnd + gap).coerceAtMost(size.width)
        val centerY = size.height / 2f
        fun coordinate(value: Float) = if (isRtl) size.width - value else value
        if (trackStart < size.width) {
            drawLine(
                color = trackColor,
                start = Offset(coordinate(trackStart), centerY),
                end = Offset(coordinate(size.width), centerY),
                strokeWidth = size.height,
                cap = strokeCap,
            )
        }
        if (fraction > 0f) {
            drawLine(
                color = color,
                start = Offset(coordinate(0f), centerY),
                end = Offset(coordinate(progressEnd), centerY),
                strokeWidth = size.height,
                cap = strokeCap,
            )
        }
        drawStopIndicator()
    }
}

/**
 * 显示不确定进度的水平指示器。
 *
 * @param modifier 应用于指示器的修饰符。
 * @param color 进度颜色。
 * @param trackColor 进度轨道的颜色。
 * @param strokeCap 进度端点的形状。
 * @param gapSize 进度与轨道之间的间距。
 */
@Composable
fun LinearProgressIndicator(
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.linearColor,
    trackColor: Color = ProgressIndicatorDefaults.linearTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
    gapSize: Dp = ProgressIndicatorDefaults.LinearIndicatorTrackGapSize,
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        strokeCap == ProgressIndicatorDefaults.LinearStrokeCap &&
        gapSize == ProgressIndicatorDefaults.LinearIndicatorTrackGapSize
    ) {
        MiuixLinearProgressIndicator(
            modifier = modifier,
            colors = MiuixProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = color,
                backgroundColor = trackColor,
            ),
        )
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixIndeterminateLinearProgressIndicator(modifier, color, trackColor, strokeCap, gapSize)
    } else {
        MaterialLinearProgressIndicator(
            modifier = modifier,
            color = color,
            trackColor = trackColor,
            strokeCap = strokeCap,
            gapSize = gapSize,
        )
    }
}

/**
 * 使用固定数值显示确定进度的水平指示器。
 *
 * @param progress 当前进度，值的范围为 0 到 1。
 * @param modifier 应用于指示器的修饰符。
 * @param color 进度颜色。
 * @param trackColor 进度轨道的颜色。
 * @param strokeCap 进度端点的形状。
 */
@Deprecated(
    message = "使用接收进度函数的重载。",
    replaceWith = ReplaceWith(
        "LinearProgressIndicator({ progress }, modifier, color, trackColor, strokeCap)",
    ),
)
@Composable
fun LinearProgressIndicator(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.linearColor,
    trackColor: Color = ProgressIndicatorDefaults.linearTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
) {
    LinearProgressIndicator(
        progress = { progress },
        modifier = modifier,
        color = color,
        trackColor = trackColor,
        strokeCap = strokeCap,
    )
}

private class DefaultStopIndicator(
    private val color: Color,
    private val strokeCap: StrokeCap,
) : (DrawScope) -> Unit {
    override fun invoke(drawScope: DrawScope) {
        ProgressIndicatorDefaults.drawStopIndicator(
            drawScope = drawScope,
            stopSize = ProgressIndicatorDefaults.LinearTrackStopIndicatorSize,
            color = color,
            strokeCap = strokeCap,
        )
    }
}

/**
 * 显示确定进度的圆形指示器。
 *
 * @param progress 提供当前进度的函数，值的范围为 0 到 1。
 * @param modifier 应用于指示器的修饰符。
 * @param color 进度颜色。
 * @param strokeWidth 圆环的线宽。
 * @param trackColor 进度轨道的颜色。
 * @param strokeCap 圆环端点的形状。
 * @param gapSize 进度与轨道之间的间距。
 */
@Composable
fun CircularProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.circularColor,
    strokeWidth: Dp = ProgressIndicatorDefaults.CircularStrokeWidth,
    trackColor: Color = ProgressIndicatorDefaults.circularDeterminateTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.CircularDeterminateStrokeCap,
    gapSize: Dp = ProgressIndicatorDefaults.CircularIndicatorTrackGapSize,
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        strokeCap == ProgressIndicatorDefaults.CircularDeterminateStrokeCap &&
        gapSize == ProgressIndicatorDefaults.CircularIndicatorTrackGapSize
    ) {
        MiuixCircularProgressIndicator(
            progress = progress,
            modifier = modifier,
            colors = MiuixProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = color,
                backgroundColor = trackColor,
            ),
            strokeWidth = strokeWidth,
        )
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixCustomCircularProgressIndicator(
            progress = progress,
            modifier = modifier,
            color = color,
            strokeWidth = strokeWidth,
            trackColor = trackColor,
            strokeCap = strokeCap,
            gapSize = gapSize,
        )
    } else {
        MaterialCircularProgressIndicator(
            progress = progress,
            modifier = modifier,
            color = color,
            strokeWidth = strokeWidth,
            trackColor = trackColor,
            strokeCap = strokeCap,
            gapSize = gapSize,
        )
    }
}

@Composable
private fun MiuixIndeterminateCircularProgressIndicator(
    modifier: Modifier,
    color: Color,
    strokeWidth: Dp,
    trackColor: Color,
    strokeCap: StrokeCap,
    gapSize: Dp,
) {
    val transition = rememberInfiniteTransition(label = "circularProgress")
    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "circularProgressRotation",
    )
    val sweep by transition.animateFloat(
        initialValue = 30f,
        targetValue = 120f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 1600
                120f at 800 using LinearEasing
                30f at 1600 using LinearEasing
            },
            repeatMode = RepeatMode.Restart,
        ),
        label = "circularProgressSweep",
    )
    Canvas(
        modifier = modifier
            .progressSemantics()
            .size(MiuixProgressIndicatorDefaults.DefaultCircularProgressIndicatorSize),
    ) {
        val width = strokeWidth.toPx().coerceIn(0f, size.minDimension)
        val diameter = (size.minDimension - width).coerceAtLeast(0f)
        val radius = diameter / 2f
        if (radius > 0f) {
            val capWidth = if (strokeCap == StrokeCap.Butt) 0f else width
            val gapLength = gapSize.toPx().coerceAtLeast(0f) + capWidth
            val gap = (gapLength / (2f * PI.toFloat() * radius) * 360f)
                .coerceAtMost((360f - sweep) / 2f)
            val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
            val arcSize = Size(diameter, diameter)
            val stroke = Stroke(width = width, cap = strokeCap)
            val trackSweep = (360f - sweep - gap * 2f).coerceAtLeast(0f)
            if (trackSweep > 0f) {
                drawArc(
                    color = trackColor,
                    startAngle = rotation + sweep + gap,
                    sweepAngle = trackSweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = stroke,
                )
            }
            drawArc(
                color = color,
                startAngle = rotation,
                sweepAngle = sweep,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = stroke,
            )
        }
    }
}

@Composable
private fun MiuixCustomCircularProgressIndicator(
    progress: () -> Float,
    modifier: Modifier,
    color: Color,
    strokeWidth: Dp,
    trackColor: Color,
    strokeCap: StrokeCap,
    gapSize: Dp,
) {
    Canvas(
        modifier = modifier
            .progressSemantics(progress().coerceIn(0f, 1f).takeUnless { it.isNaN() } ?: 0f)
            .size(MiuixProgressIndicatorDefaults.DefaultCircularProgressIndicatorSize),
    ) {
        val fraction = progress().coerceIn(0f, 1f).takeUnless { it.isNaN() } ?: 0f
        val width = strokeWidth.toPx().coerceIn(0f, size.minDimension)
        val diameter = (size.minDimension - width).coerceAtLeast(0f)
        val radius = diameter / 2f
        val topLeft = Offset((size.width - diameter) / 2f, (size.height - diameter) / 2f)
        val arcSize = Size(diameter, diameter)
        val stroke = Stroke(width = width, cap = strokeCap)
        val gapAngle = if (radius > 0f && fraction > 0f && fraction < 1f) {
            val capWidth = if (strokeCap == StrokeCap.Butt) 0f else width
            ((gapSize.toPx().coerceAtLeast(0f) + capWidth) / (2f * PI.toFloat() * radius) * 360f)
                .coerceAtMost((1f - fraction) * 180f)
        } else {
            0f
        }
        val progressAngle = fraction * 360f
        val trackAngle = (360f - progressAngle - gapAngle * 2f).coerceAtLeast(0f)
        if (trackAngle > 0f && diameter > 0f) {
            drawArc(
                color = trackColor,
                startAngle = -90f + progressAngle + gapAngle,
                sweepAngle = trackAngle,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = stroke,
            )
        }
        if (progressAngle > 0f && diameter > 0f) {
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = progressAngle,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = stroke,
            )
        }
    }
}

/**
 * 显示不确定进度的圆形指示器。
 *
 * @param modifier 应用于指示器的修饰符。
 * @param color 进度颜色。
 * @param strokeWidth 圆环的线宽。
 * @param trackColor 进度轨道的颜色。
 * @param strokeCap 圆环端点的形状。
 * @param gapSize 进度与轨道之间的间距。
 */
@Composable
fun CircularProgressIndicator(
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.circularColor,
    strokeWidth: Dp = ProgressIndicatorDefaults.CircularStrokeWidth,
    trackColor: Color = ProgressIndicatorDefaults.circularIndeterminateTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.CircularIndeterminateStrokeCap,
    gapSize: Dp = ProgressIndicatorDefaults.CircularIndicatorTrackGapSize,
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        strokeCap == ProgressIndicatorDefaults.CircularIndeterminateStrokeCap &&
        gapSize == ProgressIndicatorDefaults.CircularIndicatorTrackGapSize
    ) {
        MiuixCircularProgressIndicator(
            modifier = modifier,
            colors = MiuixProgressIndicatorDefaults.progressIndicatorColors(
                foregroundColor = color,
                backgroundColor = trackColor,
            ),
            strokeWidth = strokeWidth,
        )
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixIndeterminateCircularProgressIndicator(
            modifier,
            color,
            strokeWidth,
            trackColor,
            strokeCap,
            gapSize,
        )
    } else {
        MaterialCircularProgressIndicator(
            modifier = modifier,
            color = color,
            strokeWidth = strokeWidth,
            trackColor = trackColor,
            strokeCap = strokeCap,
            gapSize = gapSize,
        )
    }
}

/**
 * 使用固定数值显示确定进度的圆形指示器。
 *
 * @param progress 当前进度，值的范围为 0 到 1。
 * @param modifier 应用于指示器的修饰符。
 * @param color 进度颜色。
 * @param strokeWidth 圆环的线宽。
 * @param trackColor 进度轨道的颜色。
 * @param strokeCap 圆环端点的形状。
 */
@Deprecated(
    message = "使用接收进度函数的重载。",
    replaceWith = ReplaceWith(
        "CircularProgressIndicator({ progress }, modifier, color, strokeWidth, trackColor, strokeCap)",
    ),
)
@Suppress("DEPRECATION")
@Composable
fun CircularProgressIndicator(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.circularColor,
    strokeWidth: Dp = ProgressIndicatorDefaults.CircularStrokeWidth,
    trackColor: Color = ProgressIndicatorDefaults.circularTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.CircularDeterminateStrokeCap,
) {
    CircularProgressIndicator(
        progress = { progress },
        modifier = modifier,
        color = color,
        strokeWidth = strokeWidth,
        trackColor = trackColor,
        strokeCap = strokeCap,
    )
}
