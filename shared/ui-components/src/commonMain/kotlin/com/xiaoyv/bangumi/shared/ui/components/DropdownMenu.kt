package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu as MaterialDropdownMenu
import androidx.compose.material3.DropdownMenuItem as MaterialDropdownMenuItem
import androidx.compose.material3.MenuDefaults as MaterialMenuDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.LocalDismissState
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.window.WindowListPopup

/**
 * 菜单项的颜色配置。
 */
typealias MenuItemColors = androidx.compose.material3.MenuItemColors

/**
 * 菜单的默认配置。
 */
object MenuDefaults {
    /**
     * 菜单的默认形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(16.dp)
        } else {
            MaterialMenuDefaults.shape
        }

    /**
     * 菜单的默认背景色。
     */
    val containerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.surfaceContainer
        } else {
            MaterialMenuDefaults.containerColor
        }

    /**
     * 菜单的默认色调高度。
     */
    val TonalElevation: Dp = MaterialMenuDefaults.TonalElevation

    /**
     * 菜单的默认阴影高度。
     */
    val ShadowElevation: Dp = MaterialMenuDefaults.ShadowElevation

    /**
     * 菜单项内容的默认内边距。
     */
    val DropdownMenuItemContentPadding: PaddingValues = MaterialMenuDefaults.DropdownMenuItemContentPadding

    /**
     * 菜单弹出层的默认配置。
     */
    val DefaultMenuProperties: PopupProperties
        get() = MaterialMenuDefaults.DefaultMenuProperties

    /**
     * 前置图标的默认尺寸。
     */
    val LeadingIconSize: Dp
        get() = MaterialMenuDefaults.LeadingIconSize

    /**
     * 后置图标的默认尺寸。
     */
    val TrailingIconSize: Dp
        get() = MaterialMenuDefaults.TrailingIconSize

    /**
     * 菜单分组的标准背景色。
     */
    val groupStandardContainerColor: Color
        @Composable
        get() = MaterialMenuDefaults.groupStandardContainerColor

    /**
     * 菜单分组的强调背景色。
     */
    val groupVibrantContainerColor: Color
        @Composable
        get() = MaterialMenuDefaults.groupVibrantContainerColor

    /**
     * 首个菜单分组的形状。
     */
    val leadingGroupShape: Shape
        @Composable
        get() = MaterialMenuDefaults.leadingGroupShape

    /**
     * 中间菜单分组的形状。
     */
    val middleGroupShape: Shape
        @Composable
        get() = MaterialMenuDefaults.middleGroupShape

    /**
     * 末尾菜单分组的形状。
     */
    val trailingGroupShape: Shape
        @Composable
        get() = MaterialMenuDefaults.trailingGroupShape

    /**
     * 首个菜单项的形状。
     */
    val leadingItemShape: Shape
        @Composable
        get() = MaterialMenuDefaults.leadingItemShape

    /**
     * 中间菜单项的形状。
     */
    val middleItemShape: Shape
        @Composable
        get() = MaterialMenuDefaults.middleItemShape

    /**
     * 末尾菜单项的形状。
     */
    val trailingItemShape: Shape
        @Composable
        get() = MaterialMenuDefaults.trailingItemShape

    /**
     * 独立菜单项的形状。
     */
    val standaloneItemShape: Shape
        @Composable
        get() = MaterialMenuDefaults.standaloneItemShape

    /**
     * 选中菜单项的形状。
     */
    val selectedItemShape: Shape
        @Composable
        get() = MaterialMenuDefaults.selectedItemShape

    /**
     * 独立菜单分组的形状。
     */
    val standaloneGroupShape: Shape
        @Composable
        get() = MaterialMenuDefaults.standaloneGroupShape

    /**
     * 非活动菜单分组的形状。
     */
    val inactiveGroupShape: Shape
        @Composable
        get() = MaterialMenuDefaults.inactiveGroupShape

    /**
     * 菜单分组之间的间距。
     */
    val GroupSpacing: Dp
        get() = MaterialMenuDefaults.GroupSpacing

    /**
     * 水平分隔线的内边距。
     */
    val HorizontalDividerPadding: PaddingValues
        get() = MaterialMenuDefaults.HorizontalDividerPadding

    /**
     * 菜单分组标签的水平内边距。
     */
    val DropdownMenuGroupLabelHorizontalPadding: PaddingValues
        get() = MaterialMenuDefaults.DropdownMenuGroupLabelHorizontalPadding

    /**
     * 菜单项尾部标签的水平内边距。
     */
    val DropdownMenuItemTrailingLabelHorizontalPadding: PaddingValues
        get() = MaterialMenuDefaults.DropdownMenuItemTrailingLabelHorizontalPadding

    /**
     * 菜单项内容的水平排列方式。
     */
    val DropdownMenuItemHorizontalArrangement: Arrangement.Horizontal
        get() = MaterialMenuDefaults.DropdownMenuItemHorizontalArrangement

    /**
     * 可选菜单项的默认内边距。
     */
    val DropdownMenuSelectableItemContentPadding: PaddingValues
        get() = MaterialMenuDefaults.DropdownMenuSelectableItemContentPadding

    /**
     * 菜单分组的默认内边距。
     */
    val DropdownMenuGroupContentPadding: PaddingValues
        get() = MaterialMenuDefaults.DropdownMenuGroupContentPadding

    /**
     * 根据位置创建菜单分组形状。
     *
     * @param index 当前项的位置，从零开始。
     * @param count 项目的总数。
     * @return 对应位置的形状配置。
     */
    @Composable
    fun groupShape(index: Int, count: Int): androidx.compose.material3.MenuGroupShapes =
        MaterialMenuDefaults.groupShape(index, count)

    /**
     * 根据位置创建菜单项形状。
     *
     * @param index 当前项的位置，从零开始。
     * @param count 项目的总数。
     * @return 对应位置的形状配置。
     */
    @Composable
    fun itemShape(index: Int, count: Int): androidx.compose.material3.MenuItemShapes =
        MaterialMenuDefaults.itemShape(index, count)

    /**
     * 创建默认形状配置。
     *
     * @return 默认形状配置。
     */
    @Composable
    fun itemShapes(): androidx.compose.material3.MenuItemShapes = MaterialMenuDefaults.itemShapes()

    /**
     * 创建支持部分覆盖的形状配置。
     *
     * @param shape 默认形状；为空时使用主题默认值。
     * @param selectedShape 选中时的形状；为空时使用主题默认值。
     * @return 合并后的形状配置。
     */
    @Composable
    fun itemShapes(shape: Shape? = null, selectedShape: Shape? = null): androidx.compose.material3.MenuItemShapes =
        MaterialMenuDefaults.itemShapes(shape, selectedShape)

    /**
     * 创建默认形状配置。
     *
     * @return 默认形状配置。
     */
    @Composable
    fun groupShapes(): androidx.compose.material3.MenuGroupShapes = MaterialMenuDefaults.groupShapes()

    /**
     * 创建支持部分覆盖的形状配置。
     *
     * @param shape 默认形状；为空时使用主题默认值。
     * @param inactiveShape 非活动时的形状；为空时使用主题默认值。
     * @return 合并后的形状配置。
     */
    @Composable
    fun groupShapes(shape: Shape? = null, inactiveShape: Shape? = null): androidx.compose.material3.MenuGroupShapes =
        MaterialMenuDefaults.groupShapes(shape, inactiveShape)

    /**
     * 显示菜单分组的默认标签。
     *
     * @param modifier 应用于标签的修饰符。
     * @param contentAlignment 标签内容的对齐方式。
     * @param padding 标签内容的内边距。
     * @param content 标签内容。
     */
    @Composable
    fun DropdownMenuGroupLabel(
        modifier: Modifier = Modifier,
        contentAlignment: Alignment = Alignment.CenterStart,
        padding: PaddingValues = DropdownMenuGroupLabelHorizontalPadding,
        content: @Composable () -> Unit,
    ) {
        MaterialMenuDefaults.DropdownMenuGroupLabel(modifier, contentAlignment, padding, content)
    }

    /**
     * 显示菜单项尾部的默认标签。
     *
     * @param modifier 应用于标签的修饰符。
     * @param padding 标签内容的内边距。
     * @param content 标签内容。
     */
    @Composable
    fun DropdownMenuItemTrailingLabel(
        modifier: Modifier = Modifier,
        padding: PaddingValues = DropdownMenuItemTrailingLabelHorizontalPadding,
        content: @Composable () -> Unit,
    ) {
        MaterialMenuDefaults.DropdownMenuItemTrailingLabel(modifier, padding, content)
    }

    /**
     * 创建菜单锚点的默认位置计算器。
     *
     * @param dropdownMenuAnchorPosition 菜单相对锚点的位置。
     * @param offset 菜单位置的额外偏移。
     * @return 菜单弹出位置计算器。
     */
    @Composable
    fun rememberDropdownMenuPopupPositionProvider(
        dropdownMenuAnchorPosition: androidx.compose.material3.MenuAnchorPosition,
        offset: DpOffset = DpOffset(0.dp, 0.dp),
    ): androidx.compose.material3.DropdownMenuPopupPositionProvider =
        MaterialMenuDefaults.rememberDropdownMenuPopupPositionProvider(dropdownMenuAnchorPosition, offset)

    /**
     * 创建强调风格的默认菜单项颜色。
     *
     * @return 菜单项颜色配置。
     */
    @Composable
    fun itemVibrantColors(): MenuItemColors = MaterialMenuDefaults.itemVibrantColors()

    /**
     * 创建支持部分覆盖的菜单项颜色配置。
     *
     * @param textColor 文字颜色；未指定时使用主题默认值。
     * @param leadingIconColor 前置图标颜色；未指定时使用主题默认值。
     * @param trailingIconColor 后置图标颜色；未指定时使用主题默认值。
     * @param disabledTextColor 禁用文字颜色；未指定时使用主题默认值。
     * @param disabledLeadingIconColor 禁用前置图标颜色；未指定时使用主题默认值。
     * @param disabledTrailingIconColor 禁用后置图标颜色；未指定时使用主题默认值。
     * @return 合并后的颜色配置。
     */
    @Composable
    fun itemVibrantColors(
        textColor: Color = Color.Unspecified,
        leadingIconColor: Color = Color.Unspecified,
        trailingIconColor: Color = Color.Unspecified,
        disabledTextColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingIconColor: Color = Color.Unspecified,
    ): MenuItemColors = MaterialMenuDefaults.itemVibrantColors(
        textColor = textColor,
        leadingIconColor = leadingIconColor,
        trailingIconColor = trailingIconColor,
        disabledTextColor = disabledTextColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        disabledTrailingIconColor = disabledTrailingIconColor,
    )

    /**
     * 创建支持部分覆盖的菜单项颜色配置。
     *
     * @param textColor 文字颜色；未指定时使用主题默认值。
     * @param containerColor 背景颜色；未指定时使用主题默认值。
     * @param leadingIconColor 前置图标颜色；未指定时使用主题默认值。
     * @param trailingContentColor 尾部内容颜色；未指定时使用主题默认值。
     * @param disabledTextColor 禁用文字颜色；未指定时使用主题默认值。
     * @param disabledContainerColor 禁用背景颜色；未指定时使用主题默认值。
     * @param disabledLeadingIconColor 禁用前置图标颜色；未指定时使用主题默认值。
     * @param disabledTrailingContentColor 禁用尾部内容颜色；未指定时使用主题默认值。
     * @param selectedTextColor 选中文字颜色；未指定时使用主题默认值。
     * @param selectedContainerColor 选中背景颜色；未指定时使用主题默认值。
     * @param selectedLeadingIconColor 选中前置图标颜色；未指定时使用主题默认值。
     * @param selectedTrailingContentColor 选中尾部内容颜色；未指定时使用主题默认值。
     * @return 合并后的颜色配置。
     */
    @Composable
    fun selectableItemColors(
        textColor: Color = Color.Unspecified,
        containerColor: Color = Color.Unspecified,
        leadingIconColor: Color = Color.Unspecified,
        trailingContentColor: Color = Color.Unspecified,
        disabledTextColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingContentColor: Color = Color.Unspecified,
        selectedTextColor: Color = Color.Unspecified,
        selectedContainerColor: Color = Color.Unspecified,
        selectedLeadingIconColor: Color = Color.Unspecified,
        selectedTrailingContentColor: Color = Color.Unspecified,
    ): androidx.compose.material3.SelectableMenuItemColors = MaterialMenuDefaults.selectableItemColors(
        textColor = textColor,
        containerColor = containerColor,
        leadingIconColor = leadingIconColor,
        trailingContentColor = trailingContentColor,
        disabledTextColor = disabledTextColor,
        disabledContainerColor = disabledContainerColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        disabledTrailingContentColor = disabledTrailingContentColor,
        selectedTextColor = selectedTextColor,
        selectedContainerColor = selectedContainerColor,
        selectedLeadingIconColor = selectedLeadingIconColor,
        selectedTrailingContentColor = selectedTrailingContentColor,
    )

    /**
     * 创建支持部分覆盖的菜单项颜色配置。
     *
     * @param textColor 文字颜色；未指定时使用主题默认值。
     * @param containerColor 背景颜色；未指定时使用主题默认值。
     * @param leadingIconColor 前置图标颜色；未指定时使用主题默认值。
     * @param trailingContentColor 尾部内容颜色；未指定时使用主题默认值。
     * @param disabledTextColor 禁用文字颜色；未指定时使用主题默认值。
     * @param disabledContainerColor 禁用背景颜色；未指定时使用主题默认值。
     * @param disabledLeadingIconColor 禁用前置图标颜色；未指定时使用主题默认值。
     * @param disabledTrailingContentColor 禁用尾部内容颜色；未指定时使用主题默认值。
     * @param selectedTextColor 选中文字颜色；未指定时使用主题默认值。
     * @param selectedContainerColor 选中背景颜色；未指定时使用主题默认值。
     * @param selectedLeadingIconColor 选中前置图标颜色；未指定时使用主题默认值。
     * @param selectedTrailingContentColor 选中尾部内容颜色；未指定时使用主题默认值。
     * @return 合并后的颜色配置。
     */
    @Composable
    fun selectableItemVibrantColors(
        textColor: Color = Color.Unspecified,
        containerColor: Color = Color.Unspecified,
        leadingIconColor: Color = Color.Unspecified,
        trailingContentColor: Color = Color.Unspecified,
        disabledTextColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingContentColor: Color = Color.Unspecified,
        selectedTextColor: Color = Color.Unspecified,
        selectedContainerColor: Color = Color.Unspecified,
        selectedLeadingIconColor: Color = Color.Unspecified,
        selectedTrailingContentColor: Color = Color.Unspecified,
    ): androidx.compose.material3.SelectableMenuItemColors = MaterialMenuDefaults.selectableItemVibrantColors(
        textColor = textColor,
        containerColor = containerColor,
        leadingIconColor = leadingIconColor,
        trailingContentColor = trailingContentColor,
        disabledTextColor = disabledTextColor,
        disabledContainerColor = disabledContainerColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        disabledTrailingContentColor = disabledTrailingContentColor,
        selectedTextColor = selectedTextColor,
        selectedContainerColor = selectedContainerColor,
        selectedLeadingIconColor = selectedLeadingIconColor,
        selectedTrailingContentColor = selectedTrailingContentColor,
    )

    /**
     * 创建当前风格的菜单项颜色。
     *
     * @return 菜单项文字和图标在启用、禁用状态下的颜色。
     */
    @Composable
    fun itemColors(): MenuItemColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialMenuDefaults.itemColors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialMenuDefaults.itemColors(
            textColor = scheme.onBackground,
            leadingIconColor = scheme.onBackground,
            trailingIconColor = scheme.onBackground,
            disabledTextColor = scheme.disabledOnSecondaryVariant,
            disabledLeadingIconColor = scheme.disabledOnSecondaryVariant,
            disabledTrailingIconColor = scheme.disabledOnSecondaryVariant,
        )
    }

    /**
     * 创建支持部分覆盖的菜单项颜色。
     *
     * @param textColor 启用时的文字颜色。
     * @param leadingIconColor 启用时的前置图标颜色。
     * @param trailingIconColor 启用时的后置图标颜色。
     * @param disabledTextColor 禁用时的文字颜色。
     * @param disabledLeadingIconColor 禁用时的前置图标颜色。
     * @param disabledTrailingIconColor 禁用时的后置图标颜色。
     * @return 未覆盖的颜色使用当前风格的默认值。
     */
    @Composable
    fun itemColors(
        textColor: Color = Color.Unspecified,
        leadingIconColor: Color = Color.Unspecified,
        trailingIconColor: Color = Color.Unspecified,
        disabledTextColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        disabledTrailingIconColor: Color = Color.Unspecified,
    ): MenuItemColors = itemColors().copy(
        textColor = textColor,
        leadingIconColor = leadingIconColor,
        trailingIconColor = trailingIconColor,
        disabledTextColor = disabledTextColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        disabledTrailingIconColor = disabledTrailingIconColor,
    )
}

/**
 * 显示锚定到父布局的下拉菜单。
 *
 * @param expanded 菜单是否展开。
 * @param onDismissRequest 请求关闭菜单时的回调。
 * @param modifier 应用于菜单内容的修饰符。
 * @param offset 菜单相对锚点的偏移。
 * @param scrollState 菜单内容的滚动状态。
 * @param properties 平台弹出层的行为配置。
 * @param shape 菜单的形状。
 * @param containerColor 菜单的背景色。
 * @param tonalElevation 菜单的色调高度。
 * @param shadowElevation 菜单的阴影高度。
 * @param border 菜单边框。
 * @param content 菜单内容。
 */
@Composable
fun DropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    offset: DpOffset = DpOffset(0.dp, 0.dp),
    scrollState: ScrollState = rememberScrollState(),
    properties: PopupProperties = MenuDefaults.DefaultMenuProperties,
    shape: Shape = MenuDefaults.shape,
    containerColor: Color = MenuDefaults.containerColor,
    tonalElevation: Dp = MenuDefaults.TonalElevation,
    shadowElevation: Dp = MenuDefaults.ShadowElevation,
    border: BorderStroke? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        offset == DpOffset(0.dp, 0.dp) &&
        properties == MenuDefaults.DefaultMenuProperties &&
        shape == MenuDefaults.shape &&
        containerColor == MenuDefaults.containerColor &&
        tonalElevation == MenuDefaults.TonalElevation &&
        shadowElevation == MenuDefaults.ShadowElevation &&
        border == null
    ) {
        WindowListPopup(
            show = expanded,
            onDismissRequest = onDismissRequest,
        ) {
            Column(
                modifier = modifier.verticalScroll(scrollState),
                content = content,
            )
        }
    } else {
        MaterialDropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismissRequest,
            modifier = modifier,
            offset = offset,
            scrollState = scrollState,
            properties = properties,
            shape = shape,
            containerColor = containerColor,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
            border = border,
        ) {
            val dismissState = if (LocalUiStyle.current == UiStyle.MIUIX) {
                onDismissRequest
            } else {
                LocalDismissState.current
            }
            CompositionLocalProvider(LocalDismissState provides dismissState) {
                content()
            }
        }
    }
}

/**
 * 显示下拉菜单中的可点击项目。
 *
 * @param text 菜单项的主要内容。
 * @param onClick 点击菜单项时的回调。
 * @param modifier 应用于菜单项的修饰符。
 * @param leadingIcon 菜单内容前方的图标。
 * @param trailingIcon 菜单内容后方的图标。
 * @param enabled 是否允许操作。
 * @param colors 菜单项在不同状态下使用的颜色。
 * @param contentPadding 菜单项内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun DropdownMenuItem(
    text: @Composable () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    enabled: Boolean = true,
    colors: MenuItemColors = MenuDefaults.itemColors(),
    contentPadding: PaddingValues = MenuDefaults.DropdownMenuItemContentPadding,
    interactionSource: MutableInteractionSource? = null,
) {

    val preservedText = rememberMovableSlot(text)
    val preservedLeadingIcon = rememberMovableOptionalSlot(leadingIcon)
    val preservedTrailingIcon = rememberMovableOptionalSlot(trailingIcon)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        BasicComponent(
            modifier = modifier,
            startAction = preservedLeadingIcon?.let {
                {
                    MenuItemSlot(
                        color = if (enabled) {
                            colors.leadingIconColor
                        } else {
                            colors.disabledLeadingIconColor
                        },
                        content = it,
                    )
                }
            },
            endActions = preservedTrailingIcon?.let {
                {
                    MenuItemSlot(
                        color = if (enabled) {
                            colors.trailingIconColor
                        } else {
                            colors.disabledTrailingIconColor
                        },
                        content = it,
                    )
                }
            },
            insideMargin = contentPadding,
            onClick = onClick,
            role = Role.Button,
            enabled = enabled,
            interactionSource = interactionSource,
        ) {
            MenuItemSlot(
                color = if (enabled) {
                    colors.textColor
                } else {
                    colors.disabledTextColor
                },
                content = preservedText,
            )
        }
    } else {
        MaterialDropdownMenuItem(
            text = preservedText,
            onClick = onClick,
            modifier = modifier,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            enabled = enabled,
            colors = colors,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
        )
    }
}

@Composable
private fun MenuItemSlot(
    color: Color,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
        LocalTextStyle provides MaterialTheme.typography.bodyLarge,
        content = content,
    )
}
