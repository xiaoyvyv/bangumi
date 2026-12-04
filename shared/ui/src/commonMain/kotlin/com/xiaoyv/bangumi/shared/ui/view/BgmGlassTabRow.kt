package com.xiaoyv.bangumi.shared.ui.view

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.glass.GlassTabColors
import top.yukonga.miuix.kmp.glass.GlassTabRow
import top.yukonga.miuix.kmp.glass.GlassTabRowDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 可横向滚动的 OS4 玻璃标签栏。
 *
 * 官方 rc01 的 [GlassTabRow] 会按权重平分宽度，因此在可滚动内容中需要先按文本测量出
 * 合适的总宽度，再交给 `GlassTabRow` 均匀分布每一项。
 *
 * @param tabs 标签文本。
 * @param selectedIndex 当前选中的标签下标。
 * @param onSelect 标签点击回调。
 * @param backdrop 可供玻璃材质采样的背景；在页面内容内部使用时传 `null`，避免自采样。
 * @param modifier 外层修饰符。
 * @param minTabWidth 单个标签最小宽度。
 * @param maxTabWidth 单个标签最大宽度。
 * @param horizontalPadding 标签栏水平边距。
 * @param verticalPadding 标签栏垂直边距。
 * @param height 单个标签高度，白/灰 neutral 配色搭配 [GlassTabRowDefaults.NeutralHeight]。
 * @param colors 标签配色，页面内二级标签默认使用主色配色，三级标签传入白/灰 neutral 配色。
 */
@Composable
fun BgmScrollableGlassTabRow(
    tabs: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    backdrop: Backdrop?,
    modifier: Modifier = Modifier,
    minTabWidth: Dp = 76.dp,
    maxTabWidth: Dp = 160.dp,
    horizontalPadding: Dp = 12.dp,
    verticalPadding: Dp = 8.dp,
    height: Dp = GlassTabRowDefaults.Height,
    colors: GlassTabColors = GlassTabRowDefaults.primaryColors(),
) {
    if (tabs.isEmpty()) return

    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val labelStyle = MiuixTheme.textStyles.subtitle
    val measuredTabWidth = remember(tabs, labelStyle, density) {
        val maxLabelWidth = tabs.maxOf { textMeasurer.measure(it, labelStyle).size.width }
        with(density) { maxLabelWidth.toDp() } + GlassTabRowDefaults.TabPaddingHorizontal * 2
    }
    val tabWidth = measuredTabWidth.coerceIn(minTabWidth, maxTabWidth)

    BoxWithConstraints(modifier.fillMaxWidth()) {
        val gapWidth = GlassTabRowDefaults.TabGap * (tabs.size - 1).coerceAtLeast(0)
        val contentWidth = horizontalPadding * 2 + tabWidth * tabs.size + gapWidth
        val viewportWidth = if (maxWidth.value.isFinite()) maxWidth else 0.dp
        val rowWidth = maxOf(viewportWidth, contentWidth)

        Row(Modifier.horizontalScroll(rememberScrollState())) {
            GlassTabRow(
                tabs = tabs,
                selectedIndex = selectedIndex,
                onSelect = onSelect,
                backdrop = backdrop,
                modifier = Modifier
                    .width(rowWidth)
                    .padding(horizontal = horizontalPadding, vertical = verticalPadding),
                height = height,
                colors = colors,
            )
        }
    }
}
