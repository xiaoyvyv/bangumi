@file:Suppress("DEPRECATION")

package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldDecorator
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.OutlinedTextFieldDefaults as MaterialOutlinedDefaults
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.material3.TextFieldLabelScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection

/**
 * 描边输入框的默认值和装饰配置。
 */
object OutlinedTextFieldDefaults {
    /**
     * 默认输入框形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            TextFieldDefaults.shape
        } else {
            MaterialOutlinedDefaults.shape
        }

    /**
     * 圆角输入框形状。
     */
    val roundedShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            TextFieldDefaults.roundedShape
        } else {
            MaterialOutlinedDefaults.roundedShape
        }

    /**
     * 默认最小高度。
     */
    val MinHeight: Dp = MaterialOutlinedDefaults.MinHeight

    /**
     * 默认最小宽度。
     */
    val MinWidth: Dp = MaterialOutlinedDefaults.MinWidth

    /**
     * 未聚焦时的默认边框厚度。
     */
    val UnfocusedBorderThickness: Dp = MaterialOutlinedDefaults.UnfocusedBorderThickness

    /**
     * 聚焦时的默认边框厚度。
     */
    val FocusedBorderThickness: Dp = MaterialOutlinedDefaults.FocusedBorderThickness

    /**
     * 获取当前界面风格的默认颜色。
     */
    @Composable
    fun colors(): TextFieldColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        TextFieldDefaults.colors()
    } else {
        MaterialOutlinedDefaults.colors()
    }

    /**
     * 获取色调填充样式的默认颜色。
     */
    @Composable
    fun tonalColors(): TextFieldColors = if (LocalUiStyle.current == UiStyle.MIUIX) {
        colors()
    } else {
        MaterialOutlinedDefaults.tonalColors()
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
     * @param focusedBorderColor 聚焦状态下的边框颜色。
     * @param unfocusedBorderColor 未聚焦状态下的边框颜色。
     * @param disabledBorderColor 禁用状态下的边框颜色。
     * @param errorBorderColor 错误状态下的边框颜色。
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
        focusedBorderColor: Color = Color.Unspecified,
        unfocusedBorderColor: Color = Color.Unspecified,
        disabledBorderColor: Color = Color.Unspecified,
        errorBorderColor: Color = Color.Unspecified,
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
        focusedIndicatorColor = focusedBorderColor,
        unfocusedIndicatorColor = unfocusedBorderColor,
        disabledIndicatorColor = disabledBorderColor,
        errorIndicatorColor = errorBorderColor,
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
     * 创建带标签的默认内边距。
     *
     * @param start 起始侧内边距。
     * @param top 顶部内边距。
     * @param end 结束侧内边距。
     * @param bottom 底部内边距。
     * @return 输入内容的内边距。
     */
    fun contentPaddingWithLabel(
        start: Dp = horizontalPadding,
        top: Dp = labeledVerticalPadding,
        end: Dp = horizontalPadding,
        bottom: Dp = labeledVerticalPadding,
    ): PaddingValues = MaterialOutlinedDefaults.contentPaddingWithLabel(start, top, end, bottom)

    /**
     * 创建不带标签的默认内边距。
     *
     * @param start 起始侧内边距。
     * @param top 顶部内边距。
     * @param end 结束侧内边距。
     * @param bottom 底部内边距。
     * @return 输入内容的内边距。
     */
    fun contentPaddingWithoutLabel(
        start: Dp = horizontalPadding,
        top: Dp = horizontalPadding,
        end: Dp = horizontalPadding,
        bottom: Dp = horizontalPadding,
    ): PaddingValues = MaterialOutlinedDefaults.contentPaddingWithoutLabel(start, top, end, bottom)

    /**
     * 创建描边输入框的默认内边距。
     *
     * @param start 起始侧内边距。
     * @param top 顶部内边距。
     * @param end 结束侧内边距。
     * @param bottom 底部内边距。
     * @return 输入内容的内边距。
     */
    @Deprecated("请使用 contentPaddingWithoutLabel。")
    fun contentPadding(
        start: Dp = horizontalPadding,
        top: Dp = horizontalPadding,
        end: Dp = horizontalPadding,
        bottom: Dp = horizontalPadding,
    ): PaddingValues = contentPaddingWithoutLabel(start, top, end, bottom)

    /**
     * 绘制描边输入框的容器。
     *
     * @param enabled 是否允许操作。
     * @param isError 是否处于错误状态。
     * @param interactionSource 用于观察焦点状态的交互源。
     * @param modifier 应用于容器的修饰符。
     * @param colors 输入框各状态的颜色。
     * @param shape 容器形状。
     * @param focusedBorderThickness 聚焦时的边框厚度。
     * @param unfocusedBorderThickness 未聚焦时的边框厚度。
     */
    @Composable
    fun Container(
        enabled: Boolean,
        isError: Boolean,
        interactionSource: InteractionSource,
        modifier: Modifier = Modifier,
        colors: TextFieldColors = colors(),
        shape: Shape = OutlinedTextFieldDefaults.shape,
        focusedBorderThickness: Dp = FocusedBorderThickness,
        unfocusedBorderThickness: Dp = UnfocusedBorderThickness,
    ) {
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            TextFieldDefaults.Container(
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
                modifier = modifier,
                colors = colors,
                shape = if (shape == OutlinedTextFieldDefaults.shape) TextFieldDefaults.shape else shape,
                focusedIndicatorLineThickness = focusedBorderThickness,
                unfocusedIndicatorLineThickness = unfocusedBorderThickness,
            )
        } else {
            MaterialOutlinedDefaults.Container(
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
                modifier = modifier,
                colors = colors,
                shape = shape,
                focusedBorderThickness = focusedBorderThickness,
                unfocusedBorderThickness = unfocusedBorderThickness,
            )
        }
    }

    /**
     * 绘制描边输入框的旧版容器。
     *
     * @param enabled 是否允许操作。
     * @param isError 是否处于错误状态。
     * @param interactionSource 用于观察焦点状态的交互源。
     * @param colors 输入框各状态的颜色。
     * @param shape 容器形状。
     * @param focusedBorderThickness 聚焦时的边框厚度。
     * @param unfocusedBorderThickness 未聚焦时的边框厚度。
     */
    @Deprecated("请使用 Container。")
    @Composable
    fun ContainerBox(
        enabled: Boolean,
        isError: Boolean,
        interactionSource: InteractionSource,
        colors: TextFieldColors = colors(),
        shape: Shape = OutlinedTextFieldDefaults.shape,
        focusedBorderThickness: Dp = FocusedBorderThickness,
        unfocusedBorderThickness: Dp = UnfocusedBorderThickness,
    ) {
        Container(
            enabled = enabled,
            isError = isError,
            interactionSource = interactionSource,
            colors = colors,
            shape = shape,
            focusedBorderThickness = focusedBorderThickness,
            unfocusedBorderThickness = unfocusedBorderThickness,
        )
    }



    /**
     * 为基础文本输入框提供描边样式的装饰。
     *
     * @param value 当前输入文本。
     * @param innerTextField 基础输入框内容。
     * @param enabled 是否允许操作。
     * @param singleLine 是否限制为单行。
     * @param visualTransformation 文本显示转换规则。
     * @param interactionSource 用于观察焦点状态的交互源。
     * @param isError 是否处于错误状态。
     * @param label 标签插槽。
     * @param placeholder 输入为空时的提示插槽。
     * @param leadingIcon 输入内容前方的图标插槽。
     * @param trailingIcon 输入内容后方的图标插槽。
     * @param prefix 输入内容前方的前缀插槽。
     * @param suffix 输入内容后方的后缀插槽。
     * @param supportingText 输入框下方的辅助内容插槽。
     * @param colors 输入框各状态下的颜色。
     * @param contentPadding 输入内容的内边距。
     * @param container 输入框的容器插槽。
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
        colors: TextFieldColors = colors(),
        contentPadding: PaddingValues = contentPaddingWithoutLabel(),
        container: @Composable () -> Unit = {
            Container(
                enabled = enabled,
                isError = isError,
                interactionSource = interactionSource,
                colors = colors,
            )
        },
    ) {
        val preservedLabel = rememberMovableOptionalSlot(label)
        val preservedPlaceholder = rememberMovableOptionalSlot(placeholder)
        val preservedLeading = rememberMovableOptionalSlot(leadingIcon)
        val preservedTrailing = rememberMovableOptionalSlot(trailingIcon)
        val preservedPrefix = rememberMovableOptionalSlot(prefix)
        val preservedSuffix = rememberMovableOptionalSlot(suffix)
        val preservedSupporting = rememberMovableOptionalSlot(supportingText)
        val preservedContainer = rememberMovableSlot(container)
        if (LocalUiStyle.current == UiStyle.MIUIX) {
            TextFieldDecorationBox(
                value = value,
                innerTextField = innerTextField,
                enabled = enabled,
                singleLine = singleLine,
                visualTransformation = visualTransformation,
                interactionSource = interactionSource,
                isError = isError,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeading,
                trailingIcon = preservedTrailing,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
                supportingText = preservedSupporting,
                colors = colors,
                contentPadding = contentPadding,
                container = preservedContainer,
            )
        } else {
            MaterialOutlinedDefaults.DecorationBox(
                value = value,
                innerTextField = innerTextField,
                enabled = enabled,
                singleLine = singleLine,
                visualTransformation = visualTransformation,
                interactionSource = interactionSource,
                isError = isError,
                label = preservedLabel,
                placeholder = preservedPlaceholder,
                leadingIcon = preservedLeading,
                trailingIcon = preservedTrailing,
                prefix = preservedPrefix,
                suffix = preservedSuffix,
                supportingText = preservedSupporting,
                colors = colors,
                contentPadding = contentPadding,
                container = preservedContainer,
            )
        }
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
        labelPosition: TextFieldLabelPosition = TextFieldLabelPosition.Cutout(),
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
            labelPosition is TextFieldLabelPosition.Inside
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
            MaterialOutlinedDefaults.decorator(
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

}

private val horizontalPadding =
    MaterialOutlinedDefaults.contentPaddingWithoutLabel().calculateLeftPadding(LayoutDirection.Ltr)
private val labeledVerticalPadding =
    MaterialOutlinedDefaults.contentPaddingWithLabel().calculateTopPadding()
