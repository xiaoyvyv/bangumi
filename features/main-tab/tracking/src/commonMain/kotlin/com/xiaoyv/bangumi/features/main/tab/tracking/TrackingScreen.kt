package com.xiaoyv.bangumi.features.main.tab.tracking

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.xiaoyv.bangumi.shared.ui.view.BgmScaffold as Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_search
import com.xiaoyv.bangumi.core_resource.resources.title_process
import com.xiaoyv.bangumi.features.main.tab.tracking.business.TrackingEvent
import com.xiaoyv.bangumi.features.main.tab.tracking.business.TrackingState
import com.xiaoyv.bangumi.features.main.tab.tracking.business.TrackingViewModel
import com.xiaoyv.bangumi.features.main.tab.tracking.page.TrackingPageScreen
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.pager.BgmTabHorizontalPager
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.theme.BgmIcons
import com.xiaoyv.bangumi.shared.ui.theme.PreviewColumn
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Search

@Composable
fun TrackingRoute(
    viewModel: TrackingViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val uiState by viewModel.collectAsState()

    viewModel.collectBaseSideEffect {

    }

    TrackingScreen(
        uiState = uiState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is TrackingEvent.UI.OnNavUp -> onNavUp()
                is TrackingEvent.UI.OnNavScreen -> onNavScreen(it.screen)
            }
        },
    )
}

@Composable
private fun TrackingScreen(
    uiState: UiState<TrackingState>,
    onUiEvent: (TrackingEvent.UI) -> Unit,
    onActionEvent: (TrackingEvent.Action) -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BgmTopAppBar(
                title = stringResource(Res.string.title_process),
                actions = {
                    IconButton(onClick = { onUiEvent(TrackingEvent.UI.OnNavScreen(Screen.SearchInput())) }) {
                        Icon(
                            imageVector = MiuixIcons.Search,
                            contentDescription = stringResource(Res.string.global_search)
                        )
                    }
                },
                onNavigationClick = { onUiEvent(TrackingEvent.UI.OnNavUp) }
            )
        }
    ) {
        StateLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            enablePullRefresh = true,
            pullRefreshIndicatorPaddingTop = 48.dp,
            onRefresh = { loading -> onActionEvent(TrackingEvent.Action.OnRefresh(loading)) },
            uiState = uiState,
        ) { state ->
            TrackingScreenContent(state, onUiEvent, onActionEvent)
        }
    }
}


@Composable
private fun TrackingScreenContent(
    state: TrackingState,
    onUiEvent: (TrackingEvent.UI) -> Unit,
    onActionEvent: (TrackingEvent.Action) -> Unit,
) {
    BgmTabHorizontalPager(
        modifier = Modifier.fillMaxSize(),
        tabs = state.tabs,
        floating = true,
    ) {
        TrackingPageScreen(
            subjectType = state.tabs[it].type,
            items = when (state.tabs[it].type) {
                SubjectType.ANIME -> state.progressAnime
                SubjectType.REAL -> state.progressReal
                SubjectType.BOOK -> state.progressBook
                else -> persistentListOf()
            },
            onUiEvent = onUiEvent,
            onActionEvent = onActionEvent
        )
    }
}

@Preview
@Composable
private fun PreviewTrackingScreen() {
    PreviewColumn(modifier = Modifier.fillMaxSize()) {
        TrackingScreen(
            uiState = UiState(
                TrackingState()
            ),
            onActionEvent = {},
            onUiEvent = {}
        )
    }
}
