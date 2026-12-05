package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.TextFieldDefaults as MaterialTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 为基础文本输入框提供标签、图标和辅助说明等装饰插槽。
 *
 * @param value 输入框当前的文本。
 * @param innerTextField 基础文本输入内容。
 * @param enabled 是否允许操作。
 * @param singleLine 是否限制为单行。
 * @param visualTransformation 输入文本的视觉转换。
 * @param interactionSource 用于观察输入框焦点的交互源。
 * @param isError 是否处于错误状态。
 * @param label 标签插槽。
 * @param placeholder 输入为空时的提示插槽。
 * @param leadingIcon 输入内容前方的图标插槽。
 * @param trailingIcon 输入内容后方的图标插槽。
 * @param prefix 输入内容前方的前缀插槽。
 * @param suffix 输入内容后方的后缀插槽。
 * @param supportingText 输入框下方的辅助内容插槽。
 * @param shape 输入框的形状。
 * @param colors 输入框各状态下的颜色。
 * @param contentPadding 输入内容的内边距。
 * @param container 自定义容器插槽；为空时使用当前风格的默认容器。
 */
@Composable
fun TextFieldDecorationBox(
    value: String,
    innerTextField: @Composable () -> Unit,
    enabled: Boolean,
    singleLine: Boolean,
    visualTransformation: VisualTransformation,
    interactionSource: InteractionSource,
    isError: Boolean = false,
    label: @Composable (() -> Unit)? = null,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    prefix: @Composable (() -> Unit)? = null,
    suffix: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    shape: Shape = TextFieldDefaults.shape,
    colors: TextFieldColors = TextFieldDefaults.colors(),
    contentPadding: PaddingValues = if (label == null) {
        TextFieldDefaults.contentPaddingWithoutLabel()
    } else {
        TextFieldDefaults.contentPaddingWithLabel()
    },
    container: @Composable (() -> Unit)? = null,
) {

    val preservedLabel = rememberMovableOptionalSlot(label)
    val preservedPlaceholder = rememberMovableOptionalSlot(placeholder)
    val preservedLeadingIcon = rememberMovableOptionalSlot(leadingIcon)
    val preservedTrailingIcon = rememberMovableOptionalSlot(trailingIcon)
    val preservedPrefix = rememberMovableOptionalSlot(prefix)
    val preservedSuffix = rememberMovableOptionalSlot(suffix)
    val preservedSupportingText = rememberMovableOptionalSlot(supportingText)
    val preservedContainer = rememberMovableOptionalSlot(container)
    if (LocalUiStyle.current == UiStyle.MATERIAL) {
        if (preservedContainer == null) {
            MaterialTextFieldDefaults.DecorationBox(
                value = value,
                innerTextField = innerTextField,
                enabled = enabled,
                singleLine = singleLine,
                visualTransformation = visualTransformation,
                interactionSource = interactionSource,
                isError = isError,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeadingIcon,
                trailingIcon = preservedTrailingIcon,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
                supportingText = preservedSupportingText,
                shape = shape,
                colors = colors,
                contentPadding = contentPadding,
            )
        } else {
            MaterialTextFieldDefaults.DecorationBox(
                value = value,
                innerTextField = innerTextField,
                enabled = enabled,
                singleLine = singleLine,
                visualTransformation = visualTransformation,
                interactionSource = interactionSource,
                isError = isError,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeadingIcon,
                trailingIcon = preservedTrailingIcon,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
                supportingText = preservedSupportingText,
                shape = shape,
                colors = colors,
                contentPadding = contentPadding,
                container = preservedContainer,
            )
        }
    } else {
        val focused by interactionSource.collectIsFocusedAsState()
        val isDefaultColors = colors == TextFieldDefaults.colors()
        val backgroundColor = when {
            isDefaultColors -> MiuixTheme.colorScheme.secondaryContainer
            !enabled -> colors.disabledContainerColor
            isError -> colors.errorContainerColor
            focused -> colors.focusedContainerColor
            else -> colors.unfocusedContainerColor
        }
        val indicatorColor = when {
            !enabled -> colors.disabledIndicatorColor
            isError -> colors.errorIndicatorColor
            focused -> colors.focusedIndicatorColor
            else -> colors.unfocusedIndicatorColor
        }
        val transformedValue = remember(value, visualTransformation) {
            visualTransformation.filter(AnnotatedString(value)).text.text
        }
        val body: @Composable () -> Unit = {
            MiuixTextFieldDecorationContent(
                hasText = transformedValue.isNotEmpty(),
                focused = focused,
                enabled = enabled,
                isError = isError,
                colors = colors,
                contentPadding = contentPadding,
                innerTextField = innerTextField,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeadingIcon,
                trailingIcon = preservedTrailingIcon,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
            )
        }
        Column {
            if (preservedContainer == null) {
                MiuixSurface(
                    shape = shape,
                    color = backgroundColor,
                    border = if ((focused || isError) && indicatorColor != Color.Transparent) {
                        BorderStroke(1.dp, indicatorColor)
                    } else {
                        null
                    },
                    content = body,
                )
            } else {
                Box {
                    Box(Modifier.matchParentSize(), propagateMinConstraints = true) {
                        preservedContainer()
                    }
                    body()
                }
            }
            if (preservedSupportingText != null) {
                val color = fieldColor(
                    enabled, isError, focused,
                    colors.disabledSupportingTextColor,
                    colors.errorSupportingTextColor,
                    colors.focusedSupportingTextColor,
                    colors.unfocusedSupportingTextColor,
                )
                FieldStyledSlot(color, MaterialTheme.typography.bodySmall, preservedSupportingText)
            }
        }
    }
}

@Composable
internal fun MiuixTextFieldDecorationContent(
    hasText: Boolean,
    focused: Boolean,
    enabled: Boolean,
    isError: Boolean,
    colors: TextFieldColors,
    contentPadding: PaddingValues,
    innerTextField: @Composable () -> Unit,
    label: @Composable (() -> Unit)?,
    placeholder: @Composable (() -> Unit)?,
    leadingIcon: @Composable (() -> Unit)?,
    trailingIcon: @Composable (() -> Unit)?,
    prefix: @Composable (() -> Unit)?,
    suffix: @Composable (() -> Unit)?,
    forceLabelMinimized: Boolean = false,
    expandedLabelAlignment: Alignment.Horizontal = Alignment.Start,
    minimizedLabelAlignment: Alignment.Horizontal = Alignment.Start,
) {
    val labelIsExpanded = label != null && !focused && !hasText && !forceLabelMinimized
    Row(
        modifier = Modifier.padding(contentPadding),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            FieldSlot(
                fieldColor(
                    enabled, isError, focused,
                    colors.disabledLeadingIconColor, colors.errorLeadingIconColor,
                    colors.focusedLeadingIconColor, colors.unfocusedLeadingIconColor,
                ),
                leadingIcon,
            )
        }
        if (prefix != null && !labelIsExpanded) {
            FieldSlot(
                fieldColor(
                    enabled, isError, focused,
                    colors.disabledPrefixColor, colors.errorPrefixColor,
                    colors.focusedPrefixColor, colors.unfocusedPrefixColor,
                ),
                prefix,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            if (label != null && !labelIsExpanded) {
                Box(Modifier.fillMaxWidth().wrapContentWidth(minimizedLabelAlignment)) {
                    FieldStyledSlot(
                        fieldColor(
                            enabled, isError, focused,
                            colors.disabledLabelColor, colors.errorLabelColor,
                            colors.focusedLabelColor, colors.unfocusedLabelColor,
                        ),
                        MaterialTheme.typography.bodySmall,
                        label,
                    )
                }
            }
            Box {
                if (labelIsExpanded) {
                    Box(Modifier.fillMaxWidth().wrapContentWidth(expandedLabelAlignment)) {
                        FieldStyledSlot(
                            fieldColor(
                                enabled, isError, focused,
                                colors.disabledLabelColor, colors.errorLabelColor,
                                colors.focusedLabelColor, colors.unfocusedLabelColor,
                            ),
                            MaterialTheme.typography.bodyLarge,
                            label,
                        )
                    }
                } else if (!hasText && placeholder != null) {
                    FieldStyledSlot(
                        fieldColor(
                            enabled, isError, focused,
                            colors.disabledPlaceholderColor, colors.errorPlaceholderColor,
                            colors.focusedPlaceholderColor, colors.unfocusedPlaceholderColor,
                        ),
                        MaterialTheme.typography.bodyLarge,
                        placeholder,
                    )
                }
                innerTextField()
            }
        }
        if (suffix != null && !labelIsExpanded) {
            FieldSlot(
                fieldColor(
                    enabled, isError, focused,
                    colors.disabledSuffixColor, colors.errorSuffixColor,
                    colors.focusedSuffixColor, colors.unfocusedSuffixColor,
                ),
                suffix,
            )
        }
        if (trailingIcon != null) {
            FieldSlot(
                fieldColor(
                    enabled, isError, focused,
                    colors.disabledTrailingIconColor, colors.errorTrailingIconColor,
                    colors.focusedTrailingIconColor, colors.unfocusedTrailingIconColor,
                ),
                trailingIcon,
            )
        }
    }
}

@Composable
private fun FieldSlot(color: Color, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
        content = content,
    )
}

@Composable
internal fun FieldStyledSlot(color: Color, textStyle: TextStyle, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
        LocalTextStyle provides LocalTextStyle.current.merge(textStyle),
        content = content,
    )
}

internal fun fieldColor(
    enabled: Boolean,
    isError: Boolean,
    focused: Boolean,
    disabledColor: Color,
    errorColor: Color,
    focusedColor: Color,
    unfocusedColor: Color,
): Color = when {
    !enabled -> disabledColor
    isError -> errorColor
    focused -> focusedColor
    else -> unfocusedColor
}
