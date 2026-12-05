package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.TextFieldLabelScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState

/**
 * 在组件实现之间移动无参数插槽，并保留插槽内部的组合状态。
 *
 * @param content 当前插槽内容。
 * @return 可在不同组件实现中调用的插槽。
 */
@Composable
internal fun rememberMovableSlot(content: @Composable () -> Unit): @Composable () -> Unit {
    val currentContent by rememberUpdatedState(content)
    return remember { movableContentOf { currentContent() } }
}

/**
 * 在组件实现之间移动可选插槽，并保留插槽是否为空的语义。
 *
 * @param content 当前可选插槽内容。
 * @return 可移动的插槽；未提供内容时返回空值。
 */
@Composable
internal fun rememberMovableOptionalSlot(
    content: @Composable (() -> Unit)?,
): @Composable (() -> Unit)? {
    if (content == null) return null
    return rememberMovableSlot(content)
}

/**
 * 在组件实现之间移动带参数的插槽，并保留插槽内部的组合状态。
 *
 * @param content 当前插槽内容。
 * @return 可接收当前参数并在不同组件实现中调用的插槽。
 */
@Composable
internal fun <T> rememberMovableSlot(content: @Composable (T) -> Unit): @Composable (T) -> Unit {
    val currentContent by rememberUpdatedState(content)
    return remember { movableContentOf<T> { value -> currentContent(value) } }
}

/**
 * 在组件实现之间移动行布局插槽，并保留插槽内部的组合状态。
 *
 * @param content 当前行布局插槽内容。
 * @return 可在当前行布局作用域内调用的插槽。
 */
@Composable
internal fun rememberMovableRowSlot(
    content: @Composable RowScope.() -> Unit,
): @Composable RowScope.() -> Unit {
    val movableContent = rememberMovableSlot<RowScope> { scope -> content(scope) }
    return { movableContent(this) }
}

/**
 * 在组件实现之间移动可选的行布局插槽。
 *
 * @param content 当前行布局插槽内容。
 * @return 可移动的插槽；未提供内容时返回空值。
 */
@Composable
internal fun rememberMovableOptionalRowSlot(
    content: @Composable (RowScope.() -> Unit)?,
): @Composable (RowScope.() -> Unit)? {
    if (content == null) return null
    val currentContent by rememberUpdatedState(content)
    val movableContent = remember {
        movableContentOf<RowScope> { scope -> currentContent(scope) }
    }
    return { movableContent(this) }
}

/**
 * 在组件实现之间移动可选的输入框标签插槽。
 *
 * @param content 当前标签插槽内容。
 * @return 可移动的标签插槽；未提供内容时返回空值。
 */
@Composable
internal fun rememberMovableOptionalLabelSlot(
    content: @Composable (TextFieldLabelScope.() -> Unit)?,
): @Composable (TextFieldLabelScope.() -> Unit)? {
    if (content == null) return null
    val currentContent by rememberUpdatedState(content)
    val movableContent = remember {
        movableContentOf<TextFieldLabelScope> { scope -> currentContent(scope) }
    }
    return { movableContent(this) }
}

/**
 * 在组件实现之间移动盒子布局插槽，并保留插槽内部的组合状态。
 *
 * @param content 当前盒子布局插槽内容。
 * @return 可在当前盒子布局作用域内调用的插槽。
 */
@Composable
internal fun rememberMovableBoxSlot(
    content: @Composable BoxScope.() -> Unit,
): @Composable BoxScope.() -> Unit {
    val movableContent = rememberMovableSlot<BoxScope> { scope -> content(scope) }
    return { movableContent(this) }
}

/**
 * 在组件实现之间移动列布局插槽，并保留插槽内部的组合状态。
 *
 * @param content 当前列布局插槽内容。
 * @return 可在当前列布局作用域内调用的插槽。
 */
@Composable
internal fun rememberMovableColumnSlot(
    content: @Composable ColumnScope.() -> Unit,
): @Composable ColumnScope.() -> Unit {
    val movableContent = rememberMovableSlot<ColumnScope> { scope -> content(scope) }
    return { movableContent(this) }
}
