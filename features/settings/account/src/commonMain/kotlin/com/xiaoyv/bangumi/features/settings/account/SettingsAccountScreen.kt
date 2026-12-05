package com.xiaoyv.bangumi.features.settings.account

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import com.xiaoyv.bangumi.shared.ui.component.scroll.rememberScrollUpScrollState as rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.rounded.Save
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_avatar
import com.xiaoyv.bangumi.core_resource.resources.global_network_service
import com.xiaoyv.bangumi.core_resource.resources.global_network_service_pixiv_id_error
import com.xiaoyv.bangumi.core_resource.resources.global_save
import com.xiaoyv.bangumi.core_resource.resources.settings_account_info
import com.xiaoyv.bangumi.core_resource.resources.settings_avatar
import com.xiaoyv.bangumi.core_resource.resources.settings_change_avatar
import com.xiaoyv.bangumi.core_resource.resources.settings_info
import com.xiaoyv.bangumi.features.settings.account.business.SettingsAccountEvent
import com.xiaoyv.bangumi.features.settings.account.business.SettingsAccountSideEffect
import com.xiaoyv.bangumi.features.settings.account.business.SettingsAccountState
import com.xiaoyv.bangumi.features.settings.account.business.SettingsAccountViewModel
import com.xiaoyv.bangumi.shared.core.mvi.UiState
import com.xiaoyv.bangumi.shared.core.types.EditInfoType
import com.xiaoyv.bangumi.shared.ui.component.bar.BgmLargeTopAppBar
import com.xiaoyv.bangumi.shared.ui.component.button.LoadingIconButton
import com.xiaoyv.bangumi.shared.ui.component.dialog.alert.BgmAlertInputDialog
import com.xiaoyv.bangumi.shared.ui.component.dialog.alert.rememberAlertInputDialogState
import com.xiaoyv.bangumi.shared.ui.component.layout.state.StateLayout
import com.xiaoyv.bangumi.shared.ui.component.navigation.Screen
import com.xiaoyv.bangumi.shared.ui.component.popup.LocalPopupTipState
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingContainer
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingItem
import com.xiaoyv.bangumi.shared.ui.component.settings.SettingItemTrailing
import com.xiaoyv.bangumi.shared.ui.components.Icon
import com.xiaoyv.bangumi.shared.ui.components.ListItemDefaults
import com.xiaoyv.bangumi.shared.ui.components.Scaffold
import com.xiaoyv.bangumi.shared.ui.components.Text
import com.xiaoyv.bangumi.shared.ui.components.TopAppBarDefaults
import com.xiaoyv.bangumi.shared.ui.kts.collectBaseSideEffect
import com.xiaoyv.bangumi.shared.ui.kts.orNotSet
import com.xiaoyv.bangumi.shared.ui.theme.BgmIcons
import com.xiaoyv.bangumi.shared.ui.theme.PreviewColumn
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.compose.rememberFilePickerLauncher
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource
import org.orbitmvi.orbit.compose.collectAsState

@Composable
fun SettingsAccountRoute(
    viewModel: SettingsAccountViewModel,
    onNavUp: () -> Unit,
    onNavScreen: (Screen) -> Unit,
) {
    val baseState by viewModel.collectAsState()
    val avatarPickLauncher = rememberFilePickerLauncher(type = FileKitType.Image) { file ->
        if (file != null) viewModel.onEvent(SettingsAccountEvent.Action.OnPickAvatar(file))
    }

    viewModel.collectBaseSideEffect {
        when (it) {
            SettingsAccountSideEffect.OnNavUp -> onNavUp()
        }
    }

    SettingsAccountScreen(
        uiState = baseState,
        onActionEvent = viewModel::onEvent,
        onUiEvent = {
            when (it) {
                is SettingsAccountEvent.UI.OnNavUp -> onNavUp()
                is SettingsAccountEvent.UI.OnNavScreen -> onNavScreen(it.screen)
                is SettingsAccountEvent.UI.OnPickAvatar -> avatarPickLauncher.launch()
            }
        },
    )
}

@Composable
private fun SettingsAccountScreen(
    uiState: UiState<SettingsAccountState>,
    onUiEvent: (SettingsAccountEvent.UI) -> Unit,
    onActionEvent: (SettingsAccountEvent.Action) -> Unit,
) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            BgmLargeTopAppBar(
                title = stringResource(Res.string.settings_account_info),
                scrollBehavior = scrollBehavior,
                actions = {
                    uiState.data.run {
                        LoadingIconButton(
                            loading = loading,
                            enabled = loading.not(),
                            onClick = { onActionEvent(SettingsAccountEvent.Action.OnSave) }
                        ) {
                            Icon(
                                imageVector = BgmIcons.Save,
                                contentDescription = stringResource(Res.string.global_save)
                            )
                        }
                    }
                },
                onNavigationClick = { onUiEvent(SettingsAccountEvent.UI.OnNavUp) }
            )
        }
    ) {
        StateLayout(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(it),
            onRefresh = { onActionEvent(SettingsAccountEvent.Action.OnRefresh(it)) },
            uiState = uiState,
        ) { state ->
            SettingsAccountScreenContent(state, onUiEvent, onActionEvent)
        }
    }
}


@Composable
private fun SettingsAccountScreenContent(
    state: SettingsAccountState,
    onUiEvent: (SettingsAccountEvent.UI) -> Unit,
    onActionEvent: (SettingsAccountEvent.Action) -> Unit,
) {
    val scope = rememberCoroutineScope()
    val inputDialogState = rememberAlertInputDialogState()
    val popupTipState = LocalPopupTipState.current

    Column(modifier = Modifier.padding(bottom = 16.dp)) {
        SettingContainer(label = { Text(text = stringResource(Res.string.settings_avatar)) }) {
            SettingItem(
                title = "",
                shape = ListItemDefaults.segmentedShapes(0, 1),
                leadingContent = {
                    AsyncImage(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop,
                        model = if (state.avatarBytes.isNotEmpty()) state.avatarBytes else state.avatar,
                        contentDescription = stringResource(Res.string.global_avatar)
                    )
                },
                trailingContent = {
                    SettingItemTrailing(text = stringResource(Res.string.settings_change_avatar))
                },
                onClick = { onUiEvent(SettingsAccountEvent.UI.OnPickAvatar) }
            )
        }

        SettingContainer(label = { Text(text = stringResource(Res.string.settings_info)) }) {
            state.items.entries.forEachIndexed { index, data ->
                SettingItem(
                    title = stringResource(EditInfoType.string(data.key)),
                    shape = ListItemDefaults.segmentedShapes(index, state.items.size),
                    leadingContent = null,
                    trailingContent = null,
                    supportingContent = { Text(text = data.value.orNotSet()) },
                    onClick = {
                        scope.launch {
                            inputDialogState.show {
                                it.copy(
                                    title = getString(EditInfoType.string(data.key)),
                                    value = data.value,
                                    singleLine = data.key != EditInfoType.TYPE_INTRO,
                                    extraString = data.key
                                )
                            }
                        }
                    }
                )
            }
        }

        SettingContainer(label = { Text(text = stringResource(Res.string.global_network_service)) }) {
            state.networkItems.entries.forEachIndexed { index, data ->
                SettingItem(
                    title = stringResource(EditInfoType.string(data.key)),
                    shape = ListItemDefaults.segmentedShapes(index, state.networkItems.size),
                    leadingContent = null,
                    trailingContent = null,
                    supportingContent = { Text(text = data.value.orNotSet()) },
                    onClick = {
                        scope.launch {
                            inputDialogState.show {
                                it.copy(
                                    title = getString(EditInfoType.string(data.key)),
                                    value = data.value,
                                    singleLine = true,
                                    extraString = data.key
                                )
                            }
                        }
                    }
                )
            }
        }
    }

    BgmAlertInputDialog(
        state = inputDialogState,
        onConfirm = {
            scope.launch {
                if (it.extraString == EditInfoType.TYPE_INTERNET_PIXI && it.value.toLongOrNull() == null) {
                    popupTipState.showToast(getString(Res.string.global_network_service_pixiv_id_error))
                } else {
                    onActionEvent(SettingsAccountEvent.Action.OnEditInfo(it.extraString, it.value))
                }
            }
        }
    )
}


@Composable
@Preview
private fun PreviewSettingsAccountScreen() {
    PreviewColumn(modifier = Modifier.fillMaxSize()) {
        SettingsAccountScreen(
            uiState = UiState(
                SettingsAccountState()
            ),
            onUiEvent = {},
            onActionEvent = {}
        )
    }
}
