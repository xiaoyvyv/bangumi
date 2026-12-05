package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults as MaterialNavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemColors
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationItemColors
import androidx.compose.material3.NavigationItemIconPosition
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailDefaults
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemColors
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarDefaults
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.ShortNavigationBarItemDefaults
import androidx.compose.material3.WideNavigationRail
import androidx.compose.material3.WideNavigationRailColors
import androidx.compose.material3.WideNavigationRailDefaults
import androidx.compose.material3.WideNavigationRailItem
import androidx.compose.material3.WideNavigationRailItemDefaults
import androidx.compose.material3.WideNavigationRailValue
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveComponentOverrideApi
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.rememberWideNavigationRailState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.Stable
import androidx.compose.runtime.State
import androidx.compose.runtime.collection.MutableVector
import androidx.compose.runtime.collection.mutableVectorOf
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.fastFirst
import androidx.window.core.layout.WindowSizeClass
import com.xiaoyv.bangumi.shared.ui.components.BadgedBox
import com.xiaoyv.bangumi.shared.ui.components.DefaultNavigationSuiteScaffoldOverride.NavigationSuiteScaffold
import com.xiaoyv.bangumi.shared.ui.components.Icon
import com.xiaoyv.bangumi.shared.ui.components.LocalContentColor
import com.xiaoyv.bangumi.shared.ui.components.MaterialTheme
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffoldDefaults.navigationSuiteType
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffoldStateImpl.Companion.Saver
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType.Companion.NavigationBar
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType.Companion.NavigationRail
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType.Companion.ShortNavigationBarCompact
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType.Companion.WideNavigationRailCollapsed
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType.Companion.WideNavigationRailExpanded
import com.xiaoyv.bangumi.shared.ui.components.Surface
import com.xiaoyv.bangumi.shared.ui.components.Text
import com.xiaoyv.bangumi.shared.ui.components.contentColorFor
import kotlin.jvm.JvmInline
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * [NavigationSuiteScaffoldState] 的可用状态。
 */
enum class NavigationSuiteScaffoldValue {
    /**
     * 导航组件显示时的状态。
     */
    Visible,

    /**
     * 导航组件隐藏时的状态。
     */
    Hidden,
}

/**
 * 可提升的导航框架状态，用于观察和控制导航组件的显示与隐藏。
 *
 * @see rememberNavigationSuiteScaffoldState 创建默认状态实现。
 */
@Stable
interface NavigationSuiteScaffoldState {
    /**
     * 当前是否正在播放状态动画。
     */
    val isAnimating: Boolean

    /**
     * 导航组件动画的目标显示状态。
     */
    val targetValue: NavigationSuiteScaffoldValue

    /**
     * 导航组件当前的显示状态。
     */
    val currentValue: NavigationSuiteScaffoldValue

    /**
     * 通过动画隐藏导航组件，并等待动画完成。
     */
    suspend fun hide()

    /**
     * 通过动画显示导航组件，并等待动画完成。
     */
    suspend fun show()

    /**
     * 切换导航组件的显示状态，并等待动画完成。
     */
    suspend fun toggle()

    /**
     * 不播放动画，直接设置导航组件的显示状态。
     *
     * @param targetValue 要设置的目标状态。
     */
    suspend fun snapTo(targetValue: NavigationSuiteScaffoldValue)
}

/**
 * 创建并记住 [NavigationSuiteScaffoldState]。
 *
 * @param initialValue 初始的导航组件显示状态。
 */
@Composable
fun rememberNavigationSuiteScaffoldState(
    initialValue: NavigationSuiteScaffoldValue = NavigationSuiteScaffoldValue.Visible
): NavigationSuiteScaffoldState {
    return rememberSaveable(saver = Saver()) {
        NavigationSuiteScaffoldStateImpl(initialValue = initialValue)
    }
}

/**
 * 根据当前 [NavigationSuiteType] 布置导航组件和页面内容。
 *
 * 通过 [NavigationSuiteScaffoldState] 可以使用动画显示或隐藏导航组件。主要操作内容
 * 可以是悬浮按钮等组件，它的位置由当前导航类型决定。
 *
 * @param navigationItems 要显示的导航项，通常由 [NavigationSuiteItem] 提供。
 * @param modifier 应用于导航框架的修饰符。
 * @param navigationSuiteType 当前导航类型，默认值由 [NavigationSuiteScaffoldDefaults.navigationSuiteType] 提供。
 * @param navigationSuiteColors 导航组件的容器颜色与内容颜色。
 * @param containerColor 包含 [content] 在内的框架背景色；使用 [Color.Transparent] 可不绘制背景。
 * @param contentColor 框架内容中文字和图标的首选颜色。
 * @param state 用于控制导航组件显示状态的状态对象。
 * @param navigationItemVerticalArrangement 垂直导航组件中导航项的排列方式，建议使用
 *   [Arrangement.Top]、[Arrangement.Center] 或 [Arrangement.Bottom]。
 * @param primaryActionContent 可选的主要操作内容；垂直导航组件将其放在头部，水平导航组件将其放在上方。
 * @param primaryActionContentHorizontalAlignment 主要操作内容与水平导航组件一起显示时的水平对齐方式。
 * @param content 页面内容。
 */
@OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
@Composable
fun NavigationSuiteScaffold(
    navigationItems: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    navigationSuiteType: NavigationSuiteType =
        navigationSuiteType(WindowAdaptiveInfoDefault),
    navigationSuiteColors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    containerColor: Color = NavigationSuiteScaffoldDefaults.containerColor,
    contentColor: Color = NavigationSuiteScaffoldDefaults.contentColor,
    state: NavigationSuiteScaffoldState = rememberNavigationSuiteScaffoldState(),
    navigationItemVerticalArrangement: Arrangement.Vertical =
        NavigationSuiteDefaults.verticalArrangement,
    primaryActionContent: @Composable (() -> Unit) = {},
    primaryActionContentHorizontalAlignment: Alignment.Horizontal =
        NavigationSuiteScaffoldDefaults.primaryActionContentAlignment,
    content: @Composable () -> Unit,
) {
    val preservedContent = rememberMovableSlot(content)
    val preservedNavigationItems = rememberMovableSlot(navigationItems)
    val scope =
        NavigationSuiteScaffoldWithPrimaryActionOverrideScope(
            navigationItems = preservedNavigationItems,
            modifier = modifier,
            navigationSuiteType = navigationSuiteType,
            navigationSuiteColors = navigationSuiteColors,
            containerColor = containerColor,
            contentColor = contentColor,
            state = state,
            navigationItemVerticalArrangement = navigationItemVerticalArrangement,
            primaryActionContent = primaryActionContent,
            primaryActionContentHorizontalAlignment = primaryActionContentHorizontalAlignment,
            content = preservedContent,
        )
    with(LocalNavigationSuiteScaffoldWithPrimaryActionOverride.current) {
        scope.NavigationSuiteScaffoldWithPrimaryAction()
    }
}

/**
 * 提供带主要操作内容的 [NavigationSuiteScaffold] 默认实现。
 *
 * 未指定自定义覆盖实现时使用此实现。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
object DefaultNavigationSuiteScaffoldWithPrimaryActionOverride :
    NavigationSuiteScaffoldWithPrimaryActionOverride {
    @Composable
    override fun NavigationSuiteScaffoldWithPrimaryActionOverrideScope.NavigationSuiteScaffoldWithPrimaryAction() {
        Surface(modifier = modifier, color = containerColor, contentColor = contentColor) {
            NavigationSuiteScaffoldLayout(
                navigationSuite = {
                    NavigationSuite(
                        navigationSuiteType = navigationSuiteType,
                        colors = navigationSuiteColors,
                        primaryActionContent = primaryActionContent,
                        verticalArrangement = navigationItemVerticalArrangement,
                        content = navigationItems,
                    )
                },
                navigationSuiteType = navigationSuiteType,
                state = state,
                primaryActionContent = primaryActionContent,
                primaryActionContentHorizontalAlignment = primaryActionContentHorizontalAlignment,
                content = {
                    Box(
                        Modifier.navigationSuiteScaffoldConsumeWindowInsets(
                            navigationSuiteType,
                            state,
                        )
                    ) {
                        content()
                    }
                },
            )
        }
    }
}

/**
 * 根据当前 [NavigationSuiteType] 放置导航组件和页面内容。
 *
 * 建议使用接受 [NavigationSuiteItem] 列表的 [NavigationSuiteScaffold] 重载。
 *
 * 可以通过 [NavigationSuiteScaffoldState] 以动画显示或隐藏导航组件。
 *
 * @param navigationSuiteItems 需要显示的导航项。
 * @param modifier 应用于导航页面容器的修饰符。
 * @param layoutType 导航布局类型，默认根据窗口自适应信息计算。
 * @param navigationSuiteColors 导航组件容器和内容使用的颜色。
 * @param containerColor 页面容器的背景色，包括 [content] 所在区域；可使用 [Color.Transparent]。
 * @param contentColor 页面内容中文字和图标的默认颜色。
 * @param state 控制导航组件显示状态的状态对象。
 * @param content 页面内容。
 */
@OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
@Composable
fun NavigationSuiteScaffold(
    navigationSuiteItems: NavigationSuiteScope.() -> Unit,
    modifier: Modifier = Modifier,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(WindowAdaptiveInfoDefault),
    navigationSuiteColors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    containerColor: Color = NavigationSuiteScaffoldDefaults.containerColor,
    contentColor: Color = NavigationSuiteScaffoldDefaults.contentColor,
    state: NavigationSuiteScaffoldState = rememberNavigationSuiteScaffoldState(),
    content: @Composable () -> Unit = {},
) {
    val preservedContent = rememberMovableSlot(content)
    with(LocalNavigationSuiteScaffoldOverride.current) {
        NavigationSuiteScaffoldOverrideScope(
            navigationSuiteItems = navigationSuiteItems,
            modifier = modifier,
            layoutType = layoutType,
            navigationSuiteColors = navigationSuiteColors,
            containerColor = containerColor,
            contentColor = contentColor,
            state = state,
            content = preservedContent,
        )
            .NavigationSuiteScaffold()
    }
}

/**
 * 提供 [NavigationSuiteScaffold] 的默认行为。
 *
 * 未指定自定义覆盖实现时使用此 [NavigationSuiteScaffoldOverride]。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
object DefaultNavigationSuiteScaffoldOverride : NavigationSuiteScaffoldOverride {
    @Composable
    override fun NavigationSuiteScaffoldOverrideScope.NavigationSuiteScaffold() {
        Surface(modifier = modifier, color = containerColor, contentColor = contentColor) {
            NavigationSuiteScaffoldLayout(
                navigationSuite = {
                    NavigationSuite(
                        layoutType = layoutType,
                        colors = navigationSuiteColors,
                        content = navigationSuiteItems,
                    )
                },
                state = state,
                layoutType = layoutType,
                content = {
                    Box(
                        Modifier.consumeWindowInsets(
                            if (
                                state.currentValue == NavigationSuiteScaffoldValue.Hidden &&
                                !state.isAnimating
                            ) {
                                NoWindowInsets
                            } else {
                                when (layoutType) {
                                    NavigationBar ->
                                        NavigationBarDefaults.windowInsets.only(
                                            WindowInsetsSides.Bottom
                                        )

                                    NavigationRail ->
                                        NavigationRailDefaults.windowInsets.only(
                                            WindowInsetsSides.Start
                                        )

                                    NavigationSuiteType.NavigationDrawer ->
                                        DrawerDefaults.windowInsets.only(WindowInsetsSides.Start)

                                    else -> NoWindowInsets
                                }
                            }
                        )
                    ) {
                        content()
                    }
                },
            )
        }
    }
}

/**
 * 根据当前 [NavigationSuiteType] 放置导航组件和页面内容。
 *
 * @param navigationSuiteItems 需要显示的导航项。
 * @param modifier 应用于导航页面容器的修饰符。
 * @param layoutType 导航布局类型，默认根据窗口自适应信息计算。
 * @param navigationSuiteColors 导航组件容器和内容使用的颜色。
 * @param containerColor 页面容器的背景色，包括 [content] 所在区域；可使用 [Color.Transparent]。
 * @param contentColor 页面内容中文字和图标的默认颜色。
 * @param content 页面内容。
 */
@Deprecated(
    message = "Deprecated in favor of NavigationSuiteScaffold with state parameter",
    level = DeprecationLevel.HIDDEN,
)
@Composable
fun NavigationSuiteScaffold(
    navigationSuiteItems: NavigationSuiteScope.() -> Unit,
    modifier: Modifier = Modifier,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(WindowAdaptiveInfoDefault),
    navigationSuiteColors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    containerColor: Color = NavigationSuiteScaffoldDefaults.containerColor,
    contentColor: Color = NavigationSuiteScaffoldDefaults.contentColor,
    content: @Composable () -> Unit = {},
) =
    NavigationSuiteScaffold(
        navigationSuiteItems = navigationSuiteItems,
        modifier = modifier,
        state = rememberNavigationSuiteScaffoldState(),
        layoutType = layoutType,
        navigationSuiteColors = navigationSuiteColors,
        containerColor = containerColor,
        contentColor = contentColor,
        content = content,
    )

/**
 * 按当前 [NavigationSuiteType] 排列页面内容、导航组件及可选的主要操作。
 *
 * 当 [NavigationSuiteScaffold] 无法满足布局定制需求时，可以直接使用此布局。
 *
 * @param navigationSuite 需要显示的导航组件，通常为 [NavigationSuite]。
 * @param navigationSuiteType 当前导航布局类型，通常使用默认计算结果。
 * @param state 控制导航组件显示状态的状态对象。
 * @param primaryActionContent 可选的主要操作内容，通常是悬浮操作按钮；竖直导航时位于页眉，
 *   水平导航时位于导航组件上方。
 * @param primaryActionContentHorizontalAlignment 水平导航中主要操作内容的水平对齐方式。
 * @param content 页面内容。
 */
@Composable
fun NavigationSuiteScaffoldLayout(
    navigationSuite: @Composable () -> Unit,
    navigationSuiteType: NavigationSuiteType,
    state: NavigationSuiteScaffoldState = rememberNavigationSuiteScaffoldState(),
    primaryActionContent: @Composable (() -> Unit) = {},
    primaryActionContentHorizontalAlignment: Alignment.Horizontal =
        NavigationSuiteScaffoldDefaults.primaryActionContentAlignment,
    content: @Composable () -> Unit,
) {
    val animationProgress by
    animateFloatAsState(
        targetValue = if (state.currentValue == NavigationSuiteScaffoldValue.Hidden) 0f else 1f,
        animationSpec = AnimationSpec,
    )

    Layout({
        // Wrap the navigation suite and content composables each in a Box to not propagate the
        // parent's (Surface) min constraints to its children (see b/312664933).
        Box(Modifier.layoutId(NavigationSuiteLayoutIdTag)) { navigationSuite() }
        Box(Modifier.layoutId(PrimaryActionContentLayoutIdTag)) { primaryActionContent() }
        Box(Modifier.layoutId(ContentLayoutIdTag)) { content() }
    }) { measurables, constraints ->
        val looseConstraints = constraints.copy(minWidth = 0, minHeight = 0)
        // Find the navigation suite composable through it's layoutId tag
        val navigationPlaceable =
            measurables
                .fastFirst { it.layoutId == NavigationSuiteLayoutIdTag }
                .measure(looseConstraints)
        val primaryActionContentPlaceable =
            measurables
                .fastFirst { it.layoutId == PrimaryActionContentLayoutIdTag }
                .measure(looseConstraints)
        val isNavigationBar = navigationSuiteType.isNavigationBar
        val layoutHeight = constraints.maxHeight
        val layoutWidth = constraints.maxWidth
        // Find the content composable through it's layoutId tag.
        val contentPlaceable =
            measurables
                .fastFirst { it.layoutId == ContentLayoutIdTag }
                .measure(
                    if (isNavigationBar) {
                        constraints.copy(
                            minHeight =
                                layoutHeight -
                                        (navigationPlaceable.height * animationProgress).toInt(),
                            maxHeight =
                                layoutHeight -
                                        (navigationPlaceable.height * animationProgress).toInt(),
                        )
                    } else {
                        constraints.copy(
                            minWidth =
                                layoutWidth -
                                        (navigationPlaceable.width * animationProgress).toInt(),
                            maxWidth =
                                layoutWidth -
                                        (navigationPlaceable.width * animationProgress).toInt(),
                        )
                    }
                )

        layout(layoutWidth, layoutHeight) {
            if (isNavigationBar) {
                // Place content above the navigation component.
                contentPlaceable.placeRelative(0, 0)
                // Place the navigation component at the bottom of the screen.
                navigationPlaceable.placeRelative(
                    0,
                    layoutHeight - (navigationPlaceable.height * animationProgress).toInt(),
                )
                // Place the primary action content above the navigation component.
                val positionX =
                    if (primaryActionContentHorizontalAlignment == Alignment.Start) {
                        PrimaryActionContentPadding.roundToPx()
                    } else if (
                        primaryActionContentHorizontalAlignment == Alignment.CenterHorizontally
                    ) {
                        (layoutWidth - primaryActionContentPlaceable.width) / 2
                    } else {
                        layoutWidth -
                                primaryActionContentPlaceable.width -
                                PrimaryActionContentPadding.roundToPx()
                    }
                primaryActionContentPlaceable.placeRelative(
                    positionX,
                    layoutHeight -
                            primaryActionContentPlaceable.height -
                            PrimaryActionContentPadding.roundToPx() -
                            (navigationPlaceable.height * animationProgress).toInt(),
                )
            } else {
                // Place the navigation component at the start of the screen.
                navigationPlaceable.placeRelative(
                    (0 - (navigationPlaceable.width * (1f - animationProgress))).toInt(),
                    0,
                )
                // Place content to the side of the navigation component.
                contentPlaceable.placeRelative(
                    (navigationPlaceable.width * animationProgress).toInt(),
                    0,
                )
            }
        }
    }
}

/**
 * 根据 [layoutType] 排列 [NavigationSuiteScaffold] 的导航组件和页面内容。
 *
 * 建议使用提供 navigationSuiteType 参数的 [NavigationSuiteScaffoldLayout] 重载。
 *
 * 当 [NavigationSuiteScaffold] 无法满足布局定制需求时，可以直接使用此布局。
 *
 * @param navigationSuite 需要显示的导航组件，通常为 [NavigationSuite]。
 * @param layoutType 导航布局类型，默认根据窗口自适应信息计算。
 * @param state 控制导航组件显示状态的状态对象。
 * @param content 页面内容。
 */
@Composable
fun NavigationSuiteScaffoldLayout(
    navigationSuite: @Composable () -> Unit,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(WindowAdaptiveInfoDefault),
    state: NavigationSuiteScaffoldState = rememberNavigationSuiteScaffoldState(),
    content: @Composable () -> Unit = {},
) {
    NavigationSuiteScaffoldLayout(
        navigationSuite = navigationSuite,
        navigationSuiteType = layoutType,
        state = state,
        content = content,
    )
}

/**
 * 根据 [layoutType] 排列 [NavigationSuiteScaffold] 的导航组件和页面内容。
 *
 * 当 [NavigationSuiteScaffold] 无法满足布局定制需求时，可以直接使用此布局。
 *
 * @param navigationSuite 需要显示的导航组件，通常为 [NavigationSuite]。
 * @param layoutType 导航布局类型，默认根据窗口自适应信息计算。
 * @param content 页面内容。
 */
@Deprecated(
    message = "Deprecated in favor of NavigationSuiteScaffoldLayout with state parameter",
    level = DeprecationLevel.HIDDEN,
)
@Composable
fun NavigationSuiteScaffoldLayout(
    navigationSuite: @Composable () -> Unit,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(WindowAdaptiveInfoDefault),
    content: @Composable () -> Unit = {},
) =
    NavigationSuiteScaffoldLayout(
        navigationSuite = navigationSuite,
        navigationSuiteType = layoutType,
        state = rememberNavigationSuiteScaffoldState(),
        content = content,
    )

/**
 * 根据当前 [NavigationSuiteType] 显示适合 [NavigationSuiteScaffold] 的导航组件。
 *
 * 各导航组件的具体行为参见 [ShortNavigationBar]、[WideNavigationRail]、[NavigationRail]
 * 和 [PermanentDrawerSheet]。
 *
 * @param navigationSuiteType 所属页面容器的导航布局类型，通常使用默认计算结果。
 * @param modifier 应用于导航组件的修饰符。
 * @param colors 导航组件容器和内容使用的颜色。
 * @param verticalArrangement 竖直导航组件中导航项的排列方式，建议使用 [Arrangement.Top]、
 *   [Arrangement.Center] 或 [Arrangement.Bottom]。
 * @param primaryActionContent 可选的主要操作内容，通常是悬浮操作按钮；竖直导航时位于页眉，
 *   水平导航时位于导航组件上方。
 * @param content 导航组件的内容，通常为多个 [NavigationSuiteItem]。
 */
@Composable
fun NavigationSuite(
    navigationSuiteType: NavigationSuiteType,
    modifier: Modifier = Modifier,
    colors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    verticalArrangement: Arrangement.Vertical = NavigationSuiteDefaults.verticalArrangement,
    primaryActionContent: @Composable (() -> Unit) = {},
    content: @Composable () -> Unit,
) {
    val movableContent = rememberMovableSlot(content)
    when (navigationSuiteType) {
        ShortNavigationBarCompact -> {
            ShortNavigationBar(
                modifier = modifier,
                containerColor = colors.shortNavigationBarContainerColor,
                contentColor = colors.shortNavigationBarContentColor,
                content = movableContent,
            )
        }

        NavigationSuiteType.ShortNavigationBarMedium -> {
            ShortNavigationBar(
                modifier = modifier,
                containerColor = colors.shortNavigationBarContainerColor,
                contentColor = colors.shortNavigationBarContentColor,
                content = movableContent,
            )
        }

        WideNavigationRailCollapsed -> {
            WideNavigationRail(
                modifier = modifier,
                header = primaryActionContent,
                arrangement = verticalArrangement,
                colors = colors.wideNavigationRailColors,
                content = movableContent,
            )
        }

        WideNavigationRailExpanded -> {
            WideNavigationRail(
                modifier = modifier,
                header = primaryActionContent,
                state =
                    rememberWideNavigationRailState(
                        initialValue = WideNavigationRailValue.Expanded
                    ),
                arrangement = verticalArrangement,
                colors = colors.wideNavigationRailColors,
                content = movableContent,
            )
        }
        // Note: This function does not support providing a NavigationBar for the
        // NavigationSuiteType.NavigationBar type instead provides a ShortNavigationBar with a
        // taller height so that it is visually the same.
        // It's advised to to use NavigationSuiteType.ShortNavigationBarVerticalItems instead.
        NavigationBar -> {
            ShortNavigationBar(
                modifier = modifier.heightIn(min = TallNavigationBarHeight),
                containerColor = colors.navigationBarContainerColor,
                contentColor = colors.navigationBarContentColor,
                content = movableContent,
            )
        }
        // It's advised to to use NavigationSuiteType.WideNavigationRail instead of
        // NavigationSuiteType.NavigationRail.
        NavigationRail -> {
            NavigationRail(
                modifier = modifier,
                header = { primaryActionContent() },
                containerColor = colors.navigationRailContainerColor,
                contentColor = colors.navigationRailContentColor,
            ) {
                if (
                    verticalArrangement == Arrangement.Center ||
                    verticalArrangement == Arrangement.Bottom
                ) {
                    Spacer(Modifier.weight(1f))
                }
                movableContent()
                if (verticalArrangement == Arrangement.Center) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
        // It's advised to to use NavigationSuiteType.WideNavigationRail instead of
        // NavigationSuiteType.NavigationDrawer.
        NavigationSuiteType.NavigationDrawer -> {
            PermanentDrawerSheet(
                modifier = modifier,
                drawerContainerColor = colors.navigationDrawerContainerColor,
                drawerContentColor = colors.navigationDrawerContentColor,
            ) {
                primaryActionContent()
                if (
                    verticalArrangement == Arrangement.Center ||
                    verticalArrangement == Arrangement.Bottom
                ) {
                    Spacer(Modifier.weight(1f))
                }
                movableContent()
                if (verticalArrangement == Arrangement.Center) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

/**
 * 根据当前 [NavigationSuiteType] 显示适合 [NavigationSuiteScaffold] 的导航组件。
 *
 * 建议使用提供 navigationSuiteType 参数且接受 [NavigationSuiteItem] 的 [NavigationSuite] 重载。
 *
 * 各导航组件的具体行为参见 [NavigationBar]、[NavigationRail] 和 [PermanentDrawerSheet]。
 *
 * @param modifier 应用于导航组件的修饰符。
 * @param layoutType 导航布局类型，默认根据窗口自适应信息计算。
 * @param colors 导航组件容器和内容使用的颜色。
 * @param content 导航组件的内容，通常通过 [NavigationSuiteScope.item] 添加导航项。
 */
@Composable
fun NavigationSuite(
    modifier: Modifier = Modifier,
    layoutType: NavigationSuiteType =
        NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo(WindowAdaptiveInfoDefault),
    colors: NavigationSuiteColors = NavigationSuiteDefaults.colors(),
    content: NavigationSuiteScope.() -> Unit,
) {
    val scope by rememberStateOfItems(content)
    // Define defaultItemColors here since we can't set NavigationSuiteDefaults.itemColors() as a
    // default for the colors param of the NavigationSuiteScope.item non-composable function.
    val defaultItemColors = NavigationSuiteDefaults.itemColors()

    when (layoutType) {
        NavigationBar -> {
            NavigationBar(
                modifier = modifier,
                containerColor = colors.navigationBarContainerColor,
                contentColor = colors.navigationBarContentColor,
            ) {
                scope.itemList.forEach {
                    NavigationBarItem(
                        modifier = it.modifier,
                        selected = it.selected,
                        onClick = it.onClick,
                        icon = { NavigationItemIcon(icon = it.icon, badge = it.badge) },
                        enabled = it.enabled,
                        label = it.label,
                        alwaysShowLabel = it.alwaysShowLabel,
                        colors =
                            it.colors?.navigationBarItemColors
                                ?: defaultItemColors.navigationBarItemColors,
                        interactionSource = it.interactionSource,
                    )
                }
            }
        }

        NavigationRail -> {
            NavigationRail(
                modifier = modifier,
                containerColor = colors.navigationRailContainerColor,
                contentColor = colors.navigationRailContentColor,
            ) {
                scope.itemList.forEach {
                    NavigationRailItem(
                        modifier = it.modifier,
                        selected = it.selected,
                        onClick = it.onClick,
                        icon = { NavigationItemIcon(icon = it.icon, badge = it.badge) },
                        enabled = it.enabled,
                        label = it.label,
                        alwaysShowLabel = it.alwaysShowLabel,
                        colors =
                            it.colors?.navigationRailItemColors
                                ?: defaultItemColors.navigationRailItemColors,
                        interactionSource = it.interactionSource,
                    )
                }
            }
        }

        NavigationSuiteType.NavigationDrawer -> {
            PermanentDrawerSheet(
                modifier = modifier,
                drawerContainerColor = colors.navigationDrawerContainerColor,
                drawerContentColor = colors.navigationDrawerContentColor,
            ) {
                scope.itemList.forEach {
                    NavigationDrawerItem(
                        modifier = it.modifier,
                        selected = it.selected,
                        onClick = it.onClick,
                        icon = it.icon,
                        badge = it.badge,
                        label = { it.label?.invoke() ?: Text("") },
                        colors =
                            it.colors?.navigationDrawerItemColors
                                ?: defaultItemColors.navigationDrawerItemColors,
                        interactionSource = it.interactionSource,
                    )
                }
            }
        }

        NavigationSuiteType.None -> {
            /* Do nothing. */
        }

        else -> {
            NavigationSuite(
                navigationSuiteType = layoutType,
                modifier = modifier,
                colors = colors,
            ) {
                scope.itemList.forEach {
                    NavigationSuiteItem(
                        isNavigationSuite = true,
                        navigationSuiteType = layoutType,
                        modifier = it.modifier,
                        selected = it.selected,
                        onClick = it.onClick,
                        icon = it.icon,
                        badge = it.badge,
                        enabled = it.enabled,
                        label = it.label,
                        navigationSuiteItemColors =
                            it.colors ?: NavigationSuiteDefaults.itemColors(),
                        navigationItemColors = null,
                        interactionSource = it.interactionSource,
                    )
                }
            }
        }
    }
}

/**
 * 根据当前 [NavigationSuiteType] 显示 [NavigationSuite] 中的导航项。
 *
 * 各导航组件的具体行为参见 [ShortNavigationBarItem]、[WideNavigationRailItem]、
 * [NavigationRailItem] 和 [NavigationDrawerItem]。
 *
 * @param selected 此导航项是否选中。
 * @param onClick 点击导航项时的回调。
 * @param icon 导航项图标，通常使用 [Icon]。
 * @param label 导航项文本标签。
 * @param modifier 应用于导航项的修饰符。
 * @param navigationSuiteType 当前导航类型，默认值由 [NavigationSuiteScaffoldDefaults.navigationSuiteType] 提供。
 * @param enabled 是否允许操作；禁用时不响应用户输入，并向无障碍服务报告禁用状态。
 *   对于 [NavigationDrawerItem]，此值始终为 `true`。
 * @param badge 可选的徽标内容。
 * @param colors 导航项不同状态下的颜色；为空时使用对应 Material 导航项的默认颜色。
 * @param interactionSource 用于观察和发送 [Interaction] 的可选交互源；为空时仍会在内部处理交互。
 */
@Composable
fun NavigationSuiteItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: @Composable (() -> Unit)?,
    modifier: Modifier = Modifier,
    navigationSuiteType: NavigationSuiteType =
        navigationSuiteType(WindowAdaptiveInfoDefault),
    enabled: Boolean = true,
    badge: @Composable (() -> Unit)? = null,
    colors: NavigationItemColors? = null,
    interactionSource: MutableInteractionSource? = null,
) {
    NavigationSuiteItem(
        isNavigationSuite = false,
        navigationSuiteType = navigationSuiteType,
        selected = selected,
        onClick = onClick,
        icon = icon,
        label = label,
        modifier = modifier,
        enabled = enabled,
        badge = badge,
        navigationItemColors = colors,
        navigationSuiteItemColors = null,
        interactionSource = interactionSource,
    )
}

@Composable
private fun NavigationSuiteItem(
    isNavigationSuite: Boolean,
    navigationSuiteType: NavigationSuiteType,
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: @Composable (() -> Unit)?,
    modifier: Modifier,
    enabled: Boolean,
    badge: @Composable (() -> Unit)?,
    navigationItemColors: NavigationItemColors?,
    navigationSuiteItemColors: NavigationSuiteItemColors?,
    interactionSource: MutableInteractionSource?,
) {
    when (navigationSuiteType) {
        ShortNavigationBarCompact,
        NavigationSuiteType.ShortNavigationBarMedium -> {
            val iconPosition =
                if (navigationSuiteType == ShortNavigationBarCompact) {
                    NavigationItemIconPosition.Top
                } else {
                    NavigationItemIconPosition.Start
                }
            ShortNavigationBarItem(
                selected = selected,
                onClick = onClick,
                icon = { NavigationItemIcon(icon = icon, badge = badge) },
                label = label,
                modifier = modifier,
                enabled = enabled,
                iconPosition = iconPosition,
                colors = navigationItemColors ?: ShortNavigationBarItemDefaults.colors(),
                interactionSource = interactionSource,
            )
        }

        WideNavigationRailCollapsed,
        WideNavigationRailExpanded -> {
            WideNavigationRailItem(
                railExpanded =
                    navigationSuiteType == WideNavigationRailExpanded,
                selected = selected,
                onClick = onClick,
                icon = { NavigationItemIcon(icon = icon, badge = badge) },
                label = label,
                modifier = modifier,
                enabled = enabled,
                colors = navigationItemColors ?: WideNavigationRailItemDefaults.colors(),
                interactionSource = interactionSource,
            )
        }
        // Note: This function does not support providing a NavigationBarItem for the
        // NavigationSuiteType.NavigationBar type due to the NavigationBarItem being limited to
        // RowScope. Instead we provide ShortNavigationBarItem with a top padding so that it is
        // visually the same.
        // It's advised to to use NavigationSuiteType.ShortNavigationBarVerticalItems instead.
        NavigationBar -> {
            val defaultColors =
                navigationSuiteItemColors?.navigationBarItemColors
                    ?: MaterialNavigationBarItemDefaults.colors()
            val actualColors =
                if ((!isNavigationSuite && navigationItemColors == null) || isNavigationSuite) {
                    navigationBarItemColors(defaultColors)
                } else {
                    navigationItemColors!!
                }

            ShortNavigationBarItem(
                selected = selected,
                onClick = onClick,
                icon = { NavigationItemIcon(icon = icon, badge = badge) },
                label = label,
                modifier = modifier.padding(top = 8.dp),
                enabled = enabled,
                colors = actualColors,
                interactionSource = interactionSource,
            )
        }
        // It's advised to to use NavigationSuiteType.WideNavigationRail instead of
        // NavigationSuiteType.NavigationRail.
        NavigationRail -> {
            val actualColors =
                if (isNavigationSuite) {
                    navigationSuiteItemColors?.navigationRailItemColors
                        ?: NavigationRailItemDefaults.colors()
                } else {
                    if (navigationItemColors != null) {
                        NavigationRailItemDefaults.colors(
                            selectedIconColor = navigationItemColors.selectedIconColor,
                            selectedTextColor = navigationItemColors.selectedTextColor,
                            indicatorColor = navigationItemColors.selectedIndicatorColor,
                            unselectedIconColor = navigationItemColors.unselectedIconColor,
                            unselectedTextColor = navigationItemColors.unselectedTextColor,
                            disabledIconColor = navigationItemColors.disabledIconColor,
                            disabledTextColor = navigationItemColors.disabledTextColor,
                        )
                    } else {
                        NavigationSuiteDefaults.itemColors().navigationRailItemColors
                    }
                }
            NavigationRailItem(
                selected = selected,
                onClick = onClick,
                icon = { NavigationItemIcon(icon = icon, badge = badge) },
                label = label,
                modifier = modifier,
                enabled = enabled,
                colors = actualColors,
                interactionSource = interactionSource,
            )
        }
        // It's advised to to use NavigationSuiteType.WideNavigationRail instead of
        // NavigationSuiteType.NavigationDrawer.
        NavigationSuiteType.NavigationDrawer -> {
            val actualColors =
                if (isNavigationSuite) {
                    navigationSuiteItemColors?.navigationDrawerItemColors
                        ?: NavigationDrawerItemDefaults.colors()
                } else {
                    if (navigationItemColors != null) {
                        NavigationDrawerItemDefaults.colors(
                            selectedIconColor = navigationItemColors.selectedIconColor,
                            selectedTextColor = navigationItemColors.selectedTextColor,
                            unselectedIconColor = navigationItemColors.unselectedIconColor,
                            unselectedTextColor = navigationItemColors.unselectedTextColor,
                            selectedContainerColor = navigationItemColors.selectedIndicatorColor,
                        )
                    } else {
                        NavigationSuiteDefaults.itemColors().navigationDrawerItemColors
                    }
                }

            NavigationDrawerItem(
                modifier = modifier,
                selected = selected,
                onClick = onClick,
                icon = icon,
                badge = badge,
                label = { label?.invoke() ?: Text("") },
                colors = actualColors,
                interactionSource = interactionSource,
            )
        }
    }
}

/**
 * 用于声明导航组件中各导航项的作用域。
 */
sealed interface NavigationSuiteScope {

    /**
     * 声明一个导航项，由 [NavigationSuite] 根据当前 [NavigationSuiteType] 显示。
     *
     * 各导航项的具体行为参见 [NavigationBarItem]、[NavigationRailItem] 和
     * [NavigationDrawerItem]。
     *
     * @param selected 此导航项是否选中。
     * @param onClick 点击导航项时的回调。
     * @param icon 导航项图标，通常使用 [Icon]。
     * @param modifier 应用于导航项的修饰符。
     * @param enabled 是否允许操作；禁用时不响应输入，并向无障碍服务报告禁用状态。
     *   对于 [NavigationDrawerItem]，此值始终为 `true`。
     * @param label 导航项文本标签。
     * @param alwaysShowLabel 是否始终显示标签；为 `false` 时仅在选中时显示。
     *   对于 [NavigationDrawerItem]，标签始终显示。
     * @param badge 可选的徽标内容。
     * @param colors 导航项不同状态下的颜色；为空时使用 [NavigationSuiteDefaults.itemColors]。
     * @param interactionSource 用于观察和发送 [Interaction] 的可选交互源；为空时仍会在内部处理交互。
     */
    fun item(
        selected: Boolean,
        onClick: () -> Unit,
        icon: @Composable () -> Unit,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        label: @Composable (() -> Unit)? = null,
        alwaysShowLabel: Boolean = true,
        badge: (@Composable () -> Unit)? = null,
        colors: NavigationSuiteItemColors? = null,
        interactionSource: MutableInteractionSource? = null,
    )
}

/**
 * 描述 [NavigationSuiteScaffold] 可使用的导航类型。
 *
 * [NavigationSuite] 根据此类型选择要显示的导航组件。
 */
@JvmInline
value class NavigationSuiteType private constructor(private val description: String) {
    override fun toString(): String {
        return description
    }

    companion object {
        /**
         * 屏幕底部的紧凑导航栏，导航项的图标与标签垂直排列。
         *
         * @see ShortNavigationBar
         */
        val ShortNavigationBarCompact =
            NavigationSuiteType(description = "ShortNavigationBarCompact")

        /**
         * 屏幕底部的中等宽度导航栏，导航项的图标与标签水平排列。
         *
         * @see ShortNavigationBar
         */
        val ShortNavigationBarMedium = NavigationSuiteType(description = "ShortNavigationBarMedium")

        /**
         * 屏幕起始侧的收起状态宽导航栏。
         *
         * @see WideNavigationRail
         */
        val WideNavigationRailCollapsed =
            NavigationSuiteType(description = "WideNavigationRailCollapsed")

        /**
         * 屏幕起始侧的展开状态宽导航栏。
         *
         * @see WideNavigationRail
         */
        val WideNavigationRailExpanded =
            NavigationSuiteType(description = "WideNavigationRailExpanded")

        /**
         * 屏幕底部的标准导航栏。建议优先使用 [ShortNavigationBarCompact]。
         *
         * @see NavigationBar
         */
        val NavigationBar = NavigationSuiteType(description = "NavigationBar")

        /**
         * 屏幕起始侧的标准导航栏。建议优先使用 [WideNavigationRailCollapsed]。
         *
         * @see NavigationRail
         */
        val NavigationRail = NavigationSuiteType(description = "NavigationRail")

        /**
         * 屏幕起始侧的永久导航抽屉。建议优先使用 [WideNavigationRailExpanded]。
         *
         * @see PermanentDrawerSheet
         */
        val NavigationDrawer = NavigationSuiteType(description = "NavigationDrawer")

        /**
         * 不显示导航组件。建议使用 [NavigationSuiteScaffoldState] 隐藏导航组件。
         */
        val None = NavigationSuiteType(description = "None")
    }
}

/**
 * [NavigationSuiteScaffold] 使用的默认配置。
 */
object NavigationSuiteScaffoldDefaults {
    /**
     * 根据窗口自适应信息和 Material 规范返回推荐的导航类型。
     *
     * @param adaptiveInfo 当前窗口的尺寸和姿态信息。
     * @return 适合当前窗口的导航类型。
     * @see NavigationSuiteScaffold
     */
    fun navigationSuiteType(adaptiveInfo: WindowAdaptiveInfo): NavigationSuiteType {
        return with(adaptiveInfo) {
            if (windowSizeClass.minWidth == WindowSizeClass.WidthSizeClasses.Compact) {
                ShortNavigationBarCompact
            } else if (
                windowPosture.isTabletop ||
                windowSizeClass.minHeight == WindowSizeClass.HeightSizeClasses.Compact
            ) {
                NavigationSuiteType.ShortNavigationBarMedium
            } else {
                WideNavigationRailCollapsed
            }
        }
    }

    /**
     * 根据窗口自适应信息返回标准导航类型。
     *
     * 建议使用 [navigationSuiteType]，该方法支持更多推荐的导航类型。
     *
     * @param adaptiveInfo 当前窗口的尺寸和姿态信息。
     * @return 适合当前窗口的标准导航类型。
     * @see NavigationSuiteScaffold
     * @see navigationSuiteType
     */
    @Suppress("DEPRECATION")
    fun calculateFromAdaptiveInfo(adaptiveInfo: WindowAdaptiveInfo): NavigationSuiteType {
        return with(adaptiveInfo) {
            if (
                windowPosture.isTabletop ||
                windowSizeClass.minHeight == WindowSizeClass.HeightSizeClasses.Compact ||
                windowSizeClass.minWidth == WindowSizeClass.WidthSizeClasses.Compact
            ) {
                NavigationBar
            } else {
                NavigationRail
            }
        }
    }

    /**
     * 导航框架默认的容器颜色。
     */
    val containerColor: Color
        @Composable get() = MaterialTheme.colorScheme.background

    /**
     * 导航框架默认的内容颜色。
     */
    val contentColor: Color
        @Composable get() = MaterialTheme.colorScheme.onBackground

    /**
     * 导航框架中主要操作内容的默认对齐方式。
     */
    val primaryActionContentAlignment = Alignment.End
}

/**
 * [NavigationSuite] 使用的默认配置。
 */
object NavigationSuiteDefaults {
    /**
     * 导航组件中各项默认的垂直排列方式。
     */
    val verticalArrangement = Arrangement.Top

    /**
     * 根据 Material 规范创建导航组件的颜色配置。
     *
     * 容器颜色使用 [Color.Transparent] 时不绘制背景。使用 [contentColorFor] 的内容颜色
     * 根据容器颜色选择主题内容色；容器颜色不属于当前主题时使用 [LocalContentColor]。
     *
     * @param shortNavigationBarContainerColor 紧凑底部导航栏的容器颜色。
     * @param shortNavigationBarContentColor 紧凑底部导航栏的内容颜色。
     * @param wideNavigationRailColors 宽侧边导航栏的颜色配置。
     * @param navigationBarContainerColor 标准底部导航栏的容器颜色。
     * @param navigationBarContentColor 标准底部导航栏的内容颜色。
     * @param navigationRailContainerColor 标准侧边导航栏的容器颜色。
     * @param navigationRailContentColor 标准侧边导航栏的内容颜色。
     * @param navigationDrawerContainerColor 永久导航抽屉的容器颜色。
     * @param navigationDrawerContentColor 永久导航抽屉的内容颜色。
     */
    @Composable
    fun colors(
        shortNavigationBarContentColor: Color = ShortNavigationBarDefaults.contentColor,
        shortNavigationBarContainerColor: Color = ShortNavigationBarDefaults.containerColor,
        wideNavigationRailColors: WideNavigationRailColors = WideNavigationRailDefaults.colors(),
        navigationBarContainerColor: Color = NavigationBarDefaults.containerColor,
        navigationBarContentColor: Color = contentColorFor(navigationBarContainerColor),
        navigationRailContainerColor: Color = NavigationRailDefaults.ContainerColor,
        navigationRailContentColor: Color = contentColorFor(navigationRailContainerColor),
        navigationDrawerContainerColor: Color =
            @Suppress("DEPRECATION") DrawerDefaults.containerColor,
        navigationDrawerContentColor: Color = contentColorFor(navigationDrawerContainerColor),
    ): NavigationSuiteColors =
        NavigationSuiteColors(
            navigationDrawerContentColor = navigationDrawerContentColor,
            shortNavigationBarContentColor = shortNavigationBarContentColor,
            shortNavigationBarContainerColor = shortNavigationBarContainerColor,
            wideNavigationRailColors = wideNavigationRailColors,
            navigationBarContainerColor = navigationBarContainerColor,
            navigationBarContentColor = navigationBarContentColor,
            navigationRailContainerColor = navigationRailContainerColor,
            navigationRailContentColor = navigationRailContentColor,
            navigationDrawerContainerColor = navigationDrawerContainerColor,
        )

    /**
     * 根据 Material 规范创建导航组件的颜色配置。
     *
     * 容器颜色使用 [Color.Transparent] 时不绘制背景。内容颜色默认根据容器颜色选择主题内容色；
     * 容器颜色不属于当前主题时使用 [LocalContentColor]。
     *
     * @param navigationBarContainerColor 标准底部导航栏的容器颜色。
     * @param navigationBarContentColor 标准底部导航栏的内容颜色。
     * @param navigationRailContainerColor 标准侧边导航栏的容器颜色。
     * @param navigationRailContentColor 标准侧边导航栏的内容颜色。
     * @param navigationDrawerContainerColor 永久导航抽屉的容器颜色。
     * @param navigationDrawerContentColor 永久导航抽屉的内容颜色。
     */
    @Deprecated(
        message =
            "Deprecated in favor of colors with shortNavigationBar*Color and " +
                    "wideNavigationRailColors parameters",
        level = DeprecationLevel.HIDDEN,
    )
    @Composable
    fun colors(
        navigationBarContainerColor: Color = NavigationBarDefaults.containerColor,
        navigationBarContentColor: Color = contentColorFor(navigationBarContainerColor),
        navigationRailContainerColor: Color = NavigationRailDefaults.ContainerColor,
        navigationRailContentColor: Color = contentColorFor(navigationRailContainerColor),
        navigationDrawerContainerColor: Color =
            @Suppress("DEPRECATION") DrawerDefaults.containerColor,
        navigationDrawerContentColor: Color = contentColorFor(navigationDrawerContainerColor),
    ): NavigationSuiteColors =
        NavigationSuiteColors(
            shortNavigationBarContainerColor = ShortNavigationBarDefaults.containerColor,
            shortNavigationBarContentColor = ShortNavigationBarDefaults.contentColor,
            wideNavigationRailColors = WideNavigationRailDefaults.colors(),
            navigationBarContainerColor = navigationBarContainerColor,
            navigationBarContentColor = navigationBarContentColor,
            navigationRailContainerColor = navigationRailContainerColor,
            navigationRailContentColor = navigationRailContentColor,
            navigationDrawerContainerColor = navigationDrawerContainerColor,
            navigationDrawerContentColor = navigationDrawerContentColor,
        )

    /**
     * 创建 [NavigationSuiteScope.item] 使用的颜色配置。
     *
     * 各导航项的颜色类型分别由 [NavigationBarItemColors]、[NavigationRailItemColors] 和
     * [NavigationDrawerItemColors] 定义。
     *
     * @param navigationBarItemColors 底部导航栏中导航项的颜色。
     * @param navigationRailItemColors 侧边导航栏中导航项的颜色。
     * @param navigationDrawerItemColors 导航抽屉中导航项的颜色。
     */
    @Composable
    fun itemColors(
        navigationBarItemColors: NavigationBarItemColors = NavigationBarItemDefaults.colors(),
        navigationRailItemColors: NavigationRailItemColors = defaultNavigationRailItemColors(),
        navigationDrawerItemColors: NavigationDrawerItemColors =
            defaultNavigationDrawerItemColors(),
    ): NavigationSuiteItemColors =
        NavigationSuiteItemColors(
            navigationBarItemColors = navigationBarItemColors,
            navigationRailItemColors = navigationRailItemColors,
            navigationDrawerItemColors = navigationDrawerItemColors,
        )
}

@Composable
private fun defaultNavigationRailItemColors(): NavigationRailItemColors {
    if (LocalUiStyle.current != UiStyle.MIUIX) return NavigationRailItemDefaults.colors()
    val scheme = MiuixTheme.colorScheme
    val content = scheme.onSurfaceContainer
    return NavigationRailItemDefaults.colors(
        selectedIconColor = content,
        selectedTextColor = content,
        indicatorColor = scheme.surfaceContainerHigh,
        unselectedIconColor = content,
        unselectedTextColor = content,
        disabledIconColor = content.copy(alpha = content.alpha * 0.38f),
        disabledTextColor = content.copy(alpha = content.alpha * 0.38f),
    )
}

@Composable
private fun defaultNavigationDrawerItemColors(): NavigationDrawerItemColors {
    if (LocalUiStyle.current != UiStyle.MIUIX) return NavigationDrawerItemDefaults.colors()
    val scheme = MiuixTheme.colorScheme
    return NavigationDrawerItemDefaults.colors(
        selectedContainerColor = scheme.surfaceContainerHigh,
        unselectedContainerColor = Color.Transparent,
        selectedIconColor = scheme.onSurfaceContainer,
        unselectedIconColor = scheme.onSurfaceContainer,
        selectedTextColor = scheme.onSurfaceContainer,
        unselectedTextColor = scheme.onSurfaceContainer,
    )
}

/**
 * 导航组件的颜色配置。
 *
 * @param shortNavigationBarContainerColor 紧凑底部导航栏的容器颜色。
 * @param shortNavigationBarContentColor 紧凑底部导航栏的内容颜色。
 * @param wideNavigationRailColors 宽侧边导航栏的颜色配置。
 * @param navigationBarContainerColor 标准底部导航栏的容器颜色。
 * @param navigationBarContentColor 标准底部导航栏的内容颜色。
 * @param navigationRailContainerColor 标准侧边导航栏的容器颜色。
 * @param navigationRailContentColor 标准侧边导航栏的内容颜色。
 * @param navigationDrawerContainerColor 永久导航抽屉的容器颜色。
 * @param navigationDrawerContentColor 永久导航抽屉的内容颜色。
 */
class NavigationSuiteColors
internal constructor(
    val shortNavigationBarContainerColor: Color,
    val shortNavigationBarContentColor: Color,
    val wideNavigationRailColors: WideNavigationRailColors,
    val navigationBarContainerColor: Color,
    val navigationBarContentColor: Color,
    val navigationRailContainerColor: Color,
    val navigationRailContentColor: Color,
    val navigationDrawerContainerColor: Color,
    val navigationDrawerContentColor: Color,
)

/**
 * 导航项在不同导航组件中的颜色配置。
 *
 * @param navigationBarItemColors 底部导航栏中导航项的颜色。
 * @param navigationRailItemColors 侧边导航栏中导航项的颜色。
 * @param navigationDrawerItemColors 导航抽屉中导航项的颜色。
 */
class NavigationSuiteItemColors(
    val navigationBarItemColors: NavigationBarItemColors,
    val navigationRailItemColors: NavigationRailItemColors,
    val navigationDrawerItemColors: NavigationDrawerItemColors,
)

internal val WindowAdaptiveInfoDefault
    @Composable get() = currentWindowAdaptiveInfoV2()

internal val NavigationSuiteScaffoldValue.isVisible
    get() = this == NavigationSuiteScaffoldValue.Visible

internal class NavigationSuiteScaffoldStateImpl(var initialValue: NavigationSuiteScaffoldValue) :
    NavigationSuiteScaffoldState {
    private val internalValue: Float = if (initialValue.isVisible) Visible else Hidden
    private val internalState = Animatable(internalValue, Float.VectorConverter)
    private val _currentVal = derivedStateOf {
        if (internalState.value == Visible) {
            NavigationSuiteScaffoldValue.Visible
        } else {
            NavigationSuiteScaffoldValue.Hidden
        }
    }

    override val isAnimating: Boolean
        get() = internalState.isRunning

    override val targetValue: NavigationSuiteScaffoldValue
        get() =
            if (internalState.targetValue == Visible) {
                NavigationSuiteScaffoldValue.Visible
            } else {
                NavigationSuiteScaffoldValue.Hidden
            }

    override val currentValue: NavigationSuiteScaffoldValue
        get() = _currentVal.value

    override suspend fun hide() {
        internalState.animateTo(targetValue = Hidden, animationSpec = AnimationSpec)
    }

    override suspend fun show() {
        internalState.animateTo(targetValue = Visible, animationSpec = AnimationSpec)
    }

    override suspend fun toggle() {
        internalState.animateTo(
            targetValue = if (targetValue.isVisible) Hidden else Visible,
            animationSpec = AnimationSpec,
        )
    }

    override suspend fun snapTo(targetValue: NavigationSuiteScaffoldValue) {
        val target = if (targetValue.isVisible) Visible else Hidden
        internalState.snapTo(target)
    }

    companion object {
        private const val Hidden = 0f
        private const val Visible = 1f

        /**
         * [NavigationSuiteScaffoldState] 默认使用的 [Saver]。
         */
        fun Saver() =
            Saver<NavigationSuiteScaffoldState, NavigationSuiteScaffoldValue>(
                save = { it.targetValue },
                restore = { NavigationSuiteScaffoldStateImpl(it) },
            )
    }
}

@Composable
private fun Modifier.navigationSuiteScaffoldConsumeWindowInsets(
    navigationSuiteType: NavigationSuiteType,
    state: NavigationSuiteScaffoldState,
): Modifier =
    consumeWindowInsets(
        if (state.currentValue == NavigationSuiteScaffoldValue.Hidden && !state.isAnimating) {
            NoWindowInsets
        } else {
            when (navigationSuiteType) {
                ShortNavigationBarCompact,
                NavigationSuiteType.ShortNavigationBarMedium ->
                    ShortNavigationBarDefaults.windowInsets.only(WindowInsetsSides.Bottom)

                WideNavigationRailCollapsed,
                WideNavigationRailExpanded ->
                    WideNavigationRailDefaults.windowInsets.only(WindowInsetsSides.Start)

                NavigationBar ->
                    NavigationBarDefaults.windowInsets.only(WindowInsetsSides.Bottom)

                NavigationRail ->
                    NavigationRailDefaults.windowInsets.only(WindowInsetsSides.Start)

                NavigationSuiteType.NavigationDrawer ->
                    DrawerDefaults.windowInsets.only(WindowInsetsSides.Start)

                else -> NoWindowInsets
            }
        }
    )

private val NavigationSuiteType.isNavigationBar
    get() =
        this == ShortNavigationBarCompact ||
                this == NavigationSuiteType.ShortNavigationBarMedium ||
                this == NavigationBar

interface NavigationSuiteItemProvider {
    val itemsCount: Int
    val itemList: MutableVector<NavigationSuiteItem>
}

class NavigationSuiteItem(
    val selected: Boolean,
    val onClick: () -> Unit,
    val icon: @Composable () -> Unit,
    val modifier: Modifier,
    val enabled: Boolean,
    val label: @Composable (() -> Unit)?,
    val alwaysShowLabel: Boolean,
    val badge: (@Composable () -> Unit)?,
    val colors: NavigationSuiteItemColors?,
    val interactionSource: MutableInteractionSource?,
)

private class NavigationSuiteScopeImpl : NavigationSuiteScope, NavigationSuiteItemProvider {

    override fun item(
        selected: Boolean,
        onClick: () -> Unit,
        icon: @Composable () -> Unit,
        modifier: Modifier,
        enabled: Boolean,
        label: @Composable (() -> Unit)?,
        alwaysShowLabel: Boolean,
        badge: (@Composable () -> Unit)?,
        colors: NavigationSuiteItemColors?,
        interactionSource: MutableInteractionSource?,
    ) {
        itemList.add(
            NavigationSuiteItem(
                selected = selected,
                onClick = onClick,
                icon = icon,
                modifier = modifier,
                enabled = enabled,
                label = label,
                alwaysShowLabel = alwaysShowLabel,
                badge = badge,
                colors = colors,
                interactionSource = interactionSource,
            )
        )
    }

    override val itemList: MutableVector<NavigationSuiteItem> = mutableVectorOf()

    override val itemsCount: Int
        get() = itemList.size
}

/**
 * 根据当前导航项内容创建并记住导航项提供器。
 *
 * @param content 定义导航项的内容。
 * @return 随导航项内容更新的提供器状态。
 */
@Composable
fun rememberStateOfItems(
    content: NavigationSuiteScope.() -> Unit
): State<NavigationSuiteItemProvider> {
    val latestContent = rememberUpdatedState(content)
    return remember { derivedStateOf { NavigationSuiteScopeImpl().apply(latestContent.value) } }
}

/**
 * 显示导航项图标，并在提供徽标时将徽标附加到图标上。
 *
 * @param icon 导航项的图标内容。
 * @param badge 可选的徽标内容。
 */
@Composable
fun NavigationItemIcon(
    icon: @Composable () -> Unit,
    badge: (@Composable () -> Unit)? = null,
) {
    if (badge != null) {
        BadgedBox(badge = { badge.invoke() }) { icon() }
    } else {
        icon()
    }
}

private const val SpringDefaultSpatialDamping = 0.9f
private const val SpringDefaultSpatialStiffness = 700.0f
private const val NavigationSuiteLayoutIdTag = "navigationSuite"
private const val PrimaryActionContentLayoutIdTag = "primaryActionContent"
private const val ContentLayoutIdTag = "content"

private val TallNavigationBarHeight = 80.dp
private val PrimaryActionContentPadding = 16.dp
private val NoWindowInsets = WindowInsets(0, 0, 0, 0)
private val AnimationSpec: SpringSpec<Float> =
    spring(dampingRatio = SpringDefaultSpatialDamping, stiffness = SpringDefaultSpatialStiffness)

/**
 * 用于覆盖 [NavigationSuiteScaffold] 行为的接口。
 *
 * 实现接口成员函数后，在组合层级中通过 [LocalNavigationSuiteScaffoldOverride] 提供实现。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
interface NavigationSuiteScaffoldOverride {
    /**
     * [NavigationSuiteScaffold] 调用的行为函数。
     */
    @Composable
    fun NavigationSuiteScaffoldOverrideScope.NavigationSuiteScaffold()
}

/**
 * [NavigationSuiteScaffold] 的可覆盖参数。
 *
 * @param navigationSuiteItems 需要显示的导航项。
 * @param modifier 应用于导航页面容器的修饰符。
 * @param layoutType 导航布局类型，默认根据窗口自适应信息计算。
 * @param navigationSuiteColors 导航组件容器和内容使用的颜色。
 * @param containerColor 页面容器的背景色，包括 [content] 所在区域；可使用 [Color.Transparent]。
 * @param contentColor 页面内容中文字和图标的默认颜色。
 * @param state 控制导航组件显示状态的状态对象。
 * @param content 页面内容。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
class NavigationSuiteScaffoldOverrideScope
internal constructor(
    val navigationSuiteItems: NavigationSuiteScope.() -> Unit,
    val modifier: Modifier = Modifier,
    val layoutType: NavigationSuiteType,
    val navigationSuiteColors: NavigationSuiteColors,
    val containerColor: Color,
    val contentColor: Color,
    val state: NavigationSuiteScaffoldState,
    val content: @Composable () -> Unit = {},
)

/**
 * 提供当前使用的 [NavigationSuiteScaffoldOverride]。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
val LocalNavigationSuiteScaffoldOverride:
        ProvidableCompositionLocal<NavigationSuiteScaffoldOverride> =
    compositionLocalOf {
        DefaultNavigationSuiteScaffoldOverride
    }

/**
 * 用于覆盖带主要操作的 [NavigationSuiteScaffold] 行为的接口。
 *
 * 实现接口成员函数后，在组合层级中提供对应的覆盖实现。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
interface NavigationSuiteScaffoldWithPrimaryActionOverride {
    /**
     * 使用带主要操作的参数覆盖导航页面容器的行为。
     */
    @Composable
    fun NavigationSuiteScaffoldWithPrimaryActionOverrideScope.NavigationSuiteScaffoldWithPrimaryAction()
}

/**
 * 带主要操作的 [NavigationSuiteScaffold] 可覆盖参数。
 *
 * @param navigationItems 需要显示的导航项，通常为多个 [NavigationSuiteItem]。
 * @param modifier 应用于导航页面容器的修饰符。
 * @param navigationSuiteType 导航布局类型，默认根据窗口自适应信息计算。
 * @param navigationSuiteColors 导航组件容器和内容使用的颜色。
 * @param containerColor 页面容器的背景色，包括 [content] 所在区域；可使用 [Color.Transparent]。
 * @param contentColor 页面内容中文字和图标的默认颜色。
 * @param state 控制导航组件显示状态的状态对象。
 * @param navigationItemVerticalArrangement 竖直导航组件中导航项的排列方式，默认置顶；
 *   也可以使用 [Arrangement.Center] 或 [Arrangement.Bottom]。
 * @param primaryActionContent 可选的主要操作内容，通常是悬浮操作按钮；竖直导航时位于页眉，
 *   水平导航时位于导航组件上方。
 * @param primaryActionContentHorizontalAlignment 水平导航中主要操作内容的水平对齐方式。
 * @param content 页面内容。
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
class NavigationSuiteScaffoldWithPrimaryActionOverrideScope
internal constructor(
    val navigationItems: @Composable () -> Unit,
    val modifier: Modifier = Modifier,
    val navigationSuiteType: NavigationSuiteType,
    val navigationSuiteColors: NavigationSuiteColors,
    val containerColor: Color,
    val contentColor: Color,
    val state: NavigationSuiteScaffoldState,
    val navigationItemVerticalArrangement: Arrangement.Vertical,
    val primaryActionContent: @Composable (() -> Unit),
    val primaryActionContentHorizontalAlignment: Alignment.Horizontal,
    val content: @Composable () -> Unit,
)

/**
 * CompositionLocal containing the currently-selected
 * [NavigationSuiteScaffoldWithPrimaryActionOverride].
 */
@ExperimentalMaterial3AdaptiveComponentOverrideApi
val LocalNavigationSuiteScaffoldWithPrimaryActionOverride:
        ProvidableCompositionLocal<NavigationSuiteScaffoldWithPrimaryActionOverride> =
    compositionLocalOf {
        DefaultNavigationSuiteScaffoldWithPrimaryActionOverride
    }
