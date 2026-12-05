package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.LocalAbsoluteTonalElevation
import androidx.compose.material3.TextFieldLabelPosition
import androidx.compose.material3.LocalTonalElevationEnabled
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveComponentOverrideApi
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy as rememberMaterialListDetailSceneStrategy
import com.xiaoyv.bangumi.shared.ui.components.LocalNavigationSuiteScaffoldOverride
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteScaffold
import com.xiaoyv.bangumi.shared.ui.components.NavigationSuiteType
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.click
import androidx.compose.ui.test.longClick
import androidx.compose.ui.test.performSemanticsAction
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.swipeUp
import androidx.compose.ui.test.swipeDown
import androidx.compose.ui.test.swipeRight
import androidx.compose.ui.test.swipeLeft
import androidx.compose.ui.test.swipe
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionOnScreen
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.PopupProperties
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import top.yukonga.miuix.kmp.squircle.squircleBackground
import top.yukonga.miuix.kmp.theme.LocalDismissState
import top.yukonga.miuix.kmp.theme.LocalContentColor as LocalMiuixContentColor

@OptIn(ExperimentalTestApi::class)
class UiStyleTest {
    @Test
    fun miuixThemeUsesItsPrimaryColorForSurfaceTint() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var tint = Color.Unspecified
        var miuixPrimary = Color.Unspecified

        setContent {
            MaterialTheme(
                colorScheme = androidx.compose.material3.lightColorScheme(
                    primary = Color.Magenta,
                    surfaceTint = Color.Magenta,
                ),
            ) {
                ProvideUiStyle(style = style, darkTheme = false) {
                    tint = MaterialTheme.colorScheme.surfaceTint
                    if (style == UiStyle.MIUIX) {
                        miuixPrimary = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.primary
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(Color.Magenta, tint)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(miuixPrimary, tint)
            style = UiStyle.MATERIAL
        }
        runOnIdle { assertEquals(Color.Magenta, tint) }
    }

    @Test
    fun pullToRefreshIndicatorDefaultsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var container = Color.Unspecified
        var foreground = Color.Unspecified
        var materialContainer = Color.Unspecified
        var materialForeground = Color.Unspecified

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    container = PullToRefreshDefaults.indicatorContainerColor
                    foreground = PullToRefreshDefaults.indicatorColor
                    if (style == UiStyle.MATERIAL) {
                        materialContainer = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.indicatorContainerColor
                        materialForeground = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.indicatorColor
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(materialContainer, container)
            assertEquals(materialForeground, foreground)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(Color.Transparent, container)
            assertEquals(top.yukonga.miuix.kmp.basic.PullToRefreshDefaults.color, foreground)
        }
    }

    @Test
    fun dividerThicknessRemainsAccessibleOutsideComposition() {
        assertEquals(androidx.compose.material3.DividerDefaults.Thickness, DividerDefaults.Thickness)
    }

    @Test
    fun dividerDefaultsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var thickness = 0.dp

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    thickness = DividerDefaults.currentThickness
                }
            }
        }

        runOnIdle {
            assertEquals(androidx.compose.material3.DividerDefaults.Thickness, thickness)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(top.yukonga.miuix.kmp.basic.DividerDefaults.Thickness, thickness)
        }
    }

    @Test
    fun miuixRadioButtonCustomUnselectedColorFitsIndicator() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    RadioButton(
                        selected = false,
                        onClick = {},
                        modifier = Modifier.size(80.dp).testTag("自定义单选按钮"),
                        colors = RadioButtonDefaults.colors(unselectedColor = Color.Red),
                    )
                }
            }
        }

        val pixels = onNodeWithTag("自定义单选按钮").captureToImage().toPixelMap()
        var left = pixels.width
        var right = -1
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.red > 0.8f && color.green < 0.2f && color.blue < 0.2f) {
                    left = minOf(left, x)
                    right = maxOf(right, x)
                }
            }
        }
        assertTrue(right >= left)
    }

    @Test
    fun styleThemeTracksDarkModeAndRestoresMaterialColors() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MIUIX)
        var dark by mutableStateOf(false)
        var background = Color.Unspecified
        var expectedMiuixBackground = Color.Unspecified
        setContent {
            MaterialTheme(colorScheme = androidx.compose.material3.lightColorScheme(background = Color.Magenta)) {
                ProvideUiStyle(style = style, darkTheme = dark) {
                    background = MaterialTheme.colorScheme.background
                    if (style == UiStyle.MIUIX) {
                        expectedMiuixBackground = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.background
                    }
                    Column {
                        Button(onClick = { dark = !dark }) { Text("切换深色") }
                        Button(onClick = { style = UiStyle.MATERIAL }) { Text("恢复 Material") }
                    }
                }
            }
        }
        val lightBackground = background
        runOnIdle { assertEquals(expectedMiuixBackground, background) }
        onNodeWithText("切换深色").performClick()
        runOnIdle {
            assertEquals(expectedMiuixBackground, background)
            assertTrue(background != lightBackground)
        }
        onNodeWithText("恢复 Material").performClick()
        runOnIdle { assertEquals(Color.Magenta, background) }
    }

    @Test
    fun materialComponentsMatchNativeRenderingInBothThemes() = runComposeUiTest {
        var dark by mutableStateOf(false)
        setContent {
            val colors = if (dark) {
                androidx.compose.material3.darkColorScheme()
            } else {
                androidx.compose.material3.lightColorScheme()
            }
            MaterialTheme(colorScheme = colors) {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = dark) {
                    Column {
                        Button(onClick = { dark = !dark }) { Text("切换对照主题") }
                        Box(Modifier.testTag("公共按钮")) { Button(onClick = {}) { Text("按钮") } }
                        Box(Modifier.testTag("原生按钮")) {
                            androidx.compose.material3.Button(onClick = {}) { androidx.compose.material3.Text("按钮") }
                        }
                        Box(Modifier.testTag("公共复选框")) { Checkbox(checked = true, onCheckedChange = {}) }
                        Box(Modifier.testTag("原生复选框")) {
                            androidx.compose.material3.Checkbox(checked = true, onCheckedChange = {})
                        }
                        Box(Modifier.testTag("公共开关")) { Switch(checked = true, onCheckedChange = {}) }
                        Box(Modifier.testTag("原生开关")) {
                            androidx.compose.material3.Switch(checked = true, onCheckedChange = {})
                        }
                        Box(Modifier.testTag("公共输入框")) {
                            OutlinedTextField(value = "测试", onValueChange = {}, label = { Text("标签") })
                        }
                        Box(Modifier.testTag("原生输入框")) {
                            androidx.compose.material3.OutlinedTextField(
                                value = "测试",
                                onValueChange = {},
                                label = { androidx.compose.material3.Text("标签") },
                            )
                        }
                    }
                }
            }
        }
        fun assertSameRendering(actualTag: String, nativeTag: String) {
            val actual = onNodeWithTag(actualTag).captureToImage().toPixelMap()
            val native = onNodeWithTag(nativeTag).captureToImage().toPixelMap()
            assertEquals(native.width, actual.width, actualTag)
            assertEquals(native.height, actual.height, actualTag)
            for (y in 0 until actual.height) {
                for (x in 0 until actual.width) {
                    assertEquals(native[x, y], actual[x, y], "$actualTag ($x, $y)")
                }
            }
        }
        repeat(2) { index ->
            assertSameRendering("公共按钮", "原生按钮")
            assertSameRendering("公共复选框", "原生复选框")
            assertSameRendering("公共开关", "原生开关")
            assertSameRendering("公共输入框", "原生输入框")
            if (index == 0) onNodeWithText("切换对照主题").performClick()
        }
    }

    @Test
    fun materialProgressDefaultsMatchNativeColors() = runComposeUiTest {
        var actual = emptyList<Color>()
        var expected = emptyList<Color>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    actual = listOf(
                        ProgressIndicatorDefaults.linearColor,
                        ProgressIndicatorDefaults.linearTrackColor,
                        ProgressIndicatorDefaults.circularColor,
                        ProgressIndicatorDefaults.circularDeterminateTrackColor,
                        ProgressIndicatorDefaults.circularIndeterminateTrackColor,
                    )
                    expected = listOf(
                        androidx.compose.material3.ProgressIndicatorDefaults.linearColor,
                        androidx.compose.material3.ProgressIndicatorDefaults.linearTrackColor,
                        androidx.compose.material3.ProgressIndicatorDefaults.circularColor,
                        androidx.compose.material3.ProgressIndicatorDefaults.circularDeterminateTrackColor,
                        androidx.compose.material3.ProgressIndicatorDefaults.circularIndeterminateTrackColor,
                    )
                }
            }
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun miuixLinearProgressDefaultsMatchNativeRendering() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        LinearProgressIndicator(
                            progress = { 0.5f },
                            modifier = Modifier.width(160.dp).testTag("公共默认进度"),
                        )
                        top.yukonga.miuix.kmp.basic.LinearProgressIndicator(
                            progress = { 0.5f },
                            modifier = Modifier.width(160.dp).testTag("原生默认进度"),
                        )
                    }
                }
            }
        }
        val actual = onNodeWithTag("公共默认进度").captureToImage().toPixelMap()
        val native = onNodeWithTag("原生默认进度").captureToImage().toPixelMap()
        assertEquals(native.width, actual.width)
        assertEquals(native.height, actual.height)
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                assertEquals(native[x, y], actual[x, y], "进度像素 ($x, $y)")
            }
        }
    }

    @Test
    fun miuixLinearProgressKeepsCustomDrawingAndSemantics() = runComposeUiTest {
        var stopDrawn = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LinearProgressIndicator(
                        progress = { 0.5f },
                        modifier = Modifier.width(200.dp).height(10.dp).testTag("自定义进度"),
                        color = Color.Red,
                        trackColor = Color.Blue,
                        strokeCap = StrokeCap.Square,
                        gapSize = 0.dp,
                        drawStopIndicator = { stopDrawn = true },
                    )
                }
            }
        }
        val node = onNodeWithTag("自定义进度")
        node.assert(
            SemanticsMatcher.expectValue(
                SemanticsProperties.ProgressBarRangeInfo,
                ProgressBarRangeInfo(0.5f, 0f..1f),
            ),
        )
        val pixels = node.captureToImage().toPixelMap()
        val progressPixel = pixels[pixels.width / 4, pixels.height / 2]
        val trackPixel = pixels[pixels.width * 3 / 4, pixels.height / 2]
        assertTrue(progressPixel.red > 0.8f && progressPixel.blue < 0.2f)
        assertTrue(trackPixel.blue > 0.8f && trackPixel.red < 0.2f)
        runOnIdle { assertTrue(stopDrawn) }
    }

    @Test
    fun miuixCircularProgressKeepsCustomStrokeGapAndSemantics() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    CircularProgressIndicator(
                        progress = { 0.5f },
                        modifier = Modifier.size(80.dp).testTag("自定义圆形进度"),
                        color = Color.Red,
                        trackColor = Color.Blue,
                        strokeWidth = 10.dp,
                        strokeCap = StrokeCap.Butt,
                        gapSize = 8.dp,
                    )
                }
            }
        }
        val node = onNodeWithTag("自定义圆形进度")
        node.assert(
            SemanticsMatcher.expectValue(
                SemanticsProperties.ProgressBarRangeInfo,
                ProgressBarRangeInfo(0.5f, 0f..1f),
            ),
        )
        val pixels = node.captureToImage().toPixelMap()
        val progressPixel = pixels[pixels.width - pixels.width / 16, pixels.height / 2]
        val trackPixel = pixels[pixels.width / 16, pixels.height / 2]
        assertTrue(progressPixel.red > 0.8f && progressPixel.blue < 0.2f)
        assertTrue(trackPixel.blue > 0.8f && trackPixel.red < 0.2f)
        val gapPixel = pixels[pixels.width * 9 / 20, pixels.height / 16]
        val backgroundPixel = pixels[pixels.width / 2, pixels.height / 2]
        assertEquals(backgroundPixel, gapPixel)
    }

    @Test
    fun miuixIndeterminateProgressKeepsCustomColorsAndAnimation() = runComposeUiTest {
        mainClock.autoAdvance = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        LinearProgressIndicator(
                            modifier = Modifier.width(200.dp).height(10.dp).testTag("不确定线性进度"),
                            color = Color.Red,
                            trackColor = Color.Blue,
                            strokeCap = StrokeCap.Butt,
                            gapSize = 8.dp,
                        )
                        CircularProgressIndicator(
                            modifier = Modifier.size(80.dp).testTag("不确定圆形进度"),
                            color = Color.Red,
                            trackColor = Color.Blue,
                            strokeWidth = 10.dp,
                            strokeCap = StrokeCap.Butt,
                            gapSize = 8.dp,
                        )
                    }
                }
            }
        }
        mainClock.advanceTimeBy(100)
        for (tag in listOf("不确定线性进度", "不确定圆形进度")) {
            onNodeWithTag(tag).assert(
                SemanticsMatcher.expectValue(
                    SemanticsProperties.ProgressBarRangeInfo,
                    ProgressBarRangeInfo.Indeterminate,
                ),
            )
            val before = onNodeWithTag(tag).captureToImage().toPixelMap()
            mainClock.advanceTimeBy(350)
            val after = onNodeWithTag(tag).captureToImage().toPixelMap()
            var changed = 0
            var red = 0
            var blue = 0
            for (y in 0 until after.height) {
                for (x in 0 until after.width) {
                    if (before[x, y] != after[x, y]) changed += 1
                    val pixel = after[x, y]
                    if (pixel.red > 0.8f && pixel.blue < 0.2f) red += 1
                    if (pixel.blue > 0.8f && pixel.red < 0.2f) blue += 1
                }
            }
            assertTrue(changed > 0)
            assertTrue(red > 0 && blue > 0)
        }
    }

    @Test
    fun miuixCustomSwitchSupportsRtlDragAndDisabledState() = runComposeUiTest {
        var checked by mutableStateOf(false)
        var enabled by mutableStateOf(true)
        var changes = 0

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Switch(
                            checked = checked,
                            onCheckedChange = {
                                checked = it
                                changes += 1
                            },
                            modifier = Modifier.testTag("右到左自定义开关"),
                            enabled = enabled,
                            colors = SwitchDefaults.colors(uncheckedTrackColor = Color.Blue),
                        )
                    }
                }
            }
        }

        onNodeWithTag("右到左自定义开关").assertIsOff().performTouchInput { swipeLeft() }
        onNodeWithTag("右到左自定义开关").assertIsOn()
        runOnIdle {
            assertEquals(1, changes)
            enabled = false
        }
        onNodeWithTag("右到左自定义开关").assertIsNotEnabled().performTouchInput { click() }
        runOnIdle {
            assertTrue(checked)
            assertEquals(1, changes)
        }
    }

    @Test
    fun settingRowSwitchTriggersOneUpdateInBothStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var checked by mutableStateOf(false)
        var changes = 0

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        SegmentedListItem(
                            onClick = {
                                checked = !checked
                                changes += 1
                            },
                            shapes = ListItemDefaults.segmentedShapes(index = 0, count = 1),
                            trailingContent = {
                                Switch(
                                    checked = checked,
                                    onCheckedChange = {
                                        checked = it
                                        changes += 1
                                    },
                                    modifier = Modifier.testTag("设置行开关"),
                                )
                            },
                        ) {
                            Text("设置行内容")
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) {
                            Text("切换设置行风格")
                        }
                    }
                }
            }
        }

        onNodeWithTag("设置行开关").performTouchInput { click() }
        runOnIdle {
            assertTrue(checked)
            assertEquals(1, changes)
        }
        onNodeWithText("切换设置行风格").performClick()
        onNodeWithTag("设置行开关").performTouchInput { click() }
        runOnIdle {
            assertTrue(!checked)
            assertEquals(2, changes)
        }
        onNodeWithText("设置行内容").performTouchInput { click() }
        runOnIdle {
            assertTrue(checked)
            assertEquals(3, changes)
        }
    }

    @Test
    fun miuixDefaultSwitchDoesNotChangeWhenDisabled() = runComposeUiTest {
        var changes = 0

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Switch(
                        checked = false,
                        onCheckedChange = { changes += 1 },
                        modifier = Modifier.testTag("禁用的默认开关"),
                        enabled = false,
                    )
                }
            }
        }

        onNodeWithTag("禁用的默认开关").assertIsNotEnabled().performTouchInput { click() }
        onNodeWithTag("禁用的默认开关").performTouchInput { swipeRight() }
        onNodeWithTag("禁用的默认开关").assertIsOff()
        runOnIdle { assertEquals(0, changes) }
    }

    @Test
    fun miuixSwitchKeepsThumbColorsAndInteractions() = runComposeUiTest {
        var checked by mutableStateOf(false)
        var pressObserved by mutableStateOf(false)
        val source = MutableInteractionSource()

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(source) {
                        source.interactions.collect { interaction ->
                            if (interaction is PressInteraction.Press) pressObserved = true
                        }
                    }
                    Switch(
                        checked = checked,
                        onCheckedChange = { checked = it },
                        modifier = Modifier.testTag("自定义开关"),
                        thumbContent = { Box(Modifier.size(8.dp).background(Color.Green)) },
                        colors = SwitchDefaults.colors(uncheckedTrackColor = Color.Blue),
                        interactionSource = source,
                    )
                }
            }
        }

        val pixels = onNodeWithTag("自定义开关").assertIsOff().captureToImage().toPixelMap()
        var bluePixels = 0
        var greenPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.blue > 0.8f && color.red < 0.2f) bluePixels += 1
                if (color.green > 0.8f && color.red < 0.2f) greenPixels += 1
            }
        }
        assertTrue(bluePixels > 0)
        assertTrue(greenPixels > 0)
        onNodeWithTag("自定义开关").performTouchInput { click() }
        onNodeWithTag("自定义开关").assertIsOn()
        runOnIdle { assertTrue(pressObserved) }
        onNodeWithTag("自定义开关").performClick()
        onNodeWithTag("自定义开关").performTouchInput { swipeRight() }
        onNodeWithTag("自定义开关").assertIsOn()
    }

    @Test
    fun materialAndMiuixPreserveContentAndInteractions() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var checked by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Button(
                            onClick = {
                                style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                            },
                        ) {
                            Text("切换风格")
                        }
                        Switch(checked = checked, onCheckedChange = { checked = it })
                        Text(if (checked) "已开启" else "已关闭")
                    }
                }
            }
        }

        onNodeWithText("切换风格").assertIsDisplayed().performClick()
        onNodeWithText("切换风格").assertIsDisplayed()
        onNodeWithText("已关闭").assertIsDisplayed()
        onNode(
            hasClickAction() and
                SemanticsMatcher.expectValue(SemanticsProperties.ToggleableState, ToggleableState.Off),
        ).performClick()
        onNodeWithText("已开启").assertIsDisplayed()
        onNode(SemanticsMatcher.expectValue(SemanticsProperties.ToggleableState, ToggleableState.On)).assertIsOn()
        onNodeWithText("切换风格").performClick()
        onNodeWithText("已开启").assertIsDisplayed()
    }

    @Test
    fun switchDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: SwitchColors? = null
        var material: SwitchColors? = null
        var expectedUncheckedTrack = Color.Unspecified
        var expectedCheckedThumb = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = SwitchDefaults.colors(checkedTrackColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        material = androidx.compose.material3.SwitchDefaults.colors(
                            checkedTrackColor = Color.Red,
                        )
                    } else {
                        expectedUncheckedTrack =
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.secondary
                        expectedCheckedThumb =
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.onPrimary
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(Color.Red, actual?.checkedTrackColor)
            assertEquals(expectedUncheckedTrack, actual?.uncheckedTrackColor)
            assertEquals(expectedCheckedThumb, actual?.checkedThumbColor)
            assertEquals(Color.Transparent, actual?.uncheckedBorderColor)
        }
    }

    @Test
    fun buttonDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<ButtonColors>()
        var material = emptyList<ButtonColors>()
        var expectedPrimaryDisabled = Color.Unspecified
        var expectedSecondaryDisabled = Color.Unspecified
        var expectedTextDisabled = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = listOf(
                        ButtonDefaults.buttonColors(containerColor = Color.Red),
                        ButtonDefaults.elevatedButtonColors(containerColor = Color.Red),
                        ButtonDefaults.filledTonalButtonColors(containerColor = Color.Red),
                        ButtonDefaults.outlinedButtonColors(containerColor = Color.Red),
                        ButtonDefaults.textButtonColors(containerColor = Color.Red),
                    )
                    if (style == UiStyle.MATERIAL) {
                        material = listOf(
                            androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Color.Red),
                            androidx.compose.material3.ButtonDefaults.elevatedButtonColors(containerColor = Color.Red),
                            androidx.compose.material3.ButtonDefaults.filledTonalButtonColors(containerColor = Color.Red),
                            androidx.compose.material3.ButtonDefaults.outlinedButtonColors(containerColor = Color.Red),
                            androidx.compose.material3.ButtonDefaults.textButtonColors(containerColor = Color.Red),
                        )
                    } else {
                        val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                        expectedPrimaryDisabled = scheme.disabledPrimaryButton
                        expectedSecondaryDisabled = scheme.disabledSecondaryVariant
                        expectedTextDisabled = scheme.disabledPrimary
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            actual.forEach { assertEquals(Color.Red, it.containerColor) }
            assertEquals(expectedPrimaryDisabled, actual[0].disabledContainerColor)
            assertEquals(expectedSecondaryDisabled, actual[1].disabledContainerColor)
            assertEquals(expectedSecondaryDisabled, actual[2].disabledContainerColor)
            assertEquals(Color.Transparent, actual[3].disabledContainerColor)
            assertEquals(Color.Transparent, actual[4].disabledContainerColor)
            assertEquals(expectedTextDisabled, actual[3].disabledContentColor)
            assertEquals(expectedTextDisabled, actual[4].disabledContentColor)
        }
    }

    @Test
    fun switchThumbKeepsRememberedStateAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var incrementThumb = {}
        var observedCount = -1
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Switch(
                        checked = true,
                        onCheckedChange = {},
                        colors = SwitchDefaults.colors(),
                        thumbContent = {
                            var count by remember { mutableStateOf(0) }
                            observedCount = count
                            incrementThumb = { count += 1 }
                            Box(Modifier.size(8.dp))
                        },
                    )
                }
            }
        }

        runOnIdle { incrementThumb() }
        runOnIdle { assertEquals(1, observedCount) }
        runOnIdle { style = UiStyle.MIUIX }
        runOnIdle { assertEquals(1, observedCount) }
        runOnIdle { style = UiStyle.MATERIAL }
        runOnIdle { assertEquals(1, observedCount) }
    }

    @Test
    fun contentRememberedStateSurvivesStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    var count by remember { mutableStateOf(0) }
                    Column {
                        Button(onClick = { count += 1 }) { Text("计数：$count") }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换界面") }
                    }
                }
            }
        }

        onNodeWithText("计数：0").performClick()
        onNodeWithText("计数：1").assertIsDisplayed()
        onNodeWithText("切换界面").performClick()
        onNodeWithText("计数：1").assertIsDisplayed()
        onNodeWithText("切换界面").performClick()
        onNodeWithText("计数：1").assertIsDisplayed()
    }

    @Test
    fun cardContentRememberedStateSurvivesStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Card {
                            var count by remember { mutableStateOf(0) }
                            Button(onClick = { count += 1 }) { Text("卡片计数：$count") }
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换卡片风格") }
                    }
                }
            }
        }

        onNodeWithText("卡片计数：0").performClick()
        onNodeWithText("切换卡片风格").performClick()
        onNodeWithText("卡片计数：1").assertIsDisplayed()
        onNodeWithText("切换卡片风格").performClick()
        onNodeWithText("卡片计数：1").assertIsDisplayed()
    }

    @Test
    fun scaffoldDefaultInsetsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<Int>()
        var expected = emptyList<Int>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val actualInsets = ScaffoldDefaults.contentWindowInsets
                    val expectedInsets = if (style == UiStyle.MATERIAL) {
                        androidx.compose.material3.ScaffoldDefaults.contentWindowInsets
                    } else {
                        WindowInsets.systemBars.union(WindowInsets.displayCutout)
                    }
                    val density = Density(1f)
                    actual = listOf(
                        actualInsets.getLeft(density, LayoutDirection.Ltr),
                        actualInsets.getTop(density),
                        actualInsets.getRight(density, LayoutDirection.Ltr),
                        actualInsets.getBottom(density),
                    )
                    expected = listOf(
                        expectedInsets.getLeft(density, LayoutDirection.Ltr),
                        expectedInsets.getTop(density),
                        expectedInsets.getRight(density, LayoutDirection.Ltr),
                        expectedInsets.getBottom(density),
                    )
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun scaffoldSlotsKeepRememberedStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var bottomBarCreations = 0
        var snackbarCreations = 0
        var fabCreations = 0
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Scaffold(
                        topBar = {
                            var count by remember { mutableStateOf(0) }
                            Button(onClick = { count += 1 }) { Text("顶部计数：$count") }
                        },
                        bottomBar = { remember { bottomBarCreations += 1 } },
                        snackbarHost = { remember { snackbarCreations += 1 } },
                        floatingActionButton = { remember { fabCreations += 1 } },
                    ) { padding ->
                        var count by remember { mutableStateOf(0) }
                        Column(Modifier.padding(padding)) {
                            Button(onClick = { count += 1 }) { Text("页面计数：$count") }
                            Button(onClick = {
                                style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                            }) { Text("切换页面风格") }
                        }
                    }
                }
            }
        }

        onNodeWithText("顶部计数：0").performClick()
        onNodeWithText("页面计数：0").performClick()
        onNodeWithText("切换页面风格").performClick()
        onNodeWithText("顶部计数：1").assertIsDisplayed()
        onNodeWithText("页面计数：1").assertIsDisplayed()
        runOnIdle {
            assertEquals(1, bottomBarCreations)
            assertEquals(1, snackbarCreations)
            assertEquals(1, fabCreations)
        }
        onNodeWithText("切换页面风格").performClick()
        onNodeWithText("顶部计数：1").assertIsDisplayed()
        onNodeWithText("页面计数：1").assertIsDisplayed()
    }

    @Test
    fun nestedScaffoldsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Scaffold { outerPadding ->
                        Scaffold(modifier = Modifier.padding(outerPadding)) { innerPadding ->
                            var count by remember { mutableStateOf(0) }
                            Column(Modifier.padding(innerPadding)) {
                                Button(onClick = { count += 1 }) { Text("嵌套页面计数：$count") }
                                Button(onClick = {
                                    style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                                }) { Text("切换嵌套页面风格") }
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("嵌套页面计数：0").performClick()
        onNodeWithText("切换嵌套页面风格").performClick()
        onNodeWithText("嵌套页面计数：1").assertIsDisplayed()
        onNodeWithText("切换嵌套页面风格").performClick()
        onNodeWithText("嵌套页面计数：1").assertIsDisplayed()
    }

    @Test
    fun surfaceAndRefreshContentKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Surface {
                            PullToRefreshBox(isRefreshing = false, onRefresh = {}) {
                                var count by remember { mutableStateOf(0) }
                                Button(onClick = { count += 1 }) { Text("容器计数：$count") }
                            }
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换容器风格") }
                    }
                }
            }
        }

        onNodeWithText("容器计数：0").performClick()
        onNodeWithText("切换容器风格").performClick()
        onNodeWithText("容器计数：1").assertIsDisplayed()
        onNodeWithText("切换容器风格").performClick()
        onNodeWithText("容器计数：1").assertIsDisplayed()
    }

    @Test
    fun buttonSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var buttonCreations = 0
        var iconCreations = 0
        var fabCreations = 0
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Button(onClick = {}) {
                            remember { buttonCreations += 1 }
                            Text("按钮插槽")
                        }
                        IconButton(onClick = {}) {
                            remember { iconCreations += 1 }
                            Text("图标插槽")
                        }
                        FloatingActionButton(onClick = {}) {
                            remember { fabCreations += 1 }
                            Text("悬浮按钮插槽")
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换按钮风格") }
                    }
                }
            }
        }

        onNodeWithText("切换按钮风格").performClick()
        onNodeWithText("切换按钮风格").performClick()
        runOnIdle {
            assertEquals(1, buttonCreations)
            assertEquals(1, iconCreations)
            assertEquals(1, fabCreations)
        }
    }

    @Test
    fun inputSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(7)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        OutlinedTextField(
                            value = "已有内容",
                            onValueChange = {},
                            label = {
                                remember { creations[0] += 1 }
                                Text("输入标签")
                            },
                            leadingIcon = {
                                remember { creations[1] += 1 }
                                Text("前方图标")
                            },
                            trailingIcon = {
                                remember { creations[2] += 1 }
                                Text("后方图标")
                            },
                            prefix = {
                                remember { creations[3] += 1 }
                                Text("前缀")
                            },
                            suffix = {
                                remember { creations[4] += 1 }
                                Text("后缀")
                            },
                            supportingText = {
                                remember { creations[5] += 1 }
                                Text("辅助文字")
                            },
                        )
                        OutlinedTextField(
                            value = "",
                            onValueChange = {},
                            placeholder = {
                                remember { creations[6] += 1 }
                                Text("占位文字")
                            },
                        )
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换输入风格") }
                    }
                }
            }
        }

        runOnIdle { creations.forEach { assertEquals(1, it) } }
        repeat(2) { onNodeWithText("切换输入风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun tabsAndBottomBarsKeepSlotStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(6)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Tab(
                            selected = true,
                            onClick = {},
                            text = {
                                remember { creations[0] += 1 }
                                Text("标签文本")
                            },
                            icon = {
                                remember { creations[1] += 1 }
                                Text("标签图标")
                            },
                        )
                        Tab(selected = false, onClick = {}) {
                            remember { creations[2] += 1 }
                            Text("标签内容")
                        }
                        BottomAppBar(
                            actions = {
                                remember { creations[3] += 1 }
                                Text("底栏操作")
                            },
                            floatingActionButton = {
                                remember { creations[4] += 1 }
                                Text("底栏按钮")
                            },
                            windowInsets = WindowInsets(0, 0, 0, 0),
                        )
                        BottomAppBar(windowInsets = WindowInsets(0, 0, 0, 0)) {
                            remember { creations[5] += 1 }
                            Text("底栏内容")
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换标签风格") }
                    }
                }
            }
        }

        runOnIdle { creations.forEach { assertEquals(1, it) } }
        repeat(2) { onNodeWithText("切换标签风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun badgeAndChipSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(11)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        BadgedBox(
                            badge = {
                                Badge {
                                    remember { creations[0] += 1 }
                                    Text("徽标")
                                }
                            },
                        ) {
                            remember { creations[1] += 1 }
                            Text("徽标内容")
                        }
                        AssistChip(
                            onClick = {},
                            label = {
                                remember { creations[2] += 1 }
                                Text("辅助标签")
                            },
                            leadingIcon = {
                                remember { creations[3] += 1 }
                                Text("辅助前图标")
                            },
                            trailingIcon = {
                                remember { creations[4] += 1 }
                                Text("辅助后图标")
                            },
                        )
                        SuggestionChip(
                            onClick = {},
                            label = {
                                remember { creations[5] += 1 }
                                Text("建议标签")
                            },
                            icon = {
                                remember { creations[6] += 1 }
                                Text("建议图标")
                            },
                        )
                        FilterChip(
                            selected = true,
                            onClick = {},
                            label = {
                                remember { creations[7] += 1 }
                                Text("筛选标签")
                            },
                            leadingIcon = {
                                remember { creations[8] += 1 }
                                Text("筛选前图标")
                            },
                            trailingIcon = {
                                remember { creations[9] += 1 }
                                Text("筛选后图标")
                            },
                        )
                        SingleChoiceSegmentedButtonRow {
                            SegmentedButton(
                                selected = true,
                                onClick = {},
                                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 1),
                                icon = {},
                            ) {
                                remember { creations[10] += 1 }
                                Text("分段标签")
                            }
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换徽标风格") }
                    }
                }
            }
        }

        runOnIdle { creations.forEach { assertEquals(1, it) } }
        repeat(2) { onNodeWithText("切换徽标风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun menuItemSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(3)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        DropdownMenuItem(
                            text = {
                                remember { creations[0] += 1 }
                                Text("菜单正文")
                            },
                            leadingIcon = {
                                remember { creations[1] += 1 }
                                Text("菜单前图标")
                            },
                            trailingIcon = {
                                remember { creations[2] += 1 }
                                Text("菜单后图标")
                            },
                            onClick = {},
                        )
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换菜单风格") }
                    }
                }
            }
        }

        runOnIdle { creations.forEach { assertEquals(1, it) } }
        repeat(2) { onNodeWithText("切换菜单风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun optionalSlotsCanBeAddedAndRemovedAfterStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var showOptional by mutableStateOf(false)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        ListItem(
                            headlineContent = { Text("动态列表") },
                            supportingContent = if (showOptional) {
                                { Text("动态辅助内容") }
                            } else {
                                null
                            },
                        )
                        Badge(content = if (showOptional) {
                            { Text("动态徽标") }
                        } else {
                            null
                        })
                    }
                }
            }
        }

        onNodeWithText("动态辅助内容").assertDoesNotExist()
        onNodeWithText("动态徽标").assertDoesNotExist()
        runOnIdle { showOptional = true }
        onNodeWithText("动态辅助内容").assertIsDisplayed()
        onNodeWithText("动态徽标").assertIsDisplayed()
        runOnIdle { style = UiStyle.MIUIX }
        onNodeWithText("动态辅助内容").assertIsDisplayed()
        onNodeWithText("动态徽标").assertIsDisplayed()
        runOnIdle { showOptional = false }
        onNodeWithText("动态辅助内容").assertDoesNotExist()
        onNodeWithText("动态徽标").assertDoesNotExist()
        runOnIdle { showOptional = true }
        onNodeWithText("动态辅助内容").assertIsDisplayed()
        onNodeWithText("动态徽标").assertIsDisplayed()
    }

    @Test
    fun stateTextFieldDecoratorSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(7)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val state = rememberTextFieldState("已有内容")
                    val source = remember { MutableInteractionSource() }
                    Column {
                        BasicTextField(
                            state = state,
                            lineLimits = TextFieldLineLimits.SingleLine,
                            interactionSource = source,
                            decorator = TextFieldDefaults.decorator(
                                state = state,
                                enabled = true,
                                lineLimits = TextFieldLineLimits.SingleLine,
                                outputTransformation = null,
                                interactionSource = source,
                                label = {
                                    remember { creations[0] += 1 }
                                    Text("状态标签插槽")
                                },
                                leadingIcon = {
                                    remember { creations[1] += 1 }
                                    Text("状态前图标")
                                },
                                trailingIcon = {
                                    remember { creations[2] += 1 }
                                    Text("状态后图标")
                                },
                                prefix = {
                                    remember { creations[3] += 1 }
                                    Text("状态前缀")
                                },
                                suffix = {
                                    remember { creations[4] += 1 }
                                    Text("状态后缀")
                                },
                                supportingText = {
                                    remember { creations[5] += 1 }
                                    Text("状态辅助文字")
                                },
                                container = { remember { creations[6] += 1 } },
                            ),
                        )
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换状态输入风格") }
                    }
                }
            }
        }

        runOnIdle { creations.forEach { assertEquals(1, it) } }
        repeat(2) { onNodeWithText("切换状态输入风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun miuixStateTextFieldDecoratorRespectsLabelPositionAndOutputTransformation() = runComposeUiTest {
        var minimizedProgress = -1f
        var aboveProgress = -1f
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        val firstState = rememberTextFieldState()
                        val firstSource = remember { MutableInteractionSource() }
                        BasicTextField(
                            state = firstState,
                            lineLimits = TextFieldLineLimits.SingleLine,
                            interactionSource = firstSource,
                            decorator = TextFieldDefaults.decorator(
                                state = firstState,
                                enabled = true,
                                lineLimits = TextFieldLineLimits.SingleLine,
                                outputTransformation = null,
                                interactionSource = firstSource,
                                labelPosition = TextFieldLabelPosition.Inside(isAlwaysMinimized = true),
                                label = {
                                    minimizedProgress = labelMinimizedProgress
                                    Text("始终收起标签")
                                },
                                placeholder = { Text("始终收起占位") },
                                prefix = { Text("始终收起前缀") },
                            ),
                        )
                        val secondState = rememberTextFieldState()
                        val secondSource = remember { MutableInteractionSource() }
                        val transformation = remember { OutputTransformation { append("展示文本") } }
                        BasicTextField(
                            state = secondState,
                            lineLimits = TextFieldLineLimits.SingleLine,
                            outputTransformation = transformation,
                            interactionSource = secondSource,
                            decorator = TextFieldDefaults.decorator(
                                state = secondState,
                                enabled = true,
                                lineLimits = TextFieldLineLimits.SingleLine,
                                outputTransformation = transformation,
                                interactionSource = secondSource,
                                labelPosition = TextFieldLabelPosition.Above(),
                                label = {
                                    aboveProgress = labelMinimizedProgress
                                    Text("上方标签")
                                },
                                placeholder = { Text("转换后占位") },
                            ),
                        )
                    }
                }
            }
        }

        onNodeWithText("始终收起标签").assertIsDisplayed()
        onNodeWithText("始终收起占位").assertIsDisplayed()
        onNodeWithText("始终收起前缀").assertIsDisplayed()
        onNodeWithText("上方标签").assertIsDisplayed()
        onNodeWithText("转换后占位").assertDoesNotExist()
        runOnIdle {
            assertEquals(1f, minimizedProgress)
            assertEquals(1f, aboveProgress)
        }
    }

    @Test
    fun miuixOutlinedStateDecoratorKeepsLabelAndInput() = runComposeUiTest {
        lateinit var fieldState: TextFieldState
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberTextFieldState()
                    val source = remember { MutableInteractionSource() }
                    fieldState = state
                    BasicTextField(
                        state = state,
                        interactionSource = source,
                        lineLimits = TextFieldLineLimits.SingleLine,
                        modifier = Modifier.testTag("描边状态输入"),
                        decorator = OutlinedTextFieldDefaults.decorator(
                            state = state,
                            enabled = true,
                            lineLimits = TextFieldLineLimits.SingleLine,
                            outputTransformation = null,
                            interactionSource = source,
                            label = { Text("描边状态标签") },
                            placeholder = { Text("描边状态占位") },
                        ),
                    )
                }
            }
        }

        onNodeWithText("描边状态标签").assertIsDisplayed()
        onNodeWithText("描边状态占位").assertDoesNotExist()
        onNodeWithTag("描边状态输入").performClick()
        onNodeWithText("描边状态占位").assertIsDisplayed()
        onNodeWithTag("描边状态输入").performTextInput("内容")
        runOnIdle { assertEquals("内容", fieldState.text.toString()) }
        onNodeWithText("描边状态标签").assertIsDisplayed()
        onNodeWithText("描边状态占位").assertDoesNotExist()
    }

    @Test
    fun miuixStateTextFieldDecoratorUsesMiuixContainerAndAcceptsInput() = runComposeUiTest {
        lateinit var fieldState: TextFieldState
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val source = remember { MutableInteractionSource() }
                    fieldState = rememberTextFieldState()
                    BasicTextField(
                        state = fieldState,
                        modifier = Modifier.width(240.dp).testTag("状态输入框"),
                        lineLimits = TextFieldLineLimits.SingleLine,
                        interactionSource = source,
                        decorator = TextFieldDefaults.decorator(
                            state = fieldState,
                            enabled = true,
                            lineLimits = TextFieldLineLimits.SingleLine,
                            outputTransformation = null,
                            interactionSource = source,
                            label = { Text("状态标签") },
                            colors = TextFieldDefaults.colors(
                                unfocusedContainerColor = Color.Red,
                                focusedContainerColor = Color.Red,
                            ),
                        ),
                    )
                }
            }
        }

        onNodeWithText("状态标签").assertIsDisplayed()
        val pixels = onNodeWithTag("状态输入框").captureToImage().toPixelMap()
        assertEquals(Color.Red, pixels[pixels.width / 2, pixels.height - 4])
        onNode(hasSetTextAction()).performTextInput("hello")
        runOnIdle { assertEquals("hello", fieldState.text.toString()) }
    }

    @Test
    fun textFieldIndicatorUsesCurrentStyleAndCustomThickness() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val source = remember { MutableInteractionSource() }
                    val colors = TextFieldDefaults.colors(errorIndicatorColor = Color.Blue)
                    val indicator = with(TextFieldDefaults) {
                        Modifier.indicatorLine(
                            enabled = true,
                            isError = true,
                            interactionSource = source,
                            colors = colors,
                            textFieldShape = RectangleShape,
                            unfocusedIndicatorLineThickness = 4.dp,
                        )
                    }
                    Box(
                        Modifier.size(width = 96.dp, height = 48.dp)
                            .background(Color.White)
                            .then(indicator)
                            .testTag("输入指示线"),
                    )
                }
            }
        }

        var pixels = onNodeWithTag("输入指示线").captureToImage().toPixelMap()
        assertEquals(Color.White, pixels[1, 1])
        assertEquals(Color.Blue, pixels[pixels.width / 2, pixels.height - 2])
        runOnIdle { style = UiStyle.MIUIX }
        pixels = onNodeWithTag("输入指示线").captureToImage().toPixelMap()
        assertEquals(Color.Blue, pixels[1, 1])
        assertEquals(Color.White, pixels[pixels.width / 2, pixels.height / 2])
    }

    @Test
    fun miuixTextFieldContainerHonorsCustomErrorAndDisabledColors() = runComposeUiTest {
        var enabled by mutableStateOf(true)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val source = remember { MutableInteractionSource() }
                    Box(Modifier.size(width = 96.dp, height = 48.dp)) {
                        TextFieldDefaults.Container(
                            enabled = enabled,
                            isError = true,
                            interactionSource = source,
                            modifier = Modifier.matchParentSize().testTag("输入容器"),
                            shape = RectangleShape,
                            unfocusedIndicatorLineThickness = 4.dp,
                            colors = TextFieldDefaults.colors(
                                errorContainerColor = Color.Red,
                                errorIndicatorColor = Color.Blue,
                                disabledContainerColor = Color.Green,
                                disabledIndicatorColor = Color.Yellow,
                            ),
                        )
                    }
                }
            }
        }

        var pixels = onNodeWithTag("输入容器").captureToImage().toPixelMap()
        assertEquals(Color.Blue, pixels[1, 1])
        assertEquals(Color.Red, pixels[pixels.width / 2, pixels.height / 2])
        runOnIdle { enabled = false }
        pixels = onNodeWithTag("输入容器").captureToImage().toPixelMap()
        assertEquals(Color.Yellow, pixels[1, 1])
        assertEquals(Color.Green, pixels[pixels.width / 2, pixels.height / 2])
    }

    @Test
    fun miuixTextFieldContainerKeepsBackgroundWhenCursorColorChanges() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val source = remember { MutableInteractionSource() }
                    Column {
                        Box(Modifier.width(180.dp).height(56.dp).testTag("默认输入容器")) {
                            TextFieldDefaults.Container(
                                enabled = true,
                                isError = false,
                                interactionSource = source,
                                modifier = Modifier.matchParentSize(),
                            )
                        }
                        Box(Modifier.width(180.dp).height(56.dp).testTag("自定义光标容器")) {
                            TextFieldDefaults.Container(
                                enabled = true,
                                isError = false,
                                interactionSource = source,
                                modifier = Modifier.matchParentSize(),
                                colors = TextFieldDefaults.colors(cursorColor = Color.Red),
                            )
                        }
                    }
                }
            }
        }

        val defaultPixels = onNodeWithTag("默认输入容器").captureToImage().toPixelMap()
        val customPixels = onNodeWithTag("自定义光标容器").captureToImage().toPixelMap()
        assertEquals(defaultPixels.width, customPixels.width)
        assertEquals(defaultPixels.height, customPixels.height)
        for (y in 0 until defaultPixels.height) {
            for (x in 0 until defaultPixels.width) {
                assertEquals(defaultPixels[x, y], customPixels[x, y], "输入背景 ($x, $y)")
            }
        }
    }

    @Test
    fun outlinedDecorationBoxMatchesMaterialRendering() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    Row {
                        for (native in listOf(false, true)) {
                            val source = remember { MutableInteractionSource() }
                            BasicTextField(
                                value = "输入内容",
                                onValueChange = {},
                                modifier = Modifier.width(200.dp).testTag(
                                    if (native) "原生描边装饰" else "公共描边装饰",
                                ),
                                interactionSource = source,
                                decorationBox = { innerTextField ->
                                    if (native) {
                                        androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox(
                                            value = "输入内容",
                                            innerTextField = innerTextField,
                                            enabled = true,
                                            singleLine = true,
                                            visualTransformation = VisualTransformation.None,
                                            interactionSource = source,
                                            label = { Text("输入标签") },
                                        )
                                    } else {
                                        OutlinedTextFieldDefaults.DecorationBox(
                                            value = "输入内容",
                                            innerTextField = innerTextField,
                                            enabled = true,
                                            singleLine = true,
                                            visualTransformation = VisualTransformation.None,
                                            interactionSource = source,
                                            label = { Text("输入标签") },
                                        )
                                    }
                                },
                            )
                        }
                    }
                }
            }
        }

        val actual = onNodeWithTag("公共描边装饰").captureToImage().toPixelMap()
        val native = onNodeWithTag("原生描边装饰").captureToImage().toPixelMap()
        assertEquals(native.width, actual.width)
        assertEquals(native.height, actual.height)
        var totalDifference = 0f
        var differingPixels = 0
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                val expected = native[x, y]
                val observed = actual[x, y]
                val alphaDifference = abs(expected.alpha - observed.alpha)
                val redDifference = abs(expected.red * expected.alpha - observed.red * observed.alpha)
                val greenDifference = abs(expected.green * expected.alpha - observed.green * observed.alpha)
                val blueDifference = abs(expected.blue * expected.alpha - observed.blue * observed.alpha)
                val difference = maxOf(alphaDifference, redDifference, greenDifference, blueDifference)
                totalDifference += difference
                if (difference > 0.08f) differingPixels += 1
            }
        }
        val pixelCount = actual.width * actual.height
        assertTrue(totalDifference / pixelCount < 0.005f)
        assertTrue(differingPixels.toFloat() / pixelCount < 0.01f)
    }

    @Test
    fun miuixOutlinedDecorationKeepsBackgroundWhenCursorColorChanges() = runComposeUiTest {
        var expectedBackground = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedBackground = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.secondaryContainer
                    val source = remember { MutableInteractionSource() }
                    BasicTextField(
                        value = "输入内容",
                        onValueChange = {},
                        interactionSource = source,
                        modifier = Modifier.width(280.dp).testTag("Miuix 描边装饰"),
                        decorationBox = { innerTextField ->
                            OutlinedTextFieldDefaults.DecorationBox(
                                value = "输入内容",
                                innerTextField = innerTextField,
                                enabled = true,
                                singleLine = true,
                                visualTransformation = VisualTransformation.None,
                                interactionSource = source,
                                colors = OutlinedTextFieldDefaults.colors(cursorColor = Color.Red),
                            )
                        },
                    )
                }
            }
        }

        val pixels = onNodeWithTag("Miuix 描边装饰").captureToImage().toPixelMap()
        val background = pixels[pixels.width - 20, pixels.height / 2]
        assertEquals(expectedBackground, background)
    }

    @Test
    fun outlinedTextFieldDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: TextFieldColors? = null
        var material: TextFieldColors? = null
        var expectedContainer = Color.Unspecified
        var expectedLabel = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        material = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Red,
                        )
                    } else {
                        val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                        expectedContainer = scheme.secondaryContainer
                        expectedLabel = scheme.onSecondaryContainer
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(Color.Red, actual?.focusedIndicatorColor)
            assertEquals(expectedContainer, actual?.unfocusedContainerColor)
            assertEquals(expectedLabel, actual?.unfocusedLabelColor)
        }
    }

    @Test
    fun textFieldDefaultsKeepMiuixColorsWhenPartiallyCustomized() = runComposeUiTest {
        var darkTheme by mutableStateOf(false)
        var actual: TextFieldColors? = null
        var expectedContainer = Color.Unspecified
        var expectedLabel = Color.Unspecified
        var expectedIndicator = Color.Unspecified
        var lightContainer = Color.Unspecified
        var tonalMatchesDefault = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = darkTheme) {
                    val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                    expectedContainer = scheme.secondaryContainer
                    expectedLabel = scheme.onSecondaryContainer
                    expectedIndicator = scheme.primary
                    actual = TextFieldDefaults.colors(cursorColor = Color.Red)
                    tonalMatchesDefault = TextFieldDefaults.tonalColors() == TextFieldDefaults.colors()
                }
            }
        }

        runOnIdle {
            assertEquals(Color.Red, actual?.cursorColor)
            assertEquals(expectedContainer, actual?.focusedContainerColor)
            assertEquals(expectedContainer, actual?.unfocusedContainerColor)
            assertEquals(expectedLabel, actual?.unfocusedLabelColor)
            assertEquals(expectedIndicator, actual?.focusedIndicatorColor)
            assertTrue(tonalMatchesDefault)
            lightContainer = expectedContainer
            darkTheme = true
        }
        runOnIdle {
            assertEquals(Color.Red, actual?.cursorColor)
            assertEquals(expectedContainer, actual?.unfocusedContainerColor)
            assertEquals(expectedLabel, actual?.unfocusedLabelColor)
            assertTrue(tonalMatchesDefault)
            assertTrue(expectedContainer != lightContainer)
        }
    }

    @Test
    fun textFieldDefaultsAndDecorationMatchMaterial() = runComposeUiTest {
        var defaultsMatch by mutableStateOf(false)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    defaultsMatch = TextFieldDefaults.colors() == androidx.compose.material3.TextFieldDefaults.colors() &&
                        TextFieldDefaults.tonalColors() == androidx.compose.material3.TextFieldDefaults.tonalColors() &&
                        TextFieldDefaults.colors(
                            focusedTextColor = Color.Red,
                            disabledIndicatorColor = Color.Blue,
                            errorSupportingTextColor = Color.Green,
                        ) == androidx.compose.material3.TextFieldDefaults.colors(
                            focusedTextColor = Color.Red,
                            disabledIndicatorColor = Color.Blue,
                            errorSupportingTextColor = Color.Green,
                        ) &&
                        TextFieldDefaults.contentPaddingWithLabel() ==
                        androidx.compose.material3.TextFieldDefaults.contentPaddingWithLabel() &&
                        TextFieldDefaults.contentPaddingWithoutLabel() ==
                        androidx.compose.material3.TextFieldDefaults.contentPaddingWithoutLabel()
                    Column {
                        listOf(false, true).forEach { native ->
                            val source = remember { MutableInteractionSource() }
                            BasicTextField(
                                value = "输入内容",
                                onValueChange = {},
                                modifier = Modifier.width(280.dp).testTag(if (native) "原始装饰" else "公共装饰"),
                                interactionSource = source,
                                decorationBox = { innerTextField ->
                                    if (native) {
                                        androidx.compose.material3.TextFieldDefaults.DecorationBox(
                                            value = "输入内容",
                                            innerTextField = innerTextField,
                                            enabled = true,
                                            singleLine = true,
                                            visualTransformation = VisualTransformation.None,
                                            interactionSource = source,
                                            label = { Text("输入标签") },
                                        )
                                    } else {
                                        TextFieldDefaults.DecorationBox(
                                            value = "输入内容",
                                            innerTextField = innerTextField,
                                            enabled = true,
                                            singleLine = true,
                                            visualTransformation = VisualTransformation.None,
                                            interactionSource = source,
                                            label = { Text("输入标签") },
                                        )
                                    }
                                },
                            )
                        }
                    }
                }
            }
        }

        runOnIdle { assertTrue(defaultsMatch) }
        val actual = onNodeWithTag("公共装饰").captureToImage().toPixelMap()
        val expected = onNodeWithTag("原始装饰").captureToImage().toPixelMap()
        assertEquals(expected.width, actual.width)
        assertEquals(expected.height, actual.height)
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                assertEquals(expected[x, y], actual[x, y])
            }
        }
    }

    @Test
    fun textFieldDecorationSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(7)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val source = remember { MutableInteractionSource() }
                    Column {
                        BasicTextField(
                            value = "已输入",
                            onValueChange = {},
                            interactionSource = source,
                            decorationBox = { innerTextField ->
                                TextFieldDefaults.DecorationBox(
                                    value = "已输入",
                                    innerTextField = innerTextField,
                                    enabled = true,
                                    singleLine = true,
                                    visualTransformation = VisualTransformation.None,
                                    interactionSource = source,
                                    label = {
                                        remember { creations[0] += 1 }
                                        Text("装饰标签")
                                    },
                                    leadingIcon = {
                                        remember { creations[1] += 1 }
                                        Text("装饰前图标")
                                    },
                                    trailingIcon = {
                                        remember { creations[2] += 1 }
                                        Text("装饰后图标")
                                    },
                                    prefix = {
                                        remember { creations[3] += 1 }
                                        Text("装饰前缀")
                                    },
                                    suffix = {
                                        remember { creations[4] += 1 }
                                        Text("装饰后缀")
                                    },
                                    supportingText = {
                                        remember { creations[5] += 1 }
                                        Text("装饰辅助文字")
                                    },
                                    container = {
                                        remember { creations[6] += 1 }
                                    },
                                )
                            },
                        )
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换装饰风格") }
                    }
                }
            }
        }

        runOnIdle { creations.forEach { assertEquals(1, it) } }
        repeat(2) { onNodeWithText("切换装饰风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun inputSlotsAndTextSurviveStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var value by mutableStateOf("")

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        OutlinedTextField(
                            value = value,
                            onValueChange = { value = it },
                            label = { Text("邮箱") },
                            placeholder = { Text("输入邮箱") },
                            supportingText = { Text("辅助说明") },
                        )
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) {
                            Text("切换风格")
                        }
                    }
                }
            }
        }

        onNodeWithText("邮箱").assertIsDisplayed()
        onNodeWithText("辅助说明").assertIsDisplayed()
        onNode(hasSetTextAction()).performTextInput("test@example.com")
        onNodeWithText("切换风格").performClick()
        onNodeWithText("邮箱").assertIsDisplayed()
        onNodeWithText("辅助说明").assertIsDisplayed()
        onNodeWithText("邮箱").performClick()
        onNode(hasSetTextAction()).assertIsFocused()
        onNode(hasSetTextAction()).performTextInput(".cn")
        runOnIdle { assertEquals("test@example.com.cn", value) }
        onNodeWithText("切换风格").performClick()
        onNode(hasSetTextAction()).performTextInput(".org")
        runOnIdle { assertEquals("test@example.com.cn.org", value) }
        onNode(hasSetTextAction()).performTextClearance()
        onNodeWithText("输入邮箱").assertIsDisplayed()
    }

    @Test
    fun stringInputRetainsSelectionAndOnlyReportsTextChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var value by mutableStateOf("abcd")
        val changes = mutableListOf<String>()

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    OutlinedTextField(
                        value = value,
                        onValueChange = {
                            value = it
                            changes.add(it)
                        },
                    )
                }
            }
        }

        onNode(hasSetTextAction()).performSemanticsAction(SemanticsActions.SetSelection) {
            it(2, 2, false)
        }
        runOnIdle {
            assertTrue(changes.isEmpty())
            style = UiStyle.MIUIX
        }
        onNode(hasSetTextAction()).performTextInput("X")
        runOnIdle {
            assertEquals("abXcd", value)
            assertEquals(listOf("abXcd"), changes)
            value = "q"
        }
        onNode(hasSetTextAction()).performTextInput("Y")
        runOnIdle {
            assertEquals("qY", value)
            assertEquals(listOf("abXcd", "qY"), changes)
        }
    }

    @Test
    fun textFieldDefaultShapesFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<Shape>()
        var expected = emptyList<Shape>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = listOf(
                        TextFieldDefaults.shape,
                        TextFieldDefaults.roundedShape,
                        OutlinedTextFieldDefaults.shape,
                        OutlinedTextFieldDefaults.roundedShape,
                    )
                    expected = if (style == UiStyle.MATERIAL) {
                        listOf(
                            androidx.compose.material3.TextFieldDefaults.shape,
                            androidx.compose.material3.TextFieldDefaults.roundedShape,
                            androidx.compose.material3.OutlinedTextFieldDefaults.shape,
                            androidx.compose.material3.OutlinedTextFieldDefaults.roundedShape,
                        )
                    } else {
                        val miuixShape = CardDefaults.shape
                        List(4) { miuixShape }
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun miuixTextFieldUsesCustomShapeForBackground() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    OutlinedTextField(
                        value = "",
                        onValueChange = {},
                        modifier = Modifier.width(240.dp).testTag("自定义输入框"),
                        shape = RectangleShape,
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.Red,
                        ),
                    )
                }
            }
        }

        val pixels = onNodeWithTag("自定义输入框").captureToImage().toPixelMap()
        assertEquals(Color.Red, pixels[1, 1])
    }

    @Test
    fun miuixTextFieldsShowPlaceholderForEmptyTransformedText() = runComposeUiTest {
        val transformation = VisualTransformation {
            TransformedText(
                text = AnnotatedString(""),
                offsetMapping = object : OffsetMapping {
                    override fun originalToTransformed(offset: Int): Int = 0

                    override fun transformedToOriginal(offset: Int): Int = 0
                },
            )
        }
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        OutlinedTextField(
                            value = "隐藏的文本",
                            onValueChange = {},
                            visualTransformation = transformation,
                            placeholder = { Text("字符串占位符") },
                        )
                        OutlinedTextField(
                            value = TextFieldValue("隐藏的文本"),
                            onValueChange = {},
                            visualTransformation = transformation,
                            placeholder = { Text("文本状态占位符") },
                        )
                    }
                }
            }
        }

        onNodeWithText("字符串占位符").assertIsDisplayed()
        onNodeWithText("文本状态占位符").assertIsDisplayed()
    }

    @Test
    fun miuixTextFieldExposesLocalizedErrorWhenProvided() = runComposeUiTest {
        var isError by mutableStateOf(true)
        setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalTextFieldErrorMessage provides "输入无效") {
                    ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                        OutlinedTextField(
                            value = TextFieldValue(""),
                            onValueChange = {},
                            isError = isError,
                        )
                    }
                }
            }
        }

        onNode(hasSetTextAction()).assert(
            SemanticsMatcher.expectValue(SemanticsProperties.Error, "输入无效"),
        )
        runOnIdle { isError = false }
        onNode(hasSetTextAction()).assert(
            SemanticsMatcher.keyNotDefined(SemanticsProperties.Error),
        )
    }

    @Test
    fun miuixTextFieldAllowsCallerToReplaceDefaultError() = runComposeUiTest {
        setContent {
            MaterialTheme {
                CompositionLocalProvider(LocalTextFieldErrorMessage provides "默认错误") {
                    ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                        CompositionLocalProvider(LocalTextFieldErrorMessage provides null) {
                            OutlinedTextField(
                                value = "",
                                onValueChange = {},
                                modifier = Modifier.testTag("自定义错误输入框").semantics {
                                    error("具体错误")
                                },
                                isError = true,
                            )
                        }
                    }
                }
            }
        }

        onNodeWithTag("自定义错误输入框").assert(
            SemanticsMatcher.expectValue(SemanticsProperties.Error, "具体错误"),
        )
        onNode(hasSetTextAction()).assert(
            SemanticsMatcher.keyNotDefined(SemanticsProperties.Error),
        )
    }

    @Test
    fun listItemSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val creations = IntArray(10)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        ListItem(
                            headlineContent = {
                                remember { creations[0] += 1 }
                                Text("普通标题")
                            },
                            overlineContent = {
                                remember { creations[1] += 1 }
                                Text("普通上方")
                            },
                            supportingContent = {
                                remember { creations[2] += 1 }
                                Text("普通辅助")
                            },
                            leadingContent = {
                                remember { creations[3] += 1 }
                                Text("普通前方")
                            },
                            trailingContent = {
                                remember { creations[4] += 1 }
                                Text("普通后方")
                            },
                        )
                        SegmentedListItem(
                            onClick = {},
                            shapes = ListItemDefaults.shapes(),
                            overlineContent = {
                                remember { creations[5] += 1 }
                                Text("分组上方")
                            },
                            supportingContent = {
                                remember { creations[6] += 1 }
                                Text("分组辅助")
                            },
                            leadingContent = {
                                remember { creations[7] += 1 }
                                Text("分组前方")
                            },
                            trailingContent = {
                                remember { creations[8] += 1 }
                                Text("分组后方")
                            },
                        ) {
                            remember { creations[9] += 1 }
                            Text("分组标题")
                        }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换列表风格") }
                    }
                }
            }
        }

        repeat(2) { onNodeWithText("切换列表风格").performClick() }
        runOnIdle { creations.forEach { assertEquals(1, it) } }
    }

    @Test
    fun listItemDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<ListItemColors>()
        var expected = emptyList<ListItemColors>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = listOf(
                        ListItemDefaults.colors(headlineColor = Color.Red),
                        ListItemDefaults.segmentedColors(supportingContentColor = Color.Blue),
                    )
                    if (style == UiStyle.MATERIAL) {
                        expected = listOf(
                            androidx.compose.material3.ListItemDefaults.colors(headlineColor = Color.Red),
                            androidx.compose.material3.ListItemDefaults.segmentedColors(
                                supportingContentColor = Color.Blue,
                            ),
                        )
                    } else {
                        val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                        expected = listOf(
                            ListItemDefaults.colors().copy(contentColor = Color.Red),
                            ListItemDefaults.segmentedColors().copy(supportingContentColor = Color.Blue),
                        )
                        assertEquals(Color.Transparent, actual.first().containerColor)
                        assertEquals(scheme.onBackground, actual.first().leadingContentColor)
                        assertEquals(scheme.disabledOnSecondaryVariant, actual.first().disabledContentColor)
                        assertEquals(scheme.surfaceContainer, actual.last().containerColor)
                        assertEquals(scheme.onBackground, actual.last().contentColor)
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun miuixListItemKeepsSlotsAndClickAction() = runComposeUiTest {
        var count by mutableStateOf(0)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    SegmentedListItem(
                        onClick = { count += 1 },
                        shapes = ListItemDefaults.shapes(),
                        leadingContent = { Text("图标") },
                        trailingContent = { Text("操作") },
                        overlineContent = { Text("上方") },
                        supportingContent = { Text("说明") },
                        content = { Text("点击次数：$count") },
                    )
                }
            }
        }

        onNodeWithText("图标").assertIsDisplayed()
        onNodeWithText("操作").assertIsDisplayed()
        onNodeWithText("上方").assertIsDisplayed()
        onNodeWithText("说明").assertIsDisplayed()
        onNodeWithText("点击次数：0").performClick()
        onNodeWithText("点击次数：1").assertIsDisplayed()
    }

    @Test
    fun miuixSegmentedListItemKeepsLongPressAlignmentAndDragColors() = runComposeUiTest {
        var clicks = 0
        var longClicks = 0
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    SegmentedListItem(
                        onClick = { clicks += 1 },
                        onLongClick = { longClicks += 1 },
                        onLongClickLabel = "长按操作",
                        shapes = ListItemDefaults.shapes(),
                        modifier = Modifier.width(300.dp).testTag("自定义分组项"),
                        leadingContent = { Text("顶部图标", Modifier.testTag("顶部图标")) },
                        supportingContent = { Text("额外说明") },
                        verticalAlignment = androidx.compose.ui.Alignment.Top,
                        contentPadding = PaddingValues(8.dp),
                        colors = ListItemDefaults.segmentedColors(
                            containerColor = Color.Red,
                            draggedContainerColor = Color.Blue,
                        ),
                        elevation = ListItemDefaults.elevation(elevation = 2.dp, draggedElevation = 8.dp),
                        interactionSource = source,
                    ) { Text("分组标题", Modifier.testTag("分组标题")) }
                }
            }
        }
        val leading = onNodeWithTag("顶部图标", useUnmergedTree = true).getUnclippedBoundsInRoot()
        val title = onNodeWithTag("分组标题", useUnmergedTree = true).getUnclippedBoundsInRoot()
        assertTrue(abs((leading.top - title.top).value) < 1f)
        onNodeWithTag("自定义分组项").performTouchInput { longClick() }
        runOnIdle {
            assertEquals(1, longClicks)
            assertEquals(0, clicks)
        }
        val drag = DragInteraction.Start()
        runOnIdle { assertTrue(source.tryEmit(drag)) }
        mainClock.advanceTimeBy(1000)
        val pixels = onNodeWithTag("自定义分组项").captureToImage().toPixelMap()
        var bluePixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val pixel = pixels[x, y]
                if (pixel.blue > 0.8f && pixel.red < 0.2f) bluePixels += 1
            }
        }
        assertTrue(bluePixels > 10)
        runOnIdle { assertTrue(source.tryEmit(DragInteraction.Stop(drag))) }
        onNodeWithTag("自定义分组项").performClick()
        runOnIdle { assertEquals(1, clicks) }
    }

    @Test
    fun miuixSegmentedListItemAnimatesPressedShape() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Surface(color = Color.White) {
                        SegmentedListItem(
                            onClick = {},
                            modifier = Modifier.size(64.dp).testTag("动态分组项"),
                            shapes = ListItemDefaults.shapes().copy(
                                shape = RoundedCornerShape(50),
                                pressedShape = RoundedCornerShape(0.dp),
                            ),
                            colors = ListItemDefaults.segmentedColors(containerColor = Color.Red),
                        ) { Text("形状") }
                    }
                }
            }
        }
        val initial = onNodeWithTag("动态分组项").captureToImage().toPixelMap()[1, 1]
        onNodeWithTag("动态分组项").performTouchInput { down(center) }
        mainClock.advanceTimeBy(1000)
        val pressed = onNodeWithTag("动态分组项").captureToImage().toPixelMap()[1, 1]
        assertTrue(initial.green > 0.8f)
        assertTrue(pressed.red > 0.8f && pressed.green < 0.2f)
        onNodeWithTag("动态分组项").performTouchInput { up() }
        mainClock.advanceTimeBy(1000)
        val released = onNodeWithTag("动态分组项").captureToImage().toPixelMap()[1, 1]
        assertTrue(released.green > 0.8f)
    }

    @Test
    fun miuixDialogKeepsContentAndDismissAction() = runComposeUiTest {
        var visible by mutableStateOf(true)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    if (visible) {
                        AlertDialog(
                            onDismissRequest = { visible = false },
                            title = {
                                Text(if (LocalDismissState.current == null) "未使用 Miuix 对话框" else "标题")
                            },
                            text = { Text("正文") },
                            dismissButton = {
                                TextButton(onClick = { visible = false }) {
                                    Text("取消")
                                }
                            },
                            confirmButton = {
                                TextButton(onClick = { visible = false }) {
                                    Text("确定")
                                }
                            },
                        )
                    }
                }
            }
        }

        onNodeWithText("标题").assertIsDisplayed()
        onNodeWithText("正文").assertIsDisplayed()
        onNodeWithText("确定").performClick()
        onNodeWithText("标题").assertDoesNotExist()
    }

    @Test
    fun dialogKeepsHoistedInputWhenChangingStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var confirmedText: String? = null

        setContent {
            var input by remember { mutableStateOf(TextFieldValue()) }
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    AlertDialog(
                        onDismissRequest = {},
                        text = {
                            OutlinedTextField(
                                value = input,
                                onValueChange = { input = it },
                                modifier = Modifier.testTag("对话框输入"),
                            )
                        },
                        confirmButton = {
                            TextButton(onClick = { confirmedText = input.text }) {
                                Text("确认输入")
                            }
                        },
                    )
                }
            }
        }

        onNode(hasSetTextAction()).performTextInput("Material")
        runOnIdle { style = UiStyle.MIUIX }
        onNode(hasSetTextAction()).performTextInput(" Miuix")
        runOnIdle { style = UiStyle.MATERIAL }
        onNodeWithText("确认输入").performClick()
        runOnIdle { assertEquals("Material Miuix", confirmedText) }
    }

    @Test
    fun alertDialogDefaultsFollowStyleAndPreserveMaterialValues() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var defaultsMatch = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    defaultsMatch = if (style == UiStyle.MATERIAL) {
                        AlertDialogDefaults.shape == androidx.compose.material3.AlertDialogDefaults.shape &&
                            AlertDialogDefaults.containerColor == androidx.compose.material3.AlertDialogDefaults.containerColor &&
                            AlertDialogDefaults.iconContentColor == androidx.compose.material3.AlertDialogDefaults.iconContentColor &&
                            AlertDialogDefaults.titleContentColor == androidx.compose.material3.AlertDialogDefaults.titleContentColor &&
                            AlertDialogDefaults.textContentColor == androidx.compose.material3.AlertDialogDefaults.textContentColor &&
                            AlertDialogDefaults.IconSize == androidx.compose.material3.AlertDialogDefaults.IconSize &&
                            AlertDialogDefaults.TonalElevation == androidx.compose.material3.AlertDialogDefaults.TonalElevation
                    } else {
                        val outline = AlertDialogDefaults.shape.createOutline(
                            Size(160f, 100f),
                            LayoutDirection.Ltr,
                            Density(1f),
                        )
                        val shapeMatches = if (top.yukonga.miuix.kmp.squircle.isSquircleEnabled()) {
                            outline is Outline.Generic
                        } else {
                            outline == RoundedCornerShape(
                                top.yukonga.miuix.kmp.layout.DialogDefaults.CornerRadius,
                            ).createOutline(Size(160f, 100f), LayoutDirection.Ltr, Density(1f))
                        }
                        shapeMatches &&
                            AlertDialogDefaults.containerColor ==
                            top.yukonga.miuix.kmp.layout.DialogDefaults.backgroundColor() &&
                            AlertDialogDefaults.titleContentColor ==
                            top.yukonga.miuix.kmp.layout.DialogDefaults.titleColor() &&
                            AlertDialogDefaults.textContentColor ==
                            top.yukonga.miuix.kmp.layout.DialogDefaults.summaryColor()
                    }
                    Button(onClick = { style = UiStyle.MIUIX }) { Text("切换对话框默认值") }
                }
            }
        }
        runOnIdle { assertTrue(defaultsMatch) }
        onNodeWithText("切换对话框默认值").performClick()
        runOnIdle { assertTrue(defaultsMatch) }
    }

    @Test
    fun miuixDialogKeepsCustomPropertiesShapeAndSlots() = runComposeUiTest {
        var visible by mutableStateOf(true)
        var observedTitleColor = Color.Unspecified
        var observedTextColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Text("对话框外")
                    if (visible) {
                        AlertDialog(
                            onDismissRequest = { visible = false },
                            modifier = Modifier.testTag("自定义对话框"),
                            properties = DialogProperties(
                                dismissOnBackPress = false,
                                dismissOnClickOutside = false,
                            ),
                            shape = RoundedCornerShape(0.dp),
                            containerColor = Color.Blue,
                            titleContentColor = Color.Red,
                            textContentColor = Color.Green,
                            tonalElevation = 5.dp,
                            title = {
                                observedTitleColor = LocalContentColor.current
                                Text("对话框标题")
                            },
                            text = {
                                observedTextColor = LocalContentColor.current
                                Text("对话框正文")
                            },
                            confirmButton = {
                                val dismiss = LocalDismissState.current
                                TextButton(onClick = { dismiss?.invoke() }) { Text("关闭自定义对话框") }
                            },
                        )
                    }
                }
            }
        }
        onNodeWithText("对话框标题").assertIsDisplayed()
        runOnIdle {
            assertEquals(Color.Red, observedTitleColor)
            assertEquals(Color.Green, observedTextColor)
        }
        val pixels = onNodeWithTag("自定义对话框").captureToImage().toPixelMap()
        val corner = pixels[1, 1]
        assertTrue(corner.blue > 0.8f && corner.red < 0.2f)
        onNodeWithText("对话框外").performTouchInput { click() }
        onNodeWithText("对话框标题").assertIsDisplayed()
        onNodeWithText("关闭自定义对话框").performClick()
        onNodeWithText("对话框标题").assertDoesNotExist()
    }

    @Test
    fun miuixSelectionControlsExposeStateAndActions() = runComposeUiTest {
        var checked by mutableStateOf(false)
        var selected by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        Checkbox(checked = checked, onCheckedChange = { checked = it })
                        RadioButton(selected = selected, onClick = { selected = true })
                    }
                }
            }
        }

        val checkbox = SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Checkbox)
        val radio = SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.RadioButton)
        onNode(checkbox).performClick().assertIsOn()
        onNode(radio).performClick().assertIsSelected()
    }

    @Test
    fun assistChipDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<ChipColors>()
        var expected = emptyList<ChipColors>()
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = listOf(
                        AssistChipDefaults.assistChipColors(labelColor = Color.Red),
                        AssistChipDefaults.elevatedAssistChipColors(trailingIconContentColor = Color.Blue),
                    )
                    actualShape = AssistChipDefaults.shape
                    if (style == UiStyle.MATERIAL) {
                        expected = listOf(
                            androidx.compose.material3.AssistChipDefaults.assistChipColors(labelColor = Color.Red),
                            androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors(
                                trailingIconContentColor = Color.Blue,
                            ),
                        )
                        expectedShape = androidx.compose.material3.AssistChipDefaults.shape
                    } else {
                        val colors = top.yukonga.miuix.kmp.basic.ButtonDefaults.buttonColors()
                        val defaults = androidx.compose.material3.AssistChipDefaults.assistChipColors().copy(
                            containerColor = colors.color,
                            labelColor = colors.contentColor,
                            leadingIconContentColor = colors.contentColor,
                            trailingIconContentColor = colors.contentColor,
                            disabledContainerColor = colors.disabledColor,
                            disabledLabelColor = colors.disabledContentColor,
                            disabledLeadingIconContentColor = colors.disabledContentColor,
                            disabledTrailingIconContentColor = colors.disabledContentColor,
                        )
                        expected = listOf(
                            defaults.copy(labelColor = Color.Red),
                            defaults.copy(trailingIconContentColor = Color.Blue),
                        )
                        expectedShape = CardDefaults.shape
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            assertEquals(expectedShape, actualShape)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expected, actual)
            assertEquals(expectedShape, actualShape)
        }
    }

    @Test
    fun suggestionChipDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: ChipColors? = null
        var expected: ChipColors? = null
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        var actualBorder: BorderStroke? = null
        var expectedBorder: BorderStroke? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = SuggestionChipDefaults.suggestionChipColors(labelColor = Color.Red)
                    actualShape = SuggestionChipDefaults.shape
                    actualBorder = SuggestionChipDefaults.suggestionChipBorder(enabled = true)
                    expectedBorder = androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder(true)
                    if (style == UiStyle.MATERIAL) {
                        expected = androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors(
                            labelColor = Color.Red,
                        )
                        expectedShape = androidx.compose.material3.SuggestionChipDefaults.shape
                    } else {
                        val colors = top.yukonga.miuix.kmp.basic.ButtonDefaults.buttonColors()
                        expected = androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors().copy(
                            containerColor = colors.color,
                            labelColor = Color.Red,
                            leadingIconContentColor = colors.contentColor,
                            trailingIconContentColor = colors.contentColor,
                            disabledContainerColor = colors.disabledColor,
                            disabledLabelColor = colors.disabledContentColor,
                            disabledLeadingIconContentColor = colors.disabledContentColor,
                            disabledTrailingIconContentColor = colors.disabledContentColor,
                        )
                        expectedShape = CardDefaults.shape
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedBorder, actualBorder)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expected, actual)
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedBorder, actualBorder)
        }
    }

    @Test
    fun miuixChipDefaultOutlineMatchesNativeButton() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        AssistChip(
                            onClick = {},
                            label = {},
                            modifier = Modifier.width(120.dp).height(64.dp).testTag("公共标签轮廓"),
                            colors = AssistChipDefaults.assistChipColors(containerColor = Color.Red),
                            border = null,
                            contentPadding = PaddingValues(0.dp),
                        )
                        top.yukonga.miuix.kmp.basic.Button(
                            onClick = {},
                            modifier = Modifier.width(120.dp).height(64.dp).testTag("原生标签轮廓"),
                            colors = top.yukonga.miuix.kmp.basic.ButtonDefaults.buttonColors(
                                color = Color.Red,
                            ),
                            insideMargin = PaddingValues(0.dp),
                        ) {}
                    }
                }
            }
        }
        val actual = onNodeWithTag("公共标签轮廓").captureToImage().toPixelMap()
        val native = onNodeWithTag("原生标签轮廓").captureToImage().toPixelMap()
        assertEquals(native.width, actual.width)
        assertEquals(native.height, actual.height)
        var totalDifference = 0f
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                totalDifference += abs(native[x, y].alpha - actual[x, y].alpha)
            }
        }
        val averageDifference = totalDifference / (actual.width * actual.height)
        assertTrue(averageDifference < 0.02f, "标签轮廓平均透明度差：$averageDifference")
    }

    @Test
    fun filterChipDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: SelectableChipColors? = null
        var expected: SelectableChipColors? = null
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = FilterChipDefaults.filterChipColors(selectedLabelColor = Color.Red)
                    actualShape = FilterChipDefaults.shape
                    if (style == UiStyle.MATERIAL) {
                        expected = androidx.compose.material3.FilterChipDefaults.filterChipColors(
                            selectedLabelColor = Color.Red,
                        )
                        expectedShape = androidx.compose.material3.FilterChipDefaults.shape
                    } else {
                        val normal = top.yukonga.miuix.kmp.basic.ButtonDefaults.buttonColors()
                        val selected = top.yukonga.miuix.kmp.basic.ButtonDefaults.buttonColorsPrimary()
                        expected = androidx.compose.material3.FilterChipDefaults.filterChipColors().copy(
                            containerColor = normal.color,
                            labelColor = normal.contentColor,
                            leadingIconColor = normal.contentColor,
                            trailingIconColor = normal.contentColor,
                            disabledContainerColor = normal.disabledColor,
                            disabledLabelColor = normal.disabledContentColor,
                            disabledLeadingIconColor = normal.disabledContentColor,
                            disabledTrailingIconColor = normal.disabledContentColor,
                            selectedContainerColor = selected.color,
                            disabledSelectedContainerColor = selected.disabledColor,
                            selectedLabelColor = Color.Red,
                            selectedLeadingIconColor = selected.contentColor,
                            selectedTrailingIconColor = selected.contentColor,
                        )
                        expectedShape = CardDefaults.shape
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            assertEquals(expectedShape, actualShape)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expected, actual)
            assertEquals(expectedShape, actualShape)
        }
    }

    @Test
    fun miuixFilterChipKeepsSlotsAndSelection() = runComposeUiTest {
        var selected by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    FilterChip(
                        selected = selected,
                        onClick = { selected = !selected },
                        label = { Text("筛选") },
                        leadingIcon = { Text("图标") },
                    )
                }
            }
        }

        onNodeWithText("图标").assertIsDisplayed()
        onNodeWithText("筛选").performClick().assertIsSelected()
    }

    @Test
    fun miuixFilterChipKeepsCustomShapeBorderElevationAndInteraction() = runComposeUiTest {
        var selected by mutableStateOf(false)
        var pressed = false
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(source) {
                        source.interactions.collect { if (it is PressInteraction.Press) pressed = true }
                    }
                    FilterChip(
                        selected = selected,
                        onClick = { selected = !selected },
                        modifier = Modifier.width(120.dp).height(48.dp).testTag("自定义筛选标签"),
                        label = { Text("筛选") },
                        leadingIcon = { Text("前") },
                        trailingIcon = { Text("后") },
                        shape = RoundedCornerShape(0.dp),
                        border = BorderStroke(3.dp, Color.Blue),
                        colors = FilterChipDefaults.filterChipColors(containerColor = Color.Red),
                        elevation = FilterChipDefaults.filterChipElevation(
                            elevation = 2.dp,
                            pressedElevation = 8.dp,
                        ),
                        interactionSource = source,
                    )
                }
            }
        }
        val pixels = onNodeWithTag("自定义筛选标签").captureToImage().toPixelMap()
        val corner = pixels[1, 1]
        assertTrue(corner.blue > 0.8f && corner.red < 0.2f)
        onNodeWithText("前").assertIsDisplayed()
        onNodeWithText("后").assertIsDisplayed()
        onNodeWithTag("自定义筛选标签").performTouchInput { click() }
        onNodeWithText("筛选").assertIsSelected()
        runOnIdle { assertTrue(pressed && selected) }
    }

    @Test
    fun miuixFilterChipAnimatesCustomPressedElevation() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Box(
                        Modifier.width(160.dp).height(100.dp)
                            .background(Color.White).testTag("标签阴影区域"),
                        contentAlignment = androidx.compose.ui.Alignment.Center,
                    ) {
                        FilterChip(
                            selected = false,
                            onClick = {},
                            label = { Text("阴影") },
                            modifier = Modifier.width(80.dp).height(40.dp).testTag("阴影标签"),
                            elevation = FilterChipDefaults.filterChipElevation(
                                elevation = 0.dp,
                                pressedElevation = 12.dp,
                            ),
                        )
                    }
                }
            }
        }
        val before = onNodeWithTag("标签阴影区域").captureToImage().toPixelMap()
        onNodeWithTag("阴影标签").performTouchInput { down(center) }
        mainClock.advanceTimeBy(1000)
        val after = onNodeWithTag("标签阴影区域").captureToImage().toPixelMap()
        var darkerPixels = 0
        for (y in 0 until after.height) {
            for (x in 0 until after.width) {
                val old = before[x, y]
                val current = after[x, y]
                if (old.red > 0.98f && old.green > 0.98f && old.blue > 0.98f &&
                    current.red < 0.95f && current.green < 0.95f && current.blue < 0.95f
                ) {
                    darkerPixels += 1
                }
            }
        }
        assertTrue(darkerPixels > 0)
        onNodeWithTag("阴影标签").performTouchInput { up() }
    }

    @Test
    fun miuixToggleSurfaceKeepsStateAndContent() = runComposeUiTest {
        var checked by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Surface(checked = checked, onCheckedChange = { checked = it }) {
                        Text("切换")
                    }
                }
            }
        }

        onNodeWithText("切换").performClick().assertIsOn()
    }

    @Test
    fun topBarDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: TopAppBarColors? = null
        var expected: TopAppBarColors? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = TopAppBarDefaults.topAppBarColors(actionIconContentColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        expected = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                            actionIconContentColor = Color.Red,
                        )
                    } else {
                        val colors = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                        expected = androidx.compose.material3.TopAppBarDefaults.topAppBarColors().copy(
                            containerColor = colors.surface,
                            scrolledContainerColor = colors.surface,
                            navigationIconContentColor = colors.onSurface,
                            titleContentColor = colors.onSurface,
                            actionIconContentColor = Color.Red,
                            subtitleContentColor = colors.onSurfaceVariantSummary,
                        )
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun miuixTopBarKeepsTitleAndActionSlots() = runComposeUiTest {
        var clicked by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TopAppBar(
                        title = { Text("页面标题") },
                        navigationIcon = { Text("返回") },
                        actions = {
                            TextButton(onClick = { clicked = true }) {
                                Text("操作")
                            }
                        },
                    )
                }
            }
        }

        onNodeWithText("页面标题").assertIsDisplayed()
        onNodeWithText("返回").assertIsDisplayed()
        onNodeWithText("操作").performClick()
        runOnIdle { assertTrue(clicked) }
    }

    @Test
    fun miuixTopBarKeepsScrollBehaviorAndSlots() = runComposeUiTest {
        lateinit var behavior: TopAppBarScrollBehavior
        var navigationClicks = 0
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
                    Column {
                        TopAppBar(
                            title = { Text("可滚动顶部栏") },
                            navigationIcon = {
                                TextButton(onClick = { navigationClicks += 1 }) { Text("顶部栏返回") }
                            },
                            scrollBehavior = behavior,
                        )
                        LazyColumn(
                            modifier = Modifier
                                .height(280.dp)
                                .nestedScroll(behavior.nestedScrollConnection)
                                .testTag("顶部栏滚动列表"),
                        ) {
                            items((0..30).toList()) { Text("顶部栏内容 $it") }
                        }
                    }
                }
            }
        }
        onNodeWithText("顶部栏返回").performClick()
        runOnIdle {
            assertEquals(1, navigationClicks)
            assertTrue(behavior.state.heightOffsetLimit < 0f)
            assertTrue(behavior.state.heightOffsetLimit > -Float.MAX_VALUE)
        }
        onNodeWithTag("顶部栏滚动列表").performTouchInput { swipeUp() }
        runOnIdle { assertTrue(behavior.state.collapsedFraction > 0f) }
        onNodeWithTag("顶部栏滚动列表").performTouchInput { swipeDown() }
        onNodeWithText("可滚动顶部栏").assertIsDisplayed()
    }

    @Test
    fun miuixTopBarKeepsCollapseLimitAfterScrolling() = runComposeUiTest {
        lateinit var behavior: TopAppBarScrollBehavior
        var initialLimit = 0f

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = TopAppBarDefaults.enterAlwaysScrollBehavior()
                    TopAppBar(
                        title = { Text("顶部栏折叠边界") },
                        windowInsets = WindowInsets(0, 0, 0, 0),
                        scrollBehavior = behavior,
                    )
                }
            }
        }

        runOnIdle {
            initialLimit = behavior.state.heightOffsetLimit
            assertTrue(initialLimit < 0f && initialLimit > -Float.MAX_VALUE)
            behavior.state.heightOffset = initialLimit / 2f
        }
        runOnIdle {
            assertEquals(initialLimit, behavior.state.heightOffsetLimit)
            behavior.state.heightOffset = initialLimit
        }
        runOnIdle {
            assertEquals(initialLimit, behavior.state.heightOffsetLimit)
            assertEquals(1f, behavior.state.collapsedFraction)
        }
    }

    @Test
    fun miuixTopBarTitleDoesNotOverlapWideActions() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TopAppBar(
                        modifier = Modifier.width(320.dp),
                        title = {
                            Text(
                                text = "这是一个足够长的顶部栏标题用于检测内容布局",
                                modifier = Modifier.testTag("顶部栏长标题"),
                                maxLines = 1,
                            )
                        },
                        actions = {
                            Box(Modifier.width(140.dp).height(40.dp).testTag("宽操作区"))
                        },
                        windowInsets = WindowInsets(0, 0, 0, 0),
                    )
                }
            }
        }

        val title = onNodeWithTag("顶部栏长标题").getUnclippedBoundsInRoot()
        val actions = onNodeWithTag("宽操作区").getUnclippedBoundsInRoot()
        assertTrue(title.right <= actions.left)
    }

    @Test
    fun miuixTopBarKeepsTitleVisibleBesideVeryWideActions() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TopAppBar(
                        modifier = Modifier.width(320.dp),
                        title = { Text("窄屏标题", Modifier.testTag("窄屏标题"), maxLines = 1) },
                        actions = { Box(Modifier.width(200.dp).height(40.dp).testTag("超宽操作区")) },
                        windowInsets = WindowInsets(0, 0, 0, 0),
                    )
                }
            }
        }

        val title = onNodeWithTag("窄屏标题").getUnclippedBoundsInRoot()
        val actions = onNodeWithTag("超宽操作区").getUnclippedBoundsInRoot()
        assertTrue(title.right > title.left)
        assertTrue(title.right <= actions.left)
    }

    @Test
    fun miuixTopBarTitleDoesNotOverlapWideNavigationInRtl() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        TopAppBar(
                            modifier = Modifier.width(320.dp),
                            title = {
                                Text(
                                    text = "这是一个足够长的顶部栏标题用于检测布局",
                                    modifier = Modifier.testTag("右到左标题"),
                                    maxLines = 1,
                                )
                            },
                            navigationIcon = {
                                Box(Modifier.width(140.dp).height(40.dp).testTag("宽导航区"))
                            },
                            windowInsets = WindowInsets(0, 0, 0, 0),
                        )
                    }
                }
            }
        }

        val title = onNodeWithTag("右到左标题").getUnclippedBoundsInRoot()
        val navigation = onNodeWithTag("宽导航区").getUnclippedBoundsInRoot()
        assertTrue(title.right <= navigation.left)
    }

    @Test
    fun miuixTopBarKeepsCustomHeightAndContentPadding() = runComposeUiTest {
        var clicked = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TopAppBar(
                        modifier = Modifier.width(320.dp).testTag("自定义顶部栏"),
                        title = { Text("自定义高度") },
                        navigationIcon = {
                            TextButton(
                                modifier = Modifier.testTag("自定义导航"),
                                onClick = { clicked = true },
                            ) { Text("返回") }
                        },
                        expandedHeight = 120.dp,
                        windowInsets = WindowInsets(0, 0, 0, 0),
                        contentPadding = PaddingValues(start = 32.dp, end = 12.dp),
                    )
                }
            }
        }
        onNodeWithTag("自定义顶部栏").assertHeightIsEqualTo(120.dp)
        onNodeWithText("自定义高度").assertIsDisplayed()
        assertTrue(onNodeWithTag("自定义导航").getUnclippedBoundsInRoot().left >= 32.dp)
        onNodeWithTag("自定义导航").performClick()
        runOnIdle { assertTrue(clicked) }
    }

    @Test
    fun topBarSlotsKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var titleCreations = 0
        var navigationCreations = 0
        var actionCreations = 0
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        TopAppBar(
                            title = {
                                remember { titleCreations += 1 }
                                Text("顶部标题")
                            },
                            navigationIcon = {
                                remember { navigationCreations += 1 }
                                Text("导航")
                            },
                            actions = {
                                remember { actionCreations += 1 }
                                Text("操作")
                            },
                            windowInsets = WindowInsets(0, 0, 0, 0),
                        )
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换顶部栏风格") }
                    }
                }
            }
        }

        repeat(2) { onNodeWithText("切换顶部栏风格").performClick() }
        runOnIdle {
            assertEquals(1, titleCreations)
            assertEquals(1, navigationCreations)
            assertEquals(1, actionCreations)
        }
    }

    @Test
    fun miuixLargeTopBarUsesMaterialScrollState() = runComposeUiTest {
        lateinit var behavior: TopAppBarScrollBehavior
        var titleCreations = 0

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
                    LargeTopAppBar(
                        title = {
                            remember { titleCreations += 1 }
                            Text("可折叠标题")
                        },
                        scrollBehavior = behavior,
                    )
                }
            }
        }

        onNodeWithText("可折叠标题").assertIsDisplayed()
        runOnIdle {
            assertTrue(behavior.state.heightOffsetLimit < 0f)
            assertTrue(behavior.state.heightOffsetLimit > -Float.MAX_VALUE)
            behavior.state.heightOffset = behavior.state.heightOffsetLimit
        }
        onNodeWithText("可折叠标题").assertIsDisplayed()
        runOnIdle {
            assertEquals(1f, behavior.state.collapsedFraction)
            assertEquals(1, titleCreations)
        }
    }

    @Test
    fun miuixCollapsedLargeTopBarsAvoidWideActions() = runComposeUiTest {
        lateinit var nativeBehavior: TopAppBarScrollBehavior
        lateinit var customBehavior: TopAppBarScrollBehavior

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    nativeBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
                    customBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
                    Column {
                        LargeTopAppBar(
                            modifier = Modifier.width(320.dp),
                            title = {
                                Text("很长的原生大标题用于检测布局", Modifier.testTag("原生大标题"), maxLines = 1)
                            },
                            actions = {
                                Box(Modifier.width(200.dp).height(40.dp).testTag("原生大标题操作"))
                            },
                            windowInsets = WindowInsets(0, 0, 0, 0),
                            scrollBehavior = nativeBehavior,
                        )
                        LargeTopAppBar(
                            modifier = Modifier.width(320.dp),
                            title = {
                                Text("很长的自定义大标题用于检测布局", Modifier.testTag("自定义大标题"), maxLines = 1)
                            },
                            actions = {
                                Box(Modifier.width(200.dp).height(40.dp).testTag("自定义大标题操作"))
                            },
                            collapsedHeight = 80.dp,
                            expandedHeight = 220.dp,
                            windowInsets = WindowInsets(0, 0, 0, 0),
                            scrollBehavior = customBehavior,
                        )
                    }
                }
            }
        }

        runOnIdle {
            nativeBehavior.state.heightOffset = nativeBehavior.state.heightOffsetLimit
            customBehavior.state.heightOffset = customBehavior.state.heightOffsetLimit
        }
        val nativeTitle = onNodeWithTag("原生大标题").getUnclippedBoundsInRoot()
        val nativeActions = onNodeWithTag("原生大标题操作").getUnclippedBoundsInRoot()
        val customTitle = onNodeWithTag("自定义大标题").getUnclippedBoundsInRoot()
        val customActions = onNodeWithTag("自定义大标题操作").getUnclippedBoundsInRoot()
        assertTrue(nativeTitle.right > nativeTitle.left && nativeTitle.right <= nativeActions.left)
        assertTrue(customTitle.right > customTitle.left && customTitle.right <= customActions.left)
    }

    @Test
    fun miuixLargeTopBarKeepsCustomHeightsAndScrolling() = runComposeUiTest {
        lateinit var behavior: TopAppBarScrollBehavior
        var clicked = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
                    Column {
                        LargeTopAppBar(
                            modifier = Modifier.testTag("自定义大标题栏"),
                            title = { Text("自定义大标题") },
                            navigationIcon = {
                                TextButton(onClick = { clicked = true }) { Text("大标题返回") }
                            },
                            collapsedHeight = 80.dp,
                            expandedHeight = 220.dp,
                            windowInsets = WindowInsets(0, 0, 0, 0),
                            scrollBehavior = behavior,
                        )
                        LazyColumn(
                            modifier = Modifier
                                .height(280.dp)
                                .nestedScroll(behavior.nestedScrollConnection)
                                .testTag("大标题滚动列表"),
                        ) {
                            items((0..30).toList()) { Text("大标题内容 $it") }
                        }
                    }
                }
            }
        }
        onNodeWithTag("自定义大标题栏").assertHeightIsEqualTo(220.dp)
        onNodeWithText("大标题返回").performClick()
        runOnIdle {
            assertTrue(clicked)
            assertTrue(behavior.state.heightOffsetLimit < 0f)
        }
        onNodeWithTag("大标题滚动列表").performTouchInput { swipeUp() }
        runOnIdle { assertTrue(behavior.state.collapsedFraction > 0f) }
        runOnIdle { behavior.state.heightOffset = behavior.state.heightOffsetLimit }
        onNodeWithTag("自定义大标题栏").assertHeightIsEqualTo(80.dp)
        onNodeWithText("自定义大标题").assertIsDisplayed()
    }

    @Test
    fun miuixLargeTopBarAllowsEqualHeights() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LargeTopAppBar(
                        modifier = Modifier.testTag("固定高度大标题栏"),
                        title = { Text("固定高度标题") },
                        collapsedHeight = 80.dp,
                        expandedHeight = 80.dp,
                        windowInsets = WindowInsets(0, 0, 0, 0),
                    )
                }
            }
        }
        onNodeWithTag("固定高度大标题栏").assertHeightIsEqualTo(80.dp)
        onNodeWithText("固定高度标题").assertIsDisplayed()
    }

    @Test
    fun miuixLargeTopBarCollapsesWhenContentScrolls() = runComposeUiTest {
        lateinit var behavior: TopAppBarScrollBehavior

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
                    Column {
                        LargeTopAppBar(
                            title = { Text("滚动标题") },
                            scrollBehavior = behavior,
                        )
                        LazyColumn(
                            modifier = Modifier
                                .height(280.dp)
                                .nestedScroll(behavior.nestedScrollConnection)
                                .testTag("scrolling-list"),
                        ) {
                            items((0..30).toList()) { Text("内容 $it") }
                        }
                    }
                }
            }
        }

        onNodeWithTag("scrolling-list").performTouchInput { swipeUp() }
        runOnIdle { assertTrue(behavior.state.collapsedFraction > 0f) }
        onNodeWithText("滚动标题").assertIsDisplayed()
    }

    @Test
    fun miuixDropdownKeepsAnchorAndItemAction() = runComposeUiTest {
        var expanded by mutableStateOf(false)
        var selected by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Box {
                        Button(onClick = { expanded = true }) {
                            Text("打开菜单")
                        }
                        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            DropdownMenuItem(
                                text = {
                                    Text(if (LocalDismissState.current == null) "错误菜单" else "选择项目")
                                },
                                onClick = {
                                    selected = true
                                    expanded = false
                                },
                            )
                        }
                    }
                }
            }
        }

        onNodeWithText("打开菜单").performClick()
        onNodeWithText("选择项目").assertIsDisplayed().performClick()
        runOnIdle { assertTrue(selected) }
    }

    @Test
    fun materialSliderDefaultSlotsMatchNativeRendering() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    val state = remember { SliderState(value = 0.5f, steps = 3) }
                    val rangeState = remember {
                        androidx.compose.material3.RangeSliderState(startValue = 0.2f, endValue = 0.8f)
                    }
                    val source = remember { MutableInteractionSource() }
                    Column {
                        Box(Modifier.testTag("公共滑块手柄")) {
                            SliderDefaults.Thumb(interactionSource = source)
                        }
                        Box(Modifier.testTag("原生滑块手柄")) {
                            androidx.compose.material3.SliderDefaults.Thumb(interactionSource = source)
                        }
                        Box(Modifier.width(220.dp).height(44.dp).testTag("公共滑块轨道")) {
                            SliderDefaults.Track(sliderState = state)
                        }
                        Box(Modifier.width(220.dp).height(44.dp).testTag("原生滑块轨道")) {
                            androidx.compose.material3.SliderDefaults.Track(sliderState = state)
                        }
                        Box(Modifier.width(220.dp).height(44.dp).testTag("公共居中轨道")) {
                            SliderDefaults.CenteredTrack(sliderState = state)
                        }
                        Box(Modifier.width(220.dp).height(44.dp).testTag("原生居中轨道")) {
                            androidx.compose.material3.SliderDefaults.CenteredTrack(sliderState = state)
                        }
                        Box(Modifier.width(220.dp).height(44.dp).testTag("公共范围轨道")) {
                            SliderDefaults.Track(rangeSliderState = rangeState)
                        }
                        Box(Modifier.width(220.dp).height(44.dp).testTag("原生范围轨道")) {
                            androidx.compose.material3.SliderDefaults.Track(rangeSliderState = rangeState)
                        }
                    }
                }
            }
        }

        fun assertSameRendering(actualTag: String, nativeTag: String) {
            val actual = onNodeWithTag(actualTag).captureToImage().toPixelMap()
            val native = onNodeWithTag(nativeTag).captureToImage().toPixelMap()
            assertEquals(native.width, actual.width)
            assertEquals(native.height, actual.height)
            for (y in 0 until actual.height) {
                for (x in 0 until actual.width) {
                    assertEquals(native[x, y], actual[x, y], "$actualTag ($x, $y)")
                }
            }
        }

        assertSameRendering("公共滑块手柄", "原生滑块手柄")
        assertSameRendering("公共滑块轨道", "原生滑块轨道")
        assertSameRendering("公共居中轨道", "原生居中轨道")
        assertSameRendering("公共范围轨道", "原生范围轨道")
    }

    @Test
    fun miuixSliderDefaultThumbUsesMiuixSize() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Box(Modifier.testTag("Miuix 默认手柄")) {
                        SliderDefaults.Thumb(interactionSource = remember { MutableInteractionSource() })
                    }
                }
            }
        }

        val bounds = onNodeWithTag("Miuix 默认手柄").getUnclippedBoundsInRoot()
        assertEquals(20.16f, (bounds.right - bounds.left).value, 1f)
        assertEquals(20.16f, (bounds.bottom - bounds.top).value, 1f)
    }

    @Test
    fun sliderDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var darkTheme by mutableStateOf(false)
        var actual: SliderColors? = null
        var material: SliderColors? = null
        var expectedThumb = Color.Unspecified
        var expectedInactiveTrack = Color.Unspecified
        var expectedDisabledTrack = Color.Unspecified
        var lightInactiveTrack = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = darkTheme) {
                    actual = SliderDefaults.colors(activeTrackColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        material = androidx.compose.material3.SliderDefaults.colors(
                            activeTrackColor = Color.Red,
                        )
                    } else {
                        val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                        expectedThumb = scheme.onPrimary
                        expectedInactiveTrack = scheme.sliderBackground
                        expectedDisabledTrack = scheme.disabledPrimarySlider
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(Color.Red, actual?.activeTrackColor)
            assertEquals(expectedThumb, actual?.thumbColor)
            assertEquals(expectedInactiveTrack, actual?.inactiveTrackColor)
            assertEquals(expectedDisabledTrack, actual?.disabledActiveTrackColor)
            lightInactiveTrack = expectedInactiveTrack
            darkTheme = true
        }
        runOnIdle {
            assertEquals(Color.Red, actual?.activeTrackColor)
            assertEquals(expectedInactiveTrack, actual?.inactiveTrackColor)
            assertTrue(expectedInactiveTrack != lightInactiveTrack)
            assertEquals(expectedThumb, actual?.thumbColor)
            assertEquals(expectedDisabledTrack, actual?.disabledActiveTrackColor)
        }
    }

    @Test
    fun miuixSliderPartiallyCustomizedColorsKeepNativeInactiveTrack() = runComposeUiTest {
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        Slider(
                            value = 0.5f,
                            onValueChange = {},
                            modifier = Modifier.width(200.dp).testTag("默认滑块"),
                        )
                        Slider(
                            value = 0.5f,
                            onValueChange = {},
                            colors = SliderDefaults.colors(activeTrackColor = Color.Red),
                            modifier = Modifier.width(200.dp).testTag("部分自定义滑块"),
                        )
                        Slider(
                            value = 0.5f,
                            onValueChange = {},
                            colors = SliderDefaults.colors(activeTrackColor = Color.Red),
                            interactionSource = source,
                            modifier = Modifier.width(200.dp).testTag("交互源滑块"),
                        )
                    }
                }
            }
        }

        val native = onNodeWithTag("默认滑块").captureToImage().toPixelMap()
        val customized = onNodeWithTag("部分自定义滑块").captureToImage().toPixelMap()
        val external = onNodeWithTag("交互源滑块").captureToImage().toPixelMap()
        val nativeInactive = native[native.width * 4 / 5, native.height / 2]
        val customizedInactive = customized[customized.width * 4 / 5, customized.height / 2]
        val externalInactive = external[external.width * 4 / 5, external.height / 2]
        for (color in listOf(customizedInactive, externalInactive)) {
            assertTrue(abs(nativeInactive.red - color.red) < 0.03f)
            assertTrue(abs(nativeInactive.green - color.green) < 0.03f)
            assertTrue(abs(nativeInactive.blue - color.blue) < 0.03f)
        }
        for (pixels in listOf(customized, external)) {
            val active = pixels[pixels.width / 4, pixels.height / 2]
            assertTrue(active.red > 0.8f && active.green < 0.2f && active.blue < 0.2f)
        }
    }

    @Test
    fun miuixSliderKeepsRangeAndChangeCallback() = runComposeUiTest {
        var value by mutableStateOf(0f)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Slider(
                        value = value,
                        onValueChange = { value = it },
                        valueRange = 0f..10f,
                        steps = 3,
                    )
                }
            }
        }

        onNode(SemanticsMatcher.keyIsDefined(SemanticsActions.SetProgress))
            .performSemanticsAction(SemanticsActions.SetProgress) { it(7.5f) }
        runOnIdle { assertEquals(7.5f, value) }
    }

    @Test
    fun miuixDisabledSliderKeepsNativeTrackColorWithExternalInteractionSource() = runComposeUiTest {
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        Slider(
                            value = 0.7f,
                            onValueChange = {},
                            enabled = false,
                            modifier = Modifier.width(200.dp).testTag("原生禁用滑块"),
                        )
                        Slider(
                            value = 0.7f,
                            onValueChange = {},
                            enabled = false,
                            interactionSource = source,
                            modifier = Modifier.width(200.dp).testTag("交互源禁用滑块"),
                        )
                    }
                }
            }
        }

        val nativePixels = onNodeWithTag("原生禁用滑块").captureToImage().toPixelMap()
        val customPixels = onNodeWithTag("交互源禁用滑块").captureToImage().toPixelMap()
        val nativeColor = nativePixels[nativePixels.width / 4, nativePixels.height / 2]
        val customColor = customPixels[customPixels.width / 4, customPixels.height / 2]
        assertTrue(abs(nativeColor.red - customColor.red) < 0.03f)
        assertTrue(abs(nativeColor.green - customColor.green) < 0.03f)
        assertTrue(abs(nativeColor.blue - customColor.blue) < 0.03f)
    }

    @Test
    fun miuixSliderWithExternalInteractionSourceKeepsColorsAndRange() = runComposeUiTest {
        var value by mutableStateOf(0.5f)
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Slider(
                        value = value,
                        onValueChange = { value = it },
                        modifier = Modifier.width(200.dp).testTag("自定义滑块"),
                        colors = SliderDefaults.colors(
                            thumbColor = Color.Green,
                            activeTrackColor = Color.Red,
                            inactiveTrackColor = Color.Blue,
                        ),
                        interactionSource = source,
                    )
                }
            }
        }

        val pixels = onNodeWithTag("自定义滑块").captureToImage().toPixelMap()
        var red = 0
        var green = 0
        var blue = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.red > 0.8f && color.green < 0.2f && color.blue < 0.2f) red += 1
                if (color.green > 0.8f && color.red < 0.2f && color.blue < 0.2f) green += 1
                if (color.blue > 0.8f && color.red < 0.2f && color.green < 0.2f) blue += 1
            }
        }
        assertTrue(red > 0 && green > 0 && blue > 0)
        onNodeWithTag("自定义滑块")
            .performSemanticsAction(SemanticsActions.SetProgress) { it(0.75f) }
        runOnIdle { assertEquals(0.75f, value) }
    }

    @Test
    fun miuixSliderKeepsCustomSlotsAndGesture() = runComposeUiTest {
        var value by mutableStateOf(0f)
        var trackValue by mutableStateOf(-1f)
        var finished = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Slider(
                        value = value,
                        onValueChange = { value = it },
                        onValueChangeFinished = { finished = true },
                        modifier = Modifier.width(200.dp).testTag("插槽滑块"),
                        thumb = { Box(Modifier.size(12.dp).background(Color.Green)) },
                        track = { state ->
                            trackValue = state.value
                            Box(Modifier.width(180.dp).height(8.dp).background(Color.Blue))
                        },
                    )
                }
            }
        }
        onNodeWithTag("插槽滑块").performTouchInput { click(Offset(width * 0.8f, height / 2f)) }
        runOnIdle {
            assertTrue(value > 0.5f, "滑块拖动后的值：$value")
            assertEquals(value, trackValue)
            assertTrue(finished)
        }
        onNodeWithTag("插槽滑块").performTouchInput {
            swipe(Offset(width * 0.8f, height / 2f), Offset(width * 0.2f, height / 2f))
        }
        runOnIdle { assertTrue(value < 0.5f, "滑块拖动后的值：$value") }
    }

    @Test
    fun snackbarDefaultsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        var actualColors = emptyList<Color>()
        var expectedColors = emptyList<Color>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualShape = SnackbarDefaults.shape
                    actualColors = listOf(
                        SnackbarDefaults.color,
                        SnackbarDefaults.contentColor,
                        SnackbarDefaults.actionColor,
                        SnackbarDefaults.actionContentColor,
                        SnackbarDefaults.dismissActionContentColor,
                    )
                    if (style == UiStyle.MATERIAL) {
                        expectedShape = androidx.compose.material3.SnackbarDefaults.shape
                        expectedColors = listOf(
                            androidx.compose.material3.SnackbarDefaults.color,
                            androidx.compose.material3.SnackbarDefaults.contentColor,
                            androidx.compose.material3.SnackbarDefaults.actionColor,
                            androidx.compose.material3.SnackbarDefaults.actionContentColor,
                            androidx.compose.material3.SnackbarDefaults.dismissActionContentColor,
                        )
                    } else {
                        val colors = top.yukonga.miuix.kmp.basic.SnackbarDefaults.snackbarColors()
                        expectedShape = CardDefaults.shape
                        expectedColors = listOf(
                            colors.containerColor,
                            colors.contentColor,
                            colors.actionContentColor,
                            colors.actionContentColor,
                            colors.dismissActionContentColor,
                        )
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColors, actualColors)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColors, actualColors)
        }
    }

    @Test
    fun miuixSnackbarReturnsActionResult() = runComposeUiTest {
        var result: SnackbarResult? by mutableStateOf(null)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = remember { SnackbarHostState() }
                    LaunchedEffect(state) {
                        result = state.showSnackbar(
                            message = "消息",
                            actionLabel = "确认",
                            duration = SnackbarDuration.Indefinite,
                        )
                    }
                    SnackbarHost(hostState = state)
                }
            }
        }

        onNodeWithText("消息").assertIsDisplayed()
        onNodeWithText("确认").performClick()
        runOnIdle { assertEquals(SnackbarResult.ActionPerformed, result) }
    }

    @Test
    fun miuixSnackbarCanBeDismissedBySwiping() = runComposeUiTest {
        var result: SnackbarResult? by mutableStateOf(null)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = remember { SnackbarHostState() }
                    LaunchedEffect(state) {
                        result = state.showSnackbar(
                            message = "可滑动关闭的消息",
                            duration = SnackbarDuration.Indefinite,
                        )
                    }
                    SnackbarHost(hostState = state)
                }
            }
        }

        onNodeWithText("可滑动关闭的消息").assertIsDisplayed().performTouchInput { swipeLeft() }
        waitUntil(timeoutMillis = 5_000) { result != null }
        runOnIdle { assertEquals(SnackbarResult.Dismissed, result) }
    }

    @Test
    fun miuixSnackbarSwipeAdvancesQueuedMessages() = runComposeUiTest {
        var firstResult: SnackbarResult? by mutableStateOf(null)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = remember { SnackbarHostState() }
                    LaunchedEffect(state) {
                        firstResult = state.showSnackbar("第一条消息", duration = SnackbarDuration.Indefinite)
                        state.showSnackbar("第二条消息", duration = SnackbarDuration.Indefinite)
                    }
                    SnackbarHost(hostState = state)
                }
            }
        }

        onNodeWithText("第一条消息").assertIsDisplayed().performTouchInput { swipeRight() }
        onNodeWithText("第二条消息").assertIsDisplayed()
        runOnIdle { assertEquals(SnackbarResult.Dismissed, firstResult) }
    }

    @Test
    fun snackbarHostKeepsSeparateStateForQueuedMessages() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = remember { SnackbarHostState() }
                    LaunchedEffect(state) {
                        state.showSnackbar("消息一", duration = SnackbarDuration.Indefinite)
                        state.showSnackbar("消息二", duration = SnackbarDuration.Indefinite)
                    }
                    SnackbarHost(hostState = state) { data ->
                        var count by remember { mutableStateOf(0) }
                        Row {
                            TextButton(onClick = { count += 1 }) { Text("${data.visuals.message} 计数 $count") }
                            TextButton(onClick = data::dismiss) { Text("关闭 ${data.visuals.message}") }
                        }
                    }
                }
            }
        }

        onNodeWithText("消息一 计数 0").performClick()
        onNodeWithText("消息一 计数 1").assertIsDisplayed()
        onNodeWithText("关闭 消息一").performClick()
        onNodeWithText("消息二 计数 0").assertIsDisplayed()
    }

    @Test
    fun materialSnackbarDoesNotDismissWhenSwiped() = runComposeUiTest {
        var result: SnackbarResult? by mutableStateOf(null)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    val state = remember { SnackbarHostState() }
                    LaunchedEffect(state) {
                        result = state.showSnackbar(
                            message = "Material 消息",
                            duration = SnackbarDuration.Indefinite,
                        )
                    }
                    SnackbarHost(hostState = state)
                }
            }
        }

        onNodeWithText("Material 消息").assertIsDisplayed().performTouchInput { swipeLeft() }
        onNodeWithText("Material 消息").assertIsDisplayed()
        runOnIdle { assertEquals(null, result) }
    }

    @Test
    fun snackbarHostPreservesCustomContentWhenChangingStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val state = remember { SnackbarHostState() }
                    LaunchedEffect(state) {
                        state.showSnackbar("自定义宿主消息", duration = SnackbarDuration.Indefinite)
                    }
                    Column {
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换消息宿主风格") }
                        SnackbarHost(hostState = state) {
                            var count by remember { mutableStateOf(0) }
                            TextButton(onClick = { count += 1 }) { Text("消息宿主计数 $count") }
                        }
                    }
                }
            }
        }

        onNodeWithText("消息宿主计数 0").performClick()
        onNodeWithText("切换消息宿主风格").performClick()
        onNodeWithText("消息宿主计数 1").assertIsDisplayed()
        onNodeWithText("切换消息宿主风格").performClick()
        onNodeWithText("消息宿主计数 1").assertIsDisplayed()
    }

    @Test
    fun snackbarSlotsKeepRememberedStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Snackbar(
                        action = {
                            var count by remember { mutableStateOf(0) }
                            TextButton(onClick = { count += 1 }) { Text("操作：$count") }
                        },
                        dismissAction = {
                            var count by remember { mutableStateOf(0) }
                            TextButton(onClick = { count += 1 }) { Text("关闭：$count") }
                        },
                    ) {
                        var count by remember { mutableStateOf(0) }
                        TextButton(onClick = { count += 1 }) { Text("内容：$count") }
                    }
                }
            }
        }

        onNodeWithText("操作：0").performClick()
        onNodeWithText("关闭：0").performClick()
        onNodeWithText("内容：0").performClick()
        runOnIdle { style = UiStyle.MIUIX }
        onNodeWithText("操作：1").assertIsDisplayed()
        onNodeWithText("关闭：1").assertIsDisplayed()
        onNodeWithText("内容：1").assertIsDisplayed()
        runOnIdle { style = UiStyle.MATERIAL }
        onNodeWithText("操作：1").assertIsDisplayed()
        onNodeWithText("关闭：1").assertIsDisplayed()
        onNodeWithText("内容：1").assertIsDisplayed()
    }

    @Test
    fun miuixSnackbarKeepsCustomSlotsAndNewLine() = runComposeUiTest {
        var actionClicked = false
        var dismissClicked = false
        var observedActionColor = Color.Unspecified
        var observedDismissColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Snackbar(
                        modifier = Modifier.width(300.dp).testTag("自定义提示消息"),
                        actionOnNewLine = true,
                        containerColor = Color.Red,
                        contentColor = Color.White,
                        actionContentColor = Color.Green,
                        dismissActionContentColor = Color.Blue,
                        action = {
                            observedActionColor = LocalContentColor.current
                            TextButton(onClick = { actionClicked = true }) { Text("消息操作") }
                        },
                        dismissAction = {
                            observedDismissColor = LocalContentColor.current
                            TextButton(onClick = { dismissClicked = true }) { Text("消息关闭") }
                        },
                    ) { Text("消息内容") }
                }
            }
        }
        onNodeWithText("消息内容").assertIsDisplayed()
        assertTrue(
            onNodeWithText("消息操作").getUnclippedBoundsInRoot().top >
                onNodeWithText("消息内容").getUnclippedBoundsInRoot().top,
        )
        onNodeWithText("消息操作").performClick()
        onNodeWithText("消息关闭").performClick()
        runOnIdle {
            assertTrue(actionClicked && dismissClicked)
            assertEquals(Color.Green, observedActionColor)
            assertEquals(Color.Blue, observedDismissColor)
        }
        val pixels = onNodeWithTag("自定义提示消息").captureToImage().toPixelMap()
        var redPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.red > 0.8f && color.green < 0.2f && color.blue < 0.2f) redPixels += 1
            }
        }
        assertTrue(redPixels > 0)
    }

    @Test
    fun miuixBottomBarKeepsActionAndFloatingButtonSlots() = runComposeUiTest {
        var action by mutableStateOf("")

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    BottomAppBar(
                        actions = {
                            TextButton(onClick = { action = "普通操作" }) {
                                Text("普通操作")
                            }
                        },
                        floatingActionButton = {
                            FloatingActionButton(onClick = { action = "悬浮操作" }) {
                                Text("悬浮操作")
                            }
                        },
                    )
                }
            }
        }

        onNodeWithText("普通操作").assertIsDisplayed().performClick()
        runOnIdle { assertEquals("普通操作", action) }
        onNodeWithText("悬浮操作").assertIsDisplayed().performClick()
        runOnIdle { assertEquals("悬浮操作", action) }
    }

    @Test
    fun materialMenuDefaultsMatchNativeColors() = runComposeUiTest {
        var actual: MenuItemColors? = null
        var expected: MenuItemColors? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    actual = MenuDefaults.itemColors(textColor = Color.Red)
                    expected = androidx.compose.material3.MenuDefaults.itemColors(textColor = Color.Red)
                }
            }
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun menuContainerDefaultsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        var actualColor = Color.Unspecified
        var expectedColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualShape = MenuDefaults.shape
                    actualColor = MenuDefaults.containerColor
                    if (style == UiStyle.MATERIAL) {
                        expectedShape = androidx.compose.material3.MenuDefaults.shape
                        expectedColor = androidx.compose.material3.MenuDefaults.containerColor
                    } else {
                        expectedShape = CardDefaults.shape
                        expectedColor = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surfaceContainer
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColor, actualColor)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColor, actualColor)
        }
    }

    @Test
    fun materialMenuDefaultsExposeNativeShapesAndSelectableColors() = runComposeUiTest {
        var actual = emptyList<Any>()
        var expected = emptyList<Any>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    actual = listOf(
                        MenuDefaults.groupShape(0, 2),
                        MenuDefaults.itemShape(1, 2),
                        MenuDefaults.groupShapes(shape = RoundedCornerShape(4.dp)),
                        MenuDefaults.itemShapes(selectedShape = RoundedCornerShape(8.dp)),
                        MenuDefaults.itemVibrantColors(textColor = Color.Red),
                        MenuDefaults.selectableItemColors(selectedTextColor = Color.Blue),
                        MenuDefaults.selectableItemVibrantColors(disabledTextColor = Color.Green),
                        MenuDefaults.groupStandardContainerColor,
                        MenuDefaults.DropdownMenuSelectableItemContentPadding,
                    )
                    expected = listOf(
                        androidx.compose.material3.MenuDefaults.groupShape(0, 2),
                        androidx.compose.material3.MenuDefaults.itemShape(1, 2),
                        androidx.compose.material3.MenuDefaults.groupShapes(shape = RoundedCornerShape(4.dp)),
                        androidx.compose.material3.MenuDefaults.itemShapes(selectedShape = RoundedCornerShape(8.dp)),
                        androidx.compose.material3.MenuDefaults.itemVibrantColors(textColor = Color.Red),
                        androidx.compose.material3.MenuDefaults.selectableItemColors(selectedTextColor = Color.Blue),
                        androidx.compose.material3.MenuDefaults.selectableItemVibrantColors(disabledTextColor = Color.Green),
                        androidx.compose.material3.MenuDefaults.groupStandardContainerColor,
                        androidx.compose.material3.MenuDefaults.DropdownMenuSelectableItemContentPadding,
                    )
                }
            }
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun miuixMenuItemUsesMiuixDefaultContentColors() = runComposeUiTest {
        var expectedEnabled = Color.Unspecified
        var expectedDisabled = Color.Unspecified
        var textColor = Color.Unspecified
        var iconColor = Color.Unspecified
        var disabledColor = Color.Unspecified
        var customTextColor = Color.Unspecified
        var customIconColor = Color.Unspecified
        var defaultTrailingColor = Color.Unspecified
        var partiallyCustomizedDisabledColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedEnabled = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.onBackground
                    expectedDisabled = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.disabledOnSecondaryVariant
                    Column {
                        DropdownMenuItem(
                            text = {
                                textColor = LocalContentColor.current
                                Text("菜单文字")
                            },
                            leadingIcon = {
                                iconColor = LocalMiuixContentColor.current
                                Text("菜单图标")
                            },
                            onClick = {},
                        )
                        DropdownMenuItem(
                            text = {
                                disabledColor = LocalContentColor.current
                                Text("禁用菜单")
                            },
                            onClick = {},
                            enabled = false,
                        )
                        DropdownMenuItem(
                            text = {
                                customTextColor = LocalContentColor.current
                                Text("自定义文字")
                            },
                            leadingIcon = {
                                customIconColor = LocalMiuixContentColor.current
                                Text("自定义图标")
                            },
                            trailingIcon = {
                                defaultTrailingColor = LocalContentColor.current
                                Text("默认后置图标")
                            },
                            onClick = {},
                            colors = MenuDefaults.itemColors(
                                textColor = Color.Red,
                                leadingIconColor = Color.Blue,
                            ),
                        )
                        DropdownMenuItem(
                            text = {
                                partiallyCustomizedDisabledColor = LocalContentColor.current
                                Text("部分自定义禁用菜单")
                            },
                            onClick = {},
                            enabled = false,
                            colors = MenuDefaults.itemColors(textColor = Color.Red),
                        )
                    }
                }
            }
        }

        onNodeWithText("菜单文字").assertIsDisplayed()
        onNodeWithText("禁用菜单").assertIsDisplayed()
        runOnIdle {
            assertEquals(expectedEnabled, textColor)
            assertEquals(expectedEnabled, iconColor)
            assertEquals(expectedDisabled, disabledColor)
            assertEquals(Color.Red, customTextColor)
            assertEquals(Color.Blue, customIconColor)
            assertEquals(expectedEnabled, defaultTrailingColor)
            assertEquals(expectedDisabled, partiallyCustomizedDisabledColor)
        }
    }

    @Test
    fun dropdownMenuWithCustomPropertiesKeepsSlotStateWhenChangingStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Box {
                        Text("自定义菜单锚点")
                        DropdownMenu(
                            expanded = true,
                            onDismissRequest = {},
                            properties = PopupProperties(focusable = true, dismissOnClickOutside = false),
                        ) {
                            var count by remember { mutableStateOf(0) }
                            DropdownMenuItem(
                                text = { Text("自定义菜单计数 $count") },
                                onClick = { count += 1 },
                            )
                            DropdownMenuItem(
                                text = { Text("切换自定义菜单风格") },
                                onClick = {
                                    style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                                },
                            )
                        }
                    }
                }
            }
        }

        onNodeWithText("自定义菜单计数 0").performClick()
        onNodeWithText("切换自定义菜单风格").performClick()
        onNodeWithText("自定义菜单计数 1").assertIsDisplayed()
        onNodeWithText("切换自定义菜单风格").performClick()
        onNodeWithText("自定义菜单计数 1").assertIsDisplayed()
    }

    @Test
    fun miuixDropdownMenuKeepsCustomPropertiesAndDismissSlot() = runComposeUiTest {
        var expanded by mutableStateOf(true)
        var clicked = false
        var anchorPosition = Offset.Zero
        var menuPosition = Offset.Zero
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Box {
                        Text(
                            "菜单锚点",
                            Modifier.onGloballyPositioned { anchorPosition = it.positionOnScreen() },
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false },
                            modifier = Modifier.testTag("自定义菜单")
                                .onGloballyPositioned { menuPosition = it.positionOnScreen() },
                            offset = DpOffset(12.dp, 8.dp),
                            properties = PopupProperties(focusable = true, dismissOnClickOutside = false),
                            shape = RoundedCornerShape(0.dp),
                            containerColor = Color.Blue,
                            border = BorderStroke(2.dp, Color.Red),
                        ) {
                            val dismiss = LocalDismissState.current
                            DropdownMenuItem(
                                text = { Text("自定义菜单项") },
                                onClick = {
                                    clicked = true
                                    dismiss?.invoke()
                                },
                            )
                        }
                    }
                }
            }
        }
        onNodeWithText("自定义菜单项").assertIsDisplayed()
        runOnIdle { assertTrue(menuPosition.x > anchorPosition.x) }
        val pixels = onNodeWithTag("自定义菜单").captureToImage().toPixelMap()
        var red = 0
        var blue = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.red > 0.8f && color.blue < 0.2f) red += 1
                if (color.blue > 0.8f && color.red < 0.2f) blue += 1
            }
        }
        assertTrue(red > 0 && blue > 0)
        onNodeWithText("菜单锚点").performTouchInput { click() }
        onNodeWithText("自定义菜单项").assertIsDisplayed()
        onNodeWithText("自定义菜单项").performClick()
        runOnIdle { assertTrue(clicked && !expanded) }
    }

    @Test
    fun floatingActionButtonDefaultsMatchMaterial() = runComposeUiTest {
        var sameDefaults = false
        setContent {
            MaterialTheme {
                sameDefaults =
                    FloatingActionButtonDefaults.elevation().materialElevation ==
                        androidx.compose.material3.FloatingActionButtonDefaults.elevation() &&
                    FloatingActionButtonDefaults.loweredElevation().materialElevation ==
                        androidx.compose.material3.FloatingActionButtonDefaults.loweredElevation() &&
                    FloatingActionButtonDefaults.bottomAppBarFabElevation().materialElevation ==
                        androidx.compose.material3.FloatingActionButtonDefaults.bottomAppBarFabElevation() &&
                    FloatingActionButtonDefaults.shape == androidx.compose.material3.FloatingActionButtonDefaults.shape &&
                    FloatingActionButtonDefaults.containerColor ==
                        androidx.compose.material3.FloatingActionButtonDefaults.containerColor
            }
        }
        runOnIdle { assertTrue(sameDefaults) }
    }

    @Test
    fun miuixFloatingActionButtonDefaultsAndExplicitMaterialColorStayDistinct() = runComposeUiTest {
        var defaultColor = Color.Unspecified
        var expectedDefault = Color.Unspecified
        var explicitColor = Color.Unspecified
        var defaultShape: Shape? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    defaultColor = FloatingActionButtonDefaults.containerColor
                    defaultShape = FloatingActionButtonDefaults.shape
                    expectedDefault = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.primary
                    explicitColor = androidx.compose.material3.FloatingActionButtonDefaults.containerColor
                    FloatingActionButton(
                        onClick = {},
                        modifier = Modifier.testTag("显式悬浮按钮颜色"),
                        containerColor = explicitColor,
                    ) {}
                }
            }
        }

        runOnIdle {
            assertEquals(expectedDefault, defaultColor)
            assertEquals(CircleShape, defaultShape)
            assertTrue(explicitColor != defaultColor)
        }
        val pixels = onNodeWithTag("显式悬浮按钮颜色").captureToImage().toPixelMap()
        assertEquals(explicitColor, pixels[pixels.width / 2, pixels.height / 2])
    }

    @Test
    fun miuixFloatingActionButtonKeepsCustomElevationAndInteraction() = runComposeUiTest {
        var clicks = 0
        var pressed = false
        var observedContentColor = Color.Unspecified
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(source) {
                        source.interactions.collect { if (it is PressInteraction.Press) pressed = true }
                    }
                    Box(
                        modifier = Modifier.width(160.dp).height(100.dp)
                            .background(Color.White).testTag("悬浮按钮阴影区域"),
                        contentAlignment = androidx.compose.ui.Alignment.Center,
                    ) {
                        FloatingActionButton(
                            onClick = { clicks += 1 },
                            modifier = Modifier.size(60.dp).testTag("自定义悬浮按钮"),
                            shape = RoundedCornerShape(0.dp),
                            containerColor = Color.Red,
                            contentColor = Color.Green,
                            elevation = FloatingActionButtonDefaults.elevation(
                                defaultElevation = 0.dp,
                                pressedElevation = 12.dp,
                            ),
                            interactionSource = source,
                        ) {
                            observedContentColor = LocalContentColor.current
                            Text("悬浮")
                        }
                    }
                }
            }
        }
        val before = onNodeWithTag("悬浮按钮阴影区域").captureToImage().toPixelMap()
        onNodeWithTag("自定义悬浮按钮").performTouchInput { down(center) }
        mainClock.advanceTimeBy(1000)
        val after = onNodeWithTag("悬浮按钮阴影区域").captureToImage().toPixelMap()
        var darkerPixels = 0
        for (y in 0 until after.height) {
            for (x in 0 until after.width) {
                val old = before[x, y]
                val current = after[x, y]
                if (old.red > 0.98f && old.green > 0.98f && old.blue > 0.98f &&
                    current.red < 0.95f && current.green < 0.95f && current.blue < 0.95f
                ) {
                    darkerPixels += 1
                }
            }
        }
        runOnIdle {
            assertTrue(pressed)
            assertEquals(Color.Green, observedContentColor)
            assertTrue(darkerPixels > 0)
        }
        onNodeWithTag("自定义悬浮按钮").performTouchInput { up() }
        runOnIdle { assertEquals(1, clicks) }
    }

    @Test
    fun bottomBarDefaultsFollowStyleAndKeepExplicitMaterialColor() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualDefault = Color.Unspecified
        var expectedDefault = Color.Unspecified
        var explicitColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualDefault = BottomAppBarDefaults.containerColor
                    explicitColor = androidx.compose.material3.BottomAppBarDefaults.containerColor
                    expectedDefault = if (style == UiStyle.MATERIAL) {
                        explicitColor
                    } else {
                        top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surface
                    }
                    Column {
                        BottomAppBar(
                            modifier = Modifier.width(160.dp).testTag("显式底栏颜色"),
                            containerColor = explicitColor,
                            contentPadding = PaddingValues(0.dp),
                            windowInsets = WindowInsets(0, 0, 0, 0),
                        ) {
                            Box(Modifier.height(48.dp))
                        }
                        Button(onClick = { style = UiStyle.MIUIX }) { Text("切换底栏风格") }
                    }
                }
            }
        }
        runOnIdle { assertEquals(expectedDefault, actualDefault) }
        onNodeWithText("切换底栏风格").performClick()
        runOnIdle { assertEquals(expectedDefault, actualDefault) }
        val pixels = onNodeWithTag("显式底栏颜色").captureToImage().toPixelMap()
        assertEquals(explicitColor, pixels[pixels.width / 2, pixels.height / 2])
    }

    @Test
    fun miuixBottomBarKeepsScrollDragAndTonalElevation() = runComposeUiTest {
        lateinit var behavior: BottomAppBarScrollBehavior
        var observedElevation = 0.dp
        var expectedColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = BottomAppBarDefaults.exitAlwaysScrollBehavior(
                        snapAnimationSpec = null,
                        flingAnimationSpec = null,
                    )
                    expectedColor = MaterialTheme.colorScheme.surfaceColorAtElevation(8.dp)
                    CompositionLocalProvider(LocalAbsoluteTonalElevation provides 3.dp) {
                        Column {
                            LazyColumn(
                                modifier = Modifier.height(250.dp)
                                    .nestedScroll(behavior.nestedScrollConnection)
                                    .testTag("底栏滚动列表"),
                            ) {
                                items((0..30).toList()) { Text("底栏内容 $it") }
                            }
                            BottomAppBar(
                                modifier = Modifier.testTag("可滚动底栏"),
                                tonalElevation = 5.dp,
                                windowInsets = WindowInsets(0, 0, 0, 0),
                                scrollBehavior = behavior,
                            ) {
                                observedElevation = LocalAbsoluteTonalElevation.current
                                Text("底栏操作")
                            }
                        }
                    }
                }
            }
        }
        onNodeWithText("底栏操作").assertIsDisplayed()
        runOnIdle {
            assertEquals(8.dp, observedElevation)
            assertTrue(behavior.state.heightOffsetLimit < 0f)
        }
        val pixels = onNodeWithTag("可滚动底栏").captureToImage().toPixelMap()
        var matchingPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val pixel = pixels[x, y]
                if (abs(pixel.red - expectedColor.red) < 0.02f &&
                    abs(pixel.green - expectedColor.green) < 0.02f &&
                    abs(pixel.blue - expectedColor.blue) < 0.02f
                ) {
                    matchingPixels += 1
                }
            }
        }
        assertTrue(matchingPixels > 10)
        onNodeWithTag("底栏滚动列表").performTouchInput { swipeUp() }
        runOnIdle { assertTrue(behavior.state.collapsedFraction > 0f) }
        runOnIdle { behavior.state.heightOffset = 0f }
        onNodeWithTag("可滚动底栏").performTouchInput { swipeDown() }
        runOnIdle { assertTrue(behavior.state.collapsedFraction > 0f) }
    }

    @Test
    fun miuixBottomBarSettlesAfterDirectDrag() = runComposeUiTest {
        lateinit var behavior: BottomAppBarScrollBehavior
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    behavior = BottomAppBarDefaults.exitAlwaysScrollBehavior(flingAnimationSpec = null)
                    BottomAppBar(
                        modifier = Modifier.testTag("可吸附底栏"),
                        windowInsets = WindowInsets(0, 0, 0, 0),
                        scrollBehavior = behavior,
                    ) {
                        Box(Modifier.height(80.dp)) { Text("拖动底栏") }
                    }
                }
            }
        }
        onNodeWithTag("可吸附底栏").performTouchInput { swipeDown() }
        mainClock.advanceTimeBy(1000)
        runOnIdle { assertEquals(1f, behavior.state.collapsedFraction) }
    }

    @Test
    fun miuixListItemKeepsCustomElevationAndAllSlots() = runComposeUiTest {
        var observedElevation = 0.dp
        var expectedColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedColor = MaterialTheme.colorScheme.surfaceColorAtElevation(8.dp)
                    CompositionLocalProvider(LocalAbsoluteTonalElevation provides 3.dp) {
                        ListItem(
                            modifier = Modifier.width(320.dp).testTag("自定义高度列表项"),
                            tonalElevation = 5.dp,
                            shadowElevation = 4.dp,
                            colors = ListItemDefaults.colors(containerColor = MaterialTheme.colorScheme.surface),
                            leadingContent = { Text("列表前缀") },
                            trailingContent = { Text("列表后缀") },
                            overlineContent = { Text("列表上方") },
                            supportingContent = { Text("列表说明") },
                            headlineContent = {
                                observedElevation = LocalAbsoluteTonalElevation.current
                                Text("列表标题")
                            },
                        )
                    }
                }
            }
        }
        for (label in listOf("列表前缀", "列表后缀", "列表上方", "列表说明", "列表标题")) {
            onNodeWithText(label).assertIsDisplayed()
        }
        runOnIdle { assertEquals(8.dp, observedElevation) }
        val pixels = onNodeWithTag("自定义高度列表项").captureToImage().toPixelMap()
        var matchingPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val pixel = pixels[x, y]
                if (abs(pixel.red - expectedColor.red) < 0.02f &&
                    abs(pixel.green - expectedColor.green) < 0.02f &&
                    abs(pixel.blue - expectedColor.blue) < 0.02f
                ) {
                    matchingPixels += 1
                }
            }
        }
        assertTrue(matchingPixels > 10)
    }
    @Test
    fun segmentedButtonDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: SegmentedButtonColors? = null
        var expected: SegmentedButtonColors? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = SegmentedButtonDefaults.colors(activeContentColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        expected = androidx.compose.material3.SegmentedButtonDefaults.colors(
                            activeContentColor = Color.Red,
                        )
                    } else {
                        val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                        expected = androidx.compose.material3.SegmentedButtonDefaults.colors().copy(
                            activeContainerColor = scheme.secondaryVariant,
                            activeContentColor = Color.Red,
                            activeBorderColor = Color.Transparent,
                            inactiveContainerColor = scheme.surfaceContainer,
                            inactiveContentColor = scheme.onSurface,
                            inactiveBorderColor = Color.Transparent,
                            disabledActiveContainerColor = scheme.secondaryVariant,
                            disabledActiveContentColor = scheme.disabledOnSecondaryVariant,
                            disabledActiveBorderColor = Color.Transparent,
                            disabledInactiveContainerColor = scheme.surfaceContainer,
                            disabledInactiveContentColor = scheme.disabledOnSecondaryVariant,
                            disabledInactiveBorderColor = Color.Transparent,
                        )
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun segmentedButtonsKeepSlotsAndSelectionAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var choice by mutableStateOf(0)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Button(onClick = { style = UiStyle.MIUIX }) {
                            Text("切换分段按钮风格")
                        }
                        SingleChoiceSegmentedButtonRow {
                            repeat(2) { index ->
                                SegmentedButton(
                                    selected = choice == index,
                                    onClick = { choice = index },
                                    shape = SegmentedButtonDefaults.itemShape(index, 2),
                                    icon = { Text("图标$index") },
                                    label = { Text("选项$index") },
                                )
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("选项1").performClick()
        runOnIdle { assertEquals(1, choice) }
        onNodeWithText("切换分段按钮风格").performClick()
        onNodeWithText("图标1").assertIsDisplayed()
        onNodeWithText("选项1").assertIsSelected()
        onNodeWithText("选项0").performClick()
        onNodeWithText("选项0").assertIsSelected()
        runOnIdle { assertEquals(0, choice) }
    }

    @Test
    fun scrollableTabsKeepIndicatorAndSlotsAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var selected by mutableStateOf(0)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    Column {
                        Button(onClick = { style = UiStyle.MIUIX }) {
                            Text("切换标签风格")
                        }
                        SecondaryScrollableTabRow(
                            selectedTabIndex = selected,
                            indicator = {
                                Box(Modifier.tabIndicatorOffset(selected).testTag("标签指示器"))
                            },
                            divider = { Text("标签分隔线") },
                        ) {
                            repeat(2) { index ->
                                Tab(
                                    selected = selected == index,
                                    onClick = { selected = index },
                                    text = { Text("标签$index") },
                                    icon = { Text("标签图标$index") },
                                )
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("标签1").performClick()
        onNodeWithText("切换标签风格").performClick()
        onNodeWithText("标签分隔线").assertIsDisplayed()
        onNodeWithText("标签图标1").assertIsDisplayed()
        onNodeWithText("标签1").assertIsSelected()
        onNodeWithTag("标签指示器").assertExists()
        onNodeWithText("标签0").performClick()
        onNodeWithText("标签0").assertIsSelected()
        runOnIdle { assertEquals(0, selected) }
    }

    @Test
    fun miuixTabsKeepExplicitSelectedColorAndDefaultUnselectedColor() = runComposeUiTest {
        var defaultSelected = Color.Unspecified
        var explicitSelected = Color.Unspecified
        var defaultUnselected = Color.Unspecified
        var expectedSelected = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedSelected = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.onBackground
                    CompositionLocalProvider(LocalContentColor provides Color.Green) {
                        Column {
                            Tab(selected = true, onClick = {}, text = {
                                defaultSelected = LocalContentColor.current
                                Text("默认选中标签")
                            })
                            Tab(selected = true, onClick = {}, selectedContentColor = Color.Green) {
                                explicitSelected = LocalContentColor.current
                                Text("显式选中标签")
                            }
                            Tab(selected = false, onClick = {}, text = {
                                defaultUnselected = LocalContentColor.current
                                Text("默认未选中标签")
                            })
                        }
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expectedSelected, defaultSelected)
            assertEquals(Color.Green, explicitSelected)
            assertEquals(Color.Green, defaultUnselected)
        }
    }

    @Test
    fun tabRowDefaultsFollowStyleAndKeepExplicitMaterialColor() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualDefault = Color.Unspecified
        var expectedDefault = Color.Unspecified
        var explicitColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualDefault = TabRowDefaults.secondaryContainerColor
                    explicitColor = androidx.compose.material3.TabRowDefaults.secondaryContainerColor
                    expectedDefault = if (style == UiStyle.MATERIAL) {
                        explicitColor
                    } else {
                        top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surface
                    }
                    Column {
                        SecondaryScrollableTabRow(
                            selectedTabIndex = 0,
                            modifier = Modifier.width(200.dp).testTag("显式标签栏颜色"),
                            containerColor = explicitColor,
                            divider = {},
                            indicator = {},
                        ) {
                            Tab(selected = false, onClick = {}, text = { Text("标签内容") })
                        }
                        Button(onClick = { style = UiStyle.MIUIX }) { Text("切换标签栏风格") }
                    }
                }
            }
        }
        runOnIdle { assertEquals(expectedDefault, actualDefault) }
        onNodeWithText("切换标签栏风格").performClick()
        runOnIdle { assertEquals(expectedDefault, actualDefault) }
        val pixels = onNodeWithTag("显式标签栏颜色").captureToImage().toPixelMap()
        assertEquals(explicitColor, pixels[0, pixels.height / 2])
    }

    @Test
    fun miuixScrollableTabsUseMiuixDefaultsAndKeepSelection() = runComposeUiTest {
        var selected by mutableStateOf(0)
        var expectedSelectedColor = Color.Unspecified
        var actualSelectedColor = Color.Unspecified
        var selectedBackground = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedSelectedColor = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.onBackground
                    selectedBackground = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surfaceContainer
                    SecondaryScrollableTabRow(selectedTabIndex = selected, divider = {}) {
                        repeat(2) { index ->
                            Tab(
                                selected = selected == index,
                                onClick = { selected = index },
                                modifier = Modifier.testTag("风格标签$index"),
                                text = {
                                    if (selected == index) actualSelectedColor = LocalContentColor.current
                                    Text("风格$index")
                                },
                            )
                        }
                    }
                }
            }
        }
        onNodeWithText("风格0").assertIsSelected()
        runOnIdle { assertEquals(expectedSelectedColor, actualSelectedColor) }
        val pixels = onNodeWithTag("风格标签0").captureToImage().toPixelMap()
        var selectedPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (abs(color.red - selectedBackground.red) < 0.02f &&
                    abs(color.green - selectedBackground.green) < 0.02f &&
                    abs(color.blue - selectedBackground.blue) < 0.02f
                ) {
                    selectedPixels += 1
                }
            }
        }
        assertTrue(selectedPixels > 10)
        onNodeWithText("风格1").performClick().assertIsSelected()
        runOnIdle { assertEquals(1, selected) }
    }

    @Test
    fun tooltipAnchorKeepsRememberedStateAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    TooltipBox(
                        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                            TooltipAnchorPosition.Below,
                        ),
                        state = rememberTooltipState(),
                        tooltip = { PlainTooltip { Text("提示") } },
                    ) {
                        var count by remember { mutableStateOf(0) }
                        Button(onClick = { count += 1 }) { Text("锚点：$count") }
                    }
                }
            }
        }

        onNodeWithText("锚点：0").performClick()
        runOnIdle { style = UiStyle.MIUIX }
        onNodeWithText("锚点：1").assertIsDisplayed()
        runOnIdle { style = UiStyle.MATERIAL }
        onNodeWithText("锚点：1").assertIsDisplayed()
    }

    @Test
    fun tooltipKeepsProgrammaticStateAndContentAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        lateinit var observedState: TooltipState
        var nativeTooltipRendered = false

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val state = rememberTooltipState(isPersistent = true)
                    observedState = state
                    val scope = rememberCoroutineScope()
                    Column {
                        Button(onClick = { style = UiStyle.MIUIX }) {
                            Text("切换提示框风格")
                        }
                        TooltipBox(
                            positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                                TooltipAnchorPosition.Below,
                            ),
                            state = state,
                            tooltip = {
                                nativeTooltipRendered = miuixScope != null
                                PlainTooltip { Text("提示内容") }
                            },
                        ) {
                            Button(onClick = { scope.launch { state.show() } }) {
                                Text("显示提示")
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("显示提示").performClick()
        onNodeWithText("提示内容").assertIsDisplayed()
        runOnIdle { observedState.dismiss() }
        mainClock.advanceTimeBy(2000)
        onNodeWithText("切换提示框风格").performClick()
        runOnIdle { assertEquals(UiStyle.MIUIX, style) }
        onNodeWithText("显示提示").performClick()
        onNodeWithText("提示内容").assertIsDisplayed()
        runOnIdle { assertTrue(nativeTooltipRendered) }
        runOnIdle { observedState.dismiss() }
        mainClock.advanceTimeBy(2000)
        runOnIdle {
            assertEquals(false, observedState.transition.targetState, "tooltip target state")
        }
        onNodeWithText("提示内容").assertDoesNotExist()
    }

    @Test
    fun tooltipDefaultsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        var actualColors = emptyList<Color>()
        var expectedColors = emptyList<Color>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualShape = TooltipDefaults.plainTooltipContainerShape
                    actualColors = listOf(
                        TooltipDefaults.plainTooltipContainerColor,
                        TooltipDefaults.plainTooltipContentColor,
                    )
                    if (style == UiStyle.MATERIAL) {
                        expectedShape = androidx.compose.material3.TooltipDefaults.plainTooltipContainerShape
                        expectedColors = listOf(
                            androidx.compose.material3.TooltipDefaults.plainTooltipContainerColor,
                            androidx.compose.material3.TooltipDefaults.plainTooltipContentColor,
                        )
                    } else {
                        expectedShape = rememberMiuixSquircleShape(
                            top.yukonga.miuix.kmp.basic.TooltipDefaults.PlainTooltipCornerRadius,
                        )
                        expectedColors = listOf(
                            top.yukonga.miuix.kmp.basic.TooltipDefaults.plainTooltipContainerColor,
                            top.yukonga.miuix.kmp.basic.TooltipDefaults.plainTooltipContentColor,
                        )
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColors, actualColors)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColors, actualColors)
        }
    }

    @Test
    fun miuixTooltipWithActionKeepsSlotsAndMiuixColors() = runComposeUiTest {
        var actionCount = 0
        var dismissed = false
        var background = Color.Unspecified
        var contentColor = Color.Unspecified
        var expectedContentColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberTooltipState(initialIsVisible = true, isPersistent = true)
                    background = top.yukonga.miuix.kmp.basic.TooltipDefaults.plainTooltipContainerColor
                    expectedContentColor = top.yukonga.miuix.kmp.basic.TooltipDefaults.plainTooltipContentColor
                    TooltipBox(
                        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                            TooltipAnchorPosition.Below,
                        ),
                        state = state,
                        onDismissRequest = {
                            dismissed = true
                            state.dismiss()
                        },
                        focusable = true,
                        hasAction = true,
                        tooltip = {
                            PlainTooltip(modifier = Modifier.testTag("带操作的提示框")) {
                                contentColor = LocalContentColor.current
                                Button(onClick = { actionCount += 1 }) { Text("提示框操作") }
                            }
                        },
                    ) {
                        Text("提示框锚点")
                    }
                }
            }
        }
        onNodeWithText("提示框操作").assertIsDisplayed().performClick()
        runOnIdle {
            assertEquals(1, actionCount)
            assertEquals(expectedContentColor, contentColor)
        }
        val pixels = onNodeWithTag("带操作的提示框").captureToImage().toPixelMap()
        var matchingPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (abs(color.red - background.red) < 0.02f &&
                    abs(color.green - background.green) < 0.02f &&
                    abs(color.blue - background.blue) < 0.02f
                ) {
                    matchingPixels += 1
                }
            }
        }
        assertTrue(matchingPixels > 10)
        onNodeWithText("提示框锚点").performTouchInput { click() }
        runOnIdle { assertTrue(dismissed) }
    }

    @Test
    fun miuixTooltipKeepsCustomCaretAndContainerShape() = runComposeUiTest {
        var caretOutlineCount = 0
        val caret = object : Shape {
            override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
                caretOutlineCount += 1
                return Outline.Rectangle(Rect(-8f, 0f, 8f, 8f))
            }
        }
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TooltipBox(
                        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                            TooltipAnchorPosition.Below,
                        ),
                        state = rememberTooltipState(initialIsVisible = true, isPersistent = true),
                        tooltip = {
                            PlainTooltip(
                                modifier = Modifier.testTag("自定义箭头提示框"),
                                caretShape = caret,
                                shape = RectangleShape,
                                containerColor = Color.Red,
                                contentColor = Color.White,
                                shadowElevation = 4.dp,
                            ) {
                                Text("自定义箭头")
                            }
                        },
                    ) {
                        Text("箭头锚点")
                    }
                }
            }
        }
        onNodeWithText("自定义箭头").assertIsDisplayed()
        val pixels = onNodeWithTag("自定义箭头提示框").captureToImage().toPixelMap()
        val corner = pixels[1, 1]
        assertTrue(corner.red > 0.8f && corner.green < 0.2f && corner.blue < 0.2f)
        runOnIdle { assertTrue(caretOutlineCount > 0) }
    }

    @Test
    fun bottomSheetKeepsSlotsAndProgrammaticState() = runComposeUiTest {
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    observedState = state
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(
                        onDismissRequest = {},
                        sheetState = state,
                        dragHandle = { Text("弹层手柄") },
                    ) {
                        Button(onClick = { scope.launch { state.hide() } }) {
                            Text("收起弹层")
                        }
                    }
                }
            }
        }

        onNodeWithText("弹层手柄").assertIsDisplayed()
        onNodeWithText("收起弹层").assertIsDisplayed()
        runOnIdle { assertTrue(observedState.isVisible) }
        onNodeWithText("收起弹层").performClick()
        waitUntil(timeoutMillis = 5_000) { observedState.currentValue == SheetValue.Hidden }
        runOnIdle { assertEquals(SheetValue.Hidden, observedState.currentValue) }
    }

    @Test
    fun materialBottomSheetDefaultsMatchMaterial() = runComposeUiTest {
        var defaultsMatch = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    defaultsMatch = BottomSheetDefaults.HiddenShape == androidx.compose.material3.BottomSheetDefaults.HiddenShape &&
                        BottomSheetDefaults.ExpandedShape == androidx.compose.material3.BottomSheetDefaults.ExpandedShape &&
                        BottomSheetDefaults.ContainerColor == androidx.compose.material3.BottomSheetDefaults.ContainerColor &&
                        BottomSheetDefaults.ScrimColor == androidx.compose.material3.BottomSheetDefaults.ScrimColor &&
                        BottomSheetDefaults.Elevation == androidx.compose.material3.BottomSheetDefaults.Elevation &&
                        BottomSheetDefaults.SheetPeekHeight == androidx.compose.material3.BottomSheetDefaults.SheetPeekHeight &&
                        BottomSheetDefaults.SheetMaxWidth == androidx.compose.material3.BottomSheetDefaults.SheetMaxWidth
                    Column {
                        BottomSheetDefaults.DragHandle(modifier = Modifier.testTag("公共手柄"))
                        androidx.compose.material3.BottomSheetDefaults.DragHandle(modifier = Modifier.testTag("原始手柄"))
                    }
                }
            }
        }
        runOnIdle { assertTrue(defaultsMatch) }
        val actual = onNodeWithTag("公共手柄").captureToImage().toPixelMap()
        val expected = onNodeWithTag("原始手柄").captureToImage().toPixelMap()
        assertEquals(expected.width, actual.width)
        assertEquals(expected.height, actual.height)
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                assertEquals(expected[x, y], actual[x, y])
            }
        }
    }

    @Test
    fun bottomSheetDefaultsFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualShape: Shape? = null
        var expectedShape: Shape? = null
        var actualColors = emptyList<Color>()
        var expectedColors = emptyList<Color>()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualShape = BottomSheetDefaults.ExpandedShape
                    actualColors = listOf(BottomSheetDefaults.ContainerColor, BottomSheetDefaults.ScrimColor)
                    if (style == UiStyle.MATERIAL) {
                        expectedShape = androidx.compose.material3.BottomSheetDefaults.ExpandedShape
                        expectedColors = listOf(
                            androidx.compose.material3.BottomSheetDefaults.ContainerColor,
                            androidx.compose.material3.BottomSheetDefaults.ScrimColor,
                        )
                    } else {
                        expectedShape = rememberMiuixTopSquircleShape(
                            top.yukonga.miuix.kmp.layout.BottomSheetDefaults.cornerRadius,
                        )
                        expectedColors = listOf(
                            top.yukonga.miuix.kmp.layout.BottomSheetDefaults.backgroundColor(),
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.windowDimming,
                        )
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColors, actualColors)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expectedShape, actualShape)
            assertEquals(expectedColors, actualColors)
        }
    }

    @Test
    fun miuixBottomSheetDefaultShapeMatchesNativeSurface() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val radius = top.yukonga.miuix.kmp.layout.BottomSheetDefaults.cornerRadius
                    Row {
                        Box(
                            Modifier.width(120.dp).height(64.dp)
                                .background(Color.Red, BottomSheetDefaults.ExpandedShape)
                                .testTag("公共弹层轮廓"),
                        )
                        Box(
                            Modifier.width(120.dp).height(64.dp)
                                .squircleBackground(
                                    color = Color.Red,
                                    topStart = radius,
                                    topEnd = radius,
                                    bottomEnd = 0.dp,
                                    bottomStart = 0.dp,
                                )
                                .testTag("原生弹层轮廓"),
                        )
                    }
                }
            }
        }
        val actual = onNodeWithTag("公共弹层轮廓").captureToImage().toPixelMap()
        val native = onNodeWithTag("原生弹层轮廓").captureToImage().toPixelMap()
        assertEquals(native.width, actual.width)
        assertEquals(native.height, actual.height)
        var totalDifference = 0f
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                totalDifference += abs(native[x, y].alpha - actual[x, y].alpha)
            }
        }
        val averageDifference = totalDifference / (actual.width * actual.height)
        assertTrue(averageDifference < 0.02f, "弹层轮廓平均透明度差：$averageDifference")
    }

    @Test
    fun miuixBottomSheetDragHandleKeepsCustomColorAndSize() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    BottomSheetDefaults.DragHandle(
                        modifier = Modifier.width(100.dp).testTag("自定义手柄"),
                        width = 32.dp,
                        height = 6.dp,
                        color = Color.Red,
                    )
                }
            }
        }
        val pixels = onNodeWithTag("自定义手柄").captureToImage().toPixelMap()
        var redPixels = 0
        var left = pixels.width
        var right = -1
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.red > 0.8f && color.green < 0.2f && color.blue < 0.2f) {
                    redPixels += 1
                    left = minOf(left, x)
                    right = maxOf(right, x)
                }
            }
        }
        assertTrue(redPixels > 0)
        assertTrue(abs((right - left + 1).toFloat() / pixels.width - 0.32f) < 0.05f)
    }

    @Test
    fun miuixBottomSheetKeepsSlotsAndAwaitsProgrammaticHide() = runComposeUiTest {
        lateinit var observedState: SheetState
        var hideCompleted by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    observedState = state
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(
                        onDismissRequest = {},
                        sheetState = state,
                        dragHandle = { Text("自定义弹层手柄") },
                    ) {
                        Text(if (LocalDismissState.current == null) "错误弹层" else "Miuix 弹层正文")
                        Button(onClick = {
                            scope.launch {
                                state.hide()
                                hideCompleted = true
                            }
                        }) {
                            Text("关闭 Miuix 弹层")
                        }
                    }
                }
            }
        }

        onNodeWithText("自定义弹层手柄").assertIsDisplayed()
        onNodeWithText("Miuix 弹层正文").assertIsDisplayed()
        runOnIdle { assertTrue(observedState.isVisible) }
        onNodeWithText("关闭 Miuix 弹层").performClick()
        waitUntil(timeoutMillis = 5_000) { hideCompleted }
        runOnIdle {
            assertEquals(SheetValue.Hidden, observedState.currentValue)
            assertEquals(SheetValue.Hidden, observedState.targetValue)
        }
    }

    @Test
    fun miuixBottomSheetDoesNotConfirmHiddenDuringRecomposition() = runComposeUiTest {
        var revision by mutableStateOf(0)
        var hiddenConfirmations = 0

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                        confirmValueChange = {
                            if (it == SheetValue.Hidden) hiddenConfirmations += 1
                            it != SheetValue.Hidden
                        },
                    )
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        Text("弹层版本 $revision")
                    }
                }
            }
        }

        runOnIdle {
            hiddenConfirmations = 0
            revision += 1
        }
        runOnIdle { assertEquals(0, hiddenConfirmations) }
    }

    @Test
    fun miuixBottomSheetDismissSlotRespectsCustomConfirmation() = runComposeUiTest {
        var allowHide by mutableStateOf(false)
        var dismissed by mutableStateOf(false)
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                        confirmValueChange = { it != SheetValue.Hidden || allowHide },
                    )
                    observedState = state
                    ModalBottomSheet(onDismissRequest = { dismissed = true }, sheetState = state) {
                        val dismiss = LocalDismissState.current
                        Button(onClick = { dismiss?.invoke() }) {
                            Text(if (dismiss == null) "缺少关闭操作" else "请求关闭弹层插槽")
                        }
                    }
                }
            }
        }

        onNodeWithText("请求关闭弹层插槽").performClick()
        runOnIdle {
            assertTrue(observedState.isVisible)
            assertTrue(!dismissed)
            allowHide = true
        }
        onNodeWithText("请求关闭弹层插槽").performClick()
        waitUntil(timeoutMillis = 5_000) { dismissed }
        runOnIdle { assertEquals(SheetValue.Hidden, observedState.currentValue) }
    }

    @Test
    fun miuixBottomSheetConcurrentHideWaitsForAnimation() = runComposeUiTest {
        var secondHideFinishedWhileVisible = false
        var secondHideCompleted = false

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        Button(onClick = {
                            scope.launch { state.hide() }
                            scope.launch {
                                state.hide()
                                secondHideFinishedWhileVisible = state.isVisible
                                secondHideCompleted = true
                            }
                        }) {
                            Text("并发关闭弹层")
                        }
                    }
                }
            }
        }

        onNodeWithText("并发关闭弹层").performClick()
        waitUntil(timeoutMillis = 5_000) { secondHideCompleted }
        runOnIdle { assertTrue(!secondHideFinishedWhileVisible) }
    }

    @Test
    fun miuixBottomSheetHideWaitsForUserDismissal() = runComposeUiTest {
        var hideFinishedWhileVisible = false
        var hideCompleted = false
        var dismissed = false

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(onDismissRequest = { dismissed = true }, sheetState = state) {
                        val dismiss = LocalDismissState.current
                        Button(onClick = {
                            dismiss?.invoke()
                            scope.launch {
                                state.hide()
                                hideFinishedWhileVisible = state.isVisible
                                hideCompleted = true
                            }
                        }) {
                            Text("同时请求关闭弹层")
                        }
                    }
                }
            }
        }

        onNodeWithText("同时请求关闭弹层").performClick()
        waitUntil(timeoutMillis = 5_000) { hideCompleted && dismissed }
        runOnIdle { assertTrue(!hideFinishedWhileVisible) }
    }

    @Test
    fun bottomSheetWithCustomConfirmationKeepsSlotStateWhenChangingStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                        confirmValueChange = { true },
                    )
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        var count by remember { mutableStateOf(0) }
                        Button(onClick = { count += 1 }) { Text("自定义弹层计数 $count") }
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) { Text("切换自定义弹层风格") }
                    }
                }
            }
        }

        onNodeWithText("自定义弹层计数 0").performClick()
        onNodeWithText("切换自定义弹层风格").performClick()
        onNodeWithText("自定义弹层计数 1").assertIsDisplayed()
        onNodeWithText("切换自定义弹层风格").performClick()
        onNodeWithText("自定义弹层计数 1").assertIsDisplayed()
    }

    @Test
    fun miuixBottomSheetSupportsDisablingAllUserDismissal() = runComposeUiTest {
        var hideCompleted = false
        var dismissed = false
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    observedState = state
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(
                        onDismissRequest = { dismissed = true },
                        sheetState = state,
                        sheetGesturesEnabled = false,
                        properties = ModalBottomSheetProperties(
                            shouldDismissOnBackPress = false,
                            shouldDismissOnClickOutside = false,
                        ),
                    ) {
                        Text(if (LocalDismissState.current == null) "兼容弹层" else "不可手势关闭的原生弹层")
                        Button(onClick = {
                            scope.launch {
                                state.hide()
                                hideCompleted = true
                            }
                        }) {
                            Text("程序关闭弹层")
                        }
                    }
                }
            }
        }

        onNodeWithText("不可手势关闭的原生弹层").assertIsDisplayed().performTouchInput { swipeDown() }
        runOnIdle {
            assertTrue(observedState.isVisible)
            assertTrue(!dismissed)
        }
        onNodeWithText("程序关闭弹层").performClick()
        waitUntil(timeoutMillis = 5_000) { hideCompleted }
        runOnIdle {
            assertEquals(SheetValue.Hidden, observedState.currentValue)
            assertTrue(!dismissed)
        }
    }

    @Test
    fun miuixBottomSheetRespectsHiddenStateVeto() = runComposeUiTest {
        var allowHide by mutableStateOf(false)
        var hideAttemptCompleted by mutableStateOf(false)
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                        confirmValueChange = { it != SheetValue.Hidden || allowHide },
                    )
                    observedState = state
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        Button(onClick = {
                            scope.launch {
                                state.hide()
                                hideAttemptCompleted = true
                            }
                        }) {
                            Text("请求关闭弹层")
                        }
                    }
                }
            }
        }

        onNodeWithText("请求关闭弹层").assertIsDisplayed().performClick()
        waitUntil(timeoutMillis = 5_000) { hideAttemptCompleted }
        runOnIdle {
            assertTrue(observedState.isVisible)
            assertEquals(SheetValue.Expanded, observedState.currentValue)
            allowHide = true
            hideAttemptCompleted = false
        }
        onNodeWithText("请求关闭弹层").performClick()
        waitUntil(timeoutMillis = 5_000) { hideAttemptCompleted }
        runOnIdle { assertEquals(SheetValue.Hidden, observedState.currentValue) }
    }

    @Test
    fun miuixBottomSheetDismissRequestRunsAfterClosing() = runComposeUiTest {
        var dismissed by mutableStateOf(false)
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    observedState = state
                    ModalBottomSheet(onDismissRequest = { dismissed = true }, sheetState = state) {
                        val dismiss = LocalDismissState.current
                        Button(onClick = { dismiss?.invoke() }) {
                            Text("用户请求关闭")
                        }
                    }
                }
            }
        }

        onNodeWithText("用户请求关闭").assertIsDisplayed()
        runOnIdle { assertTrue(observedState.requireOffset().isFinite()) }
        onNodeWithText("用户请求关闭").performClick()
        waitUntil(timeoutMillis = 5_000) { dismissed }
        runOnIdle { assertEquals(SheetValue.Hidden, observedState.currentValue) }
    }

    @Test
    fun bottomSheetKeepsContentWhenChangingStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    observedState = state
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        Button(onClick = {
                            style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                        }) {
                            Text("切换弹层风格")
                        }
                        Text(if (LocalDismissState.current == null) "Material 弹层" else "Miuix 原生弹层")
                    }
                }
            }
        }

        onNodeWithText("Material 弹层").assertIsDisplayed()
        onNodeWithText("切换弹层风格").performClick()
        onNodeWithText("Miuix 原生弹层").assertIsDisplayed()
        runOnIdle { assertTrue(observedState.isVisible) }
        onNodeWithText("切换弹层风格").performClick()
        onNodeWithText("Material 弹层").assertIsDisplayed()
        runOnIdle { assertTrue(observedState.isVisible) }
    }

    @Test
    fun miuixBottomSheetWithPartialStateKeepsMaterialStateBehavior() = runComposeUiTest {
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(initialValue = SheetValue.Hidden)
                    observedState = state
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        Text(if (LocalDismissState.current == null) "部分展开弹层" else "错误的原生弹层")
                    }
                }
            }
        }

        onNodeWithText("部分展开弹层").assertIsDisplayed()
        runOnIdle { assertTrue(observedState.isVisible) }
    }

    @Test
    fun miuixPartialBottomSheetKeepsAnchorsAndUsesMiuixSurface() = runComposeUiTest {
        lateinit var state: SheetState
        var background = Color.Unspecified
        var partialOffset = 0f
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    state = rememberBottomSheetState(initialValue = SheetValue.Hidden)
                    background = top.yukonga.miuix.kmp.layout.BottomSheetDefaults.backgroundColor()
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(
                        onDismissRequest = {},
                        sheetState = state,
                        modifier = Modifier.testTag("部分展开弹层"),
                    ) {
                        Column(Modifier.height(1200.dp)) {
                            Button(onClick = { scope.launch { state.expand() } }) { Text("完全展开") }
                            Button(onClick = { scope.launch { state.partialExpand() } }) { Text("部分展开") }
                            Button(onClick = { scope.launch { state.hide() } }) { Text("隐藏弹层") }
                        }
                    }
                }
            }
        }
        onNodeWithText("完全展开").assertIsDisplayed()
        runOnIdle {
            assertTrue(state.hasPartiallyExpandedState)
            assertEquals(SheetValue.PartiallyExpanded, state.currentValue)
            partialOffset = state.requireOffset()
        }
        val pixels = onNodeWithTag("部分展开弹层").captureToImage().toPixelMap()
        var surfacePixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (abs(color.red - background.red) < 0.02f &&
                    abs(color.green - background.green) < 0.02f &&
                    abs(color.blue - background.blue) < 0.02f
                ) {
                    surfacePixels += 1
                }
            }
        }
        assertTrue(surfacePixels > 100)
        onNodeWithText("完全展开").performClick()
        runOnIdle {
            assertEquals(SheetValue.Expanded, state.currentValue)
            assertTrue(state.requireOffset() < partialOffset)
        }
        onNodeWithText("部分展开").performClick()
        runOnIdle { assertEquals(SheetValue.PartiallyExpanded, state.currentValue) }
        onNodeWithTag("部分展开弹层").performTouchInput { swipeUp() }
        runOnIdle { assertEquals(SheetValue.Expanded, state.currentValue) }
        onNodeWithText("部分展开").performClick()
        runOnIdle { assertEquals(SheetValue.PartiallyExpanded, state.currentValue) }
        onNodeWithText("隐藏弹层").performClick()
        runOnIdle { assertEquals(SheetValue.Hidden, state.currentValue) }
    }

    @Test
    fun miuixPullToRefreshKeepsIndicatorSlotAndGesture() = runComposeUiTest {
        var refreshCount by mutableStateOf(0)
        var isRefreshing by mutableStateOf(false)
        lateinit var observedState: PullToRefreshState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberPullToRefreshState()
                    observedState = state
                    PullToRefreshBox(
                        state = state,
                        modifier = Modifier.height(600.dp),
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            refreshCount += 1
                            isRefreshing = true
                        },
                        indicator = { Text("自定义刷新指示器") },
                    ) {
                        LazyColumn(modifier = Modifier.height(600.dp).testTag("刷新列表")) {
                            items(30) { Text("刷新内容$it") }
                        }
                    }
                }
            }
        }

        onNodeWithText("自定义刷新指示器").assertIsDisplayed()
        onNodeWithTag("刷新列表").performTouchInput {
            down(androidx.compose.ui.geometry.Offset(centerX, height * 0.1f))
            moveTo(androidx.compose.ui.geometry.Offset(centerX, height * 0.9f), 800)
        }
        runOnIdle { assertTrue(observedState.distanceFraction > 0f) }
        onNodeWithTag("刷新列表").performTouchInput { up() }
        waitUntil(timeoutMillis = 5_000) { refreshCount == 1 }
        runOnIdle { assertTrue(isRefreshing) }
    }

    @Test
    fun miuixPullToRefreshStateSupportsProgrammaticMovement() = runComposeUiTest {
        lateinit var state: PullToRefreshState
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    state = rememberPullToRefreshState()
                    val scope = rememberCoroutineScope()
                    Column {
                        Button(onClick = { scope.launch { state.snapTo(0.5f) } }) { Text("设置下拉距离") }
                        Button(onClick = { scope.launch { state.animateToThreshold() } }) { Text("展开刷新") }
                        Button(onClick = { scope.launch { state.animateToHidden() } }) { Text("收起刷新") }
                        PullToRefreshBox(
                            isRefreshing = false,
                            onRefresh = {},
                            modifier = Modifier.height(200.dp),
                            state = state,
                        ) { Text("可刷新内容") }
                    }
                }
            }
        }
        onNodeWithText("设置下拉距离").performClick()
        runOnIdle { assertTrue(abs(state.distanceFraction - 0.5f) < 0.01f) }
        onNodeWithText("展开刷新").performClick()
        mainClock.advanceTimeBy(2000)
        runOnIdle {
            assertTrue(abs(state.distanceFraction - 1f) < 0.01f)
            assertEquals(false, state.isAnimating)
        }
        onNodeWithText("收起刷新").performClick()
        mainClock.advanceTimeBy(2000)
        runOnIdle { assertTrue(abs(state.distanceFraction) < 0.01f) }
    }

    @Test
    fun disabledPullToRefreshDoesNotCallRefresh() = runComposeUiTest {
        var refreshCount by mutableStateOf(0)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    PullToRefreshBox(
                        modifier = Modifier.height(600.dp),
                        isRefreshing = false,
                        onRefresh = { refreshCount += 1 },
                        enabled = false,
                    ) {
                        LazyColumn(modifier = Modifier.height(600.dp).testTag("禁用刷新列表")) {
                            items(30) { Text("禁用刷新内容$it") }
                        }
                    }
                }
            }
        }

        onNodeWithTag("禁用刷新列表").performTouchInput { swipeDown(durationMillis = 800) }
        runOnIdle { assertEquals(0, refreshCount) }
    }

    @Test
    fun materialPullToRefreshKeepsGestureAndContent() = runComposeUiTest {
        var refreshCount by mutableStateOf(0)
        var isRefreshing by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MATERIAL, darkTheme = false) {
                    PullToRefreshBox(
                        modifier = Modifier.height(600.dp),
                        isRefreshing = isRefreshing,
                        onRefresh = {
                            refreshCount += 1
                            isRefreshing = true
                        },
                    ) {
                        LazyColumn(modifier = Modifier.height(600.dp).testTag("Material 刷新列表")) {
                            items(30) { Text("Material 刷新内容$it") }
                        }
                    }
                }
            }
        }

        onNodeWithText("Material 刷新内容0").assertIsDisplayed()
        onNodeWithTag("Material 刷新列表").performTouchInput { swipeDown(durationMillis = 800) }
        waitUntil(timeoutMillis = 5_000) { refreshCount == 1 }
        runOnIdle { assertTrue(isRefreshing) }
    }

    @OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
    @Test
    fun nestedPageContainersKeepStateAcrossStyleChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    CompositionLocalProvider(
                        LocalNavigationSuiteScaffoldOverride provides if (style == UiStyle.MIUIX) {
                            MiuixNavigationSuiteScaffoldOverride
                        } else {
                            DefaultNavigationSuiteScaffoldOverride
                        },
                    ) {
                        NavigationSuiteScaffold(
                            layoutType = NavigationSuiteType.NavigationBar,
                            navigationSuiteItems = {},
                        ) {
                            Scaffold { padding ->
                                Surface(modifier = Modifier.padding(padding)) {
                                    Card {
                                        PullToRefreshBox(isRefreshing = false, onRefresh = {}) {
                                            var count by remember { mutableStateOf(0) }
                                            Column {
                                                TooltipBox(
                                                    positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
                                                        TooltipAnchorPosition.Below,
                                                    ),
                                                    state = rememberTooltipState(),
                                                    tooltip = { PlainTooltip { Text("嵌套提示") } },
                                                ) {
                                                    Button(onClick = { count += 1 }) {
                                                        Text("嵌套计数：$count")
                                                    }
                                                }
                                                Button(onClick = {
                                                    style = if (style == UiStyle.MATERIAL) {
                                                        UiStyle.MIUIX
                                                    } else {
                                                        UiStyle.MATERIAL
                                                    }
                                                }) { Text("切换嵌套风格") }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("嵌套计数：0").performClick()
        repeat(4) {
            onNodeWithText("切换嵌套风格").performClick()
            onNodeWithText("嵌套计数：1").assertIsDisplayed()
        }
    }

    @OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
    @Test
    fun navigationContentKeepsStateWhenOverrideChanges() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    CompositionLocalProvider(
                        LocalNavigationSuiteScaffoldOverride provides if (style == UiStyle.MIUIX) {
                            MiuixNavigationSuiteScaffoldOverride
                        } else {
                            DefaultNavigationSuiteScaffoldOverride
                        },
                    ) {
                        NavigationSuiteScaffold(
                            layoutType = NavigationSuiteType.NavigationBar,
                            navigationSuiteItems = {},
                        ) {
                            var count by remember { mutableStateOf(0) }
                            Column {
                                Button(onClick = { count += 1 }) { Text("导航页面计数：$count") }
                                Button(onClick = {
                                    style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                                }) { Text("切换导航风格") }
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("导航页面计数：0").performClick()
        onNodeWithText("切换导航风格").performClick()
        onNodeWithText("导航页面计数：1").assertIsDisplayed()
        onNodeWithText("切换导航风格").performClick()
        onNodeWithText("导航页面计数：1").assertIsDisplayed()
    }

    @Test
    fun navigationItemDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: androidx.compose.material3.NavigationBarItemColors? = null
        var expected: androidx.compose.material3.NavigationBarItemColors? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = NavigationBarItemDefaults.colors(indicatorColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        expected = androidx.compose.material3.NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Red,
                        )
                    } else {
                        val color = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.onSurfaceContainer
                        val unselectedAlpha = top.yukonga.miuix.kmp.basic.NavigationBarDefaults.UnselectedAlpha
                        expected = androidx.compose.material3.NavigationBarItemDefaults.colors().copy(
                            selectedIconColor = color,
                            selectedTextColor = color,
                            selectedIndicatorColor = Color.Red,
                            unselectedIconColor = color.copy(alpha = color.alpha * unselectedAlpha),
                            unselectedTextColor = color.copy(alpha = color.alpha * unselectedAlpha),
                            disabledIconColor = color.copy(alpha = color.alpha * 0.38f),
                            disabledTextColor = color.copy(alpha = color.alpha * 0.38f),
                        )
                    }
                }
            }
        }
        runOnIdle {
            assertEquals(expected, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle { assertEquals(expected, actual) }
    }

    @Test
    fun navigationSuiteDefaultsKeepMiuixRailAndDrawerColorsWithCustomBar() = runComposeUiTest {
        var observedRailIcon = Color.Unspecified
        var observedRailBackground = Color.Unspecified
        var observedDrawerIcon = Color.Unspecified
        var observedDrawerBackground = Color.Unspecified
        var expectedIcon = Color.Unspecified
        var expectedBackground = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val scheme = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme
                    expectedIcon = scheme.onSurfaceContainer
                    expectedBackground = scheme.surfaceContainerHigh
                    val colors = NavigationSuiteDefaults.itemColors(
                        navigationBarItemColors = NavigationBarItemDefaults.colors(indicatorColor = Color.Red),
                    )
                    observedRailIcon = colors.navigationRailItemColors.unselectedIconColor
                    observedRailBackground = colors.navigationRailItemColors.selectedIndicatorColor
                    observedDrawerIcon = colors.navigationDrawerItemColors.iconColor(false).value
                    observedDrawerBackground = colors.navigationDrawerItemColors.containerColor(true).value
                }
            }
        }
        runOnIdle {
            assertEquals(expectedIcon, observedRailIcon)
            assertEquals(expectedBackground, observedRailBackground)
            assertEquals(expectedIcon, observedDrawerIcon)
            assertEquals(expectedBackground, observedDrawerBackground)
        }
    }

    @OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
    @Test
    fun miuixNavigationUsesCustomSelectedIndicatorColors() = runComposeUiTest {
        var layout by mutableStateOf(NavigationSuiteType.NavigationBar)
        var drawerIconColor = Color.Unspecified
        var drawerLabelColor = Color.Unspecified
        var drawerBadgeColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    CompositionLocalProvider(
                        LocalNavigationSuiteScaffoldOverride provides MiuixNavigationSuiteScaffoldOverride,
                    ) {
                        val colors = NavigationSuiteDefaults.itemColors(
                            navigationBarItemColors = NavigationBarItemDefaults.colors(indicatorColor = Color.Red),
                            navigationRailItemColors = androidx.compose.material3.NavigationRailItemDefaults.colors(
                                indicatorColor = Color.Blue,
                            ),
                            navigationDrawerItemColors = androidx.compose.material3.NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color.Green,
                                selectedIconColor = Color.Magenta,
                                selectedTextColor = Color.Cyan,
                                selectedBadgeColor = Color.Yellow,
                            ),
                        )
                        NavigationSuiteScaffold(
                            layoutType = layout,
                            navigationSuiteItems = {
                                item(
                                    selected = true,
                                    onClick = {},
                                    modifier = Modifier.testTag("自定义导航项"),
                                    icon = {
                                        drawerIconColor = LocalContentColor.current
                                        Box(Modifier.size(24.dp))
                                    },
                                    label = {
                                        drawerLabelColor = LocalContentColor.current
                                        Text("导航项")
                                    },
                                    badge = {
                                        drawerBadgeColor = LocalContentColor.current
                                        Text("导航徽标")
                                    },
                                    colors = colors,
                                )
                            },
                        ) {
                            Button(onClick = {
                                layout = when (layout) {
                                    NavigationSuiteType.NavigationBar -> NavigationSuiteType.NavigationRail
                                    NavigationSuiteType.NavigationRail -> NavigationSuiteType.NavigationDrawer
                                    else -> NavigationSuiteType.NavigationBar
                                }
                            }) { Text("切换导航方向") }
                        }
                    }
                }
            }
        }

        var pixels = onNodeWithTag("自定义导航项").captureToImage().toPixelMap()
        assertTrue((0 until pixels.height).any { y ->
            (0 until pixels.width).any { x -> pixels[x, y] == Color.Red }
        })
        onNodeWithText("切换导航方向").performClick()
        pixels = onNodeWithTag("自定义导航项").captureToImage().toPixelMap()
        assertTrue((0 until pixels.height).any { y ->
            (0 until pixels.width).any { x -> pixels[x, y] == Color.Blue }
        })
        onNodeWithText("切换导航方向").performClick()
        pixels = onNodeWithTag("自定义导航项").captureToImage().toPixelMap()
        assertTrue((0 until pixels.height).any { y ->
            (0 until pixels.width).any { x -> pixels[x, y] == Color.Green }
        })
        runOnIdle {
            assertEquals(Color.Magenta, drawerIconColor)
            assertEquals(Color.Cyan, drawerLabelColor)
            assertEquals(Color.Yellow, drawerBadgeColor)
        }
    }

    @OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
    @Test
    fun miuixNavigationUsesNativeUnselectedColorsForEachLayout() = runComposeUiTest {
        var useRail by mutableStateOf(false)
        var observedColor = Color.Unspecified
        var expectedColor = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val color = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.onSurfaceContainer
                    expectedColor = if (useRail) {
                        color
                    } else {
                        color.copy(
                            alpha = color.alpha * top.yukonga.miuix.kmp.basic.NavigationBarDefaults.UnselectedAlpha,
                        )
                    }
                    CompositionLocalProvider(
                        LocalNavigationSuiteScaffoldOverride provides MiuixNavigationSuiteScaffoldOverride,
                    ) {
                        NavigationSuiteScaffold(
                            layoutType = if (useRail) {
                                NavigationSuiteType.WideNavigationRailCollapsed
                            } else {
                                NavigationSuiteType.NavigationBar
                            },
                            navigationSuiteItems = {
                                item(
                                    selected = false,
                                    onClick = {},
                                    icon = {
                                        observedColor = LocalContentColor.current
                                        Text("未选中导航图标")
                                    },
                                    label = { Text("未选中导航") },
                                )
                            },
                        ) {
                            Button(onClick = { useRail = true }) { Text("切换到侧栏") }
                        }
                    }
                }
            }
        }
        runOnIdle { assertEquals(expectedColor, observedColor) }
        onNodeWithText("切换到侧栏").performClick()
        runOnIdle { assertEquals(expectedColor, observedColor) }
    }

    @OptIn(ExperimentalMaterial3AdaptiveComponentOverrideApi::class)
    @Test
    fun miuixNavigationKeepsItemSlotsAndSelectionInBarAndRail() = runComposeUiTest {
        var selected by mutableStateOf(0)
        var useRail by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    CompositionLocalProvider(
                        LocalNavigationSuiteScaffoldOverride provides MiuixNavigationSuiteScaffoldOverride,
                    ) {
                        NavigationSuiteScaffold(
                            layoutType = if (useRail) {
                                NavigationSuiteType.WideNavigationRailCollapsed
                            } else {
                                NavigationSuiteType.NavigationBar
                            },
                            navigationSuiteItems = {
                                repeat(2) { index ->
                                    item(
                                        selected = selected == index,
                                        onClick = { selected = index },
                                        icon = { Text("导航图标$index") },
                                        label = { Text("导航标签$index") },
                                        badge = if (index == 1) ({ Text("导航徽标") }) else null,
                                    )
                                }
                            },
                        ) {
                            Button(onClick = { useRail = !useRail }) {
                                Text("切换导航布局")
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("导航标签0").assertIsSelected()
        onNodeWithText("导航徽标").assertIsDisplayed()
        onNodeWithText("导航标签1").performClick()
        onNodeWithText("导航标签1").assertIsSelected()
        onNodeWithText("切换导航布局").performClick()
        onNodeWithText("导航图标1").assertIsDisplayed()
        onNodeWithText("导航标签1").assertIsSelected()
        onNodeWithText("导航标签0").performClick()
        runOnIdle { assertEquals(0, selected) }
    }

    @Test
    fun miuixBottomSheetCancelsHideWhenReopened() = runComposeUiTest {
        var hideResult by mutableStateOf("")
        lateinit var observedState: SheetState

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val state = rememberBottomSheetState(
                        initialValue = SheetValue.Hidden,
                        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
                    )
                    observedState = state
                    val scope = rememberCoroutineScope()
                    ModalBottomSheet(onDismissRequest = {}, sheetState = state) {
                        Button(onClick = {
                            scope.launch {
                                try {
                                    state.hide()
                                    hideResult = "已关闭"
                                } catch (_: CancellationException) {
                                    hideResult = "已取消"
                                }
                            }
                            scope.launch { state.show() }
                        }) {
                            Text("关闭时重新展开")
                        }
                    }
                }
            }
        }

        onNodeWithText("关闭时重新展开").performClick()
        waitUntil(timeoutMillis = 5_000) { hideResult.isNotEmpty() }
        runOnIdle {
            assertEquals("已取消", hideResult)
            assertTrue(observedState.isVisible)
            assertEquals(SheetValue.Expanded, observedState.targetValue)
        }
    }

    @Test
    fun miuixButtonsKeepCustomShapesColorsAndClickBehavior() = runComposeUiTest {
        var action by mutableStateOf("")
        var observedMiuixColor = Color.Unspecified
        val customShape = RoundedCornerShape(topStart = 3.dp, topEnd = 7.dp, bottomEnd = 11.dp, bottomStart = 15.dp)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        Button(
                            onClick = { action = "填充" },
                            shape = customShape,
                            colors = ButtonDefaults.buttonColors(contentColor = Color.Green),
                        ) {
                            observedMiuixColor = LocalMiuixContentColor.current
                            Text("自定义填充按钮")
                        }
                        OutlinedButton(onClick = { action = "描边" }, shape = customShape) {
                            Text("自定义描边按钮")
                        }
                        TextButton(onClick = { action = "文本" }, shape = customShape) {
                            Text("自定义文本按钮")
                        }
                        FilledTonalButton(onClick = { action = "色调" }, shape = customShape) {
                            Text("自定义色调按钮")
                        }
                        Button(onClick = { action = "禁用" }, enabled = false, shape = customShape) {
                            Text("禁用自定义按钮")
                        }
                    }
                }
            }
        }

        onNodeWithText("自定义填充按钮").performClick()
        runOnIdle {
            assertEquals("填充", action)
            assertEquals(Color.Green, observedMiuixColor)
        }
        onNodeWithText("自定义描边按钮").performClick()
        runOnIdle { assertEquals("描边", action) }
        onNodeWithText("自定义文本按钮").performClick()
        runOnIdle { assertEquals("文本", action) }
        onNodeWithText("自定义色调按钮").performClick()
        runOnIdle { assertEquals("色调", action) }
        onNodeWithText("禁用自定义按钮").assertIsNotEnabled()
    }

    @Test
    fun miuixCardsKeepCustomShapesColorsAndEnabledState() = runComposeUiTest {
        var action by mutableStateOf("")
        var observedMiuixColor = Color.Unspecified
        var disabledMiuixColor = Color.Unspecified
        var pressObserved by mutableStateOf(false)
        val interactionSource = MutableInteractionSource()
        val customShape = RoundedCornerShape(topStart = 2.dp, topEnd = 6.dp, bottomEnd = 10.dp, bottomStart = 14.dp)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(interactionSource) {
                        interactionSource.interactions.collect { interaction ->
                            if (interaction is PressInteraction.Press) pressObserved = true
                        }
                    }
                    Column {
                        Card(
                            onClick = { action = "卡片" },
                            shape = customShape,
                            colors = CardDefaults.cardColors(contentColor = Color.Green),
                            border = BorderStroke(2.dp, Color.Red),
                            interactionSource = interactionSource,
                        ) {
                            observedMiuixColor = LocalMiuixContentColor.current
                            Text("自定义卡片")
                        }
                        ElevatedCard(onClick = { action = "阴影" }, shape = customShape) {
                            Text("自定义阴影卡片")
                        }
                        OutlinedCard(onClick = { action = "描边" }, shape = customShape) {
                            Text("自定义描边卡片")
                        }
                        Card(
                            onClick = { action = "禁用" },
                            shape = customShape,
                            enabled = false,
                            colors = CardDefaults.cardColors(disabledContentColor = Color.Blue),
                        ) {
                            disabledMiuixColor = LocalMiuixContentColor.current
                            Text("禁用自定义卡片")
                        }
                    }
                }
            }
        }

        onNodeWithText("自定义卡片").performTouchInput { click() }
        runOnIdle {
            assertEquals("卡片", action)
            assertTrue(pressObserved)
            assertEquals(Color.Green, observedMiuixColor)
            assertEquals(Color.Blue, disabledMiuixColor)
        }
        onNodeWithText("自定义阴影卡片").performClick()
        runOnIdle { assertEquals("阴影", action) }
        onNodeWithText("自定义描边卡片").performClick()
        runOnIdle { assertEquals("描边", action) }
        onNodeWithText("禁用自定义卡片").assertIsNotEnabled()
    }

    @Test
    fun textFieldDecorationKeepsSlotsAndInputAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var value by mutableStateOf(TextFieldValue(""))
        var observedMiuixColor = Color.Unspecified

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val interactionSource = remember { MutableInteractionSource() }
                    Column {
                        Button(onClick = { style = UiStyle.MIUIX }) {
                            Text("切换输入装饰风格")
                        }
                        BasicTextField(
                            value = value,
                            onValueChange = { value = it },
                            interactionSource = interactionSource,
                            decorationBox = { innerTextField ->
                                TextFieldDecorationBox(
                                    value = value.text,
                                    innerTextField = innerTextField,
                                    enabled = true,
                                    singleLine = true,
                                    visualTransformation = VisualTransformation.None,
                                    interactionSource = interactionSource,
                                    label = {
                                        observedMiuixColor = LocalMiuixContentColor.current
                                        Text("输入标签")
                                    },
                                    placeholder = { Text("输入提示") },
                                    leadingIcon = { Text("前图标") },
                                    trailingIcon = { Text("后图标") },
                                    prefix = { Text("前缀") },
                                    suffix = { Text("后缀") },
                                    supportingText = { Text("输入说明") },
                                    colors = TextFieldDefaults.colors(focusedLabelColor = Color.Green),
                                )
                            },
                        )
                    }
                }
            }
        }

        onNode(hasSetTextAction()).performTextInput("文本")
        onNodeWithText("切换输入装饰风格").performClick()
        onNodeWithText("输入标签").assertIsDisplayed()
        onNodeWithText("前图标").assertIsDisplayed()
        onNodeWithText("后图标").assertIsDisplayed()
        onNodeWithText("前缀").assertIsDisplayed()
        onNodeWithText("后缀").assertIsDisplayed()
        onNodeWithText("输入说明").assertIsDisplayed()
        onNode(hasSetTextAction()).performClick().performTextInput("追加")
        runOnIdle {
            assertTrue(value.text.contains("文本"))
            assertTrue(value.text.contains("追加"))
            assertEquals(Color.Green, observedMiuixColor)
        }
        onNode(hasSetTextAction()).performTextClearance()
        onNodeWithText("输入提示").assertIsDisplayed()
    }

    @Test
    fun miuixTextFieldShowsPlaceholderAndAffixesOnlyWhenLabelIsCollapsed() = runComposeUiTest {
        var value by mutableStateOf("")

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val interactionSource = remember { MutableInteractionSource() }
                    BasicTextField(
                        value = value,
                        onValueChange = { value = it },
                        interactionSource = interactionSource,
                        decorationBox = { innerTextField ->
                            TextFieldDecorationBox(
                                value = value,
                                innerTextField = innerTextField,
                                enabled = true,
                                singleLine = true,
                                visualTransformation = VisualTransformation.None,
                                interactionSource = interactionSource,
                                label = { Text("未聚焦标签") },
                                placeholder = { Text("聚焦提示") },
                                prefix = { Text("聚焦前缀") },
                                suffix = { Text("聚焦后缀") },
                            )
                        },
                    )
                }
            }
        }

        onNodeWithText("未聚焦标签").assertIsDisplayed()
        onNodeWithText("聚焦提示").assertDoesNotExist()
        onNodeWithText("聚焦前缀").assertDoesNotExist()
        onNodeWithText("聚焦后缀").assertDoesNotExist()
        onNode(hasSetTextAction()).performClick()
        onNodeWithText("聚焦提示").assertIsDisplayed()
        onNodeWithText("聚焦前缀").assertIsDisplayed()
        onNodeWithText("聚焦后缀").assertIsDisplayed()
    }

    @Test
    fun miuixBasicDialogKeepsCallerContentAndDismissRequest() = runComposeUiTest {
        var visible by mutableStateOf(true)
        var dismissed by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    if (visible) {
                        BasicAlertDialog(onDismissRequest = {
                            dismissed = true
                            visible = false
                        }) {
                            val requestDismiss = LocalDismissState.current
                            Button(onClick = { requestDismiss?.invoke() }) {
                                Text(if (requestDismiss == null) "错误基础对话框" else "关闭基础对话框")
                            }
                        }
                    }
                }
            }
        }

        onNodeWithText("关闭基础对话框").assertIsDisplayed().performClick()
        runOnIdle { assertTrue(dismissed) }
        onNodeWithText("关闭基础对话框").assertDoesNotExist()
    }

    @Test
    fun basicDialogWithCustomPropertiesKeepsSlotStateWhenChangingStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    BasicAlertDialog(
                        onDismissRequest = {},
                        properties = DialogProperties(dismissOnClickOutside = false),
                    ) {
                        var count by remember { mutableStateOf(0) }
                        Column {
                            Button(onClick = { count += 1 }) { Text("自定义对话框计数 $count") }
                            Button(onClick = {
                                style = if (style == UiStyle.MATERIAL) UiStyle.MIUIX else UiStyle.MATERIAL
                            }) { Text("切换自定义对话框风格") }
                        }
                    }
                }
            }
        }

        onNodeWithText("自定义对话框计数 0").performClick()
        onNodeWithText("切换自定义对话框风格").performClick()
        onNodeWithText("自定义对话框计数 1").assertIsDisplayed()
        onNodeWithText("切换自定义对话框风格").performClick()
        onNodeWithText("自定义对话框计数 1").assertIsDisplayed()
    }

    @Test
    fun miuixBasicDialogWithCustomPropertiesKeepsDismissAction() = runComposeUiTest {
        var visible by mutableStateOf(true)
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    if (visible) {
                        BasicAlertDialog(
                            onDismissRequest = { visible = false },
                            properties = DialogProperties(dismissOnClickOutside = false),
                        ) {
                            val dismiss = LocalDismissState.current
                            Button(onClick = { dismiss?.invoke() }) { Text("关闭自定义基础对话框") }
                        }
                    }
                }
            }
        }
        onNodeWithText("关闭自定义基础对话框").performClick()
        onNodeWithText("关闭自定义基础对话框").assertDoesNotExist()
    }

    @Test
    fun miuixCardKeepsDefaultBackgroundWhenContentColorChanges() = runComposeUiTest {
        var expectedBackground = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedBackground = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surfaceContainer
                    Card(
                        modifier = Modifier.width(160.dp).height(64.dp).testTag("部分自定义卡片"),
                        colors = CardDefaults.cardColors(contentColor = Color.Green),
                    ) {
                        Text("卡片内容")
                    }
                }
            }
        }

        val pixels = onNodeWithTag("部分自定义卡片").captureToImage().toPixelMap()
        assertEquals(expectedBackground, pixels[pixels.width - 20, pixels.height / 2])
    }

    @Test
    fun miuixCardDefaultShapeMatchesNativeSilhouette() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Row {
                        Box(
                            Modifier.width(120.dp).height(64.dp)
                                .background(Color.Red, CardDefaults.shape)
                                .testTag("公共卡片轮廓"),
                        )
                        top.yukonga.miuix.kmp.basic.Card(
                            modifier = Modifier.width(120.dp).height(64.dp).testTag("原生卡片轮廓"),
                            colors = top.yukonga.miuix.kmp.basic.CardDefaults.defaultColors(color = Color.Red),
                        ) {}
                    }
                }
            }
        }

        val actual = onNodeWithTag("公共卡片轮廓").captureToImage().toPixelMap()
        val native = onNodeWithTag("原生卡片轮廓").captureToImage().toPixelMap()
        assertEquals(native.width, actual.width)
        assertEquals(native.height, actual.height)
        var totalDifference = 0f
        for (y in 0 until actual.height) {
            for (x in 0 until actual.width) {
                totalDifference += abs(native[x, y].alpha - actual[x, y].alpha)
            }
        }
        val averageDifference = totalDifference / (actual.width * actual.height)
        assertTrue(averageDifference < 0.02f, "卡片轮廓平均透明度差：$averageDifference")
    }

    @Test
    fun cardDefaultShapesFollowCurrentStyle() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<Shape>()
        var material = emptyList<Shape>()
        var buttonShapes = emptyList<Shape>()
        var materialButtonShapes = emptyList<Shape>()
        var actualBorder: BorderStroke? = null
        var expectedBorder: BorderStroke? = null
        var squircleEnabled = false
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = listOf(CardDefaults.shape, CardDefaults.elevatedShape, CardDefaults.outlinedShape)
                    buttonShapes = listOf(
                        ButtonDefaults.shape,
                        ButtonDefaults.elevatedShape,
                        ButtonDefaults.filledTonalShape,
                        ButtonDefaults.outlinedShape,
                        ButtonDefaults.textShape,
                    )
                    actualBorder = CardDefaults.outlinedCardBorder()
                    if (style == UiStyle.MATERIAL) {
                        material = listOf(
                            androidx.compose.material3.CardDefaults.shape,
                            androidx.compose.material3.CardDefaults.elevatedShape,
                            androidx.compose.material3.CardDefaults.outlinedShape,
                        )
                        materialButtonShapes = listOf(
                            androidx.compose.material3.ButtonDefaults.shape,
                            androidx.compose.material3.ButtonDefaults.elevatedShape,
                            androidx.compose.material3.ButtonDefaults.filledTonalShape,
                            androidx.compose.material3.ButtonDefaults.outlinedShape,
                            androidx.compose.material3.ButtonDefaults.textShape,
                        )
                        expectedBorder = androidx.compose.material3.CardDefaults.outlinedCardBorder()
                    } else {
                        squircleEnabled = top.yukonga.miuix.kmp.squircle.isSquircleEnabled()
                        expectedBorder = BorderStroke(
                            1.dp,
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.outline,
                        )
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            assertEquals(materialButtonShapes, buttonShapes)
            assertEquals(expectedBorder, actualBorder)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            actual.forEach {
                val outline = it.createOutline(Size(100f, 60f), LayoutDirection.Ltr, Density(1f))
                if (squircleEnabled) {
                    assertTrue(outline is Outline.Generic)
                } else {
                    val expected = RoundedCornerShape(
                        top.yukonga.miuix.kmp.basic.CardDefaults.CornerRadius,
                    ).createOutline(Size(100f, 60f), LayoutDirection.Ltr, Density(1f))
                    assertEquals(expected, outline)
                }
            }
            buttonShapes.forEach { assertEquals(actual.first(), it) }
            assertEquals(expectedBorder, actualBorder)
        }
    }

    @Test
    fun buttonInteractionShapesFollowCurrentStyleAndKeepOverrides() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        val customShape = RoundedCornerShape(4.dp)
        var defaults: ButtonShapes? = null
        var customized: ButtonShapes? = null
        var expectedDefaults: ButtonShapes? = null
        var expectedCustomized: ButtonShapes? = null
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    defaults = ButtonDefaults.shapes()
                    customized = ButtonDefaults.shapes(shape = customShape)
                    if (style == UiStyle.MATERIAL) {
                        expectedDefaults = androidx.compose.material3.ButtonDefaults.shapes()
                        expectedCustomized = androidx.compose.material3.ButtonDefaults.shapes(shape = customShape)
                    } else {
                        val defaultShape = ButtonDefaults.shape
                        expectedDefaults = androidx.compose.material3.ButtonDefaults.shapes(
                            shape = defaultShape,
                            pressedShape = defaultShape,
                        )
                        expectedCustomized = androidx.compose.material3.ButtonDefaults.shapes(
                            shape = customShape,
                            pressedShape = defaultShape,
                        )
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(expectedDefaults, defaults)
            assertEquals(expectedCustomized, customized)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(expectedDefaults, defaults)
            assertEquals(expectedCustomized, customized)
        }
    }

    @Test
    fun cardDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual = emptyList<CardColors>()
        var material = emptyList<CardColors>()
        var expectedContainer = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = listOf(
                        CardDefaults.cardColors(contentColor = Color.Green),
                        CardDefaults.elevatedCardColors(contentColor = Color.Green),
                        CardDefaults.outlinedCardColors(contentColor = Color.Green),
                    )
                    if (style == UiStyle.MATERIAL) {
                        material = listOf(
                            androidx.compose.material3.CardDefaults.cardColors(contentColor = Color.Green),
                            androidx.compose.material3.CardDefaults.elevatedCardColors(contentColor = Color.Green),
                            androidx.compose.material3.CardDefaults.outlinedCardColors(contentColor = Color.Green),
                        )
                    } else {
                        expectedContainer = top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.surfaceContainer
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            actual.forEach {
                assertEquals(Color.Green, it.contentColor)
                assertEquals(expectedContainer, it.containerColor)
            }
        }
    }

    @Test
    fun cardDefaultsMatchMaterialAndMiuixAnimatesCustomElevation() = runComposeUiTest {
        val interactionSource = MutableInteractionSource()
        var enabled by mutableStateOf(true)
        var observedElevation by mutableStateOf(0.dp)
        var observedMiuixColor = Color.Unspecified
        var materialDefaultsMatch by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 9.dp,
                        focusedElevation = 3.dp,
                        hoveredElevation = 6.dp,
                        draggedElevation = 12.dp,
                        disabledElevation = 2.dp,
                    )
                    observedElevation = elevation.miuixShadowElevation(enabled, interactionSource, true).value
                    materialDefaultsMatch =
                        CardDefaults.cardElevation().materialElevation ==
                            androidx.compose.material3.CardDefaults.cardElevation() &&
                        CardDefaults.elevatedCardElevation().materialElevation ==
                            androidx.compose.material3.CardDefaults.elevatedCardElevation() &&
                        CardDefaults.outlinedCardElevation().materialElevation ==
                            androidx.compose.material3.CardDefaults.outlinedCardElevation() &&
                        CardDefaults.cardElevation(defaultElevation = 4.dp).materialElevation ==
                            androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 4.dp) &&
                        CardDefaults.elevatedCardElevation(defaultElevation = 4.dp).materialElevation ==
                            androidx.compose.material3.CardDefaults.elevatedCardElevation(defaultElevation = 4.dp) &&
                        CardDefaults.outlinedCardElevation(defaultElevation = 4.dp).materialElevation ==
                            androidx.compose.material3.CardDefaults.outlinedCardElevation(defaultElevation = 4.dp)
                    Card(
                        onClick = {},
                        enabled = enabled,
                        interactionSource = interactionSource,
                        elevation = elevation,
                        colors = CardDefaults.cardColors(
                            contentColor = Color.Green,
                            disabledContentColor = Color.Blue,
                        ),
                    ) {
                        observedMiuixColor = LocalMiuixContentColor.current
                        Text("带自定义阴影的卡片")
                    }
                }
            }
        }

        onNodeWithText("带自定义阴影的卡片").assertIsDisplayed()
        runOnIdle {
            assertTrue(materialDefaultsMatch)
            assertEquals(4.dp, observedElevation)
            assertEquals(Color.Green, observedMiuixColor)
        }
        val press = PressInteraction.Press(Offset.Zero)
        runOnIdle { interactionSource.tryEmit(press) }
        waitUntil(timeoutMillis = 5_000) { observedElevation == 9.dp }
        runOnIdle { interactionSource.tryEmit(PressInteraction.Release(press)) }
        waitUntil(timeoutMillis = 5_000) { observedElevation == 4.dp }
        runOnIdle { enabled = false }
        waitUntil(timeoutMillis = 5_000) { observedElevation == 2.dp }
        runOnIdle { assertEquals(Color.Blue, observedMiuixColor) }
    }

    @Test
    fun miuixSurfaceKeepsNestedTonalElevationAndContentColor() = runComposeUiTest {
        var observedElevation by mutableStateOf(0.dp)
        var observedMiuixColor = Color.Unspecified
        var expectedBackground = Color.Unspecified

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedBackground = MaterialTheme.colorScheme.surfaceColorAtElevation(5.dp)
                    Surface(tonalElevation = 2.dp, contentColor = Color.Green) {
                        Surface(
                            modifier = Modifier.testTag("嵌套色调表面"),
                            tonalElevation = 3.dp,
                            contentColor = Color.Green,
                        ) {
                            observedElevation = LocalAbsoluteTonalElevation.current
                            observedMiuixColor = LocalMiuixContentColor.current
                            Box(Modifier.size(48.dp))
                        }
                    }
                }
            }
        }

        val pixels = onNodeWithTag("嵌套色调表面").captureToImage().toPixelMap()
        val centerColor = pixels[pixels.width / 2, pixels.height / 2]
        runOnIdle {
            assertEquals(5.dp, observedElevation)
            assertEquals(Color.Green, observedMiuixColor)
            assertTrue(abs(centerColor.red - expectedBackground.red) < 0.02f)
            assertTrue(abs(centerColor.green - expectedBackground.green) < 0.02f)
            assertTrue(abs(centerColor.blue - expectedBackground.blue) < 0.02f)
        }
    }

    @Test
    fun miuixSurfaceRespectsDisabledTonalOverlay() = runComposeUiTest {
        var expectedBackground = Color.Unspecified

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    expectedBackground = MaterialTheme.colorScheme.surface
                    CompositionLocalProvider(LocalTonalElevationEnabled provides false) {
                        Surface(modifier = Modifier.testTag("禁用色调表面"), tonalElevation = 6.dp) {
                            Box(Modifier.size(48.dp))
                        }
                    }
                }
            }
        }

        val pixels = onNodeWithTag("禁用色调表面").captureToImage().toPixelMap()
        val centerColor = pixels[pixels.width / 2, pixels.height / 2]
        runOnIdle {
            assertTrue(abs(centerColor.red - expectedBackground.red) < 0.02f)
            assertTrue(abs(centerColor.green - expectedBackground.green) < 0.02f)
            assertTrue(abs(centerColor.blue - expectedBackground.blue) < 0.02f)
        }
    }

    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    @Test
    fun adaptiveListDetailStrategyKeepsMaterialDefaultsAcrossStyles() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var sameDefaults by mutableStateOf(false)
        var sameCustomSettings by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    val actual = rememberListDetailSceneStrategy<String>()
                    val expected = rememberMaterialListDetailSceneStrategy<String>()
                    val custom = rememberListDetailSceneStrategy<String>(shouldHandleSinglePaneLayout = true)
                    val expectedCustom = rememberMaterialListDetailSceneStrategy<String>(
                        shouldHandleSinglePaneLayout = true,
                    )
                    sameDefaults = actual.shouldHandleSinglePaneLayout == expected.shouldHandleSinglePaneLayout &&
                        actual.backNavigationBehavior == expected.backNavigationBehavior &&
                        actual.directive == expected.directive &&
                        actual.adaptStrategies == expected.adaptStrategies &&
                        actual.paneExpansionDragHandle == expected.paneExpansionDragHandle &&
                        actual.paneExpansionState == expected.paneExpansionState
                    sameCustomSettings =
                        custom.shouldHandleSinglePaneLayout == expectedCustom.shouldHandleSinglePaneLayout &&
                            custom.directive == expectedCustom.directive
                    Button(onClick = { style = UiStyle.MIUIX }) {
                        Text("切换自适应布局风格")
                    }
                }
            }
        }

        runOnIdle {
            assertTrue(sameDefaults)
            assertTrue(sameCustomSettings)
            val expectedMetadata =
                androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy.detailPane("条目")
            val actualMetadata = ListDetailSceneStrategy.detailPane("条目")
            assertEquals(expectedMetadata.keys, actualMetadata.keys)
            assertEquals(expectedMetadata.values.single()::class, actualMetadata.values.single()::class)
        }
        onNodeWithText("切换自适应布局风格").performClick()
        runOnIdle {
            assertEquals(UiStyle.MIUIX, style)
            assertTrue(sameDefaults)
            assertTrue(sameCustomSettings)
        }
    }

    @Test
    fun miuixDynamicButtonAnimatesPressedShapeAndPreservesClick() = runComposeUiTest {
        var clickCount by mutableStateOf(0)
        var observedMiuixColor = Color.Unspecified

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Surface(color = Color.White) {
                        Button(
                            onClick = { clickCount += 1 },
                            modifier = Modifier.width(100.dp).height(60.dp).testTag("动态按钮"),
                            shapes = ButtonShapes(
                                shape = RoundedCornerShape(50),
                                pressedShape = RoundedCornerShape(0.dp),
                            ),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Red,
                                contentColor = Color.Green,
                            ),
                        ) {
                            observedMiuixColor = LocalMiuixContentColor.current
                            Text("动态按钮")
                        }
                    }
                }
            }
        }

        val initial = onNodeWithTag("动态按钮").captureToImage().toPixelMap()
        val initialCorner = initial[1, 1]
        onNodeWithTag("动态按钮").performTouchInput { down(center) }
        mainClock.advanceTimeBy(1_000)
        val pressed = onNodeWithTag("动态按钮").captureToImage().toPixelMap()
        val pressedCorner = pressed[1, 1]
        runOnIdle {
            assertEquals(Color.Green, observedMiuixColor)
            assertTrue(initialCorner.green > 0.8f)
            assertTrue(pressedCorner.red > 0.8f && pressedCorner.green < 0.2f)
        }
        onNodeWithTag("动态按钮").performTouchInput { up() }
        runOnIdle { assertEquals(1, clickCount) }
    }

    @Test
    fun miuixIconButtonKeepsExternalInteractionsAndDynamicShape() = runComposeUiTest {
        var clicks = 0
        var pressedObserved = false
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(source) {
                        source.interactions.collect { if (it is PressInteraction.Press) pressedObserved = true }
                    }
                    Surface(color = Color.White) {
                        IconButton(
                            onClick = { clicks += 1 },
                            modifier = Modifier.size(64.dp).testTag("动态图标按钮"),
                            shapes = IconButtonShapes(
                                shape = RoundedCornerShape(50),
                                pressedShape = RoundedCornerShape(0.dp),
                            ),
                            interactionSource = source,
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color.Red,
                                contentColor = Color.Green,
                            ),
                        ) {
                            Text("图标")
                        }
                    }
                }
            }
        }
        val initial = onNodeWithTag("动态图标按钮").captureToImage().toPixelMap()[1, 1]
        onNodeWithTag("动态图标按钮").performTouchInput { down(center) }
        mainClock.advanceTimeBy(1000)
        val pressed = onNodeWithTag("动态图标按钮").captureToImage().toPixelMap()[1, 1]
        runOnIdle {
            assertTrue(initial.green > 0.8f)
            assertTrue(pressed.red > 0.8f && pressed.green < 0.2f)
            assertTrue(pressedObserved)
        }
        onNodeWithTag("动态图标按钮").performTouchInput { up() }
        runOnIdle { assertEquals(1, clicks) }
    }

    @Test
    fun miuixDefaultIconButtonExposesDisabledState() = runComposeUiTest {
        var clicks = 0
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    IconButton(
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("禁用默认图标按钮"),
                        enabled = false,
                    ) { Text("禁用图标") }
                }
            }
        }
        onNodeWithTag("禁用默认图标按钮")
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
            .assertIsNotEnabled()
            .performTouchInput { click() }
        runOnIdle { assertEquals(0, clicks) }
    }

    @Test
    fun miuixIconButtonKeepsCustomShapeAndDisabledState() = runComposeUiTest {
        var clicks = 0
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    IconButton(
                        onClick = { clicks += 1 },
                        modifier = Modifier.size(48.dp).testTag("禁用图标按钮"),
                        enabled = false,
                        shape = RoundedCornerShape(0.dp),
                        interactionSource = remember { MutableInteractionSource() },
                    ) { Text("禁用图标") }
                }
            }
        }
        onNodeWithTag("禁用图标按钮").assertIsNotEnabled().performTouchInput { click() }
        runOnIdle { assertEquals(0, clicks) }
    }

    @Test
    fun miuixIconButtonKeepsPlainExternalInteractionSource() = runComposeUiTest {
        var clicks = 0
        var pressed = false
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(source) {
                        source.interactions.collect { if (it is PressInteraction.Press) pressed = true }
                    }
                    IconButton(
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("外部交互图标按钮"),
                        interactionSource = source,
                    ) { Text("外部交互") }
                }
            }
        }
        onNodeWithTag("外部交互图标按钮").performTouchInput { click() }
        runOnIdle {
            assertTrue(pressed)
            assertEquals(1, clicks)
        }
    }

    @Test
    fun miuixDynamicButtonVariantsKeepSlotsAndDisabledState() = runComposeUiTest {
        var action by mutableStateOf("")
        var observedMiuixColor = Color.Unspecified
        val shapes = ButtonShapes(RoundedCornerShape(12.dp), RoundedCornerShape(2.dp))

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    Column {
                        TextButton(
                            onClick = { action = "文本" },
                            shapes = shapes,
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
                            colors = ButtonDefaults.textButtonColors(contentColor = Color.Green),
                        ) {
                            observedMiuixColor = LocalMiuixContentColor.current
                            Text("动态文本按钮")
                        }
                        OutlinedButton(onClick = { action = "描边" }, shapes = shapes) {
                            Text("动态描边按钮")
                        }
                        FilledTonalButton(onClick = { action = "色调" }, shapes = shapes) {
                            Text("动态色调按钮")
                        }
                        Button(onClick = { action = "禁用" }, enabled = false, shapes = shapes) {
                            Text("禁用动态按钮")
                        }
                    }
                }
            }
        }

        onNodeWithText("动态文本按钮").performClick()
        runOnIdle {
            assertEquals("文本", action)
            assertEquals(Color.Green, observedMiuixColor)
        }
        onNodeWithText("动态描边按钮").performClick()
        runOnIdle { assertEquals("描边", action) }
        onNodeWithText("动态色调按钮").performClick()
        runOnIdle { assertEquals("色调", action) }
        onNodeWithText("禁用动态按钮").assertIsNotEnabled()
    }

    @Test
    fun buttonDefaultsMatchMaterialAndMiuixAnimatesCustomElevation() = runComposeUiTest {
        val interactionSource = MutableInteractionSource()
        var enabled by mutableStateOf(true)
        var observedElevation by mutableStateOf(0.dp)
        var observedMiuixColor = Color.Unspecified
        var materialDefaultsMatch by mutableStateOf(false)

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    val elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 9.dp,
                        focusedElevation = 3.dp,
                        hoveredElevation = 6.dp,
                        disabledElevation = 2.dp,
                    )
                    observedElevation = elevation.miuixShadowElevation(enabled, interactionSource).value
                    materialDefaultsMatch =
                        ButtonDefaults.buttonElevation().materialElevation ==
                            androidx.compose.material3.ButtonDefaults.buttonElevation() &&
                        ButtonDefaults.elevatedButtonElevation().materialElevation ==
                            androidx.compose.material3.ButtonDefaults.elevatedButtonElevation() &&
                        ButtonDefaults.filledTonalButtonElevation().materialElevation ==
                            androidx.compose.material3.ButtonDefaults.filledTonalButtonElevation() &&
                        ButtonDefaults.buttonElevation(defaultElevation = 4.dp).materialElevation ==
                            androidx.compose.material3.ButtonDefaults.buttonElevation(defaultElevation = 4.dp) &&
                        ButtonDefaults.filledTonalButtonElevation(hoveredElevation = 5.dp).materialElevation ==
                            androidx.compose.material3.ButtonDefaults.filledTonalButtonElevation(hoveredElevation = 5.dp) &&
                        ButtonDefaults.contentPaddingFor(48.dp) ==
                            androidx.compose.material3.ButtonDefaults.contentPaddingFor(48.dp)
                    Button(
                        onClick = {},
                        enabled = enabled,
                        interactionSource = interactionSource,
                        elevation = elevation,
                        colors = ButtonDefaults.buttonColors(
                            contentColor = Color.Green,
                            disabledContentColor = Color.Blue,
                        ),
                    ) {
                        observedMiuixColor = LocalMiuixContentColor.current
                        Text("带自定义阴影的按钮")
                    }
                }
            }
        }

        onNodeWithText("带自定义阴影的按钮").assertIsDisplayed()
        runOnIdle {
            assertTrue(materialDefaultsMatch)
            assertEquals(4.dp, observedElevation)
            assertEquals(Color.Green, observedMiuixColor)
        }
        val press = PressInteraction.Press(Offset.Zero)
        runOnIdle { interactionSource.tryEmit(press) }
        waitUntil(timeoutMillis = 5_000) { observedElevation == 9.dp }
        runOnIdle { interactionSource.tryEmit(PressInteraction.Release(press)) }
        waitUntil(timeoutMillis = 5_000) { observedElevation == 4.dp }
        runOnIdle { enabled = false }
        waitUntil(timeoutMillis = 5_000) { observedElevation == 2.dp }
        runOnIdle { assertEquals(Color.Blue, observedMiuixColor) }
    }

    @Test
    fun checkboxDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actualShort: CheckboxColors? = null
        var actualDetailed: CheckboxColors? = null
        var materialShort: CheckboxColors? = null
        var materialDetailed: CheckboxColors? = null
        var expectedUnchecked = Color.Unspecified
        var expectedDisabled = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actualShort = CheckboxDefaults.colors(checkedColor = Color.Red)
                    actualDetailed = CheckboxDefaults.colors(checkedBoxColor = Color.Blue)
                    if (style == UiStyle.MATERIAL) {
                        materialShort = androidx.compose.material3.CheckboxDefaults.colors(
                            checkedColor = Color.Red,
                        )
                        materialDetailed = androidx.compose.material3.CheckboxDefaults.colors(
                            checkedBoxColor = Color.Blue,
                        )
                    } else {
                        expectedUnchecked =
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.secondary
                        expectedDisabled =
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.disabledPrimary
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(materialShort, actualShort)
            assertEquals(materialDetailed, actualDetailed)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(Color.Red, actualShort?.checkedBoxColor)
            assertEquals(expectedUnchecked, actualShort?.uncheckedBoxColor)
            assertEquals(expectedDisabled, actualShort?.disabledCheckedBoxColor)
            assertEquals(Color.Blue, actualDetailed?.checkedBoxColor)
            assertEquals(expectedUnchecked, actualDetailed?.uncheckedBoxColor)
            assertEquals(Color.Transparent, actualDetailed?.uncheckedBorderColor)
        }
    }

    @Test
    fun miuixCheckboxKeepsCustomColorsAndExternalInteractions() = runComposeUiTest {
        var checked by mutableStateOf(true)
        var pressObserved by mutableStateOf(false)
        val interactionSource = MutableInteractionSource()

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(interactionSource) {
                        interactionSource.interactions.collect { interaction ->
                            if (interaction is PressInteraction.Press) pressObserved = true
                        }
                    }
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { checked = it },
                        modifier = Modifier.testTag("自定义复选框"),
                        interactionSource = interactionSource,
                        colors = CheckboxDefaults.colors(
                            checkedColor = Color.Red,
                            uncheckedColor = Color.Blue,
                            checkmarkColor = Color.Green,
                        ),
                    )
                }
            }
        }

        val pixels = onNodeWithTag("自定义复选框").assertIsOn().captureToImage().toPixelMap()
        var redPixels = 0
        var greenPixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.red > 0.8f && color.green < 0.2f) redPixels += 1
                if (color.green > 0.8f && color.red < 0.2f) greenPixels += 1
            }
        }
        assertTrue(redPixels > 0)
        assertTrue(greenPixels > 0)
        onNodeWithTag("自定义复选框").performTouchInput { click() }
        onNodeWithTag("自定义复选框").assertIsOff()
        runOnIdle {
            assertTrue(pressObserved)
            assertEquals(false, checked)
        }
    }

    @Test
    fun miuixCheckboxKeepsCustomStrokesAndInteractions() = runComposeUiTest {
        var checked by mutableStateOf(true)
        var pressed by mutableStateOf(false)
        val source = MutableInteractionSource()
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(source) {
                        source.interactions.collect { if (it is PressInteraction.Press) pressed = true }
                    }
                    Checkbox(
                        checked = checked,
                        onCheckedChange = { checked = it },
                        modifier = Modifier.testTag("自定义线条复选框"),
                        checkmarkStroke = Stroke(width = 6f, cap = StrokeCap.Round),
                        outlineStroke = Stroke(width = 3f),
                        interactionSource = source,
                        colors = CheckboxDefaults.colors(
                            checkedBoxColor = Color.Red,
                            checkedBorderColor = Color.Blue,
                            checkedCheckmarkColor = Color.Green,
                        ),
                    )
                }
            }
        }
        val pixels = onNodeWithTag("自定义线条复选框").assertIsOn().captureToImage().toPixelMap()
        var greenPixels = 0
        var bluePixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.green > 0.8f && color.red < 0.2f) greenPixels += 1
                if (color.blue > 0.8f && color.red < 0.2f) bluePixels += 1
            }
        }
        assertTrue(greenPixels > 30)
        assertTrue(bluePixels > 0)
        onNodeWithTag("自定义线条复选框").performTouchInput { click() }
        onNodeWithTag("自定义线条复选框").assertIsOff()
        runOnIdle { assertTrue(pressed) }
    }

    @Test
    fun miuixIndeterminateCheckboxKeepsCustomStrokeAndDisabledColor() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TriStateCheckbox(
                        state = ToggleableState.Indeterminate,
                        onClick = null,
                        modifier = Modifier.testTag("自定义半选复选框"),
                        enabled = false,
                        checkmarkStroke = Stroke(width = 5f),
                        outlineStroke = Stroke(width = 2f),
                        colors = CheckboxDefaults.colors(
                            disabledIndeterminateColor = Color.Blue,
                            disabledUncheckedColor = Color.Blue,
                            disabledCheckedColor = Color.Blue,
                        ),
                    )
                }
            }
        }
        val node = onNodeWithTag("自定义半选复选框").assertIsNotEnabled()
        val pixels = node.captureToImage().toPixelMap()
        var bluePixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.blue > 0.8f && color.red < 0.2f && color.green < 0.2f) bluePixels += 1
            }
        }
        assertTrue(bluePixels > 0)
    }

    @Test
    fun miuixCheckboxKeepsDisabledIndeterminateColor() = runComposeUiTest {
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    TriStateCheckbox(
                        state = ToggleableState.Indeterminate,
                        onClick = null,
                        modifier = Modifier.testTag("禁用半选复选框"),
                        enabled = false,
                        colors = CheckboxDefaults.colors(disabledIndeterminateColor = Color.Blue),
                    )
                }
            }
        }

        val pixels = onNodeWithTag("禁用半选复选框").assertIsNotEnabled().captureToImage().toPixelMap()
        var bluePixels = 0
        for (y in 0 until pixels.height) {
            for (x in 0 until pixels.width) {
                val color = pixels[x, y]
                if (color.blue > 0.8f && color.red < 0.2f) bluePixels += 1
            }
        }
        assertTrue(bluePixels > 0)
    }

    @Test
    fun radioDefaultsKeepStyleColorsWhenPartiallyCustomized() = runComposeUiTest {
        var style by mutableStateOf(UiStyle.MATERIAL)
        var actual: RadioButtonColors? = null
        var material: RadioButtonColors? = null
        var miuixDisabledSelected = Color.Unspecified
        setContent {
            MaterialTheme {
                ProvideUiStyle(style = style, darkTheme = false) {
                    actual = RadioButtonDefaults.colors(selectedColor = Color.Red)
                    if (style == UiStyle.MATERIAL) {
                        material = androidx.compose.material3.RadioButtonDefaults.colors(
                            selectedColor = Color.Red,
                        )
                    } else {
                        miuixDisabledSelected =
                            top.yukonga.miuix.kmp.theme.MiuixTheme.colorScheme.disabledPrimary
                    }
                }
            }
        }

        runOnIdle {
            assertEquals(material, actual)
            style = UiStyle.MIUIX
        }
        runOnIdle {
            assertEquals(Color.Red, actual?.selectedColor)
            assertEquals(Color.Transparent, actual?.unselectedColor)
            assertEquals(miuixDisabledSelected, actual?.disabledSelectedColor)
            assertEquals(Color.Transparent, actual?.disabledUnselectedColor)
        }
    }

    @Test
    fun miuixRadioKeepsCustomColorsAndExternalInteractions() = runComposeUiTest {
        var selected by mutableStateOf(false)
        var pressObserved by mutableStateOf(false)
        val interactionSource = MutableInteractionSource()

        setContent {
            MaterialTheme {
                ProvideUiStyle(style = UiStyle.MIUIX, darkTheme = false) {
                    LaunchedEffect(interactionSource) {
                        interactionSource.interactions.collect { interaction ->
                            if (interaction is PressInteraction.Press) pressObserved = true
                        }
                    }
                    RadioButton(
                        selected = selected,
                        onClick = { selected = true },
                        modifier = Modifier.testTag("自定义单选按钮"),
                        interactionSource = interactionSource,
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Color.Green,
                            unselectedColor = Color.Blue,
                        ),
                    )
                }
            }
        }

        val before = onNodeWithTag("自定义单选按钮").captureToImage().toPixelMap()
        var bluePixels = 0
        for (y in 0 until before.height) {
            for (x in 0 until before.width) {
                val color = before[x, y]
                if (color.blue > 0.8f && color.red < 0.2f) bluePixels += 1
            }
        }
        assertTrue(bluePixels > 0)
        onNodeWithTag("自定义单选按钮").performTouchInput { click() }
        onNodeWithTag("自定义单选按钮").assertIsSelected()
        mainClock.advanceTimeBy(1_000)
        val after = onNodeWithTag("自定义单选按钮").captureToImage().toPixelMap()
        var greenPixels = 0
        for (y in 0 until after.height) {
            for (x in 0 until after.width) {
                val color = after[x, y]
                if (color.green > 0.8f && color.red < 0.2f) greenPixels += 1
            }
        }
        runOnIdle {
            assertTrue(pressObserved)
            assertTrue(selected)
            assertTrue(greenPixels > 0)
        }
    }

}
