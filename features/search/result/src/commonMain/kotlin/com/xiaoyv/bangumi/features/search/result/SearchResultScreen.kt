package com.xiaoyv.bangumi.features.search.result

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.xiaoyv.bangumi.shared.ui.view.BgmScaffold as Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_search
import com.xiaoyv.bangumi.features.search.result.business.SearchResultEvent
import com.xiaoyv.bangumi.features.search.result.business.SearchResultState
import com.xiaoyv.bangumi.features.search.result.business.SearchResultViewModel
import com.xiaoyv.bangumi.features.search.result.page.SearchResultCharacter
import com.xiaoyv.bangumi.features.search.result.page.SearchResultIndex
import com.xiaoyv.bangumi.features.search.result.page.SearchResultPerson
import com.xiaoyv.bangumi.features.search.result.page.SearchResultSubject
import com.xiaoyv.bangumi.features.search.result.page.SearchResultTag
import com.xiaoyv.bangumi.features.search.result.page.SearchResultTopic
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.types.SearchType
import com.xiaoyv.bangumi.shared.core.utils.clickWithoutRipped
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.pager.BgmTabHorizontalPager
import com.xiaoyv.bangumi.shared.ui.component.pager.rememberPagerState
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.theme.BgmIcons
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Search

@Composable
fun SearchResultRoute(
    viewModel: SearchResultViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()

    viewModel.collectBaseSideEffect {

    }

    SearchResultScreen(
        uiState = baseState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is SearchResultEvent.UI.OnNavUp -> onNavUp()
                is SearchResultEvent.UI.OnNavScreen -> onNavScreen(it.screen)
            }
        },
    )
}

@Composable
private fun SearchResultScreen(
    uiState: UiState<SearchResultState>,
    onUiEvent: (SearchResultEvent.UI) -> Unit,
    onActionEvent: (SearchResultEvent.Action) -> Unit,
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            uiState.data.run {
                SearchResultTopBar(
                    state = this,
                    onUiEvent = onUiEvent,
                )
            }
        }
    ) {
        StateLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            onRefresh = { onActionEvent(SearchResultEvent.Action.OnRefresh(it)) },
            uiState = uiState,
        ) { state ->
            SearchResultScreenContent(state, onUiEvent, onActionEvent)
        }
    }
}


@Composable
private fun SearchResultScreenContent(
    state: SearchResultState,
    onUiEvent: (SearchResultEvent.UI) -> Unit,
    onActionEvent: (SearchResultEvent.Action) -> Unit,
) {
    BgmTabHorizontalPager(
        modifier = Modifier.fillMaxSize(),
        tabs = state.tabs,
        floating = true,
        pagerState = rememberPagerState(
            initialPage = state.tabs.indexOfFirst { it.type == state.selectedType }.coerceAtLeast(0),
            onPageChange = { index ->
                state.tabs.getOrNull(index)?.let {
                    onActionEvent(SearchResultEvent.Action.OnChangeSearchType(it.type))
                }
            },
            pageCount = { state.tabs.size },
        ),
    ) {
        when (state.tabs[it].type) {
            SearchType.SUBJECT -> SearchResultSubject(state, onUiEvent, onActionEvent)
            SearchType.PERSON -> SearchResultPerson(state, onUiEvent, onActionEvent)
            SearchType.CHARACTER -> SearchResultCharacter(state, onUiEvent, onActionEvent)
            SearchType.INDEX -> SearchResultIndex(state, onUiEvent, onActionEvent)
            SearchType.TOPIC -> SearchResultTopic(state, onUiEvent, onActionEvent)
            SearchType.TAG -> SearchResultTag(state, onUiEvent, onActionEvent)
        }
    }
}

@Composable
private fun SearchResultTopBar(
    state: SearchResultState,
    onUiEvent: (SearchResultEvent.UI) -> Unit,
) {
    BgmTopAppBar(
        modifier = Modifier.fillMaxWidth(),
        titleContent = {
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickWithoutRipped {
                        onUiEvent(SearchResultEvent.UI.OnNavScreen(Screen.SearchInput(state.query)))
                    },
                text = state.query,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        actions = {
            IconButton(
                onClick = {
                    onUiEvent(SearchResultEvent.UI.OnNavScreen(Screen.SearchInput(state.query)))
                },
                content = {
                    Icon(
                        imageVector = MiuixIcons.Search,
                        contentDescription = stringResource(Res.string.global_search)
                    )
                }
            )
        },
        onNavigationClick = { onUiEvent(SearchResultEvent.UI.OnNavUp) }
    )
}
