package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip as MaterialAssistChip
import androidx.compose.material3.FilterChip as MaterialFilterChip
import androidx.compose.material3.SuggestionChip as MaterialSuggestionChip
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Button as MiuixButton
import top.yukonga.miuix.kmp.basic.ButtonColors as MiuixButtonColors
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

/**
 * 标签的颜色配置。
 */
typealias ChipColors = androidx.compose.material3.ChipColors

/**
 * 可选标签的颜色配置。
 */
typealias SelectableChipColors = androidx.compose.material3.SelectableChipColors

/**
 * 标签的阴影配置。
 */
typealias ChipElevation = androidx.compose.material3.ChipElevation

/**
 * 可选标签的阴影配置。
 */
typealias SelectableChipElevation = androidx.compose.material3.SelectableChipElevation

/**
 * 显示可点击的标签及其内容插槽。
 *
 * @param onClick 点击标签时的回调。
 * @param label 标签的主要内容。
 * @param modifier 应用于标签的修饰符。
 * @param enabled 是否允许操作。
 * @param leadingIcon 标签内容前方的图标。
 * @param trailingIcon 标签内容后方的图标。
 * @param shape 标签的形状。
 * @param colors 标签在不同状态下使用的颜色。
 * @param elevation 标签在不同交互状态下使用的阴影高度。
 * @param border 标签的边框。
 * @param horizontalArrangement 图标与标签内容的水平排列方式。
 * @param contentPadding 标签内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun AssistChip(
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    shape: Shape = AssistChipDefaults.shape,
    colors: ChipColors = AssistChipDefaults.assistChipColors(),
    elevation: ChipElevation? = AssistChipDefaults.assistChipElevation(),
    border: BorderStroke? = AssistChipDefaults.assistChipBorder(enabled),
    horizontalArrangement: Arrangement.Horizontal = AssistChipDefaults.horizontalArrangement(),
    contentPadding: PaddingValues = AssistChipDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
) {

    val preservedLabel = rememberMovableSlot(label)
    val preservedLeadingIcon = rememberMovableOptionalSlot(leadingIcon)
    val preservedTrailingIcon = rememberMovableOptionalSlot(trailingIcon)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val containerColor = colors.containerColor
        val disabledContainerColor = colors.disabledContainerColor
        val labelColor = if (enabled) colors.labelColor else colors.disabledLabelColor
        val leadingColor = if (enabled) colors.leadingIconContentColor else colors.disabledLeadingIconContentColor
        val trailingColor = if (enabled) colors.trailingIconContentColor else colors.disabledTrailingIconContentColor
        MiuixChip(
            onClick = onClick,
            label = preservedLabel,
            modifier = modifier,
            enabled = enabled,
            selected = null,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            shape = shape,
            colors = MiuixButtonColors(
                color = containerColor,
                disabledColor = disabledContainerColor,
                contentColor = labelColor,
                disabledContentColor = labelColor,
            ),
            labelColor = labelColor,
            leadingColor = leadingColor,
            trailingColor = trailingColor,
            border = border,
            horizontalArrangement = horizontalArrangement,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            customElevation = elevation?.toChipElevations(),
            useNativeElevation = elevation == AssistChipDefaults.assistChipElevation(),
        )
    } else {
        MaterialAssistChip(
            onClick = onClick,
            label = preservedLabel,
            modifier = modifier,
            enabled = enabled,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            shape = shape,
            colors = colors,
            elevation = elevation,
            border = border,
            horizontalArrangement = horizontalArrangement,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
        )
    }
}

/**
 * 显示可点击的标签及其内容插槽。
 *
 * @param onClick 点击标签时的回调。
 * @param label 标签的主要内容。
 * @param modifier 应用于标签的修饰符。
 * @param enabled 是否允许操作。
 * @param icon 标签的图标。
 * @param shape 标签的形状。
 * @param colors 标签在不同状态下使用的颜色。
 * @param elevation 标签在不同交互状态下使用的阴影高度。
 * @param border 标签的边框。
 * @param horizontalArrangement 图标与标签内容的水平排列方式。
 * @param contentPadding 标签内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun SuggestionChip(
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: @Composable (() -> Unit)? = null,
    shape: Shape = SuggestionChipDefaults.shape,
    colors: ChipColors = SuggestionChipDefaults.suggestionChipColors(),
    elevation: ChipElevation? = SuggestionChipDefaults.suggestionChipElevation(),
    border: BorderStroke? = SuggestionChipDefaults.suggestionChipBorder(enabled),
    horizontalArrangement: Arrangement.Horizontal = SuggestionChipDefaults.horizontalArrangement(),
    contentPadding: PaddingValues = SuggestionChipDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
) {

    val preservedLabel = rememberMovableSlot(label)
    val preservedIcon = rememberMovableOptionalSlot(icon)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val containerColor = colors.containerColor
        val disabledContainerColor = colors.disabledContainerColor
        val labelColor = if (enabled) colors.labelColor else colors.disabledLabelColor
        val leadingColor = if (enabled) colors.leadingIconContentColor else colors.disabledLeadingIconContentColor
        val trailingColor = if (enabled) colors.trailingIconContentColor else colors.disabledTrailingIconContentColor
        MiuixChip(
            onClick = onClick,
            label = preservedLabel,
            modifier = modifier,
            enabled = enabled,
            selected = null,
            leadingIcon = preservedIcon,
            trailingIcon = null,
            shape = shape,
            colors = MiuixButtonColors(
                color = containerColor,
                disabledColor = disabledContainerColor,
                contentColor = labelColor,
                disabledContentColor = labelColor,
            ),
            labelColor = labelColor,
            leadingColor = leadingColor,
            trailingColor = trailingColor,
            border = border,
            horizontalArrangement = horizontalArrangement,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            customElevation = elevation?.toChipElevations(),
            useNativeElevation = elevation == SuggestionChipDefaults.suggestionChipElevation(),
        )
    } else {
        MaterialSuggestionChip(
            onClick = onClick,
            label = preservedLabel,
            modifier = modifier,
            enabled = enabled,
            icon = preservedIcon,
            shape = shape,
            colors = colors,
            elevation = elevation,
            border = border,
            horizontalArrangement = horizontalArrangement,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
        )
    }
}

/**
 * 显示可点击的标签及其内容插槽。
 *
 * @param selected 当前是否选中。
 * @param onClick 点击标签时的回调。
 * @param label 标签的主要内容。
 * @param modifier 应用于标签的修饰符。
 * @param enabled 是否允许操作。
 * @param leadingIcon 标签内容前方的图标。
 * @param trailingIcon 标签内容后方的图标。
 * @param shape 标签的形状。
 * @param colors 标签在不同状态下使用的颜色。
 * @param elevation 标签在不同交互状态下使用的阴影高度。
 * @param border 标签的边框。
 * @param horizontalArrangement 图标与标签内容的水平排列方式。
 * @param contentPadding 标签内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 */
@Composable
fun FilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    shape: Shape = FilterChipDefaults.shape,
    colors: SelectableChipColors = FilterChipDefaults.filterChipColors(),
    elevation: SelectableChipElevation? = FilterChipDefaults.filterChipElevation(),
    border: BorderStroke? = FilterChipDefaults.filterChipBorder(enabled, selected),
    horizontalArrangement: Arrangement.Horizontal = FilterChipDefaults.horizontalArrangement(),
    contentPadding: PaddingValues = FilterChipDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
) {

    val preservedLabel = rememberMovableSlot(label)
    val preservedLeadingIcon = rememberMovableOptionalSlot(leadingIcon)
    val preservedTrailingIcon = rememberMovableOptionalSlot(trailingIcon)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val containerColor = if (selected) colors.selectedContainerColor else colors.containerColor
        val disabledContainerColor = if (selected) {
            colors.disabledSelectedContainerColor
        } else {
            colors.disabledContainerColor
        }
        val labelColor = when {
            !enabled -> colors.disabledLabelColor
            selected -> colors.selectedLabelColor
            else -> colors.labelColor
        }
        val leadingColor = when {
            !enabled -> colors.disabledLeadingIconColor
            selected -> colors.selectedLeadingIconColor
            else -> colors.leadingIconColor
        }
        val trailingColor = when {
            !enabled -> colors.disabledTrailingIconColor
            selected -> colors.selectedTrailingIconColor
            else -> colors.trailingIconColor
        }
        MiuixChip(
            onClick = onClick,
            label = preservedLabel,
            modifier = modifier,
            enabled = enabled,
            selected = selected,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            shape = shape,
            colors = MiuixButtonColors(
                color = containerColor,
                disabledColor = disabledContainerColor,
                contentColor = labelColor,
                disabledContentColor = labelColor,
            ),
            labelColor = labelColor,
            leadingColor = leadingColor,
            trailingColor = trailingColor,
            border = border,
            horizontalArrangement = horizontalArrangement,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            customElevation = elevation?.toChipElevations(),
            useNativeElevation = elevation == FilterChipDefaults.filterChipElevation(),
        )
    } else {
        MaterialFilterChip(
            selected = selected,
            onClick = onClick,
            label = preservedLabel,
            modifier = modifier,
            enabled = enabled,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            shape = shape,
            colors = colors,
            elevation = elevation,
            border = border,
            horizontalArrangement = horizontalArrangement,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
        )
    }
}

@Composable
private fun MiuixChip(
    onClick: () -> Unit,
    label: @Composable () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    selected: Boolean?,
    leadingIcon: @Composable (() -> Unit)?,
    trailingIcon: @Composable (() -> Unit)?,
    shape: Shape,
    colors: MiuixButtonColors,
    labelColor: Color,
    leadingColor: Color,
    trailingColor: Color,
    border: BorderStroke?,
    horizontalArrangement: Arrangement.Horizontal,
    contentPadding: PaddingValues,
    interactionSource: MutableInteractionSource?,
    customElevation: ChipElevations?,
    useNativeElevation: Boolean,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    if (shape != rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius) || !useNativeElevation) {
        val shadowElevation = rememberChipShadowElevation(enabled, source, customElevation)
        Surface(
            onClick = onClick,
            modifier = modifier
                .defaultMinSize(minHeight = 32.dp)
                .then(
                    if (selected == null) Modifier else Modifier.semantics {
                        this.selected = selected
                        role = Role.Checkbox
                    },
                ),
            enabled = enabled,
            shape = shape,
            color = if (enabled) colors.color else colors.disabledColor,
            contentColor = labelColor,
            shadowElevation = shadowElevation,
            border = border,
            interactionSource = source,
        ) {
            Row(
                modifier = Modifier.padding(contentPadding),
                horizontalArrangement = horizontalArrangement,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) ChipSlot(leadingColor, leadingIcon)
                ChipSlot(labelColor, label)
                if (trailingIcon != null) ChipSlot(trailingColor, trailingIcon)
            }
        }
        return
    }
    var chipModifier = modifier.clip(shape)
    if (border != null) {
        chipModifier = chipModifier.border(border, shape)
    }
    if (selected != null) {
        chipModifier = chipModifier.semantics {
            this.selected = selected
            role = Role.Checkbox
        }
    }
    MiuixButton(
        onClick = onClick,
        modifier = chipModifier,
        enabled = enabled,
        cornerRadius = MiuixButtonDefaults.CornerRadius,
        minWidth = 0.dp,
        minHeight = 32.dp,
        colors = colors,
        insideMargin = contentPadding,
        interactionSource = source,
    ) {
        Row(horizontalArrangement = horizontalArrangement, verticalAlignment = Alignment.CenterVertically) {
            if (leadingIcon != null) {
                ChipSlot(leadingColor, leadingIcon)
            }
            ChipSlot(labelColor, label)
            if (trailingIcon != null) {
                ChipSlot(trailingColor, trailingIcon)
            }
        }
    }
}

@Immutable
private data class ChipElevations(
    val normal: Dp,
    val pressed: Dp,
    val focused: Dp,
    val hovered: Dp,
    val dragged: Dp,
    val disabled: Dp,
)

private fun ChipElevation.toChipElevations() = ChipElevations(
    normal = elevation,
    pressed = pressedElevation,
    focused = focusedElevation,
    hovered = hoveredElevation,
    dragged = draggedElevation,
    disabled = disabledElevation,
)

private fun SelectableChipElevation.toChipElevations() = ChipElevations(
    normal = elevation,
    pressed = pressedElevation,
    focused = focusedElevation,
    hovered = hoveredElevation,
    dragged = draggedElevation,
    disabled = disabledElevation,
)

@Composable
private fun rememberChipShadowElevation(
    enabled: Boolean,
    source: MutableInteractionSource,
    elevation: ChipElevations?,
): Dp {
    val interactions = remember(source) { mutableStateListOf<Interaction>() }
    LaunchedEffect(source) {
        source.interactions.collect { interaction ->
            when (interaction) {
                is PressInteraction.Press -> interactions.add(interaction)
                is PressInteraction.Release -> interactions.remove(interaction.press)
                is PressInteraction.Cancel -> interactions.remove(interaction.press)
                is HoverInteraction.Enter -> interactions.add(interaction)
                is HoverInteraction.Exit -> interactions.remove(interaction.enter)
                is FocusInteraction.Focus -> interactions.add(interaction)
                is FocusInteraction.Unfocus -> interactions.remove(interaction.focus)
                is DragInteraction.Start -> interactions.add(interaction)
                is DragInteraction.Stop -> interactions.remove(interaction.start)
                is DragInteraction.Cancel -> interactions.remove(interaction.start)
            }
        }
    }
    val target = when {
        elevation == null -> 0.dp
        !enabled -> elevation.disabled
        interactions.lastOrNull() is PressInteraction.Press -> elevation.pressed
        interactions.lastOrNull() is HoverInteraction.Enter -> elevation.hovered
        interactions.lastOrNull() is FocusInteraction.Focus -> elevation.focused
        interactions.lastOrNull() is DragInteraction.Start -> elevation.dragged
        else -> elevation.normal
    }
    val animated by animateDpAsState(targetValue = target, label = "chipElevation")
    return animated
}

@Composable
private fun ChipSlot(
    color: Color,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
        LocalTextStyle provides MaterialTheme.typography.labelLarge,
        content = content,
    )
}
