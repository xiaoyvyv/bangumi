@file:Suppress("DEPRECATION")

package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.material3.OutlinedTextField as MaterialOutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.TextField as MiuixTextField
import top.yukonga.miuix.kmp.basic.TextFieldColors as MiuixTextFieldColors
import top.yukonga.miuix.kmp.basic.TextFieldDefaults as MiuixTextFieldDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 输入框的颜色配置。
 */
typealias TextFieldColors = androidx.compose.material3.TextFieldColors

/**
 * Miuix 输入框错误状态的本地化无障碍提示。
 *
 * 应用主题应提供适合当前语言的文案。输入框需要提供更具体的错误语义时，调用方可以在该输入框
 * 的作用域内将此值设为空，以避免同时出现默认提示和自定义提示。
 */
val LocalTextFieldErrorMessage = staticCompositionLocalOf<String?> { null }

/**
 * 显示带标签、提示和图标插槽的描边输入框。
 *
 * @param value 输入框当前的值。
 * @param onValueChange 输入内容变化时的回调。
 * @param modifier 应用于输入框的修饰符。
 * @param enabled 是否允许操作。
 * @param readOnly 是否为只读状态。
 * @param textStyle 输入文字的样式。
 * @param label 输入框标签。
 * @param placeholder 输入为空时显示的提示内容。
 * @param leadingIcon 输入内容前方的图标。
 * @param trailingIcon 输入内容后方的图标。
 * @param prefix 输入内容前方的前缀。
 * @param suffix 输入内容后方的后缀。
 * @param supportingText 输入框下方的辅助内容。
 * @param isError 是否处于错误状态。
 * @param visualTransformation 输入文字的视觉转换。
 * @param keyboardOptions 软件键盘的配置。
 * @param keyboardActions 键盘操作的回调。
 * @param singleLine 是否限制为单行。
 * @param maxLines 最大显示行数。
 * @param minLines 最小显示行数。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param shape 输入框的形状。
 * @param colors 输入框不同状态下使用的颜色。
 */
@Composable
fun OutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = LocalTextStyle.current,
    label: @Composable (() -> Unit)? = null,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    prefix: @Composable (() -> Unit)? = null,
    suffix: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    interactionSource: MutableInteractionSource? = null,
    shape: androidx.compose.ui.graphics.Shape = OutlinedTextFieldDefaults.shape,
    colors: TextFieldColors = OutlinedTextFieldDefaults.colors(),
) {
    var internalValue by remember { mutableStateOf(TextFieldValue(text = value)) }
    val currentValue = internalValue.copy(text = value)
    SideEffect {
        if (currentValue.selection != internalValue.selection || currentValue.composition != internalValue.composition) {
            internalValue = currentValue
        }
    }
    var lastText by remember(value) { mutableStateOf(value) }

    OutlinedTextField(
        value = currentValue,
        onValueChange = { newValue ->
            internalValue = newValue
            val textChanged = lastText != newValue.text
            lastText = newValue.text
            if (textChanged) {
                onValueChange(newValue.text)
            }
        },
        modifier = modifier,
        enabled = enabled,
        readOnly = readOnly,
        textStyle = textStyle,
        label = label,
        placeholder = placeholder,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        prefix = prefix,
        suffix = suffix,
        supportingText = supportingText,
        isError = isError,
        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        singleLine = singleLine,
        maxLines = maxLines,
        minLines = minLines,
        interactionSource = interactionSource,
        shape = shape,
        colors = colors,
    )
}

/**
 * 显示带标签、提示和图标插槽的描边输入框。
 *
 * @param value 输入框当前的值。
 * @param onValueChange 输入内容变化时的回调。
 * @param modifier 应用于输入框的修饰符。
 * @param enabled 是否允许操作。
 * @param readOnly 是否为只读状态。
 * @param textStyle 输入文字的样式。
 * @param label 输入框标签。
 * @param placeholder 输入为空时显示的提示内容。
 * @param leadingIcon 输入内容前方的图标。
 * @param trailingIcon 输入内容后方的图标。
 * @param prefix 输入内容前方的前缀。
 * @param suffix 输入内容后方的后缀。
 * @param supportingText 输入框下方的辅助内容。
 * @param isError 是否处于错误状态。
 * @param visualTransformation 输入文字的视觉转换。
 * @param keyboardOptions 软件键盘的配置。
 * @param keyboardActions 键盘操作的回调。
 * @param singleLine 是否限制为单行。
 * @param maxLines 最大显示行数。
 * @param minLines 最小显示行数。
 * @param interactionSource 用于观察和控制交互状态的交互源。
 * @param shape 输入框的形状。
 * @param colors 输入框不同状态下使用的颜色。
 */
@Composable
fun OutlinedTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = LocalTextStyle.current,
    label: @Composable (() -> Unit)? = null,
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    prefix: @Composable (() -> Unit)? = null,
    suffix: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    interactionSource: MutableInteractionSource? = null,
    shape: androidx.compose.ui.graphics.Shape = OutlinedTextFieldDefaults.shape,
    colors: TextFieldColors = OutlinedTextFieldDefaults.colors(),
) {

    val preservedLabel = rememberMovableOptionalSlot(label)
    val preservedPlaceholder = rememberMovableOptionalSlot(placeholder)
    val preservedLeadingIcon = rememberMovableOptionalSlot(leadingIcon)
    val preservedTrailingIcon = rememberMovableOptionalSlot(trailingIcon)
    val preservedPrefix = rememberMovableOptionalSlot(prefix)
    val preservedSuffix = rememberMovableOptionalSlot(suffix)
    val preservedSupportingText = rememberMovableOptionalSlot(supportingText)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixOutlinedTextFieldLayout(
            text = visualTransformation.filter(value.annotatedString).text.text,
            modifier = modifier,
            enabled = enabled,
            isError = isError,
            label = preservedLabel,
            placeholder = preservedPlaceholder,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            prefix = preservedPrefix,
            suffix = preservedSuffix,
            supportingText = preservedSupportingText,
            singleLine = singleLine,
            shape = shape,
            colors = colors,
            textStyle = textStyle,
            interactionSource = interactionSource,
        ) { fieldModifier, miuixColors, resolvedStyle, source, leading, trailing ->
            MiuixTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = fieldModifier,
                colors = miuixColors,
                enabled = enabled,
                readOnly = readOnly,
                textStyle = resolvedStyle,
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                leadingIcon = leading,
                trailingIcon = trailing,
                singleLine = singleLine,
                maxLines = maxLines,
                minLines = minLines,
                visualTransformation = visualTransformation,
                interactionSource = source,
                cursorBrush = SolidColor(if (isError) colors.errorCursorColor else colors.cursorColor),
            )
        }
    } else {
        MaterialOutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            enabled = enabled,
            readOnly = readOnly,
            textStyle = textStyle,
            label = preservedLabel,
            placeholder = preservedPlaceholder,
            leadingIcon = preservedLeadingIcon,
            trailingIcon = preservedTrailingIcon,
            prefix = preservedPrefix,
            suffix = preservedSuffix,
            supportingText = preservedSupportingText,
            isError = isError,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            singleLine = singleLine,
            maxLines = maxLines,
            minLines = minLines,
            interactionSource = interactionSource,
            shape = shape,
            colors = colors,
        )
    }
}

@Composable
private fun MiuixOutlinedTextFieldLayout(
    text: String,
    modifier: Modifier,
    enabled: Boolean,
    isError: Boolean,
    label: @Composable (() -> Unit)?,
    placeholder: @Composable (() -> Unit)?,
    leadingIcon: @Composable (() -> Unit)?,
    trailingIcon: @Composable (() -> Unit)?,
    prefix: @Composable (() -> Unit)?,
    suffix: @Composable (() -> Unit)?,
    supportingText: @Composable (() -> Unit)?,
    singleLine: Boolean,
    shape: androidx.compose.ui.graphics.Shape,
    colors: TextFieldColors,
    textStyle: TextStyle,
    interactionSource: MutableInteractionSource?,
    field: @Composable (
        Modifier,
        MiuixTextFieldColors,
        TextStyle,
        MutableInteractionSource,
        @Composable (() -> Unit)?,
        @Composable (() -> Unit)?,
    ) -> Unit,
) {
    val source = interactionSource ?: remember { MutableInteractionSource() }
    val focusRequester = remember { FocusRequester() }
    val focused by source.collectIsFocusedAsState()
    val defaultColors = colors == OutlinedTextFieldDefaults.colors()
    val textColor = when {
        !enabled -> colors.disabledTextColor
        isError -> colors.errorTextColor
        focused -> colors.focusedTextColor
        else -> colors.unfocusedTextColor
    }
    val labelColor = when {
        !enabled -> colors.disabledLabelColor
        isError -> colors.errorLabelColor
        focused -> colors.focusedLabelColor
        else -> colors.unfocusedLabelColor
    }
    val placeholderColor = when {
        !enabled -> colors.disabledPlaceholderColor
        isError -> colors.errorPlaceholderColor
        focused -> colors.focusedPlaceholderColor
        else -> colors.unfocusedPlaceholderColor
    }
    val supportingColor = when {
        !enabled -> colors.disabledSupportingTextColor
        isError -> colors.errorSupportingTextColor
        focused -> colors.focusedSupportingTextColor
        else -> colors.unfocusedSupportingTextColor
    }
    val leadingColor = when {
        !enabled -> colors.disabledLeadingIconColor
        isError -> colors.errorLeadingIconColor
        focused -> colors.focusedLeadingIconColor
        else -> colors.unfocusedLeadingIconColor
    }
    val trailingColor = when {
        !enabled -> colors.disabledTrailingIconColor
        isError -> colors.errorTrailingIconColor
        focused -> colors.focusedTrailingIconColor
        else -> colors.unfocusedTrailingIconColor
    }
    val prefixColor = when {
        !enabled -> colors.disabledPrefixColor
        isError -> colors.errorPrefixColor
        focused -> colors.focusedPrefixColor
        else -> colors.unfocusedPrefixColor
    }
    val suffixColor = when {
        !enabled -> colors.disabledSuffixColor
        isError -> colors.errorSuffixColor
        focused -> colors.focusedSuffixColor
        else -> colors.unfocusedSuffixColor
    }
    val backgroundColor = when {
        defaultColors -> MiuixTheme.colorScheme.secondaryContainer
        !enabled -> colors.disabledContainerColor
        isError -> colors.errorContainerColor
        focused -> colors.focusedContainerColor
        else -> colors.unfocusedContainerColor
    }
    val borderColor = when {
        !enabled -> colors.disabledIndicatorColor
        isError -> colors.errorIndicatorColor
        defaultColors -> MiuixTheme.colorScheme.primary
        focused -> colors.focusedIndicatorColor
        else -> colors.unfocusedIndicatorColor
    }
    val customShape = shape != OutlinedTextFieldDefaults.shape
    val miuixColors = MiuixTextFieldDefaults.textFieldColors(
        backgroundColor = if (customShape) Color.Transparent else backgroundColor,
        labelColor = labelColor,
        borderColor = if (customShape) Color.Transparent else borderColor,
    )
    val resolvedStyle = if (textStyle.color == Color.Unspecified) {
        textStyle.copy(color = textColor)
    } else {
        textStyle
    }
    val density = LocalDensity.current
    val errorMessage = LocalTextFieldErrorMessage.current
    var leadingWidth by remember { mutableIntStateOf(0) }
    val leading: @Composable (() -> Unit)? = if (leadingIcon != null || prefix != null) {
        {
            Row(
                modifier = Modifier.onSizeChanged { leadingWidth = it.width },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) {
                    ProvideFieldContentColor(leadingColor, leadingIcon)
                }
                if (prefix != null) {
                    ProvideFieldContentColor(prefixColor, prefix)
                }
            }
        }
    } else {
        null
    }
    val trailing: @Composable (() -> Unit)? = if (suffix != null || trailingIcon != null) {
        {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (suffix != null) {
                    ProvideFieldContentColor(suffixColor, suffix)
                }
                if (trailingIcon != null) {
                    ProvideFieldContentColor(trailingColor, trailingIcon)
                }
            }
        }
    } else {
        null
    }

    Column(modifier = modifier) {
        if (label != null) {
            Box(
                modifier = Modifier.clickable(enabled = enabled) {
                    focusRequester.requestFocus()
                },
            ) {
                CompositionLocalProvider(
                    LocalContentColor provides labelColor,
                    LocalMiuixContentColor provides labelColor,
                    LocalTextStyle provides MaterialTheme.typography.labelMedium,
                ) {
                    label()
                }
            }
        }
        Box {
            var fieldModifier = Modifier.fillMaxWidth().focusRequester(focusRequester)
            if (isError && errorMessage != null) {
                fieldModifier = fieldModifier.semantics { error(errorMessage) }
            }
            if (customShape) {
                fieldModifier = fieldModifier.clip(shape).background(backgroundColor, shape)
            }
            if (isError || (customShape && focused)) {
                val borderWidth = if (customShape && focused) 2.dp else 1.dp
                fieldModifier = fieldModifier.border(borderWidth, borderColor, shape)
            }
            CompositionLocalProvider(LocalTextSelectionColors provides colors.textSelectionColors) {
                field(fieldModifier, miuixColors, resolvedStyle, source, leading, trailing)
            }
            if (text.isEmpty() && placeholder != null) {
                val startPadding = if (leading == null) {
                    16.dp
                } else {
                    with(density) { leadingWidth.toDp() } + 16.dp
                }
                val placeholderModifier = if (singleLine) {
                    Modifier.align(Alignment.CenterStart).padding(start = startPadding, end = 16.dp)
                } else {
                    Modifier.align(Alignment.TopStart).padding(start = startPadding, top = 16.dp, end = 16.dp)
                }
                Box(modifier = placeholderModifier) {
                    CompositionLocalProvider(
                        LocalContentColor provides placeholderColor,
                        LocalMiuixContentColor provides placeholderColor,
                        LocalTextStyle provides MaterialTheme.typography.bodyLarge,
                    ) {
                        placeholder()
                    }
                }
            }
        }
        if (supportingText != null) {
            CompositionLocalProvider(
                LocalContentColor provides supportingColor,
                LocalMiuixContentColor provides supportingColor,
                LocalTextStyle provides MaterialTheme.typography.bodySmall,
            ) {
                supportingText()
            }
        }
    }
}

@Composable
private fun ProvideFieldContentColor(
    color: Color,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalContentColor provides color,
        LocalMiuixContentColor provides color,
        content = content,
    )
}
