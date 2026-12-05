package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.TopAppBarDefaults as MaterialDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 顶部应用栏的默认颜色、布局和滚动配置。
 */
object TopAppBarDefaults {

    /**
     * 内容的默认内边距。
     */
    val ContentPadding: PaddingValues = MaterialDefaults.ContentPadding

    /**
     * 标准顶部栏的展开高度。
     */
    val TopAppBarExpandedHeight: Dp = MaterialDefaults.TopAppBarExpandedHeight

    /**
     * 中型顶部栏的收起高度。
     */
    val MediumAppBarCollapsedHeight: Dp = MaterialDefaults.MediumAppBarCollapsedHeight

    /**
     * 中型顶部栏的展开高度。
     */
    val MediumAppBarExpandedHeight: Dp = MaterialDefaults.MediumAppBarExpandedHeight

    /**
     * 无副标题中型顶部栏的展开高度。
     */
    val MediumFlexibleAppBarWithoutSubtitleExpandedHeight: Dp = MaterialDefaults.MediumFlexibleAppBarWithoutSubtitleExpandedHeight

    /**
     * 带副标题中型顶部栏的展开高度。
     */
    val MediumFlexibleAppBarWithSubtitleExpandedHeight: Dp = MaterialDefaults.MediumFlexibleAppBarWithSubtitleExpandedHeight

    /**
     * 大型顶部栏的收起高度。
     */
    val LargeAppBarCollapsedHeight: Dp = MaterialDefaults.LargeAppBarCollapsedHeight

    /**
     * 大型顶部栏的展开高度。
     */
    val LargeAppBarExpandedHeight: Dp = MaterialDefaults.LargeAppBarExpandedHeight

    /**
     * 无副标题大型顶部栏的展开高度。
     */
    val LargeFlexibleAppBarWithoutSubtitleExpandedHeight: Dp = MaterialDefaults.LargeFlexibleAppBarWithoutSubtitleExpandedHeight

    /**
     * 带副标题大型顶部栏的展开高度。
     */
    val LargeFlexibleAppBarWithSubtitleExpandedHeight: Dp = MaterialDefaults.LargeFlexibleAppBarWithSubtitleExpandedHeight

    /**
     * 顶部栏的默认窗口内边距。
     */
    val windowInsets: WindowInsets
        @Composable
        get() = MaterialDefaults.windowInsets

    /**
     * 顶部栏吸附动画。
     */
    val snapAnimationSpec: AnimationSpec<Float>
        @Composable
        get() = MaterialDefaults.snapAnimationSpec

    /**
     * 顶部栏惯性滚动动画。
     */
    val flingAnimationSpec: DecayAnimationSpec<Float>
        @Composable
        get() = MaterialDefaults.flingAnimationSpec

    /**
     * 创建当前风格的默认顶部栏颜色。
     *
     * @return 顶部栏颜色配置。
     */
    @Composable
    fun topAppBarColors(): TopAppBarColors {
        val material = MaterialDefaults.topAppBarColors()
        if (LocalUiStyle.current != UiStyle.MIUIX) return material
        val colors = MiuixTheme.colorScheme
        return material.copy(
            containerColor = colors.surface,
            scrolledContainerColor = colors.surface,
            navigationIconContentColor = colors.onSurface,
            titleContentColor = colors.onSurface,
            actionIconContentColor = colors.onSurface,
            subtitleContentColor = colors.onSurfaceVariantSummary,
        )
    }

    /**
     * 创建支持部分覆盖的顶部栏颜色。
     *
     * @param containerColor 背景色。
     * @param scrolledContainerColor 内容滚动后的背景色。
     * @param navigationIconContentColor 导航图标颜色。
     * @param titleContentColor 标题颜色。
     * @param actionIconContentColor 操作图标颜色。
     * @param subtitleContentColor 副标题颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Composable
    fun topAppBarColors(
        containerColor: Color = Color.Unspecified,
        scrolledContainerColor: Color = Color.Unspecified,
        navigationIconContentColor: Color = Color.Unspecified,
        titleContentColor: Color = Color.Unspecified,
        actionIconContentColor: Color = Color.Unspecified,
        subtitleContentColor: Color = Color.Unspecified,
    ): TopAppBarColors = topAppBarColors().copy(
        containerColor = containerColor,
        scrolledContainerColor = scrolledContainerColor,
        navigationIconContentColor = navigationIconContentColor,
        titleContentColor = titleContentColor,
        actionIconContentColor = actionIconContentColor,
        subtitleContentColor = subtitleContentColor,
    )

    /**
     * 创建顶部栏的默认颜色。
     *
     * @return 顶部栏颜色配置。
     */
    @Deprecated("请使用 topAppBarColors。")
    @Composable
    fun centerAlignedTopAppBarColors(): TopAppBarColors = topAppBarColors()

    /**
     * 创建支持部分覆盖的顶部栏颜色。
     *
     * @param containerColor 背景色。
     * @param scrolledContainerColor 内容滚动后的背景色。
     * @param navigationIconContentColor 导航图标颜色。
     * @param titleContentColor 标题颜色。
     * @param actionIconContentColor 操作图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Deprecated("请使用 topAppBarColors。")
    @Composable
    fun centerAlignedTopAppBarColors(
        containerColor: Color = Color.Unspecified,
        scrolledContainerColor: Color = Color.Unspecified,
        navigationIconContentColor: Color = Color.Unspecified,
        titleContentColor: Color = Color.Unspecified,
        actionIconContentColor: Color = Color.Unspecified,
    ): TopAppBarColors = topAppBarColors().copy(
        containerColor = containerColor,
        scrolledContainerColor = scrolledContainerColor,
        navigationIconContentColor = navigationIconContentColor,
        titleContentColor = titleContentColor,
        actionIconContentColor = actionIconContentColor,
    )

    /**
     * 创建顶部栏的默认颜色。
     *
     * @return 顶部栏颜色配置。
     */
    @Deprecated("请使用 topAppBarColors。")
    @Composable
    fun mediumTopAppBarColors(): TopAppBarColors = topAppBarColors()

    /**
     * 创建支持部分覆盖的顶部栏颜色。
     *
     * @param containerColor 背景色。
     * @param scrolledContainerColor 内容滚动后的背景色。
     * @param navigationIconContentColor 导航图标颜色。
     * @param titleContentColor 标题颜色。
     * @param actionIconContentColor 操作图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Deprecated("请使用 topAppBarColors。")
    @Composable
    fun mediumTopAppBarColors(
        containerColor: Color = Color.Unspecified,
        scrolledContainerColor: Color = Color.Unspecified,
        navigationIconContentColor: Color = Color.Unspecified,
        titleContentColor: Color = Color.Unspecified,
        actionIconContentColor: Color = Color.Unspecified,
    ): TopAppBarColors = topAppBarColors().copy(
        containerColor = containerColor,
        scrolledContainerColor = scrolledContainerColor,
        navigationIconContentColor = navigationIconContentColor,
        titleContentColor = titleContentColor,
        actionIconContentColor = actionIconContentColor,
    )

    /**
     * 创建顶部栏的默认颜色。
     *
     * @return 顶部栏颜色配置。
     */
    @Deprecated("请使用 topAppBarColors。")
    @Composable
    fun largeTopAppBarColors(): TopAppBarColors = topAppBarColors()

    /**
     * 创建支持部分覆盖的顶部栏颜色。
     *
     * @param containerColor 背景色。
     * @param scrolledContainerColor 内容滚动后的背景色。
     * @param navigationIconContentColor 导航图标颜色。
     * @param titleContentColor 标题颜色。
     * @param actionIconContentColor 操作图标颜色。
     * @return 未覆盖的颜色使用当前风格默认值。
     */
    @Deprecated("请使用 topAppBarColors。")
    @Composable
    fun largeTopAppBarColors(
        containerColor: Color = Color.Unspecified,
        scrolledContainerColor: Color = Color.Unspecified,
        navigationIconContentColor: Color = Color.Unspecified,
        titleContentColor: Color = Color.Unspecified,
        actionIconContentColor: Color = Color.Unspecified,
    ): TopAppBarColors = topAppBarColors().copy(
        containerColor = containerColor,
        scrolledContainerColor = scrolledContainerColor,
        navigationIconContentColor = navigationIconContentColor,
        titleContentColor = titleContentColor,
        actionIconContentColor = actionIconContentColor,
    )

    /**
     * 创建固定顶部栏的滚动行为。
     *
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @return 顶部栏滚动行为。
     */
    @Composable
    fun pinnedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
    ): TopAppBarScrollBehavior = MaterialDefaults.pinnedScrollBehavior(state, canScroll)

    /**
     * 创建跟踪滚动容器状态的固定顶部栏行为。
     *
     * @param scrollableState 滚动内容的状态。
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @return 顶部栏滚动行为。
     */
    @Composable
    fun pinnedScrollBehavior(
        scrollableState: ScrollableState,
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
    ): TopAppBarScrollBehavior = MaterialDefaults.pinnedScrollBehavior(scrollableState, state, canScroll)

    /**
     * 创建随内容滚动的顶部栏行为。
     *
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @param snapAnimationSpec 展开和收起的动画；为空时不自动吸附。
     * @param flingAnimationSpec 惯性滚动动画；为空时不继续滑动。
     * @return 顶部栏滚动行为。
     */
    @Composable
    fun enterAlwaysScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = this.snapAnimationSpec,
        flingAnimationSpec: DecayAnimationSpec<Float>? = this.flingAnimationSpec,
    ): TopAppBarScrollBehavior = MaterialDefaults.enterAlwaysScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )

    /**
     * 创建随内容滚动的顶部栏行为。
     *
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @param snapAnimationSpec 展开和收起的动画；为空时不自动吸附。
     * @param flingAnimationSpec 惯性滚动动画；为空时不继续滑动。
     * @return 顶部栏滚动行为。
     */
    @Composable
    fun exitUntilCollapsedScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = this.snapAnimationSpec,
        flingAnimationSpec: DecayAnimationSpec<Float>? = this.flingAnimationSpec,
    ): TopAppBarScrollBehavior = MaterialDefaults.exitUntilCollapsedScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )

    /**
     * 创建跟踪滚动容器状态的顶部栏行为。
     *
     * @param scrollableState 滚动内容的状态。
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @param snapAnimationSpec 展开和收起的动画；为空时不自动吸附。
     * @param flingAnimationSpec 惯性滚动动画；为空时不继续滑动。
     * @return 顶部栏滚动行为。
     */
    @Composable
    fun enterAlwaysScrollBehavior(
        scrollableState: ScrollableState,
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = this.snapAnimationSpec,
        flingAnimationSpec: DecayAnimationSpec<Float>? = this.flingAnimationSpec,
    ): TopAppBarScrollBehavior = MaterialDefaults.enterAlwaysScrollBehavior(
        scrollableState = scrollableState,
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )

    /**
     * 创建兼容旧版调用方式的顶部栏滚动行为。
     *
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @param snapAnimationSpec 展开和收起的动画。
     * @param flingAnimationSpec 惯性滚动动画。
     * @param reverseLayout 内容是否使用反向布局。
     * @return 顶部栏滚动行为。
     */
    @Deprecated("请使用接收 ScrollableState 的重载。")
    @Suppress("DEPRECATION")
    @Composable
    fun enterAlwaysScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = this.snapAnimationSpec,
        flingAnimationSpec: DecayAnimationSpec<Float>? = this.flingAnimationSpec,
        reverseLayout: Boolean = false,
    ): TopAppBarScrollBehavior = MaterialDefaults.enterAlwaysScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
        reverseLayout = reverseLayout,
    )

    /**
     * 创建兼容旧版调用方式的顶部栏滚动行为。
     *
     * @param state 顶部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @param snapAnimationSpec 展开和收起的动画。
     * @param flingAnimationSpec 惯性滚动动画。
     * @param isScrollingContentAtStart 滚动内容是否位于起点。
     * @return 顶部栏滚动行为。
     */
    @Deprecated("请使用接收 ScrollableState 的重载。")
    @Suppress("DEPRECATION")
    @Composable
    fun enterAlwaysScrollBehavior(
        state: TopAppBarState = rememberTopAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = this.snapAnimationSpec,
        flingAnimationSpec: DecayAnimationSpec<Float>? = this.flingAnimationSpec,
        isScrollingContentAtStart: () -> Boolean = { true },
    ): TopAppBarScrollBehavior = MaterialDefaults.enterAlwaysScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
        isScrollingContentAtStart = isScrollingContentAtStart,
    )

}
