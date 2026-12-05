package com.xiaoyv.bangumi.shared.ui.component.layout.refresh

import androidx.compose.foundation.layout.BoxScope
import com.xiaoyv.bangumi.shared.ui.components.PullToRefreshDefaults.Indicator
import com.xiaoyv.bangumi.shared.ui.components.PullToRefreshState
import com.xiaoyv.bangumi.shared.ui.components.PullToRefreshBox as CommonPullToRefreshBox
import com.xiaoyv.bangumi.shared.ui.components.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun PullToRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    state: PullToRefreshState = rememberPullToRefreshState(),
    contentAlignment: Alignment = Alignment.TopStart,
    enabled: Boolean = true,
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
        enabled = enabled,
        contentAlignment = contentAlignment,
        indicator = indicator,
        content = content,
    )
}
