package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.AlertDialog as MaterialAlertDialog
import androidx.compose.material3.AlertDialogDefaults as MaterialAlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog as MaterialBasicAlertDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import top.yukonga.miuix.kmp.layout.DialogDefaults as MiuixDialogDefaults
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.LocalDismissState
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.window.WindowDialog

/**
 * 对话框的默认配置。
 */
object AlertDialogDefaults {
    /**
     * 对话框的默认形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixDialogDefaults.CornerRadius)
        } else {
            MaterialAlertDialogDefaults.shape
        }

    /**
     * 对话框图标的默认尺寸。
     */
    val IconSize: Dp = MaterialAlertDialogDefaults.IconSize

    /**
     * 对话框的默认背景颜色。
     */
    val containerColor: Color
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixDialogDefaults.backgroundColor()
        } else {
            MaterialAlertDialogDefaults.containerColor
        }

    /**
     * 图标的默认颜色。
     */
    val iconContentColor: Color
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixTheme.colorScheme.onSurfaceVariantSummary
        } else {
            MaterialAlertDialogDefaults.iconContentColor
        }

    /**
     * 标题的默认颜色。
     */
    val titleContentColor: Color
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixDialogDefaults.titleColor()
        } else {
            MaterialAlertDialogDefaults.titleContentColor
        }

    /**
     * 正文的默认颜色。
     */
    val textContentColor: Color
        @Composable get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixDialogDefaults.summaryColor()
        } else {
            MaterialAlertDialogDefaults.textContentColor
        }

    /**
     * 对话框的默认色调高度。
     */
    val TonalElevation: Dp = MaterialAlertDialogDefaults.TonalElevation
}

/**
 * 显示包含标题、正文和操作的提示对话框。
 *
 * @param onDismissRequest 请求关闭对话框时的回调。
 * @param confirmButton 确认操作的内容。
 * @param modifier 应用于对话框的修饰符。
 * @param dismissButton 取消操作的内容。
 * @param icon 对话框图标。
 * @param title 对话框标题。
 * @param text 对话框正文。
 * @param shape 对话框的形状。
 * @param containerColor 对话框的背景色。
 * @param iconContentColor 图标的默认颜色。
 * @param titleContentColor 标题的默认颜色。
 * @param textContentColor 正文的默认颜色。
 * @param tonalElevation 对话框的色调高度。
 * @param properties 平台对话框的行为配置。
 */
@Composable
fun AlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: @Composable (() -> Unit)? = null,
    icon: @Composable (() -> Unit)? = null,
    title: @Composable (() -> Unit)? = null,
    text: @Composable (() -> Unit)? = null,
    shape: Shape = AlertDialogDefaults.shape,
    containerColor: Color = AlertDialogDefaults.containerColor,
    iconContentColor: Color = AlertDialogDefaults.iconContentColor,
    titleContentColor: Color = AlertDialogDefaults.titleContentColor,
    textContentColor: Color = AlertDialogDefaults.textContentColor,
    tonalElevation: Dp = AlertDialogDefaults.TonalElevation,
    properties: DialogProperties = DialogProperties(),
) {

    if (LocalUiStyle.current == UiStyle.MIUIX) {
        val resolvedContainerColor = if (containerColor == AlertDialogDefaults.containerColor) {
            MiuixDialogDefaults.backgroundColor()
        } else {
            containerColor
        }
        val resolvedIconColor = if (iconContentColor == AlertDialogDefaults.iconContentColor) {
            MiuixTheme.colorScheme.onSurfaceVariantSummary
        } else {
            iconContentColor
        }
        val resolvedTitleColor = if (titleContentColor == AlertDialogDefaults.titleContentColor) {
            MiuixDialogDefaults.titleColor()
        } else {
            titleContentColor
        }
        val resolvedTextColor = if (textContentColor == AlertDialogDefaults.textContentColor) {
            MiuixDialogDefaults.summaryColor()
        } else {
            textContentColor
        }
        val dialogContent: @Composable () -> Unit = {
            MiuixAlertDialogContent(
                confirmButton = confirmButton,
                dismissButton = dismissButton,
                icon = icon,
                title = title,
                text = text,
                iconColor = resolvedIconColor,
                titleColor = resolvedTitleColor,
                textColor = resolvedTextColor,
            )
        }
        if (
            shape == AlertDialogDefaults.shape &&
            tonalElevation == AlertDialogDefaults.TonalElevation &&
            properties == DialogProperties()
        ) {
            WindowDialog(
                show = true,
                modifier = modifier,
                backgroundColor = resolvedContainerColor,
                onDismissRequest = onDismissRequest,
                content = dialogContent,
            )
        } else {
            Dialog(onDismissRequest = onDismissRequest, properties = properties) {
                CompositionLocalProvider(LocalDismissState provides onDismissRequest) {
                    Surface(
                        modifier = modifier.widthIn(max = MiuixDialogDefaults.MaxWidth),
                        shape = shape,
                        color = resolvedContainerColor,
                        contentColor = resolvedTitleColor,
                        tonalElevation = tonalElevation,
                    ) {
                        Column(
                            Modifier.padding(
                                horizontal = MiuixDialogDefaults.insideMargin.width,
                                vertical = MiuixDialogDefaults.insideMargin.height,
                            ),
                        ) {
                            dialogContent()
                        }
                    }
                }
            }
        }
    } else {
        MaterialAlertDialog(
            onDismissRequest = onDismissRequest,
            confirmButton = confirmButton,
            modifier = modifier,
            dismissButton = dismissButton,
            icon = icon,
            title = title,
            text = text,
            shape = shape,
            containerColor = containerColor,
            iconContentColor = iconContentColor,
            titleContentColor = titleContentColor,
            textContentColor = textContentColor,
            tonalElevation = tonalElevation,
            properties = properties,
        )
    }
}

@Composable
private fun MiuixAlertDialogContent(
    confirmButton: @Composable () -> Unit,
    dismissButton: @Composable (() -> Unit)?,
    icon: @Composable (() -> Unit)?,
    title: @Composable (() -> Unit)?,
    text: @Composable (() -> Unit)?,
    iconColor: Color,
    titleColor: Color,
    textColor: Color,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        if (icon != null) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                DialogSlot(iconColor, MaterialTheme.typography.bodyLarge, icon)
            }
            Spacer(Modifier.height(16.dp))
        }
        if (title != null) {
            DialogSlot(titleColor, MaterialTheme.typography.headlineSmall, title)
            if (text != null) Spacer(Modifier.height(16.dp))
        }
        if (text != null) {
            DialogSlot(textColor, MaterialTheme.typography.bodyMedium, text)
        }
        Spacer(Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (dismissButton != null) {
                dismissButton()
                Spacer(Modifier.width(8.dp))
            }
            confirmButton()
        }
    }
}

/**
 * 显示由调用方提供完整内容的基础对话框。
 *
 * @param onDismissRequest 请求关闭对话框时的回调。
 * @param modifier 应用于对话框的修饰符。
 * @param properties 平台对话框的行为配置。
 * @param content 对话框内容。
 */
@Composable
fun BasicAlertDialog(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX && properties == DialogProperties()) {
        WindowDialog(
            show = true,
            modifier = modifier,
            backgroundColor = Color.Transparent,
            insideMargin = DpSize.Zero,
            onDismissRequest = onDismissRequest,
            content = content,
        )
    } else {
        MaterialBasicAlertDialog(onDismissRequest, modifier, properties) {
            val dismissState = if (LocalUiStyle.current == UiStyle.MIUIX) {
                onDismissRequest
            } else {
                LocalDismissState.current
            }
            CompositionLocalProvider(LocalDismissState provides dismissState, content = content)
        }
    }
}

/**
 * 显示由调用方提供完整内容的提示对话框。
 *
 * @param onDismissRequest 请求关闭对话框时的回调。
 * @param modifier 应用于对话框的修饰符。
 * @param properties 平台对话框的行为配置。
 * @param content 对话框内容。
 */
@Composable
fun AlertDialog(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    properties: DialogProperties = DialogProperties(),
    content: @Composable () -> Unit,
) {
    BasicAlertDialog(onDismissRequest, modifier, properties, content)
}

@Composable
private fun DialogSlot(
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
