package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BasicTooltipDefaults
import androidx.compose.foundation.MutatePriority
import androidx.compose.foundation.MutatorMutex
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.PlainTooltip as MaterialPlainTooltip
import androidx.compose.material3.TooltipBox as MaterialTooltipBox
import androidx.compose.material3.TooltipDefaults as MaterialTooltipDefaults
import androidx.compose.material3.rememberTooltipState as rememberMaterialTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupPositionProvider
import top.yukonga.miuix.kmp.basic.TooltipAnchorPosition as MiuixTooltipAnchorPosition
import top.yukonga.miuix.kmp.basic.TooltipBox as MiuixTooltipBox
import top.yukonga.miuix.kmp.basic.TooltipDefaults as MiuixTooltipDefaults
import top.yukonga.miuix.kmp.basic.TooltipScope as MiuixTooltipScope
import top.yukonga.miuix.kmp.basic.TooltipState as MiuixTooltipState
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

/**
 * 提示框相对于锚点的首选位置。
 */
typealias TooltipAnchorPosition = androidx.compose.material3.TooltipAnchorPosition

/**
 * 提示框的显示状态。
 */
typealias TooltipState = androidx.compose.material3.TooltipState

/**
 * Material 提示框的默认箭头形状。
 */
typealias DefaultTooltipCaretShape = androidx.compose.material3.DefaultTooltipCaretShape

/**
 * 提示框内容的作用域。
 *
 * @param anchorBounds 获取锚点布局坐标的方法。
 * @param positionProvider 提示框使用的位置提供器。
 * @param materialScope Material 提示框的原始作用域。
 * @param miuixScope Miuix 提示框的原始作用域。
 */
class TooltipScope internal constructor(
    private val anchorBounds: () -> LayoutCoordinates?,
    private val positionProvider: PopupPositionProvider,
    internal val materialScope: androidx.compose.material3.TooltipScope?,
    internal val miuixScope: MiuixTooltipScope?,
) {
    /**
     * 获取锚点的布局坐标；锚点尚未布局时返回空值。
     */
    fun obtainAnchorBounds(): LayoutCoordinates? = anchorBounds()

    /**
     * 获取提示框使用的位置提供器。
     */
    fun obtainPositionProvider(): PopupPositionProvider = positionProvider
}

/**
 * 提示框的默认配置。
 */
object TooltipDefaults {
    /**
     * 提示框默认箭头的尺寸。
     */
    val caretSize: DpSize = MaterialTooltipDefaults.caretSize

    /**
     * 创建默认尺寸的提示框箭头。
     */
    fun caretShape(): DefaultTooltipCaretShape = MaterialTooltipDefaults.caretShape()

    /**
     * 创建指定尺寸的提示框箭头。
     *
     * @param caretSize 箭头尺寸。
     */
    fun caretShape(caretSize: DpSize): Shape = MaterialTooltipDefaults.caretShape(caretSize)

    /**
     * 普通提示框的最大宽度。
     */
    val plainTooltipMaxWidth: Dp = MaterialTooltipDefaults.plainTooltipMaxWidth

    /**
     * 普通提示框的默认形状。
     */
    val plainTooltipContainerShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixTooltipDefaults.PlainTooltipCornerRadius)
        } else {
            MaterialTooltipDefaults.plainTooltipContainerShape
        }

    /**
     * 普通提示框的默认内容色。
     */
    val plainTooltipContentColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTooltipDefaults.plainTooltipContentColor
        } else {
            MaterialTooltipDefaults.plainTooltipContentColor
        }

    /**
     * 普通提示框的默认背景色。
     */
    val plainTooltipContainerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTooltipDefaults.plainTooltipContainerColor
        } else {
            MaterialTooltipDefaults.plainTooltipContainerColor
        }

    /**
     * 创建提示框相对于锚点的位置提供器。
     *
     * @param positioning 提示框的首选位置。
     * @param spacingBetweenTooltipAndAnchor 提示框与锚点之间的间距。
     */
    @Composable
    fun rememberTooltipPositionProvider(
        positioning: TooltipAnchorPosition,
        spacingBetweenTooltipAndAnchor: Dp = 4.dp,
    ): PopupPositionProvider {
        return if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTooltipDefaults.rememberTooltipPositionProvider(
                positioning = when (positioning) {
                    TooltipAnchorPosition.Above -> MiuixTooltipAnchorPosition.Above
                    TooltipAnchorPosition.Below -> MiuixTooltipAnchorPosition.Below
                    TooltipAnchorPosition.Left -> MiuixTooltipAnchorPosition.Left
                    TooltipAnchorPosition.Right -> MiuixTooltipAnchorPosition.Right
                    TooltipAnchorPosition.Start -> MiuixTooltipAnchorPosition.Start
                    else -> MiuixTooltipAnchorPosition.End
                },
                spacingBetweenTooltipAndAnchor = spacingBetweenTooltipAndAnchor,
            )
        } else {
            MaterialTooltipDefaults.rememberTooltipPositionProvider(positioning, spacingBetweenTooltipAndAnchor)
        }
    }
}

/**
 * 创建并记住提示框的显示状态。
 *
 * @param initialIsVisible 初始时是否显示提示框。
 * @param isPersistent 是否保持显示直到主动关闭。
 * @param mutatorMutex 用于协调多个提示框显示的互斥对象。
 */
@Composable
fun rememberTooltipState(
    initialIsVisible: Boolean = false,
    isPersistent: Boolean = false,
    mutatorMutex: MutatorMutex = BasicTooltipDefaults.GlobalMutatorMutex,
): TooltipState = rememberMaterialTooltipState(initialIsVisible, isPersistent, mutatorMutex)

/**
 * 在锚点附近显示提示框。
 *
 * @param positionProvider 提示框的位置提供器。
 * @param tooltip 提示框内容插槽。
 * @param state 提示框的显示状态。
 * @param modifier 应用于锚点容器的修饰符。
 * @param onDismissRequest 请求关闭时的回调。
 * @param focusable 提示框是否可以获取焦点。
 * @param enableUserInput 是否响应锚点上的长按或悬停。
 * @param hasAction 提示框内容是否包含操作。
 * @param content 锚点内容。
 */
@Composable
fun TooltipBox(
    positionProvider: PopupPositionProvider,
    tooltip: @Composable TooltipScope.() -> Unit,
    state: TooltipState,
    modifier: Modifier = Modifier,
    onDismissRequest: (() -> Unit)? = null,
    focusable: Boolean = false,
    enableUserInput: Boolean = true,
    hasAction: Boolean = false,
    content: @Composable () -> Unit,
) {
    val movableContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX && onDismissRequest == null && !hasAction) {
        val miuixState = remember(state) { MaterialToMiuixTooltipState(state) }
        MiuixTooltipBox(
            positionProvider = positionProvider,
            tooltip = {
                val miuixScope = this
                TooltipScope(miuixScope::obtainAnchorBounds, positionProvider, null, miuixScope).tooltip()
            },
            state = miuixState,
            modifier = modifier,
            focusable = focusable,
            enableUserInput = enableUserInput,
            content = movableContent,
        )
    } else {
        MaterialTooltipBox(
            positionProvider = positionProvider,
            tooltip = {
                val scope = this
                TooltipScope(scope::obtainAnchorBounds, positionProvider, scope, null).tooltip()
            },
            state = state,
            modifier = modifier,
            onDismissRequest = onDismissRequest,
            focusable = focusable,
            enableUserInput = enableUserInput,
            hasAction = hasAction,
            content = movableContent,
        )
    }
}

/**
 * 显示普通提示框的内容。
 *
 * @param modifier 应用于提示框的修饰符。
 * @param caretShape 提示框指向锚点的箭头形状。
 * @param maxWidth 提示框的最大宽度。
 * @param shape 提示框的形状。
 * @param contentColor 内容的默认颜色。
 * @param containerColor 提示框的背景色。
 * @param tonalElevation 提示框的色调高度。
 * @param shadowElevation 提示框的阴影高度。
 * @param content 提示框内容。
 */
@Composable
fun TooltipScope.PlainTooltip(
    modifier: Modifier = Modifier,
    caretShape: Shape? = null,
    maxWidth: Dp = TooltipDefaults.plainTooltipMaxWidth,
    shape: Shape = TooltipDefaults.plainTooltipContainerShape,
    contentColor: Color = TooltipDefaults.plainTooltipContentColor,
    containerColor: Color = TooltipDefaults.plainTooltipContainerColor,
    tonalElevation: Dp = 0.dp,
    shadowElevation: Dp = 0.dp,
    content: @Composable () -> Unit,
) {
    val scope = materialScope
    val miuixStyle = LocalUiStyle.current == UiStyle.MIUIX
    if (scope != null && (!miuixStyle || caretShape != null)) {
        with(scope) {
            MaterialPlainTooltip(
                modifier = modifier,
                caretShape = caretShape,
                maxWidth = maxWidth,
                shape = shape,
                contentColor = contentColor,
                containerColor = containerColor,
                tonalElevation = tonalElevation,
                shadowElevation = shadowElevation,
                content = content,
            )
        }
    } else {
        var anchorCenter by remember { mutableStateOf<Offset?>(null) }
        var tooltipPosition by remember { mutableStateOf<Offset?>(null) }
        val tooltipShape = if (caretShape == null) {
            shape
        } else {
            remember(shape, caretShape, anchorCenter, tooltipPosition) {
                MiuixTooltipCaretShape(shape, caretShape, anchorCenter, tooltipPosition)
            }
        }
        Surface(
            modifier = modifier
                .widthIn(max = maxWidth)
                .onGloballyPositioned { coordinates ->
                    tooltipPosition = coordinates.positionInWindow()
                    val anchor = obtainAnchorBounds()
                    anchorCenter = if (anchor != null && anchor.isAttached) {
                        anchor.positionInWindow() + Offset(anchor.size.width / 2f, anchor.size.height / 2f)
                    } else {
                        null
                    }
                },
            shape = tooltipShape,
            color = containerColor,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
        ) {
            CompositionLocalProvider(
                LocalContentColor provides contentColor,
                LocalMiuixContentColor provides contentColor,
            ) {
                Box(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), content = { content() })
            }
        }
    }
}

private class MiuixTooltipCaretShape(
    private val surfaceShape: Shape,
    private val caretShape: Shape,
    private val anchorCenter: Offset?,
    private val tooltipPosition: Offset?,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val surface = surfaceShape.createOutline(size, layoutDirection, density)
        if (anchorCenter == null || tooltipPosition == null) return surface

        val anchor = anchorCenter - tooltipPosition
        val horizontalDistance = maxOf(-anchor.x, anchor.x - size.width, 0f)
        val verticalDistance = maxOf(-anchor.y, anchor.y - size.height, 0f)
        val matrix = Matrix()
        if (horizontalDistance > verticalDistance) {
            val right = anchor.x > size.width / 2f
            matrix.translate(if (right) size.width else 0f, anchor.y.coerceIn(0f, size.height))
            matrix.rotateZ(if (right) -90f else 90f)
        } else {
            val below = anchor.y > size.height / 2f
            matrix.translate(anchor.x.coerceIn(0f, size.width), if (below) size.height else 0f)
            if (!below) matrix.rotateZ(180f)
        }

        fun Path.addOutline(outline: Outline) {
            when (outline) {
                is Outline.Generic -> addPath(outline.path)
                is Outline.Rectangle -> addRect(outline.rect)
                is Outline.Rounded -> addRoundRect(outline.roundRect)
            }
        }

        val surfacePath = Path().apply { addOutline(surface) }
        val caretPath = Path().apply {
            addOutline(caretShape.createOutline(size, layoutDirection, density))
            transform(matrix)
        }
        return Outline.Generic(Path.combine(PathOperation.Union, surfacePath, caretPath))
    }
}

private class MaterialToMiuixTooltipState(private val state: TooltipState) : MiuixTooltipState {
    override val transition get() = state.transition
    override val isVisible get() = state.isVisible
    override val isPersistent get() = state.isPersistent

    override suspend fun show(mutatePriority: MutatePriority) = state.show(mutatePriority)

    override fun dismiss() = state.dismiss()

    override fun onDispose() = state.onDispose()
}
