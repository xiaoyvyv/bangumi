package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Badge as MaterialBadge
import androidx.compose.material3.BadgeDefaults as MaterialBadgeDefaults
import androidx.compose.material3.BadgedBox as MaterialBadgedBox
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import top.yukonga.miuix.kmp.basic.Badge as MiuixBadge
import top.yukonga.miuix.kmp.basic.BadgeDefaults as MiuixBadgeDefaults
import top.yukonga.miuix.kmp.basic.BadgedBox as MiuixBadgedBox

/**
 * 徽标的默认值。
 */
object BadgeDefaults {
    /**
     * 当前界面风格的徽标背景色。
     */
    val containerColor: Color
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            MiuixBadgeDefaults.containerColor
        } else {
            MaterialBadgeDefaults.containerColor
        }
}

/**
 * 在内容旁边显示徽标。
 *
 * @param badge 徽标内容。
 * @param modifier 应用于容器的修饰符。
 * @param content 被徽标标记的内容。
 */
@Composable
fun BadgedBox(
    badge: @Composable BoxScope.() -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val preservedBadge = rememberMovableBoxSlot(badge)
    val preservedContent = rememberMovableBoxSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixBadgedBox(preservedBadge, modifier, preservedContent)
    } else {
        MaterialBadgedBox(preservedBadge, modifier, preservedContent)
    }
}

/**
 * 显示徽标及其可选内容。
 *
 * @param modifier 应用于徽标的修饰符。
 * @param containerColor 徽标的背景色。
 * @param contentColor 徽标内容的颜色。
 * @param content 可选的徽标内容。
 */
@Composable
fun Badge(
    modifier: Modifier = Modifier,
    containerColor: Color = BadgeDefaults.containerColor,
    contentColor: Color = if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        containerColor == MiuixBadgeDefaults.containerColor
    ) {
        MiuixBadgeDefaults.contentColor
    } else {
        contentColorFor(containerColor)
    },
    content: @Composable (RowScope.() -> Unit)? = null,
) {
    val preservedContent = rememberMovableOptionalRowSlot(content)
    if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixBadge(
            modifier = modifier,
            containerColor = containerColor,
            contentColor = contentColor,
            content = if (preservedContent == null) null else {
                {
                    CompositionLocalProvider(LocalContentColor provides contentColor) {
                        preservedContent()
                    }
                }
            },
        )
    } else {
        MaterialBadge(modifier, containerColor, contentColor, preservedContent)
    }
}
