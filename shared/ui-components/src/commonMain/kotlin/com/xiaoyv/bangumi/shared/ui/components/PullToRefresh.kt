package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults as MaterialPullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.pullToRefresh as materialPullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState as rememberMaterialPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.CircularProgressIndicator as MiuixCircularProgressIndicator
import top.yukonga.miuix.kmp.basic.ProgressIndicatorDefaults as MiuixProgressIndicatorDefaults
import top.yukonga.miuix.kmp.basic.PullToRefresh as MiuixPullToRefresh
import top.yukonga.miuix.kmp.basic.PullToRefreshDefaults as MiuixPullToRefreshDefaults
import top.yukonga.miuix.kmp.basic.PullToRefreshState as MiuixPullToRefreshState
import top.yukonga.miuix.kmp.basic.rememberPullToRefreshState as rememberMiuixPullToRefreshState

/**
 * 下拉刷新的交互状态。
 */
typealias PullToRefreshState = androidx.compose.material3.pulltorefresh.PullToRefreshState

/**
 * 下拉刷新的默认配置。
 */
object PullToRefreshDefaults {
    /**
     * 触发刷新的默认下拉距离。
     */
    val PositionalThreshold: Dp = MaterialPullToRefreshDefaults.PositionalThreshold

    /**
     * 指示器的默认最大下拉距离。
     */
    val IndicatorMaxDistance: Dp = MaterialPullToRefreshDefaults.IndicatorMaxDistance

    /**
     * 指示器的默认背景色。
     */
    val indicatorContainerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            Color.Transparent
        } else {
            MaterialPullToRefreshDefaults.indicatorContainerColor
        }

    /**
     * 指示器的默认前景色。
     */
    val indicatorColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixPullToRefreshDefaults.color
        } else {
            MaterialPullToRefreshDefaults.indicatorColor
        }

    /**
     * 显示下拉刷新指示器。
     *
     * @param state 下拉刷新的状态。
     * @param isRefreshing 当前是否正在刷新。
     * @param modifier 应用于指示器的修饰符。
     * @param containerColor 指示器的背景色。
     * @param color 指示器的前景色。
     * @param maxDistance 指示器的最大下拉距离。
     */
    @Composable
    fun Indicator(
        state: PullToRefreshState,
        isRefreshing: Boolean,
        modifier: Modifier = Modifier,
        containerColor: Color = indicatorContainerColor,
        color: Color = indicatorColor,
        maxDistance: Dp = IndicatorMaxDistance,
    ) {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            MaterialPullToRefreshDefaults.IndicatorBox(
                state = state,
                isRefreshing = isRefreshing,
                modifier = modifier,
                containerColor = containerColor,
                maxDistance = maxDistance,
                elevation = 0.dp,
            ) {
                val colors = MiuixProgressIndicatorDefaults.progressIndicatorColors(
                    foregroundColor = color,
                    backgroundColor = Color.Transparent,
                )
                if (isRefreshing) {
                    MiuixCircularProgressIndicator(colors = colors, size = 20.dp)
                } else {
                    MiuixCircularProgressIndicator(
                        progress = { state.distanceFraction.coerceIn(0f, 1f) },
                        colors = colors,
                        size = 20.dp,
                    )
                }
            }
        } else {
            MaterialPullToRefreshDefaults.Indicator(
                state = state,
                isRefreshing = isRefreshing,
                modifier = modifier,
                containerColor = containerColor,
                color = color,
                maxDistance = maxDistance,
            )
        }
    }
}

/**
 * 创建并记住下拉刷新的状态。
 */
@Composable
fun rememberPullToRefreshState(): PullToRefreshState {
    val materialState = rememberMaterialPullToRefreshState()
    val miuixState = rememberMiuixPullToRefreshState()
    val state = remember(materialState, miuixState) { UiPullToRefreshState(materialState, miuixState) }
    val windowHeight = LocalWindowInfo.current.containerSize.height.toFloat()
    SideEffect {
        state.miuixThresholdPx = windowHeight * MiuixDefaultThresholdWindowFraction
    }
    return state
}

/**
 * 为内容添加下拉刷新手势。
 *
 * @param isRefreshing 当前是否正在刷新。
 * @param state 下拉刷新的状态。
 * @param enabled 是否响应下拉手势。
 * @param threshold 触发刷新的下拉距离。
 * @param onRefresh 触发刷新时的回调。
 */
fun Modifier.pullToRefresh(
    isRefreshing: Boolean,
    state: PullToRefreshState,
    enabled: Boolean = true,
    threshold: Dp = PullToRefreshDefaults.PositionalThreshold,
    onRefresh: () -> Unit,
): Modifier = materialPullToRefresh(isRefreshing, state, enabled, threshold, onRefresh)

/**
 * 显示支持下拉刷新的内容和指示器。
 *
 * @param isRefreshing 当前是否正在刷新。
 * @param onRefresh 触发刷新时的回调。
 * @param modifier 应用于容器的修饰符。
 * @param state 下拉刷新的状态。
 * @param contentAlignment 内容在容器中的对齐方式。
 * @param enabled 是否响应下拉手势。
 * @param indicator 指示器插槽。
 * @param content 可刷新的内容。
 */
@Composable
fun PullToRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: PullToRefreshState = rememberPullToRefreshState(),
    contentAlignment: Alignment = Alignment.TopStart,
    enabled: Boolean = true,
    indicator: @Composable BoxScope.() -> Unit = {
        PullToRefreshDefaults.Indicator(
            state = state,
            isRefreshing = isRefreshing,
            modifier = Modifier.align(Alignment.TopCenter),
        )
    },
    content: @Composable BoxScope.() -> Unit,
) {
    val preservedContent = rememberMovableSlot<BoxScope> { scope -> content(scope) }
    val preservedIndicator = rememberMovableSlot<BoxScope> { scope -> indicator(scope) }
    val uiState = state as? UiPullToRefreshState
    val useMiuix = LocalUiStyle.current == UiStyle.MIUIX && enabled && uiState != null
    SideEffect { uiState?.useMiuix = useMiuix }
    if (useMiuix) {
        Box(modifier = modifier, contentAlignment = contentAlignment) {
            MiuixPullToRefresh(
                isRefreshing = isRefreshing,
                onRefresh = onRefresh,
                pullToRefreshState = uiState.miuixState,
                color = Color.Transparent,
                circleSize = 0.dp,
                refreshTexts = emptyList(),
            ) {
                Box(contentAlignment = contentAlignment) { preservedContent(this) }
            }
            preservedIndicator(this)
        }
    } else {
        Box(
            modifier = modifier.materialPullToRefresh(isRefreshing, state, enabled, onRefresh = onRefresh),
            contentAlignment = contentAlignment,
        ) {
            preservedContent(this)
            preservedIndicator(this)
        }
    }
}

/**
 * Miuix 0.9.5 默认刷新触发距离占窗口高度的比例。
 */
private const val MiuixDefaultThresholdWindowFraction = 1f / 12f

private class UiPullToRefreshState(
    private val materialState: PullToRefreshState,
    val miuixState: MiuixPullToRefreshState,
) : PullToRefreshState by materialState {
    var useMiuix by mutableStateOf(false)
    var miuixThresholdPx by mutableStateOf(0f)
    private val miuixAnimation = Animatable(0f)

    override val distanceFraction: Float
        get() = if (useMiuix && miuixThresholdPx > 0f) {
            miuixState.dragOffset / miuixThresholdPx
        } else if (useMiuix) {
            miuixState.pullProgress
        } else {
            materialState.distanceFraction
        }

    override val isAnimating: Boolean
        get() = if (useMiuix) miuixAnimation.isRunning else materialState.isAnimating

    override suspend fun animateToThreshold() {
        if (useMiuix) {
            animateMiuixTo(1f)
        } else {
            materialState.animateToThreshold()
        }
    }

    override suspend fun animateToHidden() {
        if (useMiuix) {
            animateMiuixTo(0f)
        } else {
            materialState.animateToHidden()
        }
    }

    override suspend fun snapTo(targetValue: Float) {
        if (useMiuix) {
            miuixAnimation.snapTo(targetValue)
            miuixState.dragOffset = targetValue * miuixThresholdPx
        } else {
            materialState.snapTo(targetValue)
        }
    }

    private suspend fun animateMiuixTo(targetValue: Float) {
        miuixAnimation.snapTo(distanceFraction)
        miuixAnimation.animateTo(targetValue) {
            miuixState.dragOffset = value * miuixThresholdPx
        }
    }
}
