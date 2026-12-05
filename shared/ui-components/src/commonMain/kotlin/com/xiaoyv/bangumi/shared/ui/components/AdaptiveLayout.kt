@file:OptIn(androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi::class)

package com.xiaoyv.bangumi.shared.ui.components

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2 as materialCurrentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldDefaults
import androidx.compose.material3.adaptive.layout.PaneExpansionState
import androidx.compose.material3.adaptive.layout.PaneScaffoldDirective
import androidx.compose.material3.adaptive.layout.ThreePaneScaffoldAdaptStrategies
import androidx.compose.material3.adaptive.layout.ThreePaneScaffoldScope
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation.BackNavigationBehavior
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy as rememberMaterialListDetailSceneStrategy
import androidx.compose.runtime.Composable

/**
 * 当前窗口的尺寸与设备姿态信息。
 */
typealias WindowAdaptiveInfo = androidx.compose.material3.adaptive.WindowAdaptiveInfo

/**
 * 列表与详情页的自适应导航策略。
 */
typealias ListDetailSceneStrategy<T> = androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy<T>

/**
 * 获取包含大窗口尺寸等级的当前窗口自适应信息。
 */
@Composable
fun currentWindowAdaptiveInfoV2(): WindowAdaptiveInfo = materialCurrentWindowAdaptiveInfoV2()

/**
 * 创建并记住列表与详情页的自适应导航策略。
 *
 * @param shouldHandleSinglePaneLayout 是否由该策略处理单栏布局。
 * @param backNavigationBehavior 返回导航时选择目标页面的规则。
 * @param directive 列表与详情面板的布局配置。
 * @param adaptStrategies 可用空间不足时各面板的适配策略。
 * @param paneExpansionDragHandle 调整面板宽度的拖动手柄插槽。
 * @param paneExpansionState 面板宽度调整状态。
 */
@ExperimentalMaterial3AdaptiveApi
@Composable
fun <T : Any> rememberListDetailSceneStrategy(
    shouldHandleSinglePaneLayout: Boolean = false,
    backNavigationBehavior: BackNavigationBehavior = BackNavigationBehavior.PopUntilScaffoldValueChange,
    directive: PaneScaffoldDirective = calculatePaneScaffoldDirective(currentWindowAdaptiveInfoV2()),
    adaptStrategies: ThreePaneScaffoldAdaptStrategies = ListDetailPaneScaffoldDefaults.adaptStrategies(),
    paneExpansionDragHandle: (@Composable ThreePaneScaffoldScope.(PaneExpansionState) -> Unit)? = null,
    paneExpansionState: PaneExpansionState? = null,
): ListDetailSceneStrategy<T> = rememberMaterialListDetailSceneStrategy(
    shouldHandleSinglePaneLayout = shouldHandleSinglePaneLayout,
    backNavigationBehavior = backNavigationBehavior,
    directive = directive,
    adaptStrategies = adaptStrategies,
    paneExpansionDragHandle = paneExpansionDragHandle,
    paneExpansionState = paneExpansionState,
)
