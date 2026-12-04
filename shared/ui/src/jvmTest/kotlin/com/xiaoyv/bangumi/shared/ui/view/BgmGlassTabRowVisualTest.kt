@file:OptIn(androidx.compose.ui.ExperimentalComposeUiApi::class)

package com.xiaoyv.bangumi.shared.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.shared.ui.component.pager.BgmTabHorizontalPager
import com.xiaoyv.bangumi.shared.ui.component.tab.ComposeTextTab
import com.xiaoyv.bangumi.shared.ui.view.navigation.floatingContentPadding
import kotlinx.collections.immutable.persistentListOf
import com.xiaoyv.bangumi.shared.core.types.settings.SettingTheme
import com.xiaoyv.bangumi.shared.core.types.settings.SettingUiStyle
import com.xiaoyv.bangumi.shared.data.manager.shared.LocalSharedState
import com.xiaoyv.bangumi.shared.data.manager.shared.SharedState
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeSetting
import com.xiaoyv.bangumi.shared.ui.theme.BgmAppTheme
import java.io.File
import org.jetbrains.skia.EncodedImageFormat
import top.yukonga.miuix.kmp.glass.GlassTabRowDefaults
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.utils.WindowNavigationEventScope
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * 验证 OS4 玻璃标签栏在短标签和可滚动长标签下都能保持预期宽度与高度。
 */
class BgmGlassTabRowVisualTest {
    @Test
    fun glassTabRowFitsFixedAndScrollableContent() {
        val scenarios = listOf(
            // 二级标签：主色配色。
            Triple("fixed", listOf("动画", "书籍", "音乐"), false),
            Triple("scrollable", listOf("全部", "动画", "书籍", "音乐", "游戏", "三次元", "最高人气", "最新创建"), false),
            // 三级标签：白/灰 neutral 配色。
            Triple("neutral", listOf("全部", "动画", "书籍", "音乐", "游戏"), true),
        )
        for (dark in listOf(false, true)) {
            for ((name, tabs, neutral) in scenarios) {
                var bounds = Rect.Zero
                val settings = ComposeSetting(
                    ui = ComposeSetting.UIConfig(style = SettingUiStyle.MIUIX, theme = if (dark) SettingTheme.DARK else SettingTheme.LIGHT),
                )
                val scene = ImageComposeScene(width = 390, height = 120, density = Density(1f)) {
                    CompositionLocalProvider(LocalSharedState provides SharedState(settings = settings)) {
                        BgmAppTheme(modifier = Modifier.fillMaxSize()) {
                            WindowNavigationEventScope {
                                Box(Modifier.fillMaxSize().background(MiuixTheme.colorScheme.surface).padding(top = 24.dp)) {
                                    BgmScrollableGlassTabRow(
                                        tabs = tabs,
                                        selectedIndex = 1,
                                        onSelect = {},
                                        backdrop = null,
                                        modifier = Modifier.onGloballyPositioned { bounds = it.boundsInRoot() },
                                        height = if (neutral) GlassTabRowDefaults.NeutralHeight else GlassTabRowDefaults.Height,
                                        colors = if (neutral) GlassTabRowDefaults.neutralColors() else GlassTabRowDefaults.primaryColors(),
                                    )
                                }
                            }
                        }
                    }
                }
                try {
                    repeat(24) { scene.render(it * 16_666_667L).close() }
                    assertEquals(390f, bounds.width)
                    assertTrue(bounds.height in 50f..65f, "unexpected tab row height: ${bounds.height}")
                    scene.render(400_000_000L).use { image ->
                        requireNotNull(image.encodeToData(EncodedImageFormat.PNG)).use { encoded ->
                            val output = File("build/reports/miuix-visual/tab-${if (dark) "dark" else "light"}-$name.png")
                            output.parentFile.mkdirs()
                            output.writeBytes(encoded.bytes)
                        }
                    }
                } finally {
                    scene.close()
                }
            }
        }
    }

    /**
     * 验证悬浮模式下标签栏钉在顶部，列表内容向后让出标签栏高度。
     */
    @Test
    fun floatingGlassTabRowPinsAboveContent() {
        for (dark in listOf(false, true)) {
            var firstItemBounds = Rect.Zero
            val settings = ComposeSetting(
                ui = ComposeSetting.UIConfig(style = SettingUiStyle.MIUIX, theme = if (dark) SettingTheme.DARK else SettingTheme.LIGHT),
            )
            val scene = ImageComposeScene(width = 390, height = 480, density = Density(1f)) {
                CompositionLocalProvider(LocalSharedState provides SharedState(settings = settings)) {
                    BgmAppTheme(modifier = Modifier.fillMaxSize()) {
                        WindowNavigationEventScope {
                            Box(Modifier.fillMaxSize().background(MiuixTheme.colorScheme.surface)) {
                                BgmTabHorizontalPager(
                                    modifier = Modifier.fillMaxSize(),
                                    tabs = persistentListOf(
                                        ComposeTextTab(0, labelText = "动画"),
                                        ComposeTextTab(1, labelText = "书籍"),
                                        ComposeTextTab(2, labelText = "音乐"),
                                    ),
                                    floating = true,
                                ) {
                                    LazyColumn(contentPadding = floatingContentPadding(PaddingValues())) {
                                        items(30) { index ->
                                            Box(
                                                Modifier
                                                    .fillMaxWidth()
                                                    .height(48.dp)
                                                    .then(
                                                        if (index == 0) Modifier.onGloballyPositioned { firstItemBounds = it.boundsInRoot() }
                                                        else Modifier
                                                    )
                                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            try {
                repeat(24) { scene.render(it * 16_666_667L).close() }
                // 悬浮标签栏钉在顶部，首个列表项让出标签栏高度。
                assertTrue(firstItemBounds.top in 45f..70f, "first item must clear floating tab row: ${firstItemBounds.top}")
                scene.render(400_000_000L).use { image ->
                    requireNotNull(image.encodeToData(EncodedImageFormat.PNG)).use { encoded ->
                        val output = File("build/reports/miuix-visual/tab-${if (dark) "dark" else "light"}-floating.png")
                        output.parentFile.mkdirs()
                        output.writeBytes(encoded.bytes)
                    }
                }
            } finally {
                scene.close()
            }
        }
    }
}
