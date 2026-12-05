package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.LargeTopAppBar as MaterialLargeTopAppBar
import androidx.compose.material3.TopAppBar as MaterialTopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.lerp as lerpDp
import top.yukonga.miuix.kmp.basic.MiuixScrollBehavior
import top.yukonga.miuix.kmp.basic.ScrollBehavior as MiuixScrollBehaviorType
import top.yukonga.miuix.kmp.basic.SmallTopAppBar as MiuixSmallTopAppBar
import top.yukonga.miuix.kmp.basic.TopAppBar as MiuixTopAppBar
import top.yukonga.miuix.kmp.basic.TopAppBarDefaults as MiuixTopAppBarDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

/**
 * 顶部栏的颜色配置。
 */
typealias TopAppBarColors = androidx.compose.material3.TopAppBarColors

/**
 * 顶部栏的滚动行为。
 */
typealias TopAppBarScrollBehavior = androidx.compose.material3.TopAppBarScrollBehavior

/**
 * 顶部栏的滚动状态。
 */
typealias TopAppBarState = androidx.compose.material3.TopAppBarState

/**
 * 显示包含标题、导航图标和操作的顶部栏。
 *
 * @param title 顶部栏标题。
 * @param modifier 应用于顶部栏的修饰符。
 * @param navigationIcon 导航图标。
 * @param actions 顶部栏操作内容。
 * @param expandedHeight 顶部栏展开时的高度。
 * @param windowInsets 顶部栏使用的窗口内边距。
 * @param colors 顶部栏的颜色。
 * @param scrollBehavior 顶部栏与滚动内容关联的行为。
 * @param contentPadding 顶部栏内容的内边距。
 */
@Composable
fun TopAppBar(
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    expandedHeight: Dp = TopAppBarDefaults.TopAppBarExpandedHeight,
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    colors: TopAppBarColors = TopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior? = null,
    contentPadding: PaddingValues = TopAppBarDefaults.ContentPadding,
) {

    val preservedTitle = rememberMovableSlot(title)
    val preservedNavigationIcon = rememberMovableSlot(navigationIcon)
    val preservedActions = rememberMovableRowSlot(actions)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        var navigationWidth by remember { mutableIntStateOf(0) }
        var actionsWidth by remember { mutableIntStateOf(0) }
        val scrollState = scrollBehavior?.state
        val customizedLayout = expandedHeight != TopAppBarDefaults.TopAppBarExpandedHeight ||
            contentPadding != TopAppBarDefaults.ContentPadding
        val barColor = lerp(
            colors.containerColor,
            colors.scrolledContainerColor,
            scrollState?.overlappedFraction ?: 0f,
        )
        val actualHeight = if (expandedHeight.isSpecified && expandedHeight != Dp.Infinity) {
            expandedHeight
        } else {
            TopAppBarDefaults.TopAppBarExpandedHeight
        }
        val scrollModifier = if (scrollState == null) {
            Modifier
        } else {
            Modifier
                .clipToBounds()
                .layout { measurable, constraints ->
                    val placeable = measurable.measure(constraints.copy(minHeight = 0))
                    val offset = scrollState.heightOffset.toInt()
                    val height = constraints.constrainHeight((placeable.height + offset).coerceAtLeast(0))
                    layout(placeable.width, height) {
                        placeable.placeRelative(0, offset)
                    }
                }
                .onSizeChanged { size ->
                    val limit = -size.height.toFloat()
                    if (scrollState.heightOffsetLimit != limit) {
                        scrollState.heightOffsetLimit = limit
                    }
                }
        }
        val layoutModifier = if (customizedLayout) {
            Modifier.height(actualHeight).clipToBounds().background(barColor)
        } else {
            Modifier
        }
        val paddingModifier = if (contentPadding == TopAppBarDefaults.ContentPadding) {
            Modifier
        } else {
            Modifier.padding(contentPadding)
        }
        Box(
            modifier = modifier
                .windowInsetsPadding(windowInsets)
                .then(scrollModifier)
                .then(layoutModifier),
        ) {
            MiuixSmallTopAppBar(
                title = "",
                modifier = Modifier.align(Alignment.Center).fillMaxWidth().then(paddingModifier),
                color = barColor,
                navigationIcon = {
                    Box(Modifier.onSizeChanged { navigationWidth = it.width }) {
                        TopAppBarSlot(
                            colors.navigationIconContentColor,
                            MaterialTheme.typography.titleLarge,
                            preservedNavigationIcon,
                        )
                    }
                },
                actions = {
                    Row(
                        modifier = Modifier.onSizeChanged { actionsWidth = it.width },
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TopAppBarSlot(colors.actionIconContentColor, MaterialTheme.typography.labelLarge) {
                            preservedActions()
                        }
                    }
                },
                defaultWindowInsetsPadding = false,
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxWidth()
                    .then(paddingModifier)
                    .miuixTopBarTitlePlacement(navigationWidth, actionsWidth),
                contentAlignment = Alignment.Center,
            ) {
                TopAppBarSlot(
                    colors.titleContentColor,
                    MaterialTheme.typography.titleLarge.copy(textAlign = TextAlign.Center),
                    preservedTitle,
                )
            }
        }
    } else {
        MaterialTopAppBar(
            title = preservedTitle,
            modifier = modifier,
            navigationIcon = preservedNavigationIcon,
            actions = preservedActions,
            expandedHeight = expandedHeight,
            windowInsets = windowInsets,
            colors = colors,
            scrollBehavior = scrollBehavior,
            contentPadding = contentPadding,
        )
    }
}

/**
 * 显示具有大标题的顶部栏。
 *
 * @param title 顶部栏标题。
 * @param modifier 应用于顶部栏的修饰符。
 * @param navigationIcon 导航图标。
 * @param actions 顶部栏操作内容。
 * @param collapsedHeight 顶部栏折叠后的高度。
 * @param expandedHeight 顶部栏展开时的高度。
 * @param windowInsets 顶部栏使用的窗口内边距。
 * @param colors 顶部栏的颜色。
 * @param scrollBehavior 顶部栏与滚动内容关联的行为。
 */
@Composable
fun LargeTopAppBar(
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {},
    collapsedHeight: Dp = TopAppBarDefaults.LargeAppBarCollapsedHeight,
    expandedHeight: Dp = TopAppBarDefaults.LargeAppBarExpandedHeight,
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    colors: TopAppBarColors = TopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {

    val preservedTitle = rememberMovableSlot(title)
    val preservedNavigationIcon = rememberMovableSlot(navigationIcon)
    val preservedActions = rememberMovableRowSlot(actions)
    var navigationWidth by remember { mutableIntStateOf(0) }
    var actionsWidth by remember { mutableIntStateOf(0) }
    val measuredNavigation: @Composable () -> Unit = {
        Box(Modifier.onSizeChanged { navigationWidth = it.width }) {
            preservedNavigationIcon()
        }
    }
    val measuredActions: @Composable RowScope.() -> Unit = {
        Row(
            modifier = Modifier.onSizeChanged { actionsWidth = it.width },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            preservedActions()
        }
    }
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        collapsedHeight == TopAppBarDefaults.LargeAppBarCollapsedHeight &&
        expandedHeight == TopAppBarDefaults.LargeAppBarExpandedHeight
    ) {
        val miuixScrollBehavior = rememberMiuixTopAppBarScrollBehavior(scrollBehavior)
        val collapsedFraction = scrollBehavior?.state?.collapsedFraction ?: 0f
        val overlappedFraction = scrollBehavior?.state?.overlappedFraction ?: 0f
        Box(modifier = modifier.windowInsetsPadding(windowInsets)) {
            MiuixTopAppBar(
                title = "",
                modifier = Modifier.fillMaxWidth(),
                color = lerp(colors.containerColor, colors.scrolledContainerColor, overlappedFraction),
                navigationIcon = {
                    TopAppBarSlot(
                        colors.navigationIconContentColor,
                        MaterialTheme.typography.titleLarge,
                        measuredNavigation,
                    )
                },
                actions = {
                    TopAppBarSlot(colors.actionIconContentColor, MaterialTheme.typography.labelLarge) {
                        measuredActions()
                    }
                },
                scrollBehavior = miuixScrollBehavior,
                defaultWindowInsetsPadding = false,
            )
            if (collapsedFraction < 0.5f) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(start = 24.dp, end = 24.dp, bottom = 16.dp),
                ) {
                    TopAppBarSlot(colors.titleContentColor, MaterialTheme.typography.headlineLarge, preservedTitle)
                }
            } else {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .miuixTopBarTitlePlacement(navigationWidth, actionsWidth),
                    contentAlignment = Alignment.Center,
                ) {
                    TopAppBarSlot(
                        colors.titleContentColor,
                        MaterialTheme.typography.titleLarge.copy(textAlign = TextAlign.Center),
                        preservedTitle,
                    )
                }
            }
        }
    } else if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixCustomLargeTopAppBar(
            title = preservedTitle,
            modifier = modifier,
            navigationIcon = measuredNavigation,
            actions = measuredActions,
            navigationWidth = navigationWidth,
            actionsWidth = actionsWidth,
            collapsedHeight = collapsedHeight,
            expandedHeight = expandedHeight,
            windowInsets = windowInsets,
            colors = colors,
            scrollBehavior = scrollBehavior,
        )
    } else {
        MaterialLargeTopAppBar(
            title = preservedTitle,
            modifier = modifier,
            navigationIcon = preservedNavigationIcon,
            actions = preservedActions,
            collapsedHeight = collapsedHeight,
            expandedHeight = expandedHeight,
            windowInsets = windowInsets,
            colors = colors,
            scrollBehavior = scrollBehavior,
        )
    }
}

@Composable
private fun MiuixCustomLargeTopAppBar(
    title: @Composable () -> Unit,
    modifier: Modifier,
    navigationIcon: @Composable () -> Unit,
    actions: @Composable RowScope.() -> Unit,
    navigationWidth: Int,
    actionsWidth: Int,
    collapsedHeight: Dp,
    expandedHeight: Dp,
    windowInsets: WindowInsets,
    colors: TopAppBarColors,
    scrollBehavior: TopAppBarScrollBehavior?,
) {
    val actualCollapsedHeight = if (collapsedHeight.isSpecified && collapsedHeight != Dp.Infinity) {
        collapsedHeight
    } else {
        TopAppBarDefaults.LargeAppBarCollapsedHeight
    }
    val actualExpandedHeight = if (expandedHeight.isSpecified && expandedHeight != Dp.Infinity) {
        expandedHeight
    } else {
        TopAppBarDefaults.LargeAppBarExpandedHeight
    }
    require(actualExpandedHeight >= actualCollapsedHeight) {
        "The expandedHeight is expected to be greater or equal to the collapsedHeight"
    }
    val scrollState = scrollBehavior?.state
    val offsetLimit = with(LocalDensity.current) {
        -(actualExpandedHeight - actualCollapsedHeight).toPx()
    }
    SideEffect {
        if (scrollState != null && scrollState.heightOffsetLimit != offsetLimit) {
            scrollState.heightOffsetLimit = offsetLimit
        }
    }
    val collapsedFraction = if (actualExpandedHeight == actualCollapsedHeight) {
        1f
    } else {
        scrollState?.collapsedFraction ?: 0f
    }
    val barColor = lerp(
        colors.containerColor,
        colors.scrolledContainerColor,
        scrollState?.overlappedFraction ?: 0f,
    )
    Box(
        modifier = modifier
            .windowInsetsPadding(windowInsets)
            .height(lerpDp(actualExpandedHeight, actualCollapsedHeight, collapsedFraction))
            .clipToBounds()
            .background(barColor),
    ) {
        MiuixSmallTopAppBar(
            title = "",
            modifier = Modifier.fillMaxWidth(),
            color = barColor,
            navigationIcon = {
                TopAppBarSlot(
                    colors.navigationIconContentColor,
                    MaterialTheme.typography.titleLarge,
                    navigationIcon,
                )
            },
            actions = {
                TopAppBarSlot(colors.actionIconContentColor, MaterialTheme.typography.labelLarge) {
                    actions()
                }
            },
            defaultWindowInsetsPadding = false,
        )
        if (collapsedFraction < 0.5f) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, bottom = 16.dp),
            ) {
                TopAppBarSlot(colors.titleContentColor, MaterialTheme.typography.headlineLarge, title)
            }
        } else {
            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .miuixTopBarTitlePlacement(navigationWidth, actionsWidth),
                contentAlignment = Alignment.Center,
            ) {
                TopAppBarSlot(
                    colors.titleContentColor,
                    MaterialTheme.typography.titleLarge.copy(textAlign = TextAlign.Center),
                    title,
                )
            }
        }
    }
}

@Composable
private fun rememberMiuixTopAppBarScrollBehavior(
    materialBehavior: TopAppBarScrollBehavior?,
): MiuixScrollBehaviorType? {
    if (materialBehavior == null) {
        return null
    }

    val miuixBehavior = MiuixScrollBehavior()
    val limit = miuixBehavior.state.heightOffsetLimit
    val materialOffset = materialBehavior.state.heightOffset
    val contentOffset = materialBehavior.state.contentOffset
    SideEffect {
        if (limit != -Float.MAX_VALUE && limit <= 0f) {
            materialBehavior.state.heightOffsetLimit = limit
            materialBehavior.state.heightOffset = materialOffset
            miuixBehavior.state.heightOffset = materialBehavior.state.heightOffset
        }
        miuixBehavior.state.contentOffset = contentOffset
    }
    return miuixBehavior
}

/**
 * 在导航区和操作区之间放置标题，空间允许时相对于整个顶部栏居中。
 *
 * @param navigationWidth 导航内容的像素宽度。
 * @param actionsWidth 操作内容的像素宽度。
 */
private fun Modifier.miuixTopBarTitlePlacement(
    navigationWidth: Int,
    actionsWidth: Int,
): Modifier = layout { measurable, constraints ->
    if (!constraints.hasBoundedWidth) {
        val placeable = measurable.measure(constraints)
        layout(placeable.width, placeable.height) {
            placeable.placeRelative(0, 0)
        }
    } else {
        val width = constraints.maxWidth
        val start = (
            navigationWidth +
                MiuixTopAppBarDefaults.NavigationIconPadding.roundToPx() +
                MiuixTopAppBarDefaults.TitleControlSpacing.roundToPx()
            ).coerceIn(0, width)
        val end = (
            actionsWidth +
                MiuixTopAppBarDefaults.ActionIconPadding.roundToPx() +
                MiuixTopAppBarDefaults.TitleControlSpacing.roundToPx()
            ).coerceIn(0, width)
        val availableWidth = (width - start - end).coerceAtLeast(0)
        val placeable = measurable.measure(constraints.copy(minWidth = 0, maxWidth = availableWidth))
        val centeredStart = (width - placeable.width) / 2
        val maximumStart = (width - end - placeable.width).coerceAtLeast(start)
        val titleStart = centeredStart.coerceIn(start, maximumStart)
        layout(width, placeable.height) {
            placeable.placeRelative(titleStart, 0)
        }
    }
}

@Composable
private fun TopAppBarSlot(
    color: Color,
    style: TextStyle,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
        LocalTextStyle provides style,
        content = content,
    )
}
