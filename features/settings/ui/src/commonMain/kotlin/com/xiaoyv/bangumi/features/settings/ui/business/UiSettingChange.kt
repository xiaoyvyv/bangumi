package com.xiaoyv.bangumi.features.settings.ui.business

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.settings.SettingIndication
import com.xiaoyv.bangumi.shared.core.types.settings.SettingNavigationAnimation
import com.xiaoyv.bangumi.shared.core.types.settings.SettingTheme
import com.xiaoyv.bangumi.shared.core.types.settings.SettingUiStyle
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeSetting

/**
 * 对最新的界面配置应用一项设置变更。
 */
@Immutable
sealed interface UiSettingChange {
    /**
     * 应用变更并保留其他设置。
     *
     * @param settings 当前保存的界面配置。
     * @return 更新后的界面配置。
     */
    fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig

    /**
     * 更新深浅色主题。
     *
     * @param value 新的主题设置。
     */
    data class Theme(
        @field:SettingTheme
        val value: Int,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(theme = value)
        }
    }

    /**
     * 更新组件视觉风格。
     *
     * @param value 新的组件风格。
     */
    data class Style(
        @field:SettingUiStyle
        val value: Int,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(uiStyle = value)
        }
    }

    /**
     * 更新点击反馈样式。
     *
     * @param value 新的点击反馈设置。
     */
    data class Indication(
        @field:SettingIndication
        val value: Int,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(indication = value)
        }
    }

    /**
     * 更新顶部栏的滚动行为。
     *
     * @param value 是否随内容向上滚动。
     */
    data class TopAppBarScrollUp(
        val value: Boolean,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(topAppBarScrollUp = value)
        }
    }

    /**
     * 更新时间胶囊网格的数量限制。
     *
     * @param value 新的网格数量限制。
     */
    data class TimeMachineGridLimit(
        val value: Int,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(timeMachineGridLimit = value)
        }
    }

    /**
     * 更新页面导航动画。
     *
     * @param value 新的导航动画设置。
     */
    data class NavigationAnimation(
        @field:SettingNavigationAnimation
        val value: Int,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(navigationAnimation = value)
        }
    }

    /**
     * 更新页面状态缓存设置。
     *
     * @param value 是否缓存页面状态。
     */
    data class CacheState(
        val value: Boolean,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(cacheState = value)
        }
    }

    /**
     * 更新追番内容的排序方向。
     *
     * @param value 是否使用倒序。
     */
    data class TrackingDesc(
        val value: Boolean,
    ) : UiSettingChange {
        override fun applyTo(settings: ComposeSetting.UIConfig): ComposeSetting.UIConfig {
            return settings.copy(trackingDesc = value)
        }
    }
}
