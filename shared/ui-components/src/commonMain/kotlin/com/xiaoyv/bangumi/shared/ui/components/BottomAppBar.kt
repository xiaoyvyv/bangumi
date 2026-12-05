package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.BottomAppBar as MaterialBottomAppBar
import androidx.compose.material3.LocalAbsoluteTonalElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.constrainHeight
import kotlin.math.roundToInt
import top.yukonga.miuix.kmp.basic.NavigationBar as MiuixNavigationBar
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 底部栏的滚动行为。
 */
typealias BottomAppBarScrollBehavior = androidx.compose.material3.BottomAppBarScrollBehavior

/**
 * 显示包含操作和可选悬浮按钮的底部栏。
 *
 * @param actions 底部栏的操作内容。
 * @param modifier 应用于底部栏的修饰符。
 * @param floatingActionButton 可选的悬浮操作按钮。
 * @param containerColor 底部栏的背景色。
 * @param contentColor 内容的默认颜色。
 * @param tonalElevation 底部栏的色调高度。
 * @param contentPadding 内容的内边距。
 * @param windowInsets 底部栏使用的窗口内边距。
 * @param scrollBehavior 底部栏与滚动内容关联的行为。
 */
@Composable
fun BottomAppBar(
    actions: @Composable RowScope.() -> Unit,
    modifier: Modifier = Modifier,
    floatingActionButton: @Composable (() -> Unit)? = null,
    containerColor: Color = BottomAppBarDefaults.containerColor,
    contentColor: Color = contentColorFor(containerColor),
    tonalElevation: Dp = BottomAppBarDefaults.ContainerElevation,
    contentPadding: PaddingValues = BottomAppBarDefaults.ContentPadding,
    windowInsets: WindowInsets = BottomAppBarDefaults.windowInsets,
    scrollBehavior: BottomAppBarScrollBehavior? = null,
) {

    val preservedActions = rememberMovableRowSlot(actions)
    val preservedFloatingActionButton = rememberMovableOptionalSlot(floatingActionButton)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixBottomAppBar(
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            contentPadding = contentPadding,
            windowInsets = windowInsets,
            scrollBehavior = scrollBehavior,
        ) {
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically, content = preservedActions)
            if (preservedFloatingActionButton != null) {
                Box(contentAlignment = Alignment.Center) {
                    preservedFloatingActionButton()
                }
            }
        }
    } else {
        MaterialBottomAppBar(
            actions = preservedActions,
            modifier = modifier,
            floatingActionButton = preservedFloatingActionButton,
            containerColor = containerColor,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            contentPadding = contentPadding,
            windowInsets = windowInsets,
            scrollBehavior = scrollBehavior,
        )
    }
}

/**
 * 显示由调用方提供内容的底部栏。
 *
 * @param modifier 应用于底部栏的修饰符。
 * @param containerColor 底部栏的背景色。
 * @param contentColor 内容的默认颜色。
 * @param tonalElevation 底部栏的色调高度。
 * @param contentPadding 内容的内边距。
 * @param windowInsets 底部栏使用的窗口内边距。
 * @param scrollBehavior 底部栏与滚动内容关联的行为。
 * @param content 底部栏内容。
 */
@Composable
fun BottomAppBar(
    modifier: Modifier = Modifier,
    containerColor: Color = BottomAppBarDefaults.containerColor,
    contentColor: Color = contentColorFor(containerColor),
    tonalElevation: Dp = BottomAppBarDefaults.ContainerElevation,
    contentPadding: PaddingValues = BottomAppBarDefaults.ContentPadding,
    windowInsets: WindowInsets = BottomAppBarDefaults.windowInsets,
    scrollBehavior: BottomAppBarScrollBehavior? = null,
    content: @Composable RowScope.() -> Unit,
) {

    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixBottomAppBar(
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            contentPadding = contentPadding,
            windowInsets = windowInsets,
            scrollBehavior = scrollBehavior,
            content = preservedContent,
        )
    } else {
        MaterialBottomAppBar(
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor,
            tonalElevation = tonalElevation,
            contentPadding = contentPadding,
            windowInsets = windowInsets,
            scrollBehavior = scrollBehavior,
            content = preservedContent,
        )
    }
}

@Composable
private fun MiuixBottomAppBar(
    modifier: Modifier,
    containerColor: Color,
    contentColor: Color,
    tonalElevation: Dp,
    contentPadding: PaddingValues,
    windowInsets: WindowInsets,
    scrollBehavior: BottomAppBarScrollBehavior?,
    content: @Composable RowScope.() -> Unit,
) {
    val absoluteElevation = LocalAbsoluteTonalElevation.current + tonalElevation
    val resolvedColor = miuixSurfaceColor(containerColor, absoluteElevation)
    val resolvedContentColor = if (
        containerColor == BottomAppBarDefaults.containerColor &&
        contentColor == contentColorFor(containerColor)
    ) {
        MiuixTheme.colorScheme.onSurface
    } else {
        contentColor
    }
    val state = scrollBehavior?.state
    val scrollModifier = if (state == null) {
        Modifier
    } else {
        Modifier
            .clipToBounds()
            .layout { measurable, constraints ->
                val placeable = measurable.measure(constraints.copy(minHeight = 0))
                val height = constraints.constrainHeight(
                    (placeable.height + state.heightOffset).roundToInt().coerceAtLeast(0),
                )
                layout(placeable.width, height) { placeable.placeRelative(0, 0) }
            }
            .onSizeChanged { size ->
                val limit = -size.height.toFloat()
                if (state.heightOffsetLimit != limit) state.heightOffsetLimit = limit
            }
    }
    val dragAnimation = remember(state) { Animatable(0f) }
    val dragState = rememberDraggableState { delta ->
        if (state != null) state.heightOffset -= delta
    }
    val dragModifier = if (scrollBehavior != null && !scrollBehavior.isPinned && state != null) {
        Modifier.draggable(
            state = dragState,
            orientation = Orientation.Vertical,
            onDragStarted = { dragAnimation.stop() },
            onDragStopped = { velocity ->
                dragAnimation.updateBounds(state.heightOffsetLimit, 0f)
                dragAnimation.snapTo(state.heightOffset)
                scrollBehavior.flingAnimationSpec?.let { spec ->
                    dragAnimation.animateDecay(-velocity, spec) { state.heightOffset = value }
                }
                scrollBehavior.snapAnimationSpec?.let { spec ->
                    val target = if (state.collapsedFraction >= 0.5f) state.heightOffsetLimit else 0f
                    dragAnimation.animateTo(target, spec) { state.heightOffset = value }
                }
            },
        )
    } else {
        Modifier
    }
    CompositionLocalProvider(
        LocalContentColor provides resolvedContentColor,
        LocalMiuixContentColor provides resolvedContentColor,
        LocalAbsoluteTonalElevation provides absoluteElevation,
    ) {
        MiuixNavigationBar(
            modifier = modifier
                .then(scrollModifier)
                .windowInsetsPadding(windowInsets)
                .then(dragModifier),
            color = resolvedColor,
            defaultWindowInsetsPadding = false,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(contentPadding),
                verticalAlignment = Alignment.CenterVertically,
                content = content,
            )
        }
    }
}
