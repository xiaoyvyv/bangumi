package com.xiaoyv.bangumi.shared.ui.component.bar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_back
import com.xiaoyv.bangumi.shared.core.utils.clickWithoutRipped
import com.xiaoyv.bangumi.shared.data.manager.shared.LocalHideNavIcon
import com.xiaoyv.bangumi.shared.data.manager.shared.currentSettings
import com.xiaoyv.bangumi.shared.ui.component.scroll.LocalScrollUpState
import com.xiaoyv.bangumi.shared.ui.components.Icon
import com.xiaoyv.bangumi.shared.ui.components.IconButton
import com.xiaoyv.bangumi.shared.ui.components.LargeTopAppBar
import com.xiaoyv.bangumi.shared.ui.components.Text
import com.xiaoyv.bangumi.shared.ui.components.TopAppBar
import com.xiaoyv.bangumi.shared.ui.components.TopAppBarColors
import com.xiaoyv.bangumi.shared.ui.components.TopAppBarDefaults
import com.xiaoyv.bangumi.shared.ui.components.TopAppBarScrollBehavior
import com.xiaoyv.bangumi.shared.ui.theme.BgmIconsMirrored
import com.xiaoyv.bangumi.shared.ui.theme.ContentMargin
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource


@Composable
fun BgmTopAppBar(
    modifier: Modifier = Modifier,
    title: String? = null,
    titleContent: @Composable BoxScope.() -> Unit = {
        if (title != null) Text(
            text = title,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    },
    onNavigationClick: () -> Unit = {},
    navigationIcon: (@Composable () -> Unit)? = if (LocalHideNavIcon.current) null else {
        {
            IconButton(onClick = onNavigationClick) {
                Icon(
                    imageVector = BgmIconsMirrored.ArrowBack,
                    contentDescription = null
                )
            }
        }
    },
    actions: @Composable RowScope.() -> Unit = {},
    expandedHeight: Dp = TopAppBarDefaults.TopAppBarExpandedHeight,
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    colors: TopAppBarColors = TopAppBarDefaults.topAppBarColors(),
    scrollBehavior: TopAppBarScrollBehavior? = null,
) {
    val scrollTopState = LocalScrollUpState.current
    val scrollUpEnabled = currentSettings().ui.topAppBarScrollUp
    val scope = rememberCoroutineScope()

    TopAppBar(
        title = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickWithoutRipped {
                        if (scrollUpEnabled) scope.launch { scrollTopState.scrollTop() }
                    },
                content = titleContent
            )
        },
        modifier = modifier,
        navigationIcon = navigationIcon ?: {},
        actions = actions,
        expandedHeight = expandedHeight,
        windowInsets = windowInsets,
        colors = colors,
        scrollBehavior = scrollBehavior
    )
}

@Composable
fun BgmLargeTopAppBar(
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    title: String? = null,
    titleContent: @Composable BoxScope.() -> Unit = {
        if (title != null) {
            val progress = scrollBehavior?.state?.collapsedFraction ?: 0f
            Text(
                modifier = Modifier.padding(horizontal = (ContentMargin - 16.dp) * (1 - progress)),
                text = title,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    },
    onNavigationClick: () -> Unit = {},
    navigationIcon: (@Composable () -> Unit)? = {
        IconButton(onClick = onNavigationClick) {
            Icon(
                imageVector = BgmIconsMirrored.ArrowBack,
                contentDescription = stringResource(Res.string.global_back)
            )
        }
    },
    actions: @Composable RowScope.() -> Unit = {},
    collapsedHeight: Dp = TopAppBarDefaults.LargeAppBarCollapsedHeight,
    expandedHeight: Dp = TopAppBarDefaults.LargeAppBarExpandedHeight,
    windowInsets: WindowInsets = TopAppBarDefaults.windowInsets,
    colors: TopAppBarColors = TopAppBarDefaults.topAppBarColors(),
) {
    val scrollTopState = LocalScrollUpState.current
    val scrollUpEnabled = currentSettings().ui.topAppBarScrollUp
    val scope = rememberCoroutineScope()

    LargeTopAppBar(
        title = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickWithoutRipped {
                        if (scrollUpEnabled) scope.launch { scrollTopState.scrollTop() }
                    },
                content = titleContent
            )
        },
        modifier = modifier,
        navigationIcon = navigationIcon ?: {},
        actions = actions,
        collapsedHeight = collapsedHeight,
        expandedHeight = expandedHeight,
        windowInsets = windowInsets,
        colors = colors,
        scrollBehavior = scrollBehavior
    )
}
