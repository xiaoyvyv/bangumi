package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.IntDef

/**
 * 小组成员角色。
 */
@IntDef(
    GroupMemberRoleType.VISITOR,
    GroupMemberRoleType.GUEST,
    GroupMemberRoleType.MEMBER,
    GroupMemberRoleType.CREATOR,
    GroupMemberRoleType.MODERATOR,
    GroupMemberRoleType.BLOCKED,
)
@Retention(AnnotationRetention.SOURCE)
annotation class GroupMemberRoleType {
    companion object {
        const val VISITOR = -2
        const val GUEST = -1
        const val MEMBER = 0
        const val CREATOR = 1
        const val MODERATOR = 2
        const val BLOCKED = 3
    }
}
