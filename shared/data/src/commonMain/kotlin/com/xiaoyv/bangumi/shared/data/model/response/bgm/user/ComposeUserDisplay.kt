package com.xiaoyv.bangumi.shared.data.model.response.bgm.user

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.GroupMemberRoleType
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectInterest
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Immutable
@Serializable
data class ComposeUserDisplay(
    @SerialName("joinedAt") val joinedAt: Long = 0,
    @SerialName("role") @GroupMemberRoleType val role: Int = GroupMemberRoleType.MEMBER,
    @SerialName("uid") val uid: Long = 0,
    @SerialName("user") val user: ComposeUser = ComposeUser.Empty,
    @SerialName("grade") val grade: Int = 0,
    @SerialName("description") val description: String = "",
    @SerialName("createdAt") val createdAt: Long = 0,
    @SerialName("pinyin") val pinyin: String = "",
    @SerialName("interest") val interest: ComposeSubjectInterest = ComposeSubjectInterest.Empty,
) {
    companion object {
        val Empty = ComposeUserDisplay()
    }
}
