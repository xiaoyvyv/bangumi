package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveComponentOverrideApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.shared.ui.components.NavigationItemIcon
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteItem
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffold
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffoldLayout
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffoldOverride
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffoldOverrideScope
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType
import com.xiaoyv.bangumi.shared.ui.components.rememberStateOfItems
import top.yukonga.miuix.kmp.basic.NavigationBar as MiuixNavigationBar
import top.yukonga.miuix.kmp.basic.NavigationBarDefaults as MiuixNavigationBarDefaults
import top.yukonga.miuix.kmp.basic.NavigationRail as MiuixNavigationRail
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 使用 Miuix 导航栏或侧栏显示自适应导航布局。
 *
 * 导航项的图标、标签、徽标和交互插槽继续由调用方提供。
 */
@OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
object MiuixNavigationSuiteScaffoldOverride : NavigationSuiteScaffoldOverride {
    @Composable
    override fun NavigationSuiteScaffoldOverrideScope.NavigationSuiteScaffold() {
        val items by rememberStateOfItems(navigationSuiteItems)
        Surface(modifier = modifier, color = containerColor, contentColor = contentColor) {
            NavigationSuiteScaffoldLayout(
                navigationSuite = {
                    when (layoutType) {
                        NavigationSuiteType.None -> Unit
                        NavigationSuiteType.NavigationBar,
                        NavigationSuiteType.ShortNavigationBarCompact,
                        NavigationSuiteType.ShortNavigationBarMedium,
                        -> {
                            val navigationColor = if (layoutType == NavigationSuiteType.NavigationBar) {
                                navigationSuiteColors.navigationBarContainerColor
                            } else {
                                navigationSuiteColors.shortNavigationBarContainerColor
                            }
                            MiuixNavigationBar(color = navigationColor) {
                                items.itemList.forEach { item ->
                                    MiuixNavigationBarItem(item)
                                }
                            }
                        }
                        else -> {
                            val expanded = layoutType == NavigationSuiteType.WideNavigationRailExpanded ||
                                layoutType == NavigationSuiteType.NavigationDrawer
                            val navigationColor = when (layoutType) {
                                NavigationSuiteType.NavigationDrawer ->
                                    navigationSuiteColors.navigationDrawerContainerColor
                                NavigationSuiteType.NavigationRail -> navigationSuiteColors.navigationRailContainerColor
                                else -> navigationSuiteColors.wideNavigationRailColors.containerColor
                            }
                            MiuixNavigationRail(
                                expanded = expanded,
                                color = navigationColor,
                            ) {
                                items.itemList.forEach { item ->
                                    MiuixNavigationRailItem(
                                        item = item,
                                        expanded = expanded,
                                        isDrawer = layoutType == NavigationSuiteType.NavigationDrawer,
                                    )
                                }
                            }
                        }
                    }
                },
                navigationSuiteType = layoutType,
                state = state,
                content = {
                    val insets = if (state.currentValue == NavigationSuiteScaffoldValue.Hidden && !state.isAnimating) {
                        WindowInsets(0, 0, 0, 0)
                    } else {
                        when (layoutType) {
                            NavigationSuiteType.NavigationBar,
                            NavigationSuiteType.ShortNavigationBarCompact,
                            NavigationSuiteType.ShortNavigationBarMedium,
                            -> WindowInsets.navigationBars.only(WindowInsetsSides.Bottom)
                            NavigationSuiteType.None -> WindowInsets(0, 0, 0, 0)
                            else -> WindowInsets.safeDrawing.only(WindowInsetsSides.Start)
                        }
                    }
                    Box(Modifier.consumeWindowInsets(insets)) { content() }
                },
            )
        }
    }
}

@Composable
private fun RowScope.MiuixNavigationBarItem(item: NavigationSuiteItem) {
    val colors = navigationItemColors(item, isRail = false)
    Column(
        modifier = item.modifier
            .weight(1f)
            .heightIn(min = MiuixNavigationBarDefaults.ItemHeight)
            .selectable(
                selected = item.selected,
                onClick = item.onClick,
                enabled = item.enabled,
                role = Role.Tab,
                interactionSource = item.interactionSource,
                indication = androidx.compose.foundation.LocalIndication.current,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        NavigationItemContent(
            item = item,
            iconColor = colors.first,
            labelColor = colors.second,
            indicatorColor = if (item.selected) {
                item.colors?.navigationBarItemColors?.selectedIndicatorColor
            } else {
                null
            },
        )
    }
}

@Composable
private fun MiuixNavigationRailItem(
    item: NavigationSuiteItem,
    expanded: Boolean,
    isDrawer: Boolean,
) {
    val drawerColors = if (isDrawer) item.colors?.navigationDrawerItemColors else null
    val colors = if (drawerColors != null) {
        drawerColors.iconColor(item.selected).value to drawerColors.textColor(item.selected).value
    } else {
        navigationItemColors(item, isRail = true)
    }
    val background = if (drawerColors != null) {
        drawerColors.containerColor(item.selected).value
    } else if (item.selected) {
        item.colors?.navigationRailItemColors?.selectedIndicatorColor
            ?: MiuixTheme.colorScheme.surfaceContainerHigh
    } else {
        Color.Transparent
    }
    val badgeColor = drawerColors?.badgeColor(item.selected)?.value
    val modifier = item.modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 2.dp)
        .background(background, RoundedCornerShape(12.dp))
        .selectable(
            selected = item.selected,
            onClick = item.onClick,
            enabled = item.enabled,
            role = Role.Tab,
            interactionSource = item.interactionSource,
            indication = androidx.compose.foundation.LocalIndication.current,
        )
        .heightIn(min = 56.dp)
    if (expanded) {
        Row(
            modifier = modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            NavigationItemContent(item, colors.first, colors.second, badgeColor = badgeColor)
        }
    } else {
        Column(
            modifier = modifier.padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            NavigationItemContent(item, colors.first, colors.second, badgeColor = badgeColor)
        }
    }
}

@Composable
private fun NavigationItemContent(
    item: NavigationSuiteItem,
    iconColor: Color,
    labelColor: Color,
    indicatorColor: Color? = null,
    badgeColor: Color? = null,
) {
    CompositionLocalProvider(
        LocalContentColor provides iconColor,
        LocalMiuixContentColor provides iconColor,
    ) {
        val indicatorModifier = if (indicatorColor == null || indicatorColor == Color.Transparent) {
            Modifier
        } else {
            Modifier
                .background(indicatorColor, RoundedCornerShape(50))
                .padding(horizontal = 16.dp, vertical = 4.dp)
        }
        Box(modifier = indicatorModifier) {
            NavigationItemIcon(
                icon = item.icon,
                badge = item.badge?.let { badge ->
                    {
                        CompositionLocalProvider(
                            LocalContentColor provides (badgeColor ?: iconColor),
                            LocalMiuixContentColor provides (badgeColor ?: iconColor),
                        ) {
                            badge()
                        }
                    }
                },
            )
        }
    }
    if (item.alwaysShowLabel || item.selected) {
        CompositionLocalProvider(
            LocalContentColor provides labelColor,
            LocalMiuixContentColor provides labelColor,
        ) {
            ProvideTextStyle(MiuixTheme.textStyles.footnote1) {
                item.label?.invoke()
            }
        }
    }
}

@Composable
private fun navigationItemColors(item: NavigationSuiteItem, isRail: Boolean): Pair<Color, Color> {
    val colors = item.colors
    if (colors != null) {
        return if (isRail) {
            val railColors = colors.navigationRailItemColors
            when {
                !item.enabled -> railColors.disabledIconColor to railColors.disabledTextColor
                item.selected -> railColors.selectedIconColor to railColors.selectedTextColor
                else -> railColors.unselectedIconColor to railColors.unselectedTextColor
            }
        } else {
            val barColors = colors.navigationBarItemColors
            when {
                !item.enabled -> barColors.disabledIconColor to barColors.disabledTextColor
                item.selected -> barColors.selectedIconColor to barColors.selectedTextColor
                else -> barColors.unselectedIconColor to barColors.unselectedTextColor
            }
        }
    }
    val color = MiuixTheme.colorScheme.onSurfaceContainer
    val contentColor = when {
        !item.enabled -> color.copy(alpha = 0.38f)
        item.selected || isRail -> color
        else -> color.copy(alpha = color.alpha * MiuixNavigationBarDefaults.UnselectedAlpha)
    }
    return contentColor to contentColor
}
