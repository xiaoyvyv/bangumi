package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldDecorator
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.TextFieldDefaults as MaterialTextFieldDefaults
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.material3.TextFieldLabelScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import top.yukonga.miuix.kmp.basic.Surface as MiuixSurface
import top.yukonga.miuix.kmp.basic.TextFieldDefaults as MiuixTextFieldDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 文本输入框的默认值和装饰配置。
 */
object TextFieldDefaults {
    /**
     * 默认输入框形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixTextFieldDefaults.CornerRadius)
        } else {
            MaterialTextFieldDefaults.shape
        }

    /**
     * 圆角输入框形状。
     */
    val roundedShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixTextFieldDefaults.CornerRadius)
        } else {
            MaterialTextFieldDefaults.roundedShape
        }

    /**
     * 输入框的默认最小高度。
     */
    val MinHeight: Dp = MaterialTextFieldDefaults.MinHeight

    /**
     * 输入框的默认最小宽度。
     */
    val MinWidth: Dp = MaterialTextFieldDefaults.MinWidth

    /**
     * 未聚焦时指示线的默认厚度。
     */
    val UnfocusedIndicatorThickness: Dp = MaterialTextFieldDefaults.UnfocusedIndicatorThickness

    /**
     * 聚焦时指示线的默认厚度。
     */
    val FocusedIndicatorThickness: Dp = MaterialTextFieldDefaults.FocusedIndicatorThickness

    /**
     * 返回默认输入框颜色。
     */
    @Composable
    fun colors(): TextFieldColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialTextFieldDefaults.colors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialTextFieldDefaults.colors(
            focusedContainerColor = scheme.secondaryContainer,
            unfocusedContainerColor = scheme.secondaryContainer,
            disabledContainerColor = scheme.secondaryContainer,
            errorContainerColor = scheme.secondaryContainer,
            cursorColor = scheme.primary,
            errorCursorColor = scheme.error,
            focusedIndicatorColor = scheme.primary,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            errorIndicatorColor = scheme.error,
            focusedLabelColor = scheme.onSecondaryContainer,
            unfocusedLabelColor = scheme.onSecondaryContainer,
            disabledLabelColor = scheme.disabledOnSecondaryVariant,
            errorLabelColor = scheme.error,
        )
    }

    /**
     * 返回色调填充输入框的默认颜色。
     */
    @Composable
    fun tonalColors(): TextFieldColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        colors()
    } else {
        MaterialTextFieldDefaults.tonalColors()
    }

    /**
     * 创建输入框各状态的颜色配置。
     *
     * @param focusedTextColor 聚焦状态下的输入文字颜色。
     * @param unfocusedTextColor 未聚焦状态下的输入文字颜色。
     * @param disabledTextColor 禁用状态下的输入文字颜色。
     * @param errorTextColor 错误状态下的输入文字颜色。
     * @param focusedContainerColor 聚焦状态下的容器颜色。
     * @param unfocusedContainerColor 未聚焦状态下的容器颜色。
     * @param disabledContainerColor 禁用状态下的容器颜色。
     * @param errorContainerColor 错误状态下的容器颜色。
     * @param cursorColor 光标颜色。
     * @param errorCursorColor 错误状态下的光标颜色。
     * @param selectionColors 选中文本时使用的颜色。
     * @param focusedIndicatorColor 聚焦状态下的指示线颜色。
     * @param unfocusedIndicatorColor 未聚焦状态下的指示线颜色。
     * @param disabledIndicatorColor 禁用状态下的指示线颜色。
     * @param errorIndicatorColor 错误状态下的指示线颜色。
     * @param focusedLeadingIconColor 聚焦状态下的前置图标颜色。
     * @param unfocusedLeadingIconColor 未聚焦状态下的前置图标颜色。
     * @param disabledLeadingIconColor 禁用状态下的前置图标颜色。
     * @param errorLeadingIconColor 错误状态下的前置图标颜色。
     * @param focusedTrailingIconColor 聚焦状态下的后置图标颜色。
     * @param unfocusedTrailingIconColor 未聚焦状态下的后置图标颜色。
     * @param disabledTrailingIconColor 禁用状态下的后置图标颜色。
     * @param errorTrailingIconColor 错误状态下的后置图标颜色。
     * @param focusedLabelColor 聚焦状态下的标签颜色。
     * @param unfocusedLabelColor 未聚焦状态下的标签颜色。
     * @param disabledLabelColor 禁用状态下的标签颜色。
     * @param errorLabelColor 错误状态下的标签颜色。
     * @param focusedPlaceholderColor 聚焦状态下的占位文字颜色。
     * @param unfocusedPlaceholderColor 未聚焦状态下的占位文字颜色。
     * @param disabledPlaceholderColor 禁用状态下的占位文字颜色。
     * @param errorPlaceholderColor 错误状态下的占位文字颜色。
     * @param focusedSupportingTextColor 聚焦状态下的辅助文字颜色。
     * @param unfocusedSupportingTextColor 未聚焦状态下的辅助文字颜色。
     * @param disabledSupportingTextColor 禁用状态下的辅助文字颜色。
     * @param errorSupportingTextColor 错误状态下的辅助文字颜色。
     * @param focusedPrefixColor 聚焦状态下的前缀颜色。
     * @param unfocusedPrefixColor 未聚焦状态下的前缀颜色。
     * @param disabledPrefixColor 禁用状态下的前缀颜色。
     * @param errorPrefixColor 错误状态下的前缀颜色。
     * @param focusedSuffixColor 聚焦状态下的后缀颜色。
     * @param unfocusedSuffixColor 未聚焦状态下的后缀颜色。
     * @param disabledSuffixColor 禁用状态下的后缀颜色。
     * @param errorSuffixColor 错误状态下的后缀颜色。
     */
    @Composable
    fun colors(
        focusedTextColor: Color = Color.Unspecified,
        unfocusedTextColor: Color = Color.Unspecified,
        disabledTextColor: Color = Color.Unspecified,
        errorTextColor: Color = Color.Unspecified,
        focusedContainerColor: Color = Color.Unspecified,
        unfocusedContainerColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        errorContainerColor: Color = Color.Unspecified,
        cursorColor: Color = Color.Unspecified,
        errorCursorColor: Color = Color.Unspecified,
        selectionColors: TextSelectionColors? = null,
        focusedIndicatorColor: Color = Color.Unspecified,
        unfocusedIndicatorColor: Color = Color.Unspecified,
        disabledIndicatorColor: Color = Color.Unspecified,
        errorIndicatorColor: Color = Color.Unspecified,
        focusedLeadingIconColor: Color = Color.Unspecified,
        unfocusedLeadingIconColor: Color = Color.Unspecified,
        disabledLeadingIconColor: Color = Color.Unspecified,
        errorLeadingIconColor: Color = Color.Unspecified,
        focusedTrailingIconColor: Color = Color.Unspecified,
        unfocusedTrailingIconColor: Color = Color.Unspecified,
        disabledTrailingIconColor: Color = Color.Unspecified,
        errorTrailingIconColor: Color = Color.Unspecified,
        focusedLabelColor: Color = Color.Unspecified,
        unfocusedLabelColor: Color = Color.Unspecified,
        disabledLabelColor: Color = Color.Unspecified,
        errorLabelColor: Color = Color.Unspecified,
        focusedPlaceholderColor: Color = Color.Unspecified,
        unfocusedPlaceholderColor: Color = Color.Unspecified,
        disabledPlaceholderColor: Color = Color.Unspecified,
        errorPlaceholderColor: Color = Color.Unspecified,
        focusedSupportingTextColor: Color = Color.Unspecified,
        unfocusedSupportingTextColor: Color = Color.Unspecified,
        disabledSupportingTextColor: Color = Color.Unspecified,
        errorSupportingTextColor: Color = Color.Unspecified,
        focusedPrefixColor: Color = Color.Unspecified,
        unfocusedPrefixColor: Color = Color.Unspecified,
        disabledPrefixColor: Color = Color.Unspecified,
        errorPrefixColor: Color = Color.Unspecified,
        focusedSuffixColor: Color = Color.Unspecified,
        unfocusedSuffixColor: Color = Color.Unspecified,
        disabledSuffixColor: Color = Color.Unspecified,
        errorSuffixColor: Color = Color.Unspecified,
    ): TextFieldColors = colors().copy(
        focusedTextColor = focusedTextColor,
        unfocusedTextColor = unfocusedTextColor,
        disabledTextColor = disabledTextColor,
        errorTextColor = errorTextColor,
        focusedContainerColor = focusedContainerColor,
        unfocusedContainerColor = unfocusedContainerColor,
        disabledContainerColor = disabledContainerColor,
        errorContainerColor = errorContainerColor,
        cursorColor = cursorColor,
        errorCursorColor = errorCursorColor,
        textSelectionColors = selectionColors,
        focusedIndicatorColor = focusedIndicatorColor,
        unfocusedIndicatorColor = unfocusedIndicatorColor,
        disabledIndicatorColor = disabledIndicatorColor,
        errorIndicatorColor = errorIndicatorColor,
        focusedLeadingIconColor = focusedLeadingIconColor,
        unfocusedLeadingIconColor = unfocusedLeadingIconColor,
        disabledLeadingIconColor = disabledLeadingIconColor,
        errorLeadingIconColor = errorLeadingIconColor,
        focusedTrailingIconColor = focusedTrailingIconColor,
        unfocusedTrailingIconColor = unfocusedTrailingIconColor,
        disabledTrailingIconColor = disabledTrailingIconColor,
        errorTrailingIconColor = errorTrailingIconColor,
        focusedLabelColor = focusedLabelColor,
        unfocusedLabelColor = unfocusedLabelColor,
        disabledLabelColor = disabledLabelColor,
        errorLabelColor = errorLabelColor,
        focusedPlaceholderColor = focusedPlaceholderColor,
        unfocusedPlaceholderColor = unfocusedPlaceholderColor,
        disabledPlaceholderColor = disabledPlaceholderColor,
        errorPlaceholderColor = errorPlaceholderColor,
        focusedSupportingTextColor = focusedSupportingTextColor,
        unfocusedSupportingTextColor = unfocusedSupportingTextColor,
        disabledSupportingTextColor = disabledSupportingTextColor,
        errorSupportingTextColor = errorSupportingTextColor,
        focusedPrefixColor = focusedPrefixColor,
        unfocusedPrefixColor = unfocusedPrefixColor,
        disabledPrefixColor = disabledPrefixColor,
        errorPrefixColor = errorPrefixColor,
        focusedSuffixColor = focusedSuffixColor,
        unfocusedSuffixColor = unfocusedSuffixColor,
        disabledSuffixColor = disabledSuffixColor,
        errorSuffixColor = errorSuffixColor,
    )

    /**
     * 创建带标签的输入框默认内边距。
     *
     * @param start 起始侧内边距。
     * @param end 结束侧内边距。
     * @param top 顶部内边距。
     * @param bottom 底部内边距。
     * @return 输入框的内边距。
     */
    fun contentPaddingWithLabel(
        start: Dp = defaultHorizontalPadding,
        end: Dp = defaultHorizontalPadding,
        top: Dp = defaultLabeledVerticalPadding,
        bottom: Dp = defaultLabeledVerticalPadding,
    ): PaddingValues = MaterialTextFieldDefaults.contentPaddingWithLabel(start, end, top, bottom)

    /**
     * 创建不带标签的输入框默认内边距。
     *
     * @param start 起始侧内边距。
     * @param top 顶部内边距。
     * @param end 结束侧内边距。
     * @param bottom 底部内边距。
     * @return 输入框的内边距。
     */
    fun contentPaddingWithoutLabel(
        start: Dp = defaultHorizontalPadding,
        top: Dp = defaultHorizontalPadding,
        end: Dp = defaultHorizontalPadding,
        bottom: Dp = defaultHorizontalPadding,
    ): PaddingValues = MaterialTextFieldDefaults.contentPaddingWithoutLabel(start, top, end, bottom)

    /**
     * 显示输入框容器及其指示线。
     *
     * @param enabled 是否允许操作。
     * @param isError 是否处于错误状态。
     * @param interactionSource 用于观察焦点状态的交互源。
     * @param modifier 应用于容器的修饰符。
     * @param colors 输入框各状态的颜色。
     * @param shape 容器的形状。
     * @param focusedIndicatorLineThickness 聚焦时指示线的厚度。
     * @param unfocusedIndicatorLineThickness 未聚焦时指示线的厚度。
     */
    @Composable
    fun Container(
        enabled: Boolean,
        isError: Boolean,
        interactionSource: InteractionSource,
        modifier: Modifier = Modifier,
        colors: TextFieldColors = colors(),
        shape: Shape = TextFieldDefaults.shape,
        focusedIndicatorLineThickness: Dp = FocusedIndicatorThickness,
        unfocusedIndicatorLineThickness: Dp = UnfocusedIndicatorThickness,
    ) {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            val focused by interactionSource.collectIsFocusedAsState()
            val defaultColors = colors == colors()
            val containerColor = when {
                defaultColors -> MiuixTheme.colorScheme.secondaryContainer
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
            val borderWidth = if (focused) {
                focusedIndicatorLineThickness
            } else {
                unfocusedIndicatorLineThickness
            }
            MiuixSurface(
                modifier = modifier,
                shape = shape,
                color = containerColor,
                border = if ((focused || isError) && indicatorColor != Color.Transparent) {
                    BorderStroke(borderWidth, indicatorColor)
                } else {
                    null
                },
            ) {}
        } else {
            MaterialTextFieldDefaults.Container(
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
                modifier = modifier,
                colors = colors,
                shape = shape,
                focusedIndicatorLineThickness = focusedIndicatorLineThickness,
                unfocusedIndicatorLineThickness = unfocusedIndicatorLineThickness,
            )
        }
    }

    /**
     * 为输入框添加状态指示线。
     *
     * @param enabled 是否允许操作。
     * @param isError 是否处于错误状态。
     * @param interactionSource 用于观察焦点状态的交互源。
     * @param colors 指示线使用的颜色；为空时使用默认颜色。
     * @param textFieldShape 输入框的形状。
     * @param focusedIndicatorLineThickness 聚焦时指示线的厚度。
     * @param unfocusedIndicatorLineThickness 未聚焦时指示线的厚度。
     * @return 添加指示线后的修饰符。
     */
    fun Modifier.indicatorLine(
        enabled: Boolean,
        isError: Boolean,
        interactionSource: InteractionSource,
        colors: TextFieldColors? = null,
        textFieldShape: Shape? = null,
        focusedIndicatorLineThickness: Dp = FocusedIndicatorThickness,
        unfocusedIndicatorLineThickness: Dp = UnfocusedIndicatorThickness,
    ): Modifier = composed {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            val focused by interactionSource.collectIsFocusedAsState()
            val resolvedColors = colors ?: colors()
            val indicatorColor = when {
                !enabled -> resolvedColors.disabledIndicatorColor
                isError -> resolvedColors.errorIndicatorColor
                focused -> resolvedColors.focusedIndicatorColor
                else -> resolvedColors.unfocusedIndicatorColor
            }
            val borderWidth = if (focused) {
                focusedIndicatorLineThickness
            } else {
                unfocusedIndicatorLineThickness
            }
            val shape = textFieldShape ?: TextFieldDefaults.shape
            if ((focused || isError) && indicatorColor != Color.Transparent) {
                Modifier.border(borderWidth, indicatorColor, shape)
            } else {
                Modifier
            }
        } else {
            with(MaterialTextFieldDefaults) {
                Modifier.indicatorLine(
                    enabled = enabled,
                    isError = isError,
                    interactionSource = interactionSource,
                    colors = colors,
                    textFieldShape = textFieldShape,
                    focusedIndicatorLineThickness = focusedIndicatorLineThickness,
                    unfocusedIndicatorLineThickness = unfocusedIndicatorLineThickness,
                )
            }
        }
    }

    /**
     * 为基础文本输入框提供标签、图标和辅助说明等装饰插槽。
     *
     * @param value 输入框当前的文本。
     * @param innerTextField 基础文本输入内容。
     * @param enabled 是否允许操作。
     * @param singleLine 是否限制为单行。
     * @param visualTransformation 输入文本的视觉转换。
     * @param interactionSource 用于观察焦点状态的交互源。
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
    fun DecorationBox(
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
        colors: TextFieldColors = colors(),
        contentPadding: PaddingValues = if (label == null) {
            contentPaddingWithoutLabel()
        } else {
            contentPaddingWithLabel()
        },
        container: @Composable (() -> Unit)? = null,
    ) {
        TextFieldDecorationBox(
            value = value,
            innerTextField = innerTextField,
            enabled = enabled,
            singleLine = singleLine,
            visualTransformation = visualTransformation,
            interactionSource = interactionSource,
            isError = isError,
            label = label,
            placeholder = placeholder,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            prefix = prefix,
            suffix = suffix,
            supportingText = supportingText,
            shape = shape,
            colors = colors,
            contentPadding = contentPadding,
            container = container,
        )
    }

    /**
     * 创建基于文本状态的输入框装饰器。
     *
     * 标签、辅助内容和容器根据当前界面风格布局。
     *
     * @param state 输入框的状态。
     * @param enabled 是否允许操作。
     * @param lineLimits 输入框的行数限制。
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
    @Composable
    fun decorator(
        state: TextFieldState,
        enabled: Boolean,
        lineLimits: TextFieldLineLimits,
        outputTransformation: OutputTransformation?,
        interactionSource: InteractionSource,
        labelPosition: TextFieldLabelPosition = TextFieldLabelPosition.Inside(),
        label: @Composable (TextFieldLabelScope.() -> Unit)? = null,
        placeholder: @Composable (() -> Unit)? = null,
        leadingIcon: @Composable (() -> Unit)? = null,
        trailingIcon: @Composable (() -> Unit)? = null,
        prefix: @Composable (() -> Unit)? = null,
        suffix: @Composable (() -> Unit)? = null,
        supportingText: @Composable (() -> Unit)? = null,
        isError: Boolean = false,
        colors: TextFieldColors = colors(),
        contentPadding: PaddingValues = if (
            label != null &&
            (labelPosition is TextFieldLabelPosition.Inside || labelPosition is TextFieldLabelPosition.Attached)
        ) {
            contentPaddingWithLabel()
        } else {
            contentPaddingWithoutLabel()
        },
        container: @Composable () -> Unit = {
            Container(
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
                colors = colors,
            )
        },
    ): TextFieldDecorator {
        val preservedLabel = rememberMovableOptionalLabelSlot(label)
        val preservedPlaceholder = rememberMovableOptionalSlot(placeholder)
        val preservedLeadingIcon = rememberMovableOptionalSlot(leadingIcon)
        val preservedTrailingIcon = rememberMovableOptionalSlot(trailingIcon)
        val preservedPrefix = rememberMovableOptionalSlot(prefix)
        val preservedSuffix = rememberMovableOptionalSlot(suffix)
        val preservedSupportingText = rememberMovableOptionalSlot(supportingText)
        val preservedContainer = rememberMovableSlot(container)
        return if (LocalUiStyle.current == UiStyle.MIUIX) {
            miuixTextFieldDecorator(
                state = state,
                enabled = enabled,
                outputTransformation = outputTransformation,
                interactionSource = interactionSource,
                labelPosition = labelPosition,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeadingIcon,
                trailingIcon = preservedTrailingIcon,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
                supportingText = preservedSupportingText,
                isError = isError,
                colors = colors,
                contentPadding = contentPadding,
                container = preservedContainer,
            )
        } else {
            MaterialTextFieldDefaults.decorator(
                state = state,
                enabled = enabled,
                lineLimits = lineLimits,
                outputTransformation = outputTransformation,
                interactionSource = interactionSource,
                labelPosition = labelPosition,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeadingIcon,
                trailingIcon = preservedTrailingIcon,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
                supportingText = preservedSupportingText,
                isError = isError,
                colors = colors,
                contentPadding = contentPadding,
                container = preservedContainer,
            )
        }
    }

    /**
     * 旧版输入框容器接口。
     *
     * @param enabled 是否允许操作。
     * @param isError 是否处于错误状态。
     * @param interactionSource 用于观察焦点状态的交互源。
     * @param colors 输入框各状态的颜色。
     * @param shape 容器的形状。
     */
    @Deprecated(
        message = "请使用 Container。",
        replaceWith = ReplaceWith(
            "Container(enabled, isError, interactionSource, colors = colors, shape = shape)",
        ),
    )
    @Composable
    fun ContainerBox(
        enabled: Boolean,
        isError: Boolean,
        interactionSource: InteractionSource,
        colors: TextFieldColors,
        shape: Shape = TextFieldDefaults.shape,
    ) {
        Container(
            enabled = enabled,
            isError = isError,
            interactionSource = interactionSource,
            colors = colors,
            shape = shape,
        )
    }

    /**
     * 旧版描边输入框形状。
     */
    @Deprecated("请使用 OutlinedTextFieldDefaults.shape。")
    val outlinedShape: Shape
        @Composable get() = OutlinedTextFieldDefaults.shape

    /**
     * 旧版填充输入框形状。
     */
    @Deprecated("请使用 shape。")
    val filledShape: Shape
        @Composable get() = shape

    /**
     * 旧版未聚焦边框的默认厚度。
     */
    @Deprecated("请使用 UnfocusedIndicatorThickness。")
    val UnfocusedBorderThickness: Dp = UnfocusedIndicatorThickness

    /**
     * 旧版聚焦边框的默认厚度。
     */
    @Deprecated("请使用 FocusedIndicatorThickness。")
    val FocusedBorderThickness: Dp = FocusedIndicatorThickness

    /**
     * 旧版带标签输入框内边距接口。
     *
     * @param start 起始侧内边距。
     * @param end 结束侧内边距。
     * @param top 顶部内边距。
     * @param bottom 底部内边距。
     * @return 输入框的内边距。
     */
    @Deprecated("请使用 contentPaddingWithLabel。")
    fun textFieldWithLabelPadding(
        start: Dp = defaultHorizontalPadding,
        end: Dp = defaultHorizontalPadding,
        top: Dp = defaultLabeledVerticalPadding,
        bottom: Dp = defaultLabeledVerticalPadding,
    ): PaddingValues = contentPaddingWithLabel(start, end, top, bottom)

    /**
     * 旧版无标签输入框内边距接口。
     *
     * @param start 起始侧内边距。
     * @param top 顶部内边距。
     * @param end 结束侧内边距。
     * @param bottom 底部内边距。
     * @return 输入框的内边距。
     */
    @Deprecated("请使用 contentPaddingWithoutLabel。")
    fun textFieldWithoutLabelPadding(
        start: Dp = defaultHorizontalPadding,
        top: Dp = defaultHorizontalPadding,
        end: Dp = defaultHorizontalPadding,
        bottom: Dp = defaultHorizontalPadding,
    ): PaddingValues = contentPaddingWithoutLabel(start, top, end, bottom)

    /**
     * 旧版描边输入框内边距接口。
     *
     * @param start 起始侧内边距。
     * @param top 顶部内边距。
     * @param end 结束侧内边距。
     * @param bottom 底部内边距。
     * @return 输入框的内边距。
     */
    @Deprecated("请使用 OutlinedTextFieldDefaults.contentPaddingWithoutLabel。")
    fun outlinedTextFieldPadding(
        start: Dp = defaultHorizontalPadding,
        top: Dp = defaultHorizontalPadding,
        end: Dp = defaultHorizontalPadding,
        bottom: Dp = defaultHorizontalPadding,
    ): PaddingValues = OutlinedTextFieldDefaults.contentPaddingWithoutLabel(start, top, end, bottom)
}

private val defaultHorizontalPadding: Dp
    get() = MaterialTextFieldDefaults.contentPaddingWithoutLabel().calculateTopPadding()

private val defaultLabeledVerticalPadding: Dp
    get() = MaterialTextFieldDefaults.contentPaddingWithLabel().calculateTopPadding()
