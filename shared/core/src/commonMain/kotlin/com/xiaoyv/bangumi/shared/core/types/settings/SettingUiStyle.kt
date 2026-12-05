package com.xiaoyv.bangumi.shared.core.types.settings

import androidx.annotation.IntDef
import com.xiaoyv.bangumi.core_resource.resources.Res
import com.xiaoyv.bangumi.core_resource.resources.global_unknown
import com.xiaoyv.bangumi.core_resource.resources.settings_ui_style_material
import com.xiaoyv.bangumi.core_resource.resources.settings_ui_style_miuix

/**
 * 界面组件使用的视觉风格。
 */
@IntDef(SettingUiStyle.MATERIAL, SettingUiStyle.MIUIX)
@Retention(AnnotationRetention.SOURCE)
annotation class SettingUiStyle {
    companion object {
        const val MATERIAL = 0
        const val MIUIX = 1

        /**
         * 获取界面风格对应的名称资源。
         *
         * @param style 已保存的界面风格。
         */
        fun string(@SettingUiStyle style: Int) = when (style) {
            MATERIAL -> Res.string.settings_ui_style_material
            MIUIX -> Res.string.settings_ui_style_miuix
            else -> Res.string.global_unknown
        }
    }
}
