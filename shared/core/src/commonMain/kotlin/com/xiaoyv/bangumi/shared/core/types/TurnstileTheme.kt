package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.StringDef

/**
 * Turnstile 验证页面的主题。
 */
@StringDef(TurnstileTheme.DARK, TurnstileTheme.LIGHT, TurnstileTheme.AUTO)
@Retention(AnnotationRetention.SOURCE)
annotation class TurnstileTheme {
    companion object {
        const val DARK = "dark"
        const val LIGHT = "light"
        const val AUTO = "auto"
    }
}
