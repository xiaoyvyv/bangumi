package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text as MaterialText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorProducer
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import top.yukonga.miuix.kmp.basic.Text as MiuixText

/**
 * 显示文字，并使用当前界面风格。
 *
 * @param text 需要显示的文字。
 * @param modifier 应用于文字的修饰符。
 * @param color 文字颜色。
 * @param autoSize 自动调整文字大小的策略。
 * @param fontSize 文字大小。
 * @param fontStyle 字体样式。
 * @param fontWeight 字体粗细。
 * @param fontFamily 字体族。
 * @param letterSpacing 字间距。
 * @param textDecoration 文字装饰。
 * @param textAlign 文字对齐方式。
 * @param lineHeight 行高。
 * @param overflow 文字溢出时的处理方式。
 * @param softWrap 是否允许自动换行。
 * @param maxLines 最大行数。
 * @param minLines 最小行数。
 * @param onTextLayout 文字布局变化时的回调。
 * @param style 文字样式。
 */
@Composable
fun Text(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    autoSize: TextAutoSize? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: ((TextLayoutResult) -> Unit)? = null,
    style: TextStyle = LocalTextStyle.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixText(
            text = text,
            modifier = modifier,
            color = color,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            onTextLayout = onTextLayout,
            style = style,
        )
    } else {
        MaterialText(
            text = text,
            modifier = modifier,
            color = color,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            onTextLayout = onTextLayout,
            style = style,
        )
    }
}

/**
 * 显示文字，并使用当前界面风格。
 *
 * @param text 需要显示的文字。
 * @param color 提供文字颜色的函数。
 * @param modifier 应用于文字的修饰符。
 * @param autoSize 自动调整文字大小的策略。
 * @param fontSize 文字大小。
 * @param fontStyle 字体样式。
 * @param fontWeight 字体粗细。
 * @param fontFamily 字体族。
 * @param letterSpacing 字间距。
 * @param textDecoration 文字装饰。
 * @param textAlign 文字对齐方式。
 * @param lineHeight 行高。
 * @param overflow 文字溢出时的处理方式。
 * @param softWrap 是否允许自动换行。
 * @param maxLines 最大行数。
 * @param minLines 最小行数。
 * @param onTextLayout 文字布局变化时的回调。
 * @param style 文字样式。
 */
@Composable
fun Text(
    text: String,
    color: ColorProducer,
    modifier: Modifier = Modifier,
    autoSize: TextAutoSize? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    onTextLayout: ((TextLayoutResult) -> Unit)? = null,
    style: TextStyle = LocalTextStyle.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixText(
            text = text,
            color = color,
            modifier = modifier,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            onTextLayout = onTextLayout,
            style = style,
        )
    } else {
        MaterialText(
            text = text,
            color = color,
            modifier = modifier,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            onTextLayout = onTextLayout,
            style = style,
        )
    }
}

/**
 * 显示文字，并使用当前界面风格。
 *
 * @param text 需要显示的文字。
 * @param modifier 应用于文字的修饰符。
 * @param color 文字颜色。
 * @param autoSize 自动调整文字大小的策略。
 * @param fontSize 文字大小。
 * @param fontStyle 字体样式。
 * @param fontWeight 字体粗细。
 * @param fontFamily 字体族。
 * @param letterSpacing 字间距。
 * @param textDecoration 文字装饰。
 * @param textAlign 文字对齐方式。
 * @param lineHeight 行高。
 * @param overflow 文字溢出时的处理方式。
 * @param softWrap 是否允许自动换行。
 * @param maxLines 最大行数。
 * @param minLines 最小行数。
 * @param inlineContent 文字中内嵌的内容。
 * @param onTextLayout 文字布局变化时的回调。
 * @param style 文字样式。
 */
@Composable
fun Text(
    text: AnnotatedString,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    autoSize: TextAutoSize? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    inlineContent: Map<String, InlineTextContent> = mapOf(),
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = LocalTextStyle.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixText(
            text = text,
            modifier = modifier,
            color = color,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            inlineContent = inlineContent,
            onTextLayout = onTextLayout,
            style = style,
        )
    } else {
        MaterialText(
            text = text,
            modifier = modifier,
            color = color,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            inlineContent = inlineContent,
            onTextLayout = onTextLayout,
            style = style,
        )
    }
}

/**
 * 显示文字，并使用当前界面风格。
 *
 * @param text 需要显示的文字。
 * @param color 提供文字颜色的函数。
 * @param modifier 应用于文字的修饰符。
 * @param autoSize 自动调整文字大小的策略。
 * @param fontSize 文字大小。
 * @param fontStyle 字体样式。
 * @param fontWeight 字体粗细。
 * @param fontFamily 字体族。
 * @param letterSpacing 字间距。
 * @param textDecoration 文字装饰。
 * @param textAlign 文字对齐方式。
 * @param lineHeight 行高。
 * @param overflow 文字溢出时的处理方式。
 * @param softWrap 是否允许自动换行。
 * @param maxLines 最大行数。
 * @param minLines 最小行数。
 * @param inlineContent 文字中内嵌的内容。
 * @param onTextLayout 文字布局变化时的回调。
 * @param style 文字样式。
 */
@Composable
fun Text(
    text: AnnotatedString,
    color: ColorProducer,
    modifier: Modifier = Modifier,
    autoSize: TextAutoSize? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    fontStyle: FontStyle? = null,
    fontWeight: FontWeight? = null,
    fontFamily: FontFamily? = null,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    textDecoration: TextDecoration? = null,
    textAlign: TextAlign? = null,
    lineHeight: TextUnit = TextUnit.Unspecified,
    overflow: TextOverflow = TextOverflow.Clip,
    softWrap: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    minLines: Int = 1,
    inlineContent: Map<String, InlineTextContent> = mapOf(),
    onTextLayout: (TextLayoutResult) -> Unit = {},
    style: TextStyle = LocalTextStyle.current,
) {
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixText(
            text = text,
            color = color,
            modifier = modifier,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            inlineContent = inlineContent,
            onTextLayout = onTextLayout,
            style = style,
        )
    } else {
        MaterialText(
            text = text,
            color = color,
            modifier = modifier,
            autoSize = autoSize,
            fontSize = fontSize,
            fontStyle = fontStyle,
            fontWeight = fontWeight,
            fontFamily = fontFamily,
            letterSpacing = letterSpacing,
            textDecoration = textDecoration,
            textAlign = textAlign,
            lineHeight = lineHeight,
            overflow = overflow,
            softWrap = softWrap,
            maxLines = maxLines,
            minLines = minLines,
            inlineContent = inlineContent,
            onTextLayout = onTextLayout,
            style = style,
        )
    }
}
