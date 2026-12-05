package com.xiaoyv.bangumi.shared.ui.component.layout

import androidx.compose.foundation.layout.BoxScope
import com.xiaoyv.bangumi.shared.ui.components.PullToRefreshDefaults.Indicator
import com.xiaoyv.bangumi.shared.ui.components.PullToRefreshState
import com.xiaoyv.bangumi.shared.ui.components.PullToRefreshBox as CommonPullToRefreshBox
import com.xiaoyv.bangumi.shared.ui.components.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

val LocalCollapsingPullRefresh = compositionLocalOf { true }

/**
 * [BgmRefreshBox]
 */
@Composable
fun BgmRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: PullToRefreshState = rememberPullToRefreshState(),
    isRefreshEnabled: Boolean = true,
    contentAlignment: Alignment = Alignment.TopStart,
    indicator: @Composable BoxScope.() -> Unit = {
        Indicator(
            modifier = Modifier.align(Alignment.TopCenter),
            isRefreshing = isRefreshing,
            state = state
        )
    },
    content: @Composable BoxScope.() -> Unit,
) {
    CommonPullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = modifier,
        state = state,
        enabled = isRefreshEnabled,
        contentAlignment = contentAlignment,
        indicator = indicator,
        content = content,
    )
}
