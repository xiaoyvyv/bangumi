package com.xiaoyv.bangumi.features.settings.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.settings_appearance
import com.xiaoyv.bangumi.core_resource.resources.settings_cache_state
import com.xiaoyv.bangumi.core_resource.resources.settings_cache_state_desc
import com.xiaoyv.bangumi.core_resource.resources.settings_content
import com.xiaoyv.bangumi.core_resource.resources.settings_deeplink
import com.xiaoyv.bangumi.core_resource.resources.settings_indication
import com.xiaoyv.bangumi.core_resource.resources.settings_navigation_animation
import com.xiaoyv.bangumi.core_resource.resources.settings_performance
import com.xiaoyv.bangumi.core_resource.resources.settings_theme
import com.xiaoyv.bangumi.core_resource.resources.settings_time_machine_grid_limit
import com.xiaoyv.bangumi.core_resource.resources.settings_top_app_bar_scroll_up
import com.xiaoyv.bangumi.core_resource.resources.settings_top_app_bar_scroll_up_desc
import com.xiaoyv.bangumi.core_resource.resources.settings_tracking_desc
import com.xiaoyv.bangumi.core_resource.resources.settings_tracking_desc_desc
import com.xiaoyv.bangumi.core_resource.resources.settings_ui
import com.xiaoyv.bangumi.core_resource.resources.settings_ui_style
import com.xiaoyv.bangumi.features.settings.ui.business.SettingsUiEvent
import com.xiaoyv.bangumi.features.settings.ui.business.SettingsUiState
import com.xiaoyv.bangumi.features.settings.ui.business.SettingsUiViewModel
import com.xiaoyv.bangumi.features.settings.ui.business.UiSettingChange
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.types.settings.SettingIndication
import com.xiaoyv.bangumi.shared.core.types.settings.SettingNavigationAnimation
import com.xiaoyv.bangumi.shared.core.types.settings.SettingTheme
import com.xiaoyv.bangumi.shared.core.types.settings.SettingUiStyle
import com.xiaoyv.bangumi.shared.data.manager.shared.currentSettings
import com.xiaoyv.bangumi.shared.libnative.System
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmLargeTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingContainer
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingItem
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingOptionItem
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingSwitchItem
import com.xiaoyv.bangumi.shared.ui.components.ListItemDefaults
import com.xiaoyv.bangumi.shared.ui.components.Scaffold
import com.xiaoyv.bangumi.shared.ui.components.Text
import com.xiaoyv.bangumi.shared.ui.components.TopAppBarDefaults
import com.xiaoyv.bangumi.shared.ui.composition.TabTokens
import com.xiaoyv.bangumi.shared.ui.composition.TabTokens.settingIndicationItems
import com.xiaoyv.bangumi.shared.ui.composition.TabTokens.settingNavigationAnimationItems
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.theme.PreviewColumn
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState
import com.xiaoyv.bangumi.shared.ui.component.scroll.rememberScrollUpScrollState as rememberScrollState

@Composable
fun SettingsUiRoute(
    viewModel: SettingsUiViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()

    viewModel.collectBaseSideEffect {

    }

    SettingsUiScreen(
        uiState = baseState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is SettingsUiEvent.UI.OnNavUp -> onNavUp()
                is SettingsUiEvent.UI.OnNavScreen -> onNavScreen(it.screen)
            }
        },
    )
}

@Composable
private fun SettingsUiScreen(
    uiState: UiState<SettingsUiState>,
    onUiEvent: (SettingsUiEvent.UI) -> Unit,
    onActionEvent: (SettingsUiEvent.Action) -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            BgmLargeTopAppBar(
                title = stringResource(Res.string.settings_ui),
                scrollBehavior = scrollBehavior,
                onNavigationClick = { onUiEvent(SettingsUiEvent.UI.OnNavUp) }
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
            SettingsUiScreenContent(state, onUiEvent, onActionEvent)
        }
    }
}


@Composable
private fun SettingsUiScreenContent(
    state: SettingsUiState,
    onUiEvent: (SettingsUiEvent.UI) -> Unit,
    onActionEvent: (SettingsUiEvent.Action) -> Unit,
) {
    val settings = currentSettings()

    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        SettingContainer(label = { Text(text = stringResource(Res.string.settings_appearance)) }) {
            SettingOptionItem(
                title = stringResource(Res.string.settings_theme),
                shape = ListItemDefaults.segmentedShapes(0, 4),
                value = stringResource(SettingTheme.string(settings.ui.theme)),
                items = TabTokens.settingThemeItems,
                onClick = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.Theme(it)))
                }
            )

            SettingOptionItem(
                title = stringResource(Res.string.settings_ui_style),
                shape = ListItemDefaults.segmentedShapes(1, 4),
                value = stringResource(SettingUiStyle.string(settings.ui.uiStyle)),
                items = TabTokens.settingUiStyleItems,
                onClick = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.Style(it)))
                },
            )

            SettingOptionItem(
                title = stringResource(Res.string.settings_indication),
                shape = ListItemDefaults.segmentedShapes(2, 4),
                items = settingIndicationItems,
                value = stringResource(SettingIndication.string(settings.ui.indication)),
                onClick = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.Indication(it)))
                }
            )

            SettingSwitchItem(
                title = stringResource(Res.string.settings_top_app_bar_scroll_up),
                shape = ListItemDefaults.segmentedShapes(3, 4),
                description = stringResource(Res.string.settings_top_app_bar_scroll_up_desc),
                value = settings.ui.topAppBarScrollUp,
                onValueChange = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.TopAppBarScrollUp(it)))
                },
            )
        }

        SettingContainer(label = { Text(text = stringResource(Res.string.settings_performance)) }) {
            SettingOptionItem(
                title = stringResource(Res.string.settings_time_machine_grid_limit),
                shape = ListItemDefaults.segmentedShapes(0, 3),
                value = settings.ui.timeMachineGridLimit.toString(),
                items = TabTokens.settingTimeMachineGridLimitItems,
                onClick = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.TimeMachineGridLimit(it)))
                }
            )

            SettingOptionItem(
                title = stringResource(Res.string.settings_navigation_animation),
                shape = ListItemDefaults.segmentedShapes(1, 3),
                value = stringResource(SettingNavigationAnimation.string(settings.ui.navigationAnimation)),
                items = settingNavigationAnimationItems,
                onClick = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.NavigationAnimation(it)))
                }
            )

            SettingSwitchItem(
                title = stringResource(Res.string.settings_cache_state),
                shape = ListItemDefaults.segmentedShapes(2, 3),
                description = stringResource(Res.string.settings_cache_state_desc),
                value = settings.ui.cacheState,
                onValueChange = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.CacheState(it)))
                },
            )
        }


        SettingContainer(label = { Text(text = stringResource(Res.string.settings_content)) }) {
            SettingSwitchItem(
                title = stringResource(Res.string.settings_tracking_desc),
                description = stringResource(Res.string.settings_tracking_desc_desc),
                shape = ListItemDefaults.segmentedShapes(0, 2),
                value = settings.ui.trackingDesc,
                onValueChange = {
                    onActionEvent(SettingsUiEvent.Action.OnUpdate(UiSettingChange.TrackingDesc(it)))
                },
            )

            SettingItem(
                title = stringResource(Res.string.settings_deeplink),
                shape = ListItemDefaults.segmentedShapes(1, 2),
                onClick = {
                    System.launchDeeplinkSettings()
                }
            )
        }
    }
}


@Preview
@Composable
private fun SettingsUiScreenPreview() {
    PreviewColumn {
        SettingsUiScreen(
            uiState = UiState(data = SettingsUiState()),
            onUiEvent = {},
            onActionEvent = {}
        )
    }
}
