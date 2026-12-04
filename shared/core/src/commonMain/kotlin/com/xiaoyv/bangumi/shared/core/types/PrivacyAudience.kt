package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.StringDef

/**
 * 隐私设置中允许访问的用户范围。
 */
@StringDef(PrivacyAudience.ALL, PrivacyAudience.FRIENDS, PrivacyAudience.NONE)
@Retention(AnnotationRetention.SOURCE)
annotation class PrivacyAudience {
    companion object {
        const val ALL = "all"
        const val FRIENDS = "friends"
        const val NONE = "none"
    }
}

/**
 * 仅支持全部用户或不允许任何用户的隐私设置范围。
 */
@StringDef(PrivacyBinaryAudience.ALL, PrivacyBinaryAudience.NONE)
@Retention(AnnotationRetention.SOURCE)
annotation class PrivacyBinaryAudience {
    companion object {
        const val ALL = "all"
        const val NONE = "none"
    }
}
