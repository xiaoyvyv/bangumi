package com.xiaoyv.bangumi.features.settings.ui.business

import com.xiaoyv.bangumi.shared.core.types.settings.SettingIndication
import com.xiaoyv.bangumi.shared.core.types.settings.SettingNavigationAnimation
import com.xiaoyv.bangumi.shared.core.types.settings.SettingTheme
import com.xiaoyv.bangumi.shared.core.types.settings.SettingUiStyle
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeSetting
import kotlin.test.Test
import kotlin.test.assertEquals

class UiSettingChangeTest {
    @Test
    fun consecutiveChangesPreserveStyleAndOtherSettings() {
        val initial = ComposeSetting.UIConfig(trackingGridLineLimit = 7)
        val changes = listOf(
            UiSettingChange.Style(SettingUiStyle.MIUIX),
            UiSettingChange.Theme(SettingTheme.DARK),
            UiSettingChange.Indication(SettingIndication.FADE),
            UiSettingChange.TopAppBarScrollUp(false),
            UiSettingChange.TimeMachineGridLimit(12),
            UiSettingChange.NavigationAnimation(SettingNavigationAnimation.NONE),
            UiSettingChange.TrackingDesc(true),
            UiSettingChange.CacheState(false),
        )

        val updated = changes.fold(initial) { settings, change -> change.applyTo(settings) }

        assertEquals(SettingUiStyle.MIUIX, updated.uiStyle)
        assertEquals(SettingTheme.DARK, updated.theme)
        assertEquals(SettingIndication.FADE, updated.indication)
        assertEquals(false, updated.topAppBarScrollUp)
        assertEquals(12, updated.timeMachineGridLimit)
        assertEquals(SettingNavigationAnimation.NONE, updated.navigationAnimation)
        assertEquals(true, updated.trackingDesc)
        assertEquals(false, updated.cacheState)
        assertEquals(7, updated.trackingGridLineLimit)
    }

    @Test
    fun changingStylePreservesLatestThemeAndContentSettings() {
        val latest = ComposeSetting.UIConfig(
            theme = SettingTheme.DARK,
            trackingDesc = true,
        )

        val updated = UiSettingChange.Style(SettingUiStyle.MIUIX).applyTo(latest)

        assertEquals(SettingUiStyle.MIUIX, updated.uiStyle)
        assertEquals(SettingTheme.DARK, updated.theme)
        assertEquals(true, updated.trackingDesc)
    }
}
