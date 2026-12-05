package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold as MaterialScaffold
import androidx.compose.material3.ScaffoldDefaults as MaterialScaffoldDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 页面悬浮操作按钮的位置。
 */
typealias FabPosition = androidx.compose.material3.FabPosition

/**
 * 页面容器的默认值。
 */
object ScaffoldDefaults {
    /**
     * 内容区域默认使用的窗口内边距。
     */
    val contentWindowInsets: WindowInsets
        @Composable
        get() = if (LocalUiStyle.current == UiStyle.MIUIX) {
            WindowInsets.systemBars.union(WindowInsets.displayCutout)
        } else {
            MaterialScaffoldDefaults.contentWindowInsets
        }
}

/**
 * 提供页面结构以及顶部栏、底部栏和悬浮按钮等内容插槽。
 *
 * @param modifier 应用于页面容器的修饰符。
 * @param topBar 页面顶部栏。
 * @param bottomBar 页面底部栏。
 * @param snackbarHost 显示提示消息的容器。
 * @param floatingActionButton 页面悬浮操作按钮。
 * @param floatingActionButtonPosition 悬浮操作按钮的位置。
 * @param containerColor 页面背景色。
 * @param contentColor 页面内容的默认颜色。
 * @param contentWindowInsets 应用于内容区域的窗口内边距。
 * @param content 接收页面内边距的主要内容。
 */
@Composable
fun Scaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    snackbarHost: @Composable () -> Unit = {},
    floatingActionButton: @Composable () -> Unit = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    containerColor: Color = if (LocalUiStyle.current == UiStyle.MIUIX) {
        MiuixTheme.colorScheme.surface
    } else {
        MaterialTheme.colorScheme.background
    },
    contentColor: Color = if (
        LocalUiStyle.current == UiStyle.MIUIX &&
        containerColor == MiuixTheme.colorScheme.surface
    ) {
        MiuixTheme.colorScheme.onSurface
    } else {
        contentColorFor(containerColor)
    },
    contentWindowInsets: WindowInsets = ScaffoldDefaults.contentWindowInsets,
    content: @Composable (PaddingValues) -> Unit,
) {
    CompositionLocalProvider(LocalMiuixContentColor provides contentColor) {
        MaterialScaffold(
            modifier = modifier,
            topBar = topBar,
            bottomBar = bottomBar,
            snackbarHost = snackbarHost,
            floatingActionButton = floatingActionButton,
            floatingActionButtonPosition = floatingActionButtonPosition,
            containerColor = containerColor,
            contentColor = contentColor,
            contentWindowInsets = contentWindowInsets,
            content = content,
        )
    }
}
