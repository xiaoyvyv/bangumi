package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.StringDef

/**
 * 条目浏览标签的来源。
 */
@StringDef(SubjectTagsCategory.META, SubjectTagsCategory.SUBJECT)
@Retention(AnnotationRetention.SOURCE)
annotation class SubjectTagsCategory {
    companion object {
        const val META = "meta"
        const val SUBJECT = "subject"
    }
}
