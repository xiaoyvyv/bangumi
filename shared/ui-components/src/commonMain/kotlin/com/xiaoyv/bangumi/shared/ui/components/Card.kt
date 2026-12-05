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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Card as MaterialCard
import androidx.compose.material3.ElevatedCard as MaterialElevatedCard
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedCard as MaterialOutlinedCard
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Card as MiuixCard
import top.yukonga.miuix.kmp.basic.CardColors as MiuixCardColors
import top.yukonga.miuix.kmp.basic.CardDefaults as MiuixCardDefaults
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 卡片的颜色配置。
 */
typealias CardColors = androidx.compose.material3.CardColors

/**
 * 显示带阴影的卡片。
 *
 * @param modifier 应用于卡片的修饰符。
 * @param shape 卡片的形状。
 * @param colors 卡片在不同状态下使用的颜色。
 * @param elevation 卡片在不同状态下使用的阴影高度。
 * @param content 卡片内容。
 */
@Composable
fun ElevatedCard(
    modifier: Modifier = Modifier,
    shape: Shape = CardDefaults.elevatedShape,
    colors: CardColors = CardDefaults.elevatedCardColors(),
    elevation: CardElevation = CardDefaults.elevatedCardElevation(),
    content: @Composable ColumnScope.() -> Unit,
) {
    val preservedContent = rememberCardContent(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledCard(
            modifier = modifier,
            shape = shape,
            useDefaultShape = shape == CardDefaults.elevatedShape,
            colors = colors,
            elevation = elevation,
            useDefaultElevation = elevation == CardDefaults.elevatedCardElevation(),
            useDefaultColors = colors == CardDefaults.elevatedCardColors(),
            border = null,
            enabled = true,
            onClick = null,
            interactionSource = null,
            content = preservedContent,
        )
    } else {
        MaterialElevatedCard(
            modifier = modifier,
            shape = shape,
            colors = colors,
            elevation = elevation.materialElevation,
            content = preservedContent,
        )
    }
}

/**
 * 显示可点击的带阴影卡片。
 *
 * @param onClick 点击卡片时的回调。
 * @param modifier 应用于卡片的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 卡片的形状。
 * @param colors 卡片在不同状态下使用的颜色。
 * @param elevation 卡片在不同状态下使用的阴影高度。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 卡片内容。
 */
@Composable
fun ElevatedCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CardDefaults.elevatedShape,
    colors: CardColors = CardDefaults.elevatedCardColors(),
    elevation: CardElevation = CardDefaults.elevatedCardElevation(),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val preservedContent = rememberCardContent(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledCard(
            modifier = modifier,
            shape = shape,
            useDefaultShape = shape == CardDefaults.elevatedShape,
            colors = colors,
            elevation = elevation,
            useDefaultElevation = elevation == CardDefaults.elevatedCardElevation(),
            useDefaultColors = colors == CardDefaults.elevatedCardColors(),
            border = null,
            enabled = enabled,
            onClick = onClick,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialElevatedCard(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation.materialElevation,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的卡片。
 *
 * @param modifier 应用于卡片的修饰符。
 * @param shape 卡片的形状。
 * @param colors 卡片在不同状态下使用的颜色。
 * @param elevation 卡片在不同状态下使用的阴影高度。
 * @param border 卡片边框。
 * @param content 卡片内容。
 */
@Composable
fun Card(
    modifier: Modifier = Modifier,
    shape: Shape = CardDefaults.shape,
    colors: CardColors = CardDefaults.cardColors(),
    elevation: CardElevation = CardDefaults.cardElevation(),
    border: BorderStroke? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val preservedContent = rememberCardContent(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledCard(
            modifier = modifier,
            shape = shape,
            useDefaultShape = shape == CardDefaults.shape,
            colors = colors,
            elevation = elevation,
            useDefaultElevation = elevation == CardDefaults.cardElevation(),
            useDefaultColors = colors == CardDefaults.cardColors(),
            border = border,
            enabled = true,
            onClick = null,
            interactionSource = null,
            content = preservedContent,
        )
    } else {
        MaterialCard(
            modifier = modifier,
            shape = shape,
            colors = colors,
            elevation = elevation.materialElevation,
            border = border,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的卡片。
 *
 * @param onClick 点击卡片时的回调。
 * @param modifier 应用于卡片的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 卡片的形状。
 * @param colors 卡片在不同状态下使用的颜色。
 * @param elevation 卡片在不同状态下使用的阴影高度。
 * @param border 卡片边框。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 卡片内容。
 */
@Composable
fun Card(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CardDefaults.shape,
    colors: CardColors = CardDefaults.cardColors(),
    elevation: CardElevation = CardDefaults.cardElevation(),
    border: BorderStroke? = null,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val preservedContent = rememberCardContent(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledCard(
            modifier = modifier,
            shape = shape,
            useDefaultShape = shape == CardDefaults.shape,
            colors = colors,
            elevation = elevation,
            useDefaultElevation = elevation == CardDefaults.cardElevation(),
            useDefaultColors = colors == CardDefaults.cardColors(),
            border = border,
            enabled = enabled,
            onClick = onClick,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialCard(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation.materialElevation,
            border = border,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的卡片。
 *
 * @param modifier 应用于卡片的修饰符。
 * @param shape 卡片的形状。
 * @param colors 卡片在不同状态下使用的颜色。
 * @param elevation 卡片在不同状态下使用的阴影高度。
 * @param border 卡片边框。
 * @param content 卡片内容。
 */
@Composable
fun OutlinedCard(
    modifier: Modifier = Modifier,
    shape: Shape = CardDefaults.outlinedShape,
    colors: CardColors = CardDefaults.outlinedCardColors(),
    elevation: CardElevation = CardDefaults.outlinedCardElevation(),
    border: BorderStroke = CardDefaults.outlinedCardBorder(),
    content: @Composable ColumnScope.() -> Unit,
) {
    val preservedContent = rememberCardContent(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledCard(
            modifier = modifier,
            shape = shape,
            useDefaultShape = shape == CardDefaults.outlinedShape,
            colors = colors,
            elevation = elevation,
            useDefaultElevation = elevation == CardDefaults.outlinedCardElevation(),
            useDefaultColors = colors == CardDefaults.outlinedCardColors(),
            border = if (border == CardDefaults.outlinedCardBorder()) {
                BorderStroke(1.dp, MiuixTheme.colorScheme.outline)
            } else {
                border
            },
            enabled = true,
            onClick = null,
            interactionSource = null,
            content = preservedContent,
        )
    } else {
        MaterialOutlinedCard(
            modifier = modifier,
            shape = shape,
            colors = colors,
            elevation = elevation.materialElevation,
            border = border,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的卡片。
 *
 * @param onClick 点击卡片时的回调。
 * @param modifier 应用于卡片的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 卡片的形状。
 * @param colors 卡片在不同状态下使用的颜色。
 * @param elevation 卡片在不同状态下使用的阴影高度。
 * @param border 卡片边框。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 卡片内容。
 */
@Composable
fun OutlinedCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = CardDefaults.outlinedShape,
    colors: CardColors = CardDefaults.outlinedCardColors(),
    elevation: CardElevation = CardDefaults.outlinedCardElevation(),
    border: BorderStroke = CardDefaults.outlinedCardBorder(enabled),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val preservedContent = rememberCardContent(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixStyledCard(
            modifier = modifier,
            shape = shape,
            useDefaultShape = shape == CardDefaults.outlinedShape,
            colors = colors,
            elevation = elevation,
            useDefaultElevation = elevation == CardDefaults.outlinedCardElevation(),
            useDefaultColors = colors == CardDefaults.outlinedCardColors(),
            border = if (enabled && border == CardDefaults.outlinedCardBorder(enabled)) {
                BorderStroke(1.dp, MiuixTheme.colorScheme.outline)
            } else {
                border
            },
            enabled = enabled,
            onClick = onClick,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialOutlinedCard(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation.materialElevation,
            border = border,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}



@Composable
private fun rememberCardContent(
    content: @Composable ColumnScope.() -> Unit,
): @Composable ColumnScope.() -> Unit {
    val currentContent by rememberUpdatedState(content)
    val movableContent = remember {
        movableContentOf<ColumnScope> { scope -> currentContent(scope) }
    }
    return { movableContent(this) }
}

@Composable
private fun MiuixStyledCard(
    modifier: Modifier,
    shape: Shape,
    useDefaultShape: Boolean,
    colors: CardColors,
    elevation: CardElevation,
    useDefaultElevation: Boolean,
    useDefaultColors: Boolean,
    border: BorderStroke?,
    enabled: Boolean,
    onClick: (() -> Unit)?,
    interactionSource: MutableInteractionSource?,
    content: @Composable ColumnScope.() -> Unit,
) {
    val defaultColors = MiuixCardDefaults.defaultColors()
    val containerColor = when {
        !enabled -> colors.disabledContainerColor
        useDefaultColors -> defaultColors.color
        else -> colors.containerColor
    }
    val contentColor = when {
        !enabled -> colors.disabledContentColor
        useDefaultColors -> defaultColors.contentColor
        else -> colors.contentColor
    }
    val miuixShape = shape
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val shadowElevation by elevation.miuixShadowElevation(enabled, source, onClick != null)
    if (useDefaultShape && enabled && interactionSource == null && useDefaultElevation) {
        val cardModifier = if (border == null) modifier else modifier.border(border, miuixShape)
        val cardColors = MiuixCardColors(color = containerColor, contentColor = contentColor)
        if (onClick == null) {
            MiuixCard(modifier = cardModifier, colors = cardColors) {
                CompositionLocalProvider(LocalContentColor provides LocalMiuixContentColor.current) {
                    content()
                }
            }
        } else {
            MiuixCard(modifier = cardModifier, colors = cardColors, onClick = onClick) {
                CompositionLocalProvider(LocalContentColor provides LocalMiuixContentColor.current) {
                    content()
                }
            }
        }
    } else {
        val cardContent: @Composable () -> Unit = {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Column(content = content)
            }
        }
        if (onClick == null) {
            MiuixSurface(
                modifier = modifier,
                shape = miuixShape,
                color = containerColor,
                contentColor = contentColor,
                border = border,
                shadowElevation = shadowElevation,
                content = cardContent,
            )
        } else {
            MiuixSurface(
                onClick = onClick,
                modifier = modifier,
                enabled = enabled,
                shape = miuixShape,
                color = containerColor,
                contentColor = contentColor,
                border = border,
                shadowElevation = shadowElevation,
                interactionSource = source,
                content = cardContent,
            )
        }
    }
}


@Composable
internal fun CardElevation.miuixShadowElevation(
    enabled: Boolean,
    interactionSource: MutableInteractionSource,
    observeInteractions: Boolean,
): State<androidx.compose.ui.unit.Dp> {
    val interactions = remember(interactionSource) { mutableStateListOf<Interaction>() }
    LaunchedEffect(interactionSource, observeInteractions) {
        if (!observeInteractions) return@LaunchedEffect
        interactionSource.interactions.collect { interaction ->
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
    val target = if (!enabled) {
        disabledElevation
    } else {
        when (interactions.lastOrNull()) {
            is PressInteraction.Press -> pressedElevation
            is HoverInteraction.Enter -> hoveredElevation
            is FocusInteraction.Focus -> focusedElevation
            is DragInteraction.Start -> draggedElevation
            else -> defaultElevation
        }
    }
    return animateDpAsState(targetValue = target, label = "cardElevation")
}
