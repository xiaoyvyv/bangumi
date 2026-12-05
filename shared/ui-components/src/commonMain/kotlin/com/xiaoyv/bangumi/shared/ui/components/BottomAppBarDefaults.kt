package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.DecayAnimationSpec
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.BottomAppBarDefaults as MaterialDefaults
import androidx.compose.material3.BottomAppBarState
import androidx.compose.material3.rememberBottomAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 底部应用栏的默认外观、布局和滚动配置。
 */
object BottomAppBarDefaults {
    /**
     * 底部栏的默认背景色。
     */
    val containerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.surface
        } else {
            MaterialDefaults.containerColor
        }

    /**
     * 底部栏的默认色调高度。
     */
    val ContainerElevation: Dp = MaterialDefaults.ContainerElevation

    /**
     * 内容的默认内边距。
     */
    val ContentPadding: PaddingValues = MaterialDefaults.ContentPadding

    /**
     * 底部栏使用的默认窗口内边距。
     */
    val windowInsets: WindowInsets
        @Composable
        get() = MaterialDefaults.windowInsets

    /**
     * 底部栏悬浮按钮的默认背景色。
     */
    val bottomAppBarFabColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.primary
        } else {
            MaterialDefaults.bottomAppBarFabColor
        }

    /**
     * 灵活底部栏的默认内边距。
     */
    val FlexibleContentPadding: PaddingValues = MaterialDefaults.FlexibleContentPadding

    /**
     * 灵活底部栏展开时的默认高度。
     */
    val FlexibleBottomAppBarHeight: Dp = MaterialDefaults.FlexibleBottomAppBarHeight

    /**
     * 灵活底部栏内容的默认排列方式。
     */
    val FlexibleHorizontalArrangement: Arrangement.Horizontal = MaterialDefaults.FlexibleHorizontalArrangement

    /**
     * 灵活底部栏内容的固定间距排列方式。
     */
    val FlexibleFixedHorizontalArrangement: Arrangement.Horizontal = MaterialDefaults.FlexibleFixedHorizontalArrangement

    /**
     * 底部栏展开或收起时的默认动画。
     */
    val snapAnimationSpec: AnimationSpec<Float>
        @Composable
        get() = MaterialDefaults.snapAnimationSpec

    /**
     * 底部栏惯性滚动的默认动画。
     */
    val flingAnimationSpec: DecayAnimationSpec<Float>
        @Composable
        get() = MaterialDefaults.flingAnimationSpec

    /**
     * 创建随内容滚动而展开或收起的底部栏行为。
     *
     * @param state 底部栏的滚动状态。
     * @param canScroll 是否允许响应滚动。
     * @param snapAnimationSpec 展开和收起的动画；为空时不自动吸附。
     * @param flingAnimationSpec 惯性滚动动画；为空时不继续滑动。
     * @return 可传给底部栏的滚动行为。
     */
    @Composable
    fun exitAlwaysScrollBehavior(
        state: BottomAppBarState = rememberBottomAppBarState(),
        canScroll: () -> Boolean = { true },
        snapAnimationSpec: AnimationSpec<Float>? = this.snapAnimationSpec,
        flingAnimationSpec: DecayAnimationSpec<Float>? = this.flingAnimationSpec,
    ): BottomAppBarScrollBehavior = MaterialDefaults.exitAlwaysScrollBehavior(
        state = state,
        canScroll = canScroll,
        snapAnimationSpec = snapAnimationSpec,
        flingAnimationSpec = flingAnimationSpec,
    )
}
