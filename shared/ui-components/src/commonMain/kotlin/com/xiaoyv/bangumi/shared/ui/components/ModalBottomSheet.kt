package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetDefaults as MaterialBottomSheetDefaults
import androidx.compose.material3.ModalBottomSheet as MaterialModalBottomSheet
import androidx.compose.material3.rememberBottomSheetState as rememberMaterialBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import top.yukonga.miuix.kmp.layout.BottomSheetDefaults as MiuixBottomSheetDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.LocalDismissState
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.window.WindowBottomSheet as MiuixWindowBottomSheet

/**
 * 底部弹层的默认配置。
 */
object BottomSheetDefaults {
    /**
     * 隐藏状态下的默认形状。
     */
    val HiddenShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixTopSquircleShape(MiuixBottomSheetDefaults.cornerRadius)
        } else {
            MaterialBottomSheetDefaults.HiddenShape
        }

    /**
     * 展开状态下的默认形状。
     */
    val ExpandedShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixTopSquircleShape(MiuixBottomSheetDefaults.cornerRadius)
        } else {
            MaterialBottomSheetDefaults.ExpandedShape
        }

    /**
     * 默认容器颜色。
     */
    val ContainerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixBottomSheetDefaults.backgroundColor()
        } else {
            MaterialBottomSheetDefaults.ContainerColor
        }

    /**
     * 默认高度。
     */
    val Elevation: Dp = MaterialBottomSheetDefaults.Elevation

    /**
     * 默认遮罩颜色。
     */
    val ScrimColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.windowDimming
        } else {
            MaterialBottomSheetDefaults.ScrimColor
        }

    /**
     * 标准底部弹层的默认露出高度。
     */
    val SheetPeekHeight: Dp = MaterialBottomSheetDefaults.SheetPeekHeight

    /**
     * 底部弹层的默认最大宽度。
     */
    val SheetMaxWidth: Dp = MaterialBottomSheetDefaults.SheetMaxWidth

    /**
     * 模态底部弹层使用的默认窗口内边距。
     */
    @Deprecated("请使用 modalWindowInsets。", ReplaceWith("modalWindowInsets"))
    val windowInsets: WindowInsets
        @Composable get() = MaterialBottomSheetDefaults.modalWindowInsets

    /**
     * 标准底部弹层使用的默认窗口内边距。
     */
    val standardWindowInsets: WindowInsets
        @Composable get() = MaterialBottomSheetDefaults.standardWindowInsets

    /**
     * 模态底部弹层使用的默认窗口内边距。
     */
    val modalWindowInsets: WindowInsets
        @Composable get() = MaterialBottomSheetDefaults.modalWindowInsets

    /**
     * 显示底部弹层的拖动手柄。
     *
     * @param modifier 应用于手柄的修饰符。
     * @param width 手柄的宽度。
     * @param height 手柄的高度。
     * @param shape 手柄的形状。
     * @param color 手柄的颜色。
     */
    @Composable
    fun DragHandle(
        modifier: Modifier = Modifier,
        width: Dp = if (LocalUiStyle.current == UiStyle.MIUIX) 45.dp else 32.dp,
        height: Dp = 4.dp,
        shape: Shape = if (LocalUiStyle.current == UiStyle.MIUIX) {
            RoundedCornerShape(2.dp)
        } else {
            MaterialTheme.shapes.extraLarge
        },
        color: Color = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixBottomSheetDefaults.dragHandleColor()
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
    ) {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            Box(
                modifier = modifier.fillMaxWidth().height(height + 20.dp),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    Modifier
                        .size(width = width, height = height)
                        .background(color, shape),
                )
            }
        } else {
            MaterialBottomSheetDefaults.DragHandle(modifier, width, height, shape, color)
        }
    }
}

/**
 * 底部弹层可以停留的位置。
 */
typealias SheetValue = androidx.compose.material3.SheetValue

/**
 * 模态底部弹层的窗口行为配置。
 */
typealias ModalBottomSheetProperties = androidx.compose.material3.ModalBottomSheetProperties

private val DefaultSheetConfirmValueChange: (SheetValue) -> Boolean = { true }

/**
 * 创建并记住底部弹层的状态。
 *
 * @param initialValue 初始停留位置。
 * @param enabledValues 弹层允许停留的位置。
 * @param confirmValueChange 状态变化前用于决定是否允许变化的回调。
 */
@Composable
fun rememberBottomSheetState(
    initialValue: SheetValue,
    enabledValues: Set<SheetValue> = setOf(SheetValue.Hidden, SheetValue.PartiallyExpanded, SheetValue.Expanded),
    confirmValueChange: (SheetValue) -> Boolean = DefaultSheetConfirmValueChange,
): SheetState {
    val latestConfirmValueChange by rememberUpdatedState(confirmValueChange)
    val materialState = rememberMaterialBottomSheetState(initialValue, enabledValues) { value ->
        latestConfirmValueChange(value)
    }
    return remember(materialState) {
        SheetState(
            materialState = materialState,
            enabledValues = enabledValues,
            usesDefaultConfirmation = { latestConfirmValueChange === DefaultSheetConfirmValueChange },
            confirmValueChange = { latestConfirmValueChange(it) },
        )
    }
}

/**
 * 显示覆盖当前内容的模态底部弹层。
 *
 * Miuix 原生弹层统一控制拖动、返回键和外部点击关闭。当这些行为的配置不一致，或调用方
 * 指定了原生弹层无法表达的平台窗口属性时，使用兼容实现保留调用方的行为配置。
 *
 * @param onDismissRequest 用户请求关闭弹层后的回调。
 * @param modifier 应用于弹层的修饰符。
 * @param sheetState 弹层状态，可用于程序化展开和关闭。
 * @param sheetMaxWidth 弹层的最大宽度。
 * @param sheetGesturesEnabled 是否允许通过手势移动弹层。
 * @param shape 弹层的形状。
 * @param containerColor 弹层的背景色。
 * @param contentColor 弹层内容的默认颜色。
 * @param tonalElevation 弹层的色调高度。
 * @param scrimColor 遮罩颜色。
 * @param dragHandle 拖动手柄插槽。
 * @param contentWindowInsets 内容的窗口内边距。
 * @param properties 弹层窗口的行为配置。
 * @param content 弹层内容。
 */
@Composable
fun ModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberBottomSheetState(initialValue = SheetValue.Hidden),
    sheetMaxWidth: Dp = BottomSheetDefaults.SheetMaxWidth,
    sheetGesturesEnabled: Boolean = true,
    shape: Shape = BottomSheetDefaults.ExpandedShape,
    containerColor: Color = BottomSheetDefaults.ContainerColor,
    contentColor: Color = contentColorFor(containerColor),
    tonalElevation: Dp = 0.dp,
    scrimColor: Color = BottomSheetDefaults.ScrimColor,
    dragHandle: @Composable (() -> Unit)? = { BottomSheetDefaults.DragHandle() },
    contentWindowInsets: @Composable () -> WindowInsets = { BottomSheetDefaults.modalWindowInsets },
    properties: ModalBottomSheetProperties = ModalBottomSheetProperties(),
    content: @Composable ColumnScope.() -> Unit,
) {
    val miuixStyle = LocalUiStyle.current == UiStyle.MIUIX
    val resolvedContentColor = if (
        miuixStyle && containerColor == BottomSheetDefaults.ContainerColor &&
        contentColor == contentColorFor(containerColor)
    ) {
        MiuixTheme.colorScheme.onBackground
    } else {
        contentColor
    }
    val useMiuix = miuixStyle &&
        SheetValue.PartiallyExpanded !in sheetState.enabledValues &&
        SheetValue.Hidden in sheetState.enabledValues &&
        sheetState.usesDefaultConfirmation() &&
        properties == ModalBottomSheetProperties(
            shouldDismissOnBackPress = sheetGesturesEnabled,
            shouldDismissOnClickOutside = sheetGesturesEnabled,
        ) &&
        shape == BottomSheetDefaults.ExpandedShape &&
        tonalElevation == 0.dp &&
        scrimColor == BottomSheetDefaults.ScrimColor

    if (useMiuix) {
        MiuixModalBottomSheet(
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            sheetState = sheetState,
            sheetMaxWidth = sheetMaxWidth,
            containerColor = containerColor,
            contentColor = resolvedContentColor,
            dragHandle = dragHandle,
            contentWindowInsets = contentWindowInsets,
            allowDismiss = sheetGesturesEnabled,
            content = content,
        )
    } else {
        MaterialModalBottomSheet(
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            sheetState = sheetState.materialState,
            sheetMaxWidth = sheetMaxWidth,
            sheetGesturesEnabled = sheetGesturesEnabled,
            shape = shape,
            containerColor = containerColor,
            contentColor = resolvedContentColor,
            tonalElevation = tonalElevation,
            scrimColor = scrimColor,
            dragHandle = dragHandle,
            contentWindowInsets = contentWindowInsets,
            properties = properties,
        ) {
            val scope = rememberCoroutineScope()
            val dismissState: (() -> Unit)? = if (miuixStyle && !sheetState.usesDefaultConfirmation()) {
                {
                    if (SheetValue.Hidden in sheetState.enabledValues) {
                        scope.launch {
                            sheetState.hide()
                            if (!sheetState.isVisible) onDismissRequest()
                        }
                    }
                }
            } else {
                LocalDismissState.current
            }
            CompositionLocalProvider(LocalDismissState provides dismissState) {
                content()
            }
        }
    }
}


/**
 * 底部弹层的状态，支持程序化展开和关闭。
 *
 * @param materialState Material 实现使用的底层状态。
 * @param enabledValues 弹层允许停留的位置。
 * @param usesDefaultConfirmation 是否使用默认的状态变更确认逻辑。
 * @param confirmValueChange 状态变化前用于决定是否允许变化的回调。
 */
@Stable
class SheetState internal constructor(
    internal val materialState: androidx.compose.material3.SheetState,
    internal val enabledValues: Set<SheetValue>,
    internal val usesDefaultConfirmation: () -> Boolean,
    private val confirmValueChange: (SheetValue) -> Boolean,
) {
    internal var miuixAttached by mutableStateOf(false)
    internal var miuixShown by mutableStateOf(false)
    private var miuixValue by mutableStateOf(SheetValue.Hidden)
    private var miuixTarget by mutableStateOf(SheetValue.Hidden)
    private var pendingHide: CompletableDeferred<Unit>? = null
    private var miuixOffset by mutableStateOf(Float.NaN)

    /**
     * 弹层当前停留的位置。
     */
    val currentValue: SheetValue
        get() = if (miuixAttached) miuixValue else materialState.currentValue

    /**
     * 弹层正在移动到的位置。
     */
    val targetValue: SheetValue
        get() = if (miuixAttached) miuixTarget else materialState.targetValue

    /**
     * 弹层当前是否可见。
     */
    val isVisible: Boolean
        get() = if (miuixAttached) miuixValue != SheetValue.Hidden else materialState.isVisible

    /**
     * 弹层是否正在播放状态切换动画。
     */
    val isAnimationRunning: Boolean
        get() = if (miuixAttached) miuixValue != miuixTarget else materialState.isAnimationRunning

    /**
     * 弹层是否具有完全展开的位置。
     */
    val hasExpandedState: Boolean
        get() = if (miuixAttached) true else materialState.hasExpandedState

    /**
     * 弹层是否具有部分展开的位置。
     */
    val hasPartiallyExpandedState: Boolean
        get() = if (miuixAttached) false else materialState.hasPartiallyExpandedState

    /**
     * 获取弹层当前的像素偏移量。
     */
    fun requireOffset(): Float {
        if (!miuixAttached) return materialState.requireOffset()
        check(!miuixOffset.isNaN()) { "The bottom sheet offset has not been initialized." }
        return miuixOffset
    }

    /**
     * 将弹层展开到完全展开的位置。
     */
    suspend fun expand() {
        if (miuixAttached) {
            showMiuix()
        } else {
            materialState.expand()
        }
    }

    /**
     * 将弹层展开到部分展开的位置。
     */
    suspend fun partialExpand() {
        check(SheetValue.PartiallyExpanded in enabledValues) {
            "The partially expanded state is not enabled."
        }
        materialState.partialExpand()
    }

    /**
     * 显示弹层，优先停留在允许的部分展开位置。
     */
    suspend fun show() {
        if (miuixAttached) {
            showMiuix()
        } else {
            materialState.show()
        }
    }

    /**
     * 隐藏弹层，并在关闭动画结束后返回。
     */
    suspend fun hide() {
        check(SheetValue.Hidden in enabledValues) { "The hidden state is not enabled." }
        if (miuixAttached) {
            if (!confirmValueChange(SheetValue.Hidden)) return
            if (!miuixShown) {
                pendingHide?.await()
                return
            }
            val completion = CompletableDeferred<Unit>()
            pendingHide?.cancel(CancellationException("Bottom sheet hide was interrupted."))
            pendingHide = completion
            miuixTarget = SheetValue.Hidden
            miuixShown = false
            completion.await()
        } else {
            materialState.hide()
        }
    }

    internal fun attachMiuix() {
        miuixAttached = true
    }

    internal fun detachMiuix() {
        pendingHide?.cancel(CancellationException("Bottom sheet was detached."))
        pendingHide = null
        miuixAttached = false
        miuixShown = false
        miuixValue = SheetValue.Hidden
        miuixTarget = SheetValue.Hidden
        miuixOffset = Float.NaN
    }

    internal fun updateMiuixOffset(offset: Float) {
        miuixOffset = offset
    }

    internal fun showMiuix() {
        if (confirmValueChange(SheetValue.Expanded)) {
            pendingHide?.cancel(CancellationException("Bottom sheet hide was interrupted."))
            pendingHide = null
            miuixTarget = SheetValue.Expanded
            miuixValue = SheetValue.Expanded
            miuixShown = true
        }
    }

    internal fun requestMiuixDismiss() {
        if (pendingHide == null) {
            pendingHide = CompletableDeferred()
        }
        miuixTarget = SheetValue.Hidden
        miuixShown = false
    }

    internal fun finishMiuixDismiss() {
        miuixValue = SheetValue.Hidden
        miuixTarget = SheetValue.Hidden
        pendingHide?.complete(Unit)
        pendingHide = null
    }
}

@Composable
private fun MiuixModalBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier,
    sheetState: SheetState,
    sheetMaxWidth: Dp,
    containerColor: Color,
    contentColor: Color,
    dragHandle: @Composable (() -> Unit)?,
    contentWindowInsets: @Composable () -> WindowInsets,
    allowDismiss: Boolean,
    content: @Composable ColumnScope.() -> Unit,
) {
    var userDismissRequested by remember(sheetState) { mutableStateOf(false) }
    val currentOnDismissRequest by rememberUpdatedState(onDismissRequest)
    DisposableEffect(sheetState) {
        sheetState.attachMiuix()
        onDispose { sheetState.detachMiuix() }
    }
    LaunchedEffect(sheetState) {
        sheetState.showMiuix()
    }
    LaunchedEffect(sheetState.miuixShown) {
        if (sheetState.miuixShown) userDismissRequested = false
    }
    MiuixWindowBottomSheet(
        show = sheetState.miuixShown,
        modifier = modifier.onGloballyPositioned { sheetState.updateMiuixOffset(it.positionInWindow().y) },
        backgroundColor = containerColor,
        sheetMaxWidth = sheetMaxWidth,
        outsideMargin = DpSize.Zero,
        insideMargin = DpSize.Zero,
        defaultWindowInsetsPadding = false,
        dragHandleColor = Color.Transparent,
        allowDismiss = allowDismiss,
        onDismissRequest = {
            userDismissRequested = true
            sheetState.requestMiuixDismiss()
        },
        onDismissFinished = {
            sheetState.finishMiuixDismiss()
            if (userDismissRequested) {
                userDismissRequested = false
                currentOnDismissRequest()
            }
        },
    ) {
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            LocalMiuixContentColor provides contentColor,
        ) {
            Column(modifier = Modifier.windowInsetsPadding(contentWindowInsets())) {
                if (dragHandle != null) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        dragHandle()
                    }
                }
                content()
            }
        }
    }
}
