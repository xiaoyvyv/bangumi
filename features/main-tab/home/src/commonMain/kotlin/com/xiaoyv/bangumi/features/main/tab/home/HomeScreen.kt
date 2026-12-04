package com.xiaoyv.bangumi.features.main.tab.home

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import com.xiaoyv.bangumi.shared.ui.view.BgmScaffold as Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.app_name
import com.xiaoyv.bangumi.core_resource.resources.global_search
import com.xiaoyv.bangumi.core_resource.resources.ic_logo_riff
import com.xiaoyv.bangumi.core_resource.resources.update_badge_new
import com.xiaoyv.bangumi.features.main.tab.home.business.HomeEvent
import com.xiaoyv.bangumi.features.main.tab.home.business.HomeState
import com.xiaoyv.bangumi.features.main.tab.home.business.HomeViewModel
import com.xiaoyv.bangumi.features.main.tab.home.page.HomeBlogScreen
import com.xiaoyv.bangumi.features.main.tab.home.page.HomeIndexScreen
import com.xiaoyv.bangumi.features.main.tab.home.page.HomeMainScreen
import com.xiaoyv.bangumi.features.main.tab.home.page.group.HomeGroupScreen
import com.xiaoyv.bangumi.features.main.tab.home.page.mono.HomeMonoScreen
import com.xiaoyv.bangumi.shared.core.mvi.PageStatus
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.types.HomeTab
import com.xiaoyv.bangumi.shared.core.utils.clickWithoutRipped
import com.xiaoyv.bangumi.shared.data.manager.shared.LocalSharedState
import com.xiaoyv.bangumi.shared.data.manager.shared.LocalSharedViewModel
import com.xiaoyv.bangumi.shared.data.model.response.chore.ComposeAppRelease
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.pager.BgmTabHorizontalPager
import com.xiaoyv.bangumi.shared.ui.composition.TabTokens.mainHomeTabs
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.theme.BgmIcons
import com.xiaoyv.bangumi.shared.ui.theme.PreviewColumn
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Search

@Composable
fun HomeRoute(
    viewModel: HomeViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()
    val sharedViewModel = LocalSharedViewModel.current

    viewModel.collectBaseSideEffect {

    }

    HomeScreen(
        uiState = baseState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is HomeEvent.UI.OnNavUp -> onNavUp()
                is HomeEvent.UI.OnNavScreen -> onNavScreen(it.screen)
                HomeEvent.UI.OnShowAppUpdate -> sharedViewModel.onShowAppUpdate()
            }
        },
    )
}

@Composable
private fun HomeScreen(
    uiState: UiState<HomeState>,
    onUiEvent: (HomeEvent.UI) -> Unit,
    onActionEvent: (HomeEvent.Action) -> Unit,
) {
    val sharedState = LocalSharedState.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BgmTopAppBar(
                titleContent = {
                    BadgedBox(
                        badge = {
                            if (sharedState.appRelease != ComposeAppRelease.Empty) {
                                Badge { Text(text = stringResource(Res.string.update_badge_new)) }
                            }
                        }
                    ) {
                        Icon(
                            modifier = Modifier
                                .clickWithoutRipped { onUiEvent(HomeEvent.UI.OnShowAppUpdate) }
                                .height(32.dp)
                                .aspectRatio(27 / 7f),
                            painter = painterResource(Res.drawable.ic_logo_riff),
                            tint = MaterialTheme.colorScheme.primary,
                            contentDescription = stringResource(Res.string.app_name),
                        )
                        if (uiState.data.onlineCount > 0) Text(
                            modifier = Modifier
                                .align(Alignment.BottomStart),
                            text = "Online: " + uiState.data.onlineCount.toString(),
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 6.sp, lineHeight = 6.sp),
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onUiEvent(HomeEvent.UI.OnNavScreen(Screen.SearchInput())) }) {
                        Icon(
                            imageVector = MiuixIcons.Search,
                            contentDescription = stringResource(Res.string.global_search)
                        )
                    }
                }
            )
        }
    ) {
        StateLayout(
            modifier = Modifier
                .fillMaxSize()
                .padding(it),
            onRefresh = { onActionEvent(HomeEvent.Action.OnRefresh(it)) },
            uiState = uiState,
        ) { state ->
            HomeScreenContent(uiState, state, onUiEvent, onActionEvent)
        }
    }
}


@Composable
private fun HomeScreenContent(
    uiState: UiState<HomeState>,
    state: HomeState,
    onUiEvent: (HomeEvent.UI) -> Unit,
    onActionEvent: (HomeEvent.Action) -> Unit,
) {
    BgmTabHorizontalPager(
        modifier = Modifier
            .fillMaxSize()
            .semantics { contentDescription = "home_main_pager" },
        tabs = mainHomeTabs,
        floating = true,
    ) {
        when (mainHomeTabs[it].type) {
            HomeTab.HOME -> HomeMainScreen(uiState, onUiEvent, onActionEvent)
            HomeTab.MONO -> HomeMonoScreen(onUiEvent, onActionEvent)
            HomeTab.GROUP -> HomeGroupScreen(state, onUiEvent, onActionEvent)
            HomeTab.INDEX -> HomeIndexScreen(state, onUiEvent, onActionEvent)
            HomeTab.BLOG -> HomeBlogScreen(state, onUiEvent, onActionEvent)
        }
    }
}

@Preview
@Composable
private fun PreviewHomeScreen() {
    PreviewColumn(modifier = Modifier.fillMaxSize()) {
        HomeScreen(
            uiState = UiState(data = HomeState(), status = PageStatus.Idle),
            onUiEvent = {},
            onActionEvent = {}
        )
    }
}
