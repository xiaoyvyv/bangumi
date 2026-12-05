package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.gestures.AnchoredDraggableDefaults
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.snapTo
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Snackbar as MaterialSnackbar
import androidx.compose.material3.SnackbarDefaults as MaterialSnackbarDefaults
import androidx.compose.material3.SnackbarHost as MaterialSnackbarHost
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt
import top.yukonga.miuix.kmp.basic.Snackbar as MiuixSnackbar
import top.yukonga.miuix.kmp.basic.SnackbarData as MiuixSnackbarData
import top.yukonga.miuix.kmp.basic.SnackbarDefaults as MiuixSnackbarDefaults
import top.yukonga.miuix.kmp.basic.SnackbarDuration as MiuixSnackbarDuration
import top.yukonga.miuix.kmp.basic.SnackbarVisuals as MiuixSnackbarVisuals
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 提示消息的持续时间。
 */
typealias SnackbarDuration = androidx.compose.material3.SnackbarDuration

/**
 * 提示消息的处理结果。
 */
typealias SnackbarResult = androidx.compose.material3.SnackbarResult

/**
 * 提示消息的内容及操作。
 */
typealias SnackbarData = androidx.compose.material3.SnackbarData

/**
 * 提示消息的显示内容。
 */
typealias SnackbarVisuals = androidx.compose.material3.SnackbarVisuals

/**
 * 管理提示消息队列的状态。
 */
typealias SnackbarHostState = androidx.compose.material3.SnackbarHostState

/**
 * 提示消息的默认配置。
 */
object SnackbarDefaults {
    /**
     * 消息提示的默认形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixSnackbarDefaults.CornerRadius)
        } else {
            MaterialSnackbarDefaults.shape
        }

    /**
     * 消息提示的默认背景色。
     */
    val color: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSnackbarDefaults.snackbarColors().containerColor
        } else {
            MaterialSnackbarDefaults.color
        }

    /**
     * 消息内容的默认颜色。
     */
    val contentColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSnackbarDefaults.snackbarColors().contentColor
        } else {
            MaterialSnackbarDefaults.contentColor
        }

    /**
     * 消息操作文字的默认颜色。
     */
    val actionColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSnackbarDefaults.snackbarColors().actionContentColor
        } else {
            MaterialSnackbarDefaults.actionColor
        }

    /**
     * 自定义操作内容的默认颜色。
     */
    val actionContentColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSnackbarDefaults.snackbarColors().actionContentColor
        } else {
            MaterialSnackbarDefaults.actionContentColor
        }

    /**
     * 关闭操作的默认颜色。
     */
    val dismissActionContentColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixSnackbarDefaults.snackbarColors().dismissActionContentColor
        } else {
            MaterialSnackbarDefaults.dismissActionContentColor
        }
}

/**
 * 显示和管理提示消息。
 *
 * Miuix 风格支持通过横向滑动关闭当前消息，消息队列与操作结果由 [hostState] 管理。
 *
 * @param hostState 提示消息队列状态。
 * @param modifier 应用于消息容器的修饰符。
 * @param snackbar 当前提示消息的内容插槽。
 */
@Composable
fun SnackbarHost(
    hostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    snackbar: @Composable (SnackbarData) -> Unit = { Snackbar(it) },
) {
    MaterialSnackbarHost(hostState = hostState, modifier = modifier) { data ->
        val preservedSnackbar = rememberMovableSlot(snackbar)
        val miuixStyle = LocalUiStyle.current == UiStyle.MIUIX
        val dragState = remember(data) { AnchoredDraggableState(SnackbarSwipePosition.Settled) }
        LaunchedEffect(dragState.settledValue, miuixStyle) {
            if (!miuixStyle) {
                dragState.snapTo(SnackbarSwipePosition.Settled)
            } else if (dragState.settledValue != SnackbarSwipePosition.Settled) {
                data.dismiss()
            }
        }
        Box(
            modifier = Modifier
                .onSizeChanged { size ->
                    if (size.width > 0) {
                        dragState.updateAnchors(
                            DraggableAnchors {
                                SnackbarSwipePosition.Settled at 0f
                                SnackbarSwipePosition.StartToEnd at size.width.toFloat()
                                SnackbarSwipePosition.EndToStart at -size.width.toFloat()
                            },
                        )
                    }
                }
                .anchoredDraggable(
                    state = dragState,
                    orientation = Orientation.Horizontal,
                    enabled = miuixStyle,
                    flingBehavior = AnchoredDraggableDefaults.flingBehavior(
                        state = dragState,
                        positionalThreshold = { distance -> distance * 0.5f },
                    ),
                )
                .offset {
                    val offset = if (miuixStyle) dragState.offset else 0f
                    IntOffset(if (offset.isNaN()) 0 else offset.roundToInt(), 0)
                },
        ) {
            preservedSnackbar(data)
        }
    }
}

/**
 * 消息提示滑动关闭时的停靠位置。
 */
@Immutable
private enum class SnackbarSwipePosition {
    Settled,
    StartToEnd,
    EndToStart,
}

/**
 * 使用消息数据和操作显示提示消息。
 *
 * @param snackbarData 当前消息及其操作。
 * @param modifier 应用于提示消息的修饰符。
 * @param actionOnNewLine 是否将操作放在新的一行。
 * @param shape 提示消息的形状。
 * @param containerColor 提示消息的背景色。
 * @param contentColor 内容的默认颜色。
 * @param actionColor 操作文本的颜色。
 * @param actionContentColor 操作内容的默认颜色。
 * @param dismissActionContentColor 关闭操作内容的默认颜色。
 */
@Composable
fun Snackbar(
    snackbarData: SnackbarData,
    modifier: Modifier = Modifier,
    actionOnNewLine: Boolean = false,
    shape: Shape = SnackbarDefaults.shape,
    containerColor: Color = SnackbarDefaults.color,
    contentColor: Color = SnackbarDefaults.contentColor,
    actionColor: Color = SnackbarDefaults.actionColor,
    actionContentColor: Color = SnackbarDefaults.actionContentColor,
    dismissActionContentColor: Color = SnackbarDefaults.dismissActionContentColor,
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        !actionOnNewLine &&
        shape == SnackbarDefaults.shape &&
        containerColor == SnackbarDefaults.color &&
        contentColor == SnackbarDefaults.contentColor &&
        actionColor == SnackbarDefaults.actionColor &&
        actionContentColor == SnackbarDefaults.actionContentColor &&
        dismissActionContentColor == SnackbarDefaults.dismissActionContentColor
    ) {
        val data = remember(snackbarData) { MiuixSnackbarDataAdapter(snackbarData) }
        MiuixSnackbar(data = data, modifier = modifier)
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        MaterialSnackbar(
            snackbarData = snackbarData,
            modifier = modifier,
            actionOnNewLine = actionOnNewLine,
            shape = shape,
            containerColor = containerColor,
            contentColor = contentColor,
            actionColor = actionColor,
            actionContentColor = actionContentColor,
            dismissActionContentColor = dismissActionContentColor,
        )
    } else {
        MaterialSnackbar(
            snackbarData = snackbarData,
            modifier = modifier,
            actionOnNewLine = actionOnNewLine,
            shape = shape,
            containerColor = containerColor,
            contentColor = contentColor,
            actionColor = actionColor,
            actionContentColor = actionContentColor,
            dismissActionContentColor = dismissActionContentColor,
        )
    }
}

/**
 * 使用自定义内容和操作显示提示消息。
 *
 * @param modifier 应用于提示消息的修饰符。
 * @param action 可选的操作内容。
 * @param dismissAction 可选的关闭操作内容。
 * @param actionOnNewLine 是否将操作放在新的一行。
 * @param shape 提示消息的形状。
 * @param containerColor 提示消息的背景色。
 * @param contentColor 内容的默认颜色。
 * @param actionContentColor 操作内容的默认颜色。
 * @param dismissActionContentColor 关闭操作内容的默认颜色。
 * @param content 提示消息内容。
 */
@Composable
fun Snackbar(
    modifier: Modifier = Modifier,
    action: @Composable (() -> Unit)? = null,
    dismissAction: @Composable (() -> Unit)? = null,
    actionOnNewLine: Boolean = false,
    shape: Shape = SnackbarDefaults.shape,
    containerColor: Color = SnackbarDefaults.color,
    contentColor: Color = SnackbarDefaults.contentColor,
    actionContentColor: Color = SnackbarDefaults.actionContentColor,
    dismissActionContentColor: Color = SnackbarDefaults.dismissActionContentColor,
    content: @Composable () -> Unit,
) {
    val movableAction = rememberMovableOptionalSlot(action)
    val movableDismissAction = rememberMovableOptionalSlot(dismissAction)
    val movableContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        Surface(
            modifier = modifier
                .semantics {
                    isTraversalGroup = true
                    liveRegion = LiveRegionMode.Polite
                }
                .padding(MiuixSnackbarDefaults.OuterPadding),
            shape = shape,
            color = containerColor,
            contentColor = contentColor,
            shadowElevation = 4.dp,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalMiuixContentColor provides contentColor,
                LocalTextStyle provides MiuixTheme.textStyles.body2,
            ) {
                Column(
                    Modifier
                        .defaultMinSize(minHeight = 48.dp)
                        .padding(MiuixSnackbarDefaults.InsideMargin),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.weight(1f)) { movableContent() }
                        if (!actionOnNewLine && movableAction != null) {
                            SnackbarSlot(actionContentColor, Modifier.padding(start = 12.dp), movableAction)
                        }
                        if (movableDismissAction != null) {
                            SnackbarSlot(dismissActionContentColor, Modifier.padding(start = 8.dp), movableDismissAction)
                        }
                    }
                    if (actionOnNewLine && movableAction != null) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            SnackbarSlot(actionContentColor, Modifier.padding(top = 8.dp), movableAction)
                        }
                    }
                }
            }
        }
    } else {
        MaterialSnackbar(
            modifier = modifier,
            action = movableAction,
            dismissAction = movableDismissAction,
            actionOnNewLine = actionOnNewLine,
            shape = shape,
            containerColor = containerColor,
            contentColor = contentColor,
            actionContentColor = actionContentColor,
            dismissActionContentColor = dismissActionContentColor,
            content = movableContent,
        )
    }
}

@Composable
private fun SnackbarSlot(color: Color, modifier: Modifier, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
    ) {
        Box(modifier, contentAlignment = Alignment.Center) { content() }
    }
}

private class MiuixSnackbarDataAdapter(
    private val data: SnackbarData,
) : MiuixSnackbarData {
    override val visuals = MiuixSnackbarVisuals(
        message = data.visuals.message,
        actionLabel = data.visuals.actionLabel,
        withDismissAction = data.visuals.withDismissAction,
        duration = when (data.visuals.duration) {
            SnackbarDuration.Short -> MiuixSnackbarDuration.Short
            SnackbarDuration.Long -> MiuixSnackbarDuration.Long
            SnackbarDuration.Indefinite -> MiuixSnackbarDuration.Indefinite
        },
    )

    override suspend fun dismiss() {
        data.dismiss()
    }

    override suspend fun performAction() {
        data.performAction()
    }
}
