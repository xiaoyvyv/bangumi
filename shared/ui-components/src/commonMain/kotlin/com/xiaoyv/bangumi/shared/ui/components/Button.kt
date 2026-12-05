package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.material3.Button as MaterialButton
import androidx.compose.material3.FilledTonalButton as MaterialFilledTonalButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedButton as MaterialOutlinedButton
import androidx.compose.material3.TextButton as MaterialTextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Interpolatable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Button as MiuixButton
import top.yukonga.miuix.kmp.basic.ButtonColors as MiuixButtonColors
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 显示包含自定义内容的操作按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 按钮的形状。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun Button(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.shape,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.buttonColors()) {
            MiuixButtonDefaults.buttonColorsPrimary()
        } else {
            colors.toMiuixColors()
        }
        MiuixStyledButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            useDefaultShape = shape == ButtonDefaults.shape,
            colors = miuixColors,
            elevation = elevation,
            border = border,
            contentPadding = if (contentPadding == ButtonDefaults.ContentPadding) {
                MiuixButtonDefaults.InsideMargin
            } else {
                contentPadding
            },
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的操作按钮。
 *
 * 默认形状与按下形状均为圆角形状时，会按交互状态平滑变化。
 *
 * @param onClick 点击按钮时的回调。
 * @param shapes 按钮在不同交互状态下使用的形状。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun Button(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    elevation: ButtonElevation? = ButtonDefaults.buttonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.contentPaddingFor(ButtonDefaults.MinHeight),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.buttonColors()) {
            MiuixButtonDefaults.buttonColorsPrimary()
        } else {
            colors.toMiuixColors()
        }
        MiuixDynamicButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = miuixColors,
            elevation = elevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的操作按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 按钮的形状。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun TextButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.textShape,
    colors: ButtonColors = ButtonDefaults.textButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.TextButtonContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.textButtonColors()) {
            MiuixButtonColors(
                color = Color.Transparent,
                disabledColor = Color.Transparent,
                contentColor = MiuixTheme.colorScheme.primary,
                disabledContentColor = MiuixTheme.colorScheme.disabledPrimary,
            )
        } else {
            colors.toMiuixColors()
        }
        MiuixStyledButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            useDefaultShape = shape == ButtonDefaults.textShape,
            colors = miuixColors,
            elevation = elevation,
            border = border,
            contentPadding = if (contentPadding == ButtonDefaults.TextButtonContentPadding) {
                MiuixButtonDefaults.InsideMargin
            } else {
                contentPadding
            },
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialTextButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的操作按钮。
 *
 * 默认形状与按下形状均为圆角形状时，会按交互状态平滑变化。
 *
 * @param onClick 点击按钮时的回调。
 * @param shapes 按钮在不同交互状态下使用的形状。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun TextButton(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.textButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.contentPaddingFor(ButtonDefaults.MinHeight),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.textButtonColors()) {
            MiuixButtonColors(
                color = Color.Transparent,
                disabledColor = Color.Transparent,
                contentColor = MiuixTheme.colorScheme.primary,
                disabledContentColor = MiuixTheme.colorScheme.disabledPrimary,
            )
        } else {
            colors.toMiuixColors()
        }
        MiuixDynamicButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = miuixColors,
            elevation = elevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialTextButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的操作按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 按钮的形状。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun OutlinedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.outlinedShape,
    colors: ButtonColors = ButtonDefaults.outlinedButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = ButtonDefaults.outlinedButtonBorder(enabled),
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.outlinedButtonColors()) {
            MiuixButtonColors(
                color = Color.Transparent,
                disabledColor = Color.Transparent,
                contentColor = MiuixTheme.colorScheme.primary,
                disabledContentColor = MiuixTheme.colorScheme.disabledPrimary,
            )
        } else {
            colors.toMiuixColors()
        }
        val miuixBorder = if (border == ButtonDefaults.outlinedButtonBorder(enabled)) {
            BorderStroke(
                width = 1.dp,
                color = if (enabled) {
                    MiuixTheme.colorScheme.primary
                } else {
                    MiuixTheme.colorScheme.disabledPrimary
                },
            )
        } else {
            border
        }
        MiuixStyledButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            useDefaultShape = shape == ButtonDefaults.outlinedShape,
            colors = miuixColors,
            elevation = elevation,
            border = miuixBorder,
            contentPadding = if (contentPadding == ButtonDefaults.ContentPadding) {
                MiuixButtonDefaults.InsideMargin
            } else {
                contentPadding
            },
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialOutlinedButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

@Composable
private fun MiuixDynamicButton(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier,
    enabled: Boolean,
    colors: MiuixButtonColors,
    elevation: ButtonElevation?,
    border: BorderStroke?,
    contentPadding: PaddingValues,
    interactionSource: MutableInteractionSource?,
    content: @Composable RowScope.() -> Unit,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val progress by animateFloatAsState(
        targetValue = if (pressed) 1f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
        label = "buttonShape",
    )
    val shape = if (shapes.shape is CornerBasedShape && shapes.pressedShape is CornerBasedShape) {
        Interpolatable.lerp(shapes.shape, shapes.pressedShape, progress) as Shape
    } else if (pressed) {
        shapes.pressedShape
    } else {
        shapes.shape
    }
    MiuixStyledButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = shape,
        useDefaultShape = false,
        colors = colors,
        elevation = elevation,
        border = border,
        contentPadding = contentPadding,
        interactionSource = source,
        content = content,
    )
}

@Composable
private fun MiuixStyledButton(
    onClick: () -> Unit,
    modifier: Modifier,
    enabled: Boolean,
    shape: Shape,
    useDefaultShape: Boolean,
    colors: MiuixButtonColors,
    elevation: ButtonElevation?,
    border: BorderStroke?,
    contentPadding: PaddingValues,
    interactionSource: MutableInteractionSource?,
    content: @Composable RowScope.() -> Unit,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val shadowElevation = if (elevation == null) {
        0.dp
    } else {
        elevation.miuixShadowElevation(enabled, source).value
    }
    if (useDefaultShape) {
        val buttonModifier = if (shadowElevation > 0.dp) {
            modifier.shadow(shadowElevation, shape)
        } else {
            modifier
        }
        MiuixButton(
            onClick = onClick,
            modifier = buttonModifier.miuixButtonBorder(border, shape),
            enabled = enabled,
            colors = colors,
            insideMargin = contentPadding,
            interactionSource = source,
        ) {
            CompositionLocalProvider(LocalContentColor provides LocalMiuixContentColor.current) {
                content()
            }
        }
    } else {
        val containerColor = if (enabled) colors.color else colors.disabledColor
        val contentColor = if (enabled) colors.contentColor else colors.disabledContentColor
        MiuixSurface(
            onClick = onClick,
            modifier = modifier.semantics { role = Role.Button },
            enabled = enabled,
            shape = shape,
            color = containerColor,
            contentColor = contentColor,
            border = border,
            shadowElevation = shadowElevation,
            interactionSource = source,
        ) {
            CompositionLocalProvider(LocalContentColor provides contentColor) {
                Row(
                    modifier = Modifier
                        .defaultMinSize(
                            minWidth = MiuixButtonDefaults.MinWidth,
                            minHeight = MiuixButtonDefaults.MinHeight,
                        )
                        .padding(contentPadding),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    content = content,
                )
            }
        }
    }
}

private fun ButtonColors.toMiuixColors(): MiuixButtonColors = MiuixButtonColors(
    color = containerColor,
    disabledColor = disabledContainerColor,
    contentColor = contentColor,
    disabledContentColor = disabledContentColor,
)

private fun Modifier.miuixButtonBorder(border: BorderStroke?, shape: Shape): Modifier = if (border == null) {
    this
} else {
    border(border, shape)
}

/**
 * 显示填充色调按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param shape 按钮的形状。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun FilledTonalButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = ButtonDefaults.filledTonalShape,
    colors: ButtonColors = ButtonDefaults.filledTonalButtonColors(),
    elevation: ButtonElevation? = ButtonDefaults.filledTonalButtonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.filledTonalButtonColors()) {
            MiuixButtonDefaults.buttonColors()
        } else {
            colors.toMiuixColors()
        }
        MiuixStyledButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            useDefaultShape = shape == ButtonDefaults.filledTonalShape,
            colors = miuixColors,
            elevation = elevation,
            border = border,
            contentPadding = if (contentPadding == ButtonDefaults.ContentPadding) {
                MiuixButtonDefaults.InsideMargin
            } else {
                contentPadding
            },
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialFilledTonalButton(
            onClick = onClick,
            modifier = modifier,
            enabled = enabled,
            shape = shape,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示可根据交互状态改变形状的填充色调按钮。
 *
 * @param onClick 点击按钮时的回调。
 * @param shapes 按钮在不同交互状态下使用的形状。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun FilledTonalButton(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.filledTonalButtonColors(),
    elevation: ButtonElevation? = ButtonDefaults.filledTonalButtonElevation(),
    border: BorderStroke? = null,
    contentPadding: PaddingValues = ButtonDefaults.contentPaddingFor(ButtonDefaults.MinHeight),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.filledTonalButtonColors()) {
            MiuixButtonDefaults.buttonColors()
        } else {
            colors.toMiuixColors()
        }
        MiuixDynamicButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = miuixColors,
            elevation = elevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialFilledTonalButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}

/**
 * 显示包含自定义内容的操作按钮。
 *
 * 默认形状与按下形状均为圆角形状时，会按交互状态平滑变化。
 *
 * @param onClick 点击按钮时的回调。
 * @param shapes 按钮在不同交互状态下使用的形状。
 * @param modifier 应用于按钮的修饰符。
 * @param enabled 是否允许操作。
 * @param colors 按钮在不同状态下使用的颜色。
 * @param elevation 按钮在不同交互状态下使用的阴影高度。
 * @param border 按钮边框。
 * @param contentPadding 按钮内容的内边距。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param content 按钮内容。
 */
@Composable
fun OutlinedButton(
    onClick: () -> Unit,
    shapes: ButtonShapes,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.outlinedButtonColors(),
    elevation: ButtonElevation? = null,
    border: BorderStroke? = ButtonDefaults.outlinedButtonBorder(enabled),
    contentPadding: PaddingValues = ButtonDefaults.contentPaddingFor(ButtonDefaults.MinHeight),
    interactionSource: MutableInteractionSource? = null,
    content: @Composable RowScope.() -> Unit,
) {
    val preservedContent = rememberMovableRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val miuixColors = if (colors == ButtonDefaults.outlinedButtonColors()) {
            MiuixButtonColors(
                color = Color.Transparent,
                disabledColor = Color.Transparent,
                contentColor = MiuixTheme.colorScheme.primary,
                disabledContentColor = MiuixTheme.colorScheme.disabledPrimary,
            )
        } else {
            colors.toMiuixColors()
        }
        val miuixBorder = if (border == ButtonDefaults.outlinedButtonBorder(enabled)) {
            BorderStroke(
                width = 1.dp,
                color = if (enabled) MiuixTheme.colorScheme.primary else MiuixTheme.colorScheme.disabledPrimary,
            )
        } else {
            border
        }
        MiuixDynamicButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = miuixColors,
            elevation = elevation,
            border = miuixBorder,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    } else {
        MaterialOutlinedButton(
            onClick = onClick,
            shapes = shapes,
            modifier = modifier,
            enabled = enabled,
            colors = colors,
            elevation = elevation?.materialElevation,
            border = border,
            contentPadding = contentPadding,
            interactionSource = interactionSource,
            content = preservedContent,
        )
    }
}



@Composable
internal fun ButtonElevation.miuixShadowElevation(
    enabled: Boolean,
    interactionSource: MutableInteractionSource,
): State<Dp> {
    val interactions = remember(interactionSource) { mutableStateListOf<Interaction>() }
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            when (interaction) {
                is PressInteraction.Press -> interactions.add(interaction)
                is PressInteraction.Release -> interactions.remove(interaction.press)
                is PressInteraction.Cancel -> interactions.remove(interaction.press)
                is HoverInteraction.Enter -> interactions.add(interaction)
                is HoverInteraction.Exit -> interactions.remove(interaction.enter)
                is FocusInteraction.Focus -> interactions.add(interaction)
                is FocusInteraction.Unfocus -> interactions.remove(interaction.focus)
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
            else -> defaultElevation
        }
    }
    return animateDpAsState(targetValue = target, label = "buttonElevation")
}
