package com.xiaoyv.bangumi.shared.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.xiaoyv.bangumi.shared.ui.theme.ContentMarginHalf
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.IconButton
import top.yukonga.miuix.kmp.basic.InputField
import top.yukonga.miuix.kmp.basic.SearchBar
import top.yukonga.miuix.kmp.glass.GlassSearchOverlayDefaults
import top.yukonga.miuix.kmp.glass.glass
import top.yukonga.miuix.kmp.glass.glassShadow
import top.yukonga.miuix.kmp.material.GlassShape
import top.yukonga.miuix.kmp.material.isRuntimeShaderSupported
import top.yukonga.miuix.kmp.theme.MiuixTheme

/**
 * 搜索页使用的 OS4 玻璃搜索栏，查询和提交仍由页面状态持有。
 *
 * 顶栏渐进模糊开启时，搜索框直接采样页面 backdrop；否则退化为带浮起阴影的实心胶囊，
 * 保持相同的 OS4 外形和交互。
 *
 * @param query 当前查询文本。
 * @param label 输入提示。
 * @param searchIcon 提交搜索图标。
 * @param backIcon 返回图标。
 * @param backLabel 返回操作的无障碍描述。
 * @param clearLabel 清空输入的无障碍描述。
 * @param clearIcon 清空输入图标。
 * @param onQueryChange 输入内容变更回调。
 * @param onSearch 提交搜索回调。
 * @param onBack 返回搜索页的上一页。
 */
@Composable
fun BgmSearchInputBar(
    query: String,
    label: String,
    searchIcon: ImageVector,
    backIcon: ImageVector,
    backLabel: String,
    clearLabel: String,
    clearIcon: ImageVector,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val backdrop = LocalGlassBackdrop.current.takeIf {
        LocalTopBarProgressiveBlur.current && isRuntimeShaderSupported()
    }
    val shape = remember { GlassShape(GlassSearchOverlayDefaults.BarHeight / 2) }
    val shadow = GlassSearchOverlayDefaults.shadow()
    val pillModifier = if (backdrop != null) {
        Modifier
            .glassShadow(shape, shadow)
            .glass(
                backdrop = backdrop,
                shape = shape,
                material = GlassSearchOverlayDefaults.material(),
                stroke = GlassSearchOverlayDefaults.stroke(),
                shading = false,
            )
    } else {
        Modifier
            .glassShadow(shape, shadow)
            .background(MiuixTheme.colorScheme.surfaceContainerHigh, CircleShape)
    }

    SearchBar(
        modifier = modifier.fillMaxWidth(),
        expanded = false,
        onExpandedChange = {},
        inputField = {
            Box(modifier = pillModifier) {
                InputField(
                    query = query,
                    onQueryChange = onQueryChange,
                    onSearch = { onSearch() },
                    label = label,
                    expanded = true,
                    onExpandedChange = {},
                    color = Color.Transparent,
                    leadingIcon = {
                        IconButton(onClick = onBack) {
                            Icon(backIcon, contentDescription = backLabel)
                        }
                    },
                    trailingIcon = {
                        Row(Modifier.padding(end = ContentMarginHalf)) {
                            if (query.isNotEmpty()) {
                                IconButton(onClick = { onQueryChange("") }) {
                                    Icon(clearIcon, contentDescription = clearLabel)
                                }
                            }
                            IconButton(onClick = onSearch) {
                                Icon(searchIcon, contentDescription = label)
                            }
                        }
                    },
                )
            }
        },
    ) {}
}
