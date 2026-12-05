package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.material3.ListItem as MaterialListItem
import androidx.compose.material3.SegmentedListItem as MaterialSegmentedListItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Interpolatable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.BasicComponent
import top.yukonga.miuix.kmp.basic.BasicComponentDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

/**
 * 列表项的颜色配置。
 */
typealias ListItemColors = androidx.compose.material3.ListItemColors

/**
 * 列表项的形状配置。
 */
typealias ListItemShapes = androidx.compose.material3.ListItemShapes

/**
 * 列表项的阴影配置。
 */
typealias ListItemElevation = androidx.compose.material3.ListItemElevation

/**
 * 显示具有标题及可选内容插槽的列表项。
 *
 * @param headlineContent 列表项的主要内容。
 * @param modifier 应用于列表项的修饰符。
 * @param overlineContent 显示在主要内容上方的内容。
 * @param supportingContent 显示在主要内容下方的内容。
 * @param leadingContent 显示在内容前方的内容。
 * @param trailingContent 显示在内容后方的内容。
 * @param colors 列表项的颜色。
 * @param tonalElevation 列表项的色调高度。
 * @param shadowElevation 列表项的阴影高度。
 */
@Composable
fun ListItem(
    headlineContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    overlineContent: @Composable (() -> Unit)? = null,
    supportingContent: @Composable (() -> Unit)? = null,
    leadingContent: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null,
    colors: ListItemColors = ListItemDefaults.colors(),
    tonalElevation: Dp = ListItemDefaults.Elevation,
    shadowElevation: Dp = ListItemDefaults.Elevation,
) {

    val preservedLeadingContent = rememberMovableOptionalSlot(leadingContent)
    val preservedTrailingContent = rememberMovableOptionalSlot(trailingContent)
    val preservedOverlineContent = rememberMovableOptionalSlot(overlineContent)
    val preservedSupportingContent = rememberMovableOptionalSlot(supportingContent)
    val preservedHeadlineContent = rememberMovableSlot(headlineContent)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        if (tonalElevation == ListItemDefaults.Elevation && shadowElevation == ListItemDefaults.Elevation) {
            MiuixListItem(
                modifier = modifier.listItemBackground(colors.containerColor),
                enabled = true,
                colors = colors,
                leadingContent = preservedLeadingContent,
                trailingContent = preservedTrailingContent,
                overlineContent = preservedOverlineContent,
                supportingContent = preservedSupportingContent,
                content = preservedHeadlineContent,
            )
        } else {
            Surface(
                modifier = modifier,
                color = if (colors.containerColor.isSpecified) colors.containerColor else Color.Transparent,
                contentColor = colors.contentColor,
                tonalElevation = tonalElevation,
                shadowElevation = shadowElevation,
            ) {
                MiuixListItem(
                    modifier = Modifier,
                    enabled = true,
                    colors = colors,
                    leadingContent = preservedLeadingContent,
                    trailingContent = preservedTrailingContent,
                    overlineContent = preservedOverlineContent,
                    supportingContent = preservedSupportingContent,
                    content = preservedHeadlineContent,
                )
            }
        }
    } else {
        MaterialListItem(
            headlineContent = preservedHeadlineContent,
            modifier = modifier,
            overlineContent = preservedOverlineContent,
            supportingContent = preservedSupportingContent,
            leadingContent = preservedLeadingContent,
            trailingContent = preservedTrailingContent,
            colors = colors,
            tonalElevation = tonalElevation,
            shadowElevation = shadowElevation,
        )
    }
}

/**
 * 显示可点击的分组列表项。
 *
 * @param onClick 点击列表项时的回调。
 * @param shapes 列表项在不同交互状态下使用的形状。
 * @param modifier 应用于列表项的修饰符。
 * @param enabled 是否允许操作。
 * @param leadingContent 显示在内容前方的内容。
 * @param trailingContent 显示在内容后方的内容。
 * @param overlineContent 显示在主要内容上方的内容。
 * @param supportingContent 显示在主要内容下方的内容。
 * @param verticalAlignment 列表项内容的垂直对齐方式。
 * @param onLongClick 长按列表项时的回调。
 * @param onLongClickLabel 供无障碍服务使用的长按操作描述。
 * @param colors 列表项的颜色。
 * @param elevation 列表项的阴影配置。
 * @param contentPadding 列表项内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 列表项的主要内容。
 */
@Composable
fun SegmentedListItem(
    onClick: () -> Unit,
    shapes: ListItemShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    leadingContent: @Composable (() -> Unit)? = null,
    trailingContent: @Composable (() -> Unit)? = null,
    overlineContent: @Composable (() -> Unit)? = null,
    supportingContent: @Composable (() -> Unit)? = null,
    verticalAlignment: Alignment.Vertical = ListItemDefaults.verticalAlignment(),
    onLongClick: (() -> Unit)? = null,
    onLongClickLabel: String? = null,
    colors: ListItemColors = ListItemDefaults.segmentedColors(),
    elevation: ListItemElevation = ListItemDefaults.elevation(),
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {

    val preservedLeadingContent = rememberMovableOptionalSlot(leadingContent)
    val preservedTrailingContent = rememberMovableOptionalSlot(trailingContent)
    val preservedOverlineContent = rememberMovableOptionalSlot(overlineContent)
    val preservedSupportingContent = rememberMovableOptionalSlot(supportingContent)
    val preservedContent = rememberMovableSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val source = interactionSource ?: remember { MutableInteractionSource() }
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
        val activeInteraction = if (enabled) interactions.lastOrNull() else null
        val targetShape = when (activeInteraction) {
            is PressInteraction.Press -> shapes.pressedShape
            is HoverInteraction.Enter -> shapes.hoveredShape
            is FocusInteraction.Focus -> shapes.focusedShape
            is DragInteraction.Start -> shapes.draggedShape
            else -> shapes.shape
        }
        var lastInteractionShape by remember(shapes) { mutableStateOf(shapes.shape) }
        if (activeInteraction != null) {
            SideEffect { lastInteractionShape = targetShape }
        }
        val animatedTargetShape = if (activeInteraction == null) lastInteractionShape else targetShape
        val shapeFraction by animateFloatAsState(
            targetValue = if (activeInteraction == null) 0f else 1f,
            animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
            label = "listItemShape",
        )
        val shape = if (shapes.shape is CornerBasedShape && animatedTargetShape is CornerBasedShape) {
            Interpolatable.lerp(shapes.shape, animatedTargetShape, shapeFraction) as Shape
        } else {
            targetShape
        }
        val shadowElevation by animateDpAsState(
            targetValue = if (activeInteraction is DragInteraction.Start) {
                elevation.draggedElevation
            } else {
                elevation.elevation
            },
            label = "listItemElevation",
        )
        val displayedColors = if (activeInteraction is DragInteraction.Start) {
            colors.copy(
                containerColor = colors.draggedContainerColor,
                contentColor = colors.draggedContentColor,
                leadingContentColor = colors.draggedLeadingContentColor,
                trailingContentColor = colors.draggedTrailingContentColor,
                overlineContentColor = colors.draggedOverlineContentColor,
                supportingContentColor = colors.draggedSupportingContentColor,
            )
        } else {
            colors
        }
        val containerColor = if (enabled) displayedColors.containerColor else displayedColors.disabledContainerColor
        Surface(
            modifier = modifier.combinedClickable(
                interactionSource = source,
                indication = LocalIndication.current,
                enabled = enabled,
                onClick = onClick,
                onLongClick = onLongClick,
                onLongClickLabel = onLongClickLabel,
            ),
            shape = shape,
            color = if (containerColor.isSpecified) containerColor else Color.Transparent,
            contentColor = if (enabled) displayedColors.contentColor else displayedColors.disabledContentColor,
            shadowElevation = shadowElevation,
        ) {
            if (verticalAlignment == ListItemDefaults.verticalAlignment()) {
                MiuixListItem(
                    modifier = Modifier,
                    enabled = enabled,
                    colors = displayedColors,
                    leadingContent = preservedLeadingContent,
                    trailingContent = preservedTrailingContent,
                    overlineContent = preservedOverlineContent,
                    supportingContent = preservedSupportingContent,
                    contentPadding = contentPadding,
                    content = preservedContent,
                )
            } else {
                MiuixAlignedListItem(
                    enabled = enabled,
                    colors = displayedColors,
                    leadingContent = preservedLeadingContent,
                    trailingContent = preservedTrailingContent,
                    overlineContent = preservedOverlineContent,
                    supportingContent = preservedSupportingContent,
                    verticalAlignment = verticalAlignment,
                    contentPadding = contentPadding,
                    content = preservedContent,
                )
            }
        }
    } else {
        MaterialSegmentedListItem(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            leadingContent = preservedLeadingContent,
            trailingContent = preservedTrailingContent,
            overlineContent = preservedOverlineContent,
            supportingContent = preservedSupportingContent,
            verticalAlignment = verticalAlignment,
            onLongClick = onLongClick,
            onLongClickLabel = onLongClickLabel,
            colors = colors,
            elevation = elevation,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

@Composable
private fun MiuixListItem(
    modifier: Modifier,
    enabled: Boolean,
    colors: ListItemColors,
    leadingContent: @Composable (() -> Unit)?,
    trailingContent: @Composable (() -> Unit)?,
    overlineContent: @Composable (() -> Unit)?,
    supportingContent: @Composable (() -> Unit)?,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = ListItemDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable () -> Unit,
) {
    BasicComponent(
        modifier = modifier,
        startAction = leadingContent?.let {
            {
                ListItemSlot(
                    color = if (enabled) colors.leadingContentColor else colors.disabledLeadingContentColor,
                    style = MaterialTheme.typography.titleMedium,
                    content = it,
                )
            }
        },
        endActions = trailingContent?.let {
            {
                ListItemSlot(
                    color = if (enabled) colors.trailingContentColor else colors.disabledTrailingContentColor,
                    style = MaterialTheme.typography.labelSmall,
                    content = it,
                )
            }
        },
        insideMargin = if (contentPadding == ListItemDefaults.ContentPadding) {
            BasicComponentDefaults.InsideMargin
        } else {
            contentPadding
        },
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
    ) {
        if (overlineContent != null) {
            ListItemSlot(
                color = if (enabled) colors.overlineContentColor else colors.disabledOverlineContentColor,
                style = MaterialTheme.typography.labelSmall,
                content = overlineContent,
            )
        }
        ListItemSlot(
            color = if (enabled) colors.contentColor else colors.disabledContentColor,
            style = MaterialTheme.typography.bodyLarge,
            content = content,
        )
        if (supportingContent != null) {
            ListItemSlot(
                color = if (enabled) colors.supportingContentColor else colors.disabledSupportingContentColor,
                style = MaterialTheme.typography.bodyMedium,
                content = supportingContent,
            )
        }
    }
}

@Composable
private fun MiuixAlignedListItem(
    enabled: Boolean,
    colors: ListItemColors,
    leadingContent: @Composable (() -> Unit)?,
    trailingContent: @Composable (() -> Unit)?,
    overlineContent: @Composable (() -> Unit)?,
    supportingContent: @Composable (() -> Unit)?,
    verticalAlignment: Alignment.Vertical,
    contentPadding: PaddingValues,
    content: @Composable () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 56.dp)
            .padding(
                if (contentPadding == ListItemDefaults.ContentPadding) {
                    BasicComponentDefaults.InsideMargin
                } else {
                    contentPadding
                },
            ),
        verticalAlignment = verticalAlignment,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (leadingContent != null) {
            Box {
                ListItemSlot(
                    color = if (enabled) colors.leadingContentColor else colors.disabledLeadingContentColor,
                    style = MaterialTheme.typography.titleMedium,
                    content = leadingContent,
                )
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            if (overlineContent != null) {
                ListItemSlot(
                    color = if (enabled) colors.overlineContentColor else colors.disabledOverlineContentColor,
                    style = MaterialTheme.typography.labelSmall,
                    content = overlineContent,
                )
            }
            ListItemSlot(
                color = if (enabled) colors.contentColor else colors.disabledContentColor,
                style = MaterialTheme.typography.bodyLarge,
                content = content,
            )
            if (supportingContent != null) {
                ListItemSlot(
                    color = if (enabled) colors.supportingContentColor else colors.disabledSupportingContentColor,
                    style = MaterialTheme.typography.bodyMedium,
                    content = supportingContent,
                )
            }
        }
        if (trailingContent != null) {
            Box {
                ListItemSlot(
                    color = if (enabled) colors.trailingContentColor else colors.disabledTrailingContentColor,
                    style = MaterialTheme.typography.labelSmall,
                    content = trailingContent,
                )
            }
        }
    }
}

@Composable
private fun ListItemSlot(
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

private fun Modifier.listItemBackground(color: Color): Modifier = if (color.isSpecified) {
    background(color)
} else {
    this
}
