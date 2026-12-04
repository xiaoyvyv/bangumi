package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.StringDef

/**
 * 条目旧版本校验中允许显式传入 null 的字段。
 */
@StringDef(
    WikiSubjectRevisionKey.NAME,
    WikiSubjectRevisionKey.INFOBOX,
    WikiSubjectRevisionKey.PLATFORM,
    WikiSubjectRevisionKey.SUMMARY,
    WikiSubjectRevisionKey.META_TAGS,
)
@Retention(AnnotationRetention.SOURCE)
annotation class WikiSubjectRevisionKey {
    companion object {
        const val NAME = "name"
        const val INFOBOX = "infobox"
        const val PLATFORM = "platform"
        const val SUMMARY = "summary"
        const val META_TAGS = "metaTags"
    }
}
