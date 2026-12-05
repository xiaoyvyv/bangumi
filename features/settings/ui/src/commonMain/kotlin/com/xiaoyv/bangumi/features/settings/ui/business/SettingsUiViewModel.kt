package com.xiaoyv.bangumi.features.settings.ui.business

import com.xiaoyv.bangumi.shared.core.mvi.BaseViewModel
import com.xiaoyv.bangumi.shared.data.manager.app.UserManager

/**
 * [SettingsUiViewModel]
 *
 * @author why
 * @since 2025/1/12
 */
class SettingsUiViewModel(
    private val userManager: UserManager,
) : BaseViewModel<SettingsUiState, SettingsUiSideEffect, SettingsUiEvent.Action>() {

    override fun createInitialState() = SettingsUiState()

    override fun onEvent(event: SettingsUiEvent.Action) {
        when (event) {
            is SettingsUiEvent.Action.OnRefresh -> refresh(event.loading)
            is SettingsUiEvent.Action.OnUpdate -> onUpdateConfig(event.change)
        }
    }

    private fun onUpdateConfig(change: UiSettingChange) = intent {
        userManager.updateSettings {
            it.copy(ui = change.applyTo(it.ui))
        }
    }
}
