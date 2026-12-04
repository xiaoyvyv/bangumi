package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.StringDef

/**
 * 小组列表的筛选范围。
 */
@StringDef(GroupFilterType.ALL, GroupFilterType.JOINED, GroupFilterType.MANAGED)
@Retention(AnnotationRetention.SOURCE)
annotation class GroupFilterType {
    companion object {
        const val ALL = "all"
        const val JOINED = "joined"
        const val MANAGED = "managed"
    }
}
