package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.GroupMemberRoleType
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 小组成员信息。
 *
 * @param joinedAt 加入时间
 * @param role 成员角色
 * @param uid 用户 ID
 * @param user 用户信息
 */
@Immutable
@Serializable
data class ComposeMembership(
    @SerialName("joinedAt") val joinedAt: Long = 0,
    @SerialName("role") @GroupMemberRoleType val role: Int = GroupMemberRoleType.MEMBER,
    @SerialName("uid") val uid: Long = 0,
    @SerialName("user") val user: ComposeUser = ComposeUser.Empty,
) {
    companion object {
        val Empty = ComposeMembership()
    }
}