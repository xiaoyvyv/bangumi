package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ButtonDefaults as MaterialButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.basic.ButtonDefaults as MiuixButtonDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 按钮在不同交互状态下的阴影配置。
 *
 * @param defaultElevation 默认阴影高度。
 * @param pressedElevation 按下时的阴影高度。
 * @param focusedElevation 获得焦点时的阴影高度。
 * @param hoveredElevation 鼠标悬停时的阴影高度。
 * @param disabledElevation 禁用时的阴影高度。
 * @param materialElevation Material 实现使用的原始阴影配置。
 */
@Immutable
class ButtonElevation internal constructor(
    internal val defaultElevation: Dp,
    internal val pressedElevation: Dp,
    internal val focusedElevation: Dp,
    internal val hoveredElevation: Dp,
    internal val disabledElevation: Dp,
    internal val materialElevation: androidx.compose.material3.ButtonElevation,
) {
    override fun equals(other: Any?): Boolean = other is ButtonElevation &&
        defaultElevation == other.defaultElevation &&
        pressedElevation == other.pressedElevation &&
        focusedElevation == other.focusedElevation &&
        hoveredElevation == other.hoveredElevation &&
        disabledElevation == other.disabledElevation

    override fun hashCode(): Int {
        var result = defaultElevation.hashCode()
        result = 31 * result + pressedElevation.hashCode()
        result = 31 * result + focusedElevation.hashCode()
        result = 31 * result + hoveredElevation.hashCode()
        return 31 * result + disabledElevation.hashCode()
    }
}

/**
 * 按钮的默认形状、尺寸、颜色和阴影配置。
 */
object ButtonDefaults {
    /**
     * 按钮 ContentPadding 的默认内容内边距。
     */
    val ContentPadding: PaddingValues
        get() = MaterialButtonDefaults.ContentPadding

    /**
     * 按钮 ButtonWithIconContentPadding 的默认内容内边距。
     */
    val ButtonWithIconContentPadding: PaddingValues
        get() = MaterialButtonDefaults.ButtonWithIconContentPadding

    /**
     * 按钮 SmallContentPadding 的默认内容内边距。
     */
    val SmallContentPadding: PaddingValues
        get() = MaterialButtonDefaults.SmallContentPadding

    /**
     * 按钮 ExtraSmallContentPadding 的默认内容内边距。
     */
    val ExtraSmallContentPadding: PaddingValues
        get() = MaterialButtonDefaults.ExtraSmallContentPadding

    /**
     * 按钮 MediumContentPadding 的默认内容内边距。
     */
    val MediumContentPadding: PaddingValues
        get() = MaterialButtonDefaults.MediumContentPadding

    /**
     * 按钮 LargeContentPadding 的默认内容内边距。
     */
    val LargeContentPadding: PaddingValues
        get() = MaterialButtonDefaults.LargeContentPadding

    /**
     * 按钮 ExtraLargeContentPadding 的默认内容内边距。
     */
    val ExtraLargeContentPadding: PaddingValues
        get() = MaterialButtonDefaults.ExtraLargeContentPadding

    /**
     * 按钮 TextButtonContentPadding 的默认内容内边距。
     */
    val TextButtonContentPadding: PaddingValues
        get() = MaterialButtonDefaults.TextButtonContentPadding

    /**
     * 按钮 TextButtonWithIconContentPadding 的默认内容内边距。
     */
    val TextButtonWithIconContentPadding: PaddingValues
        get() = MaterialButtonDefaults.TextButtonWithIconContentPadding

    /**
     * 按钮 MinWidth 的默认尺寸。
     */
    val MinWidth: Dp
        get() = MaterialButtonDefaults.MinWidth

    /**
     * 按钮 MinHeight 的默认尺寸。
     */
    val MinHeight: Dp
        get() = MaterialButtonDefaults.MinHeight

    /**
     * 按钮 ExtraSmallContainerHeight 的默认尺寸。
     */
    val ExtraSmallContainerHeight: Dp
        get() = MaterialButtonDefaults.ExtraSmallContainerHeight

    /**
     * 按钮 MediumContainerHeight 的默认尺寸。
     */
    val MediumContainerHeight: Dp
        get() = MaterialButtonDefaults.MediumContainerHeight

    /**
     * 按钮 LargeContainerHeight 的默认尺寸。
     */
    val LargeContainerHeight: Dp
        get() = MaterialButtonDefaults.LargeContainerHeight

    /**
     * 按钮 ExtraLargeContainerHeight 的默认尺寸。
     */
    val ExtraLargeContainerHeight: Dp
        get() = MaterialButtonDefaults.ExtraLargeContainerHeight

    /**
     * 按钮 IconSize 的默认尺寸。
     */
    val IconSize: Dp
        get() = MaterialButtonDefaults.IconSize

    /**
     * 按钮 ExtraSmallIconSize 的默认尺寸。
     */
    val ExtraSmallIconSize: Dp
        get() = MaterialButtonDefaults.ExtraSmallIconSize

    /**
     * 按钮 SmallIconSize 的默认尺寸。
     */
    val SmallIconSize: Dp
        get() = MaterialButtonDefaults.SmallIconSize

    /**
     * 按钮 MediumIconSize 的默认尺寸。
     */
    val MediumIconSize: Dp
        get() = MaterialButtonDefaults.MediumIconSize

    /**
     * 按钮 LargeIconSize 的默认尺寸。
     */
    val LargeIconSize: Dp
        get() = MaterialButtonDefaults.LargeIconSize

    /**
     * 按钮 ExtraLargeIconSize 的默认尺寸。
     */
    val ExtraLargeIconSize: Dp
        get() = MaterialButtonDefaults.ExtraLargeIconSize

    /**
     * 按钮 IconSpacing 的默认尺寸。
     */
    val IconSpacing: Dp
        get() = MaterialButtonDefaults.IconSpacing

    /**
     * 按钮 ExtraSmallIconSpacing 的默认尺寸。
     */
    val ExtraSmallIconSpacing: Dp
        get() = MaterialButtonDefaults.ExtraSmallIconSpacing

    /**
     * 按钮 MediumIconSpacing 的默认尺寸。
     */
    val MediumIconSpacing: Dp
        get() = MaterialButtonDefaults.MediumIconSpacing

    /**
     * 按钮 LargeIconSpacing 的默认尺寸。
     */
    val LargeIconSpacing: Dp
        get() = MaterialButtonDefaults.LargeIconSpacing

    /**
     * 按钮 ExtraLargeIconSpacing 的默认尺寸。
     */
    val ExtraLargeIconSpacing: Dp
        get() = MaterialButtonDefaults.ExtraLargeIconSpacing

    /**
     * 按钮 squareShape 的默认形状。
     */
    val squareShape: Shape
        @Composable
        get() = MaterialButtonDefaults.squareShape

    /**
     * 按钮 pressedShape 的默认形状。
     */
    val pressedShape: Shape
        @Composable
        get() = MaterialButtonDefaults.pressedShape

    /**
     * 按钮 extraSmallPressedShape 的默认形状。
     */
    val extraSmallPressedShape: Shape
        @Composable
        get() = MaterialButtonDefaults.extraSmallPressedShape

    /**
     * 按钮 mediumPressedShape 的默认形状。
     */
    val mediumPressedShape: Shape
        @Composable
        get() = MaterialButtonDefaults.mediumPressedShape

    /**
     * 按钮 largePressedShape 的默认形状。
     */
    val largePressedShape: Shape
        @Composable
        get() = MaterialButtonDefaults.largePressedShape

    /**
     * 按钮 extraLargePressedShape 的默认形状。
     */
    val extraLargePressedShape: Shape
        @Composable
        get() = MaterialButtonDefaults.extraLargePressedShape

    /**
     * 按钮 shape 的默认形状。
     */
    val shape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialButtonDefaults.shape
        }

    /**
     * 按钮 elevatedShape 的默认形状。
     */
    val elevatedShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialButtonDefaults.elevatedShape
        }

    /**
     * 按钮 filledTonalShape 的默认形状。
     */
    val filledTonalShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialButtonDefaults.filledTonalShape
        }

    /**
     * 按钮 outlinedShape 的默认形状。
     */
    val outlinedShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialButtonDefaults.outlinedShape
        }

    /**
     * 按钮 textShape 的默认形状。
     */
    val textShape: Shape
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            rememberMiuixSquircleShape(MiuixButtonDefaults.CornerRadius)
        } else {
            MaterialButtonDefaults.textShape
        }

    /**
     * 创建按钮的默认交互形状。
     */
    @Composable
    fun shapes(): ButtonShapes {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.shapes()
        }
        val defaultShape = shape
        return MaterialButtonDefaults.shapes(shape = defaultShape, pressedShape = defaultShape)
    }

    /**
     * 创建按钮的交互形状。
     *
     * @param shape 默认形状；为空时使用主题默认值。
     * @param pressedShape 按下时的形状；为空时使用主题默认值。
     */
    @Composable
    fun shapes(shape: Shape? = null, pressedShape: Shape? = null): ButtonShapes {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.shapes(shape, pressedShape)
        }
        val defaultShape = this.shape
        return MaterialButtonDefaults.shapes(
            shape = shape ?: defaultShape,
            pressedShape = pressedShape ?: defaultShape,
        )
    }

    /**
     * 创建填充按钮的默认颜色配置。
     */
    @Composable
    fun buttonColors(): ButtonColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.buttonColors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialButtonDefaults.buttonColors(
            containerColor = scheme.primary,
            contentColor = scheme.onPrimary,
            disabledContainerColor = scheme.disabledPrimaryButton,
            disabledContentColor = scheme.disabledOnPrimaryButton,
        )
    }

    /**
     * 创建填充按钮的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun buttonColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
    ): ButtonColors = buttonColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建阴影按钮的默认颜色配置。
     */
    @Composable
    fun elevatedButtonColors(): ButtonColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.elevatedButtonColors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialButtonDefaults.elevatedButtonColors(
            containerColor = scheme.secondaryVariant,
            contentColor = scheme.onSecondaryVariant,
            disabledContainerColor = scheme.disabledSecondaryVariant,
            disabledContentColor = scheme.disabledOnSecondaryVariant,
        )
    }

    /**
     * 创建阴影按钮的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun elevatedButtonColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
    ): ButtonColors = elevatedButtonColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建填充色调按钮的默认颜色配置。
     */
    @Composable
    fun filledTonalButtonColors(): ButtonColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.filledTonalButtonColors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialButtonDefaults.filledTonalButtonColors(
            containerColor = scheme.secondaryVariant,
            contentColor = scheme.onSecondaryVariant,
            disabledContainerColor = scheme.disabledSecondaryVariant,
            disabledContentColor = scheme.disabledOnSecondaryVariant,
        )
    }

    /**
     * 创建填充色调按钮的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun filledTonalButtonColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
    ): ButtonColors = filledTonalButtonColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建描边按钮的默认颜色配置。
     */
    @Composable
    fun outlinedButtonColors(): ButtonColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.outlinedButtonColors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialButtonDefaults.outlinedButtonColors(
            containerColor = Color.Transparent,
            contentColor = scheme.primary,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = scheme.disabledPrimary,
        )
    }

    /**
     * 创建描边按钮的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun outlinedButtonColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
    ): ButtonColors = outlinedButtonColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建文本按钮的默认颜色配置。
     */
    @Composable
    fun textButtonColors(): ButtonColors {
        if (LocalUiStyle.current != UiStyle.MIUIX) {
            return MaterialButtonDefaults.textButtonColors()
        }
        val scheme = MiuixTheme.colorScheme
        return MaterialButtonDefaults.textButtonColors(
            containerColor = Color.Transparent,
            contentColor = scheme.primary,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = scheme.disabledPrimary,
        )
    }

    /**
     * 创建文本按钮的颜色配置。
     *
     * @param containerColor 启用时的背景色。
     * @param contentColor 启用时的内容色。
     * @param disabledContainerColor 禁用时的背景色。
     * @param disabledContentColor 禁用时的内容色。
     */
    @Composable
    fun textButtonColors(
        containerColor: Color = Color.Unspecified,
        contentColor: Color = Color.Unspecified,
        disabledContainerColor: Color = Color.Unspecified,
        disabledContentColor: Color = Color.Unspecified,
    ): ButtonColors = textButtonColors().copy(
        containerColor = containerColor,
        contentColor = contentColor,
        disabledContainerColor = disabledContainerColor,
        disabledContentColor = disabledContentColor,
    )

    /**
     * 创建填充按钮的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     */
    @Composable
    fun buttonElevation(
        defaultElevation: Dp = 0.dp,
        pressedElevation: Dp = 0.dp,
        focusedElevation: Dp = 0.dp,
        hoveredElevation: Dp = 1.dp,
        disabledElevation: Dp = 0.dp,
    ): ButtonElevation = ButtonElevation(
        defaultElevation = defaultElevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        disabledElevation = disabledElevation,
        materialElevation = MaterialButtonDefaults.buttonElevation(
            defaultElevation, pressedElevation, focusedElevation, hoveredElevation, disabledElevation,
        ),
    )

    /**
     * 创建阴影按钮的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     */
    @Composable
    fun elevatedButtonElevation(
        defaultElevation: Dp = 1.dp,
        pressedElevation: Dp = 1.dp,
        focusedElevation: Dp = 1.dp,
        hoveredElevation: Dp = 3.dp,
        disabledElevation: Dp = 0.dp,
    ): ButtonElevation = ButtonElevation(
        defaultElevation = defaultElevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        disabledElevation = disabledElevation,
        materialElevation = MaterialButtonDefaults.elevatedButtonElevation(
            defaultElevation, pressedElevation, focusedElevation, hoveredElevation, disabledElevation,
        ),
    )

    /**
     * 创建填充色调按钮的阴影配置。
     *
     * @param defaultElevation 默认阴影高度。
     * @param pressedElevation 按下时的阴影高度。
     * @param focusedElevation 获得焦点时的阴影高度。
     * @param hoveredElevation 鼠标悬停时的阴影高度。
     * @param disabledElevation 禁用时的阴影高度。
     */
    @Composable
    fun filledTonalButtonElevation(
        defaultElevation: Dp = 0.dp,
        pressedElevation: Dp = 0.dp,
        focusedElevation: Dp = 0.dp,
        hoveredElevation: Dp = 1.dp,
        disabledElevation: Dp = 0.dp,
    ): ButtonElevation = ButtonElevation(
        defaultElevation = defaultElevation,
        pressedElevation = pressedElevation,
        focusedElevation = focusedElevation,
        hoveredElevation = hoveredElevation,
        disabledElevation = disabledElevation,
        materialElevation = MaterialButtonDefaults.filledTonalButtonElevation(
            defaultElevation, pressedElevation, focusedElevation, hoveredElevation, disabledElevation,
        ),
    )

    /**
     * 描边按钮的默认边框。
     */
    @Suppress("DEPRECATION")
    @Deprecated("使用接收 enabled 参数的重载。")
    val outlinedButtonBorder: BorderStroke
        @Composable get() = MaterialButtonDefaults.outlinedButtonBorder

    /**
     * 创建描边按钮的默认边框。
     *
     * @param enabled 按钮是否启用。
     */
    @Composable
    fun outlinedButtonBorder(enabled: Boolean = true): BorderStroke =
        MaterialButtonDefaults.outlinedButtonBorder(enabled)

    /**
     * 根据按钮高度创建交互形状。
     *
     * @param buttonHeight 按钮高度。
     */
    @Composable
    fun shapesFor(buttonHeight: Dp): ButtonShapes = MaterialButtonDefaults.shapesFor(buttonHeight)

    /**
     * 根据按钮高度和图标位置计算内容内边距。
     *
     * @param buttonHeight 按钮高度。
     * @param hasStartIcon 是否包含起始图标。
     * @param hasEndIcon 是否包含末尾图标。
     */
    fun contentPaddingFor(
        buttonHeight: Dp,
        hasStartIcon: Boolean = false,
        hasEndIcon: Boolean = false,
    ): PaddingValues = MaterialButtonDefaults.contentPaddingFor(buttonHeight, hasStartIcon, hasEndIcon)

    /**
     * 根据按钮高度计算图标尺寸。
     *
     * @param buttonHeight 按钮高度。
     */
    fun iconSizeFor(buttonHeight: Dp): Dp = MaterialButtonDefaults.iconSizeFor(buttonHeight)

    /**
     * 根据按钮高度计算图标与文本间距。
     *
     * @param buttonHeight 按钮高度。
     */
    fun iconSpacingFor(buttonHeight: Dp): Dp = MaterialButtonDefaults.iconSpacingFor(buttonHeight)

    /**
     * 根据按钮高度选择文本样式。
     *
     * @param buttonHeight 按钮高度。
     */
    @Composable
    fun textStyleFor(buttonHeight: Dp): TextStyle = MaterialButtonDefaults.textStyleFor(buttonHeight)
}
