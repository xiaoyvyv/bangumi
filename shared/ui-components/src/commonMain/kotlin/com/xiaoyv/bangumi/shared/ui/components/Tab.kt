package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.SecondaryScrollableTabRow as MaterialSecondaryScrollableTabRow
import androidx.compose.material3.Tab as MaterialTab
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 标签指示器的布局作用域。
 */
typealias TabIndicatorScope = androidx.compose.material3.TabIndicatorScope

/**
 * 显示可横向滚动的次级标签栏。
 *
 * @param selectedTabIndex 当前选中标签的索引。
 * @param modifier 应用于标签栏的修饰符。
 * @param scrollState 标签栏的滚动状态。
 * @param containerColor 标签栏的背景色。
 * @param contentColor 标签内容的默认颜色。
 * @param edgePadding 标签栏两端的留白。
 * @param indicator 标签指示器插槽。
 * @param divider 标签栏底部分隔线插槽。
 * @param minTabWidth 单个标签的最小宽度。
 * @param tabs 标签内容。
 */
@Composable
fun SecondaryScrollableTabRow(
    selectedTabIndex: Int,
    modifier: Modifier = Modifier,
    scrollState: ScrollState = rememberScrollState(),
    containerColor: Color = TabRowDefaults.secondaryContainerColor,
    contentColor: Color = TabRowDefaults.secondaryContentColor,
    edgePadding: Dp = TabRowDefaults.ScrollableTabRowEdgeStartPadding,
    indicator: @Composable TabIndicatorScope.() -> Unit = {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            TabRowDefaults.SecondaryIndicator(
                Modifier.tabIndicatorOffset(selectedTabIndex, matchContentSize = false),
            )
        }
    },
    divider: @Composable () -> Unit = { HorizontalDivider() },
    minTabWidth: Dp = TabRowDefaults.ScrollableTabRowMinTabWidth,
    tabs: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalMiuixContentColor provides contentColor) {
        MaterialSecondaryScrollableTabRow(
            selectedTabIndex = selectedTabIndex,
            modifier = modifier,
            scrollState = scrollState,
            containerColor = containerColor,
            contentColor = contentColor,
            edgePadding = edgePadding,
            indicator = indicator,
            divider = divider,
            minTabWidth = minTabWidth,
            tabs = tabs,
        )
    }
}

/**
 * 显示带有可选文本和图标的标签。
 *
 * @param selected 标签是否选中。
 * @param onClick 点击标签时的回调。
 * @param modifier 应用于标签的修饰符。
 * @param enabled 是否允许操作。
 * @param text 标签文本插槽。
 * @param icon 标签图标插槽。
 * @param selectedContentColor 选中时的内容颜色。
 * @param unselectedContentColor 未选中时的内容颜色。
 * @param interactionSource 用于观察交互状态的交互源。
 */
@Composable
fun Tab(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    text: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    selectedContentColor: Color = if (LocalUiStyle.current == UiStyle.MIUIX) {
        Color.Unspecified
    } else {
        LocalContentColor.current
    },
    unselectedContentColor: Color = selectedContentColor,
    interactionSource: MutableInteractionSource? = null,
) {

    val preservedText = rememberMovableOptionalSlot(text)
    val preservedIcon = rememberMovableOptionalSlot(icon)
    val resolvedSelectedColor = if (
        LocalUiStyle.current == UiStyle.MIUIX && selectedContentColor == Color.Unspecified
    ) {
        MiuixTheme.colorScheme.onBackground
    } else {
        selectedContentColor
    }
    val resolvedUnselectedColor = if (
        LocalUiStyle.current == UiStyle.MIUIX && unselectedContentColor == Color.Unspecified
    ) {
        LocalContentColor.current
    } else {
        unselectedContentColor
    }
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTab(
            selected = selected,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            selectedContentColor = resolvedSelectedColor,
            unselectedContentColor = resolvedUnselectedColor,
            interactionSource = interactionSource,
        ) {
            if (preservedIcon != null) preservedIcon()
            if (preservedText != null) {
                ProvideTextStyle(MiuixTheme.textStyles.body1) {
                    preservedText()
                }
            }
        }
    } else {
        MaterialTab(
            selected = selected,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            text = preservedText,
            icon = preservedIcon,
            selectedContentColor = resolvedSelectedColor,
            unselectedContentColor = resolvedUnselectedColor,
            interactionSource = interactionSource,
        )
    }
}

/**
 * 显示由调用方提供内容的标签。
 *
 * @param selected 标签是否选中。
 * @param onClick 点击标签时的回调。
 * @param modifier 应用于标签的修饰符。
 * @param enabled 是否允许操作。
 * @param selectedContentColor 选中时的内容颜色。
 * @param unselectedContentColor 未选中时的内容颜色。
 * @param interactionSource 用于观察交互状态的交互源。
 * @param content 标签内容。
 */
@Composable
fun Tab(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    selectedContentColor: Color = if (LocalUiStyle.current == UiStyle.MIUIX) {
        Color.Unspecified
    } else {
        LocalContentColor.current
    },
    unselectedContentColor: Color = selectedContentColor,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable ColumnScope.() -> Unit,
) {

    val preservedContent = rememberMovableColumnSlot(content)
    val resolvedSelectedColor = if (
        LocalUiStyle.current == UiStyle.MIUIX && selectedContentColor == Color.Unspecified
    ) {
        MiuixTheme.colorScheme.onBackground
    } else {
        selectedContentColor
    }
    val resolvedUnselectedColor = if (
        LocalUiStyle.current == UiStyle.MIUIX && unselectedContentColor == Color.Unspecified
    ) {
        LocalContentColor.current
    } else {
        unselectedContentColor
    }
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTab(
            selected = selected,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            selectedContentColor = resolvedSelectedColor,
            unselectedContentColor = resolvedUnselectedColor,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialTab(
            selected = selected,
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            selectedContentColor = resolvedSelectedColor,
            unselectedContentColor = resolvedUnselectedColor,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

@Composable
private fun MiuixTab(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    selectedContentColor: Color,
    unselectedContentColor: Color,
    interactionSource: MutableInteractionSource?,
    content: @Composable ColumnScope.() -> Unit,
) {
    val color = if (selected) {
        selectedContentColor
    } else {
        unselectedContentColor
    }
    val contentColor = if (enabled) color else color.copy(alpha = color.alpha * 0.38f)
    MiuixSurface(
        onClick = onClick,
        modifier = modifier.semantics {
            this.selected = selected
            role = Role.Tab
        },
        enabled = enabled,
        shape = MaterialTheme.shapes.small,
        color = if (selected) MiuixTheme.colorScheme.surfaceContainer else Color.Transparent,
        contentColor = contentColor,
        interactionSource = interactionSource,
    ) {
        CompositionLocalProvider(
            LocalContentColor provides contentColor,
            LocalMiuixContentColor provides contentColor,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).padding(horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                content = content,
            )
        }
    }
}
