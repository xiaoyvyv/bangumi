package com.xiaoyv.bangumi.features.settings.translate

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import com.xiaoyv.bangumi.shared.ui.component.scroll.rememberScrollUpScrollState as rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.settings_translate
import com.xiaoyv.bangumi.features.settings.translate.business.SettingsTranslateEvent
import com.xiaoyv.bangumi.features.settings.translate.business.SettingsTranslateState
import com.xiaoyv.bangumi.features.settings.translate.business.SettingsTranslateViewModel
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmLargeTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.components.Scaffold
import com.xiaoyv.bangumi.shared.ui.components.TopAppBarDefaults
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun SettingsTranslateRoute(
    viewModel: SettingsTranslateViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()

    viewModel.collectBaseSideEffect {

    }

    SettingsTranslateScreen(
        uiState = baseState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is SettingsTranslateEvent.UI.OnNavUp -> onNavUp()
                is SettingsTranslateEvent.UI.OnNavScreen -> onNavScreen(it.screen)
            }
        },
    )
}

@Composable
private fun SettingsTranslateScreen(
    uiState: UiState<SettingsTranslateState>,
    onUiEvent: (SettingsTranslateEvent.UI) -> Unit,
    onActionEvent: (SettingsTranslateEvent.Action) -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            BgmLargeTopAppBar(
                title = stringResource(Res.string.settings_translate),
                scrollBehavior = scrollBehavior,
                onNavigationClick = { onUiEvent(SettingsTranslateEvent.UI.OnNavUp) }
            )
        }
    ) {
        StateLayout(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(it),
            uiState = uiState,
        ) { state ->
            SettingsTranslateScreenContent(state, onUiEvent, onActionEvent)
        }
    }
}


@Composable
private fun SettingsTranslateScreenContent(
    state: SettingsTranslateState,
    onUiEvent: (SettingsTranslateEvent.UI) -> Unit,
    onActionEvent: (SettingsTranslateEvent.Action) -> Unit,
) {

}
