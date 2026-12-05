package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldDecorator
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.toTextFieldBuffer
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.material3.TextFieldLabelScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 创建使用 Miuix 布局的状态式输入框装饰器。
 *
 * @param state 输入框状态。
 * @param enabled 是否允许操作。
 * @param outputTransformation 显示文本的转换规则。
 * @param interactionSource 用于观察焦点状态的交互源。
 * @param labelPosition 标签的位置。
 * @param label 标签插槽。
 * @param placeholder 输入为空时的提示插槽。
 * @param leadingIcon 输入内容前方的图标插槽。
 * @param trailingIcon 输入内容后方的图标插槽。
 * @param prefix 输入内容前方的前缀插槽。
 * @param suffix 输入内容后方的后缀插槽。
 * @param supportingText 输入框下方的辅助内容插槽。
 * @param isError 是否处于错误状态。
 * @param colors 输入框各状态下的颜色。
 * @param contentPadding 输入内容的内边距。
 * @param container 输入框的容器插槽。
 * @return 基础文本输入框使用的装饰器。
 */
@Suppress("DEPRECATION")
internal fun miuixTextFieldDecorator(
    state: TextFieldState,
    enabled: Boolean,
    outputTransformation: OutputTransformation?,
    interactionSource: InteractionSource,
    labelPosition: TextFieldLabelPosition,
    label: @Composable (TextFieldLabelScope.() -> Unit)?,
    placeholder: @Composable (() -> Unit)?,
    leadingIcon: @Composable (() -> Unit)?,
    trailingIcon: @Composable (() -> Unit)?,
    prefix: @Composable (() -> Unit)?,
    suffix: @Composable (() -> Unit)?,
    supportingText: @Composable (() -> Unit)?,
    isError: Boolean,
    colors: TextFieldColors,
    contentPadding: PaddingValues,
    container: @Composable () -> Unit,
): TextFieldDecorator = TextFieldDecorator { innerTextField ->
    val visualText = if (outputTransformation == null) {
        state.text
    } else {
        val buffer = state.toTextFieldBuffer()
        with(outputTransformation) { buffer.transformOutput() }
        buffer.asCharSequence()
    }
    val focused by interactionSource.collectIsFocusedAsState()
    val labelAbove = labelPosition is TextFieldLabelPosition.Above
    val alwaysMinimized = when (labelPosition) {
        is TextFieldLabelPosition.Inside -> labelPosition.isAlwaysMinimized
        is TextFieldLabelPosition.Cutout -> labelPosition.isAlwaysMinimized
        is TextFieldLabelPosition.Attached -> labelPosition.alwaysMinimize
        else -> labelAbove
    }
    val expandedAlignment = when (labelPosition) {
        is TextFieldLabelPosition.Inside -> labelPosition.expandedAlignment
        is TextFieldLabelPosition.Cutout -> labelPosition.expandedAlignment
        is TextFieldLabelPosition.Attached -> labelPosition.expandedAlignment
        else -> Alignment.Start
    }
    val minimizedAlignment = when (labelPosition) {
        is TextFieldLabelPosition.Inside -> labelPosition.minimizedAlignment
        is TextFieldLabelPosition.Cutout -> labelPosition.minimizedAlignment
        is TextFieldLabelPosition.Attached -> labelPosition.minimizedAlignment
        is TextFieldLabelPosition.Above -> labelPosition.alignment
        else -> Alignment.Start
    }
    val minimized = alwaysMinimized || focused || visualText.isNotEmpty()
    val progress = animateFloatAsState(
        targetValue = if (minimized) 1f else 0f,
        label = "textFieldLabelProgress",
    )
    val labelScope = remember(progress) {
        object : TextFieldLabelScope {
            override val labelMinimizedProgress: Float
                get() = progress.value
        }
    }
    val labelContent: @Composable (() -> Unit)? = label?.let { labelSlot ->
        { labelSlot(labelScope) }
    }
    Column {
        if (labelAbove && labelContent != null) {
            Box(Modifier.fillMaxWidth().wrapContentWidth(minimizedAlignment)) {
                FieldStyledSlot(
                    color = fieldColor(
                        enabled,
                        isError,
                        focused,
                        colors.disabledLabelColor,
                        colors.errorLabelColor,
                        colors.focusedLabelColor,
                        colors.unfocusedLabelColor,
                    ),
                    textStyle = MaterialTheme.typography.bodySmall,
                    content = labelContent,
                )
            }
        }
        Box {
            Box(Modifier.matchParentSize(), propagateMinConstraints = true) {
                container()
            }
            MiuixTextFieldDecorationContent(
                hasText = visualText.isNotEmpty(),
                focused = focused,
                enabled = enabled,
                isError = isError,
                colors = colors,
                contentPadding = contentPadding,
                innerTextField = innerTextField,
                label = if (labelAbove) null else labelContent,
                placeholder = placeholder,
                leadingIcon = leadingIcon,
                trailingIcon = trailingIcon,
                prefix = prefix,
                suffix = suffix,
                forceLabelMinimized = alwaysMinimized,
                expandedLabelAlignment = expandedAlignment,
                minimizedLabelAlignment = minimizedAlignment,
            )
        }
        if (supportingText != null) {
            FieldStyledSlot(
                color = fieldColor(
                    enabled,
                    isError,
                    focused,
                    colors.disabledSupportingTextColor,
                    colors.errorSupportingTextColor,
                    colors.focusedSupportingTextColor,
                    colors.unfocusedSupportingTextColor,
                ),
                textStyle = MaterialTheme.typography.bodySmall,
                content = supportingText,
            )
        }
    }
}
