package com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.RevisionType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Wiki 修订记录中的用户。
 *
 * @param username 用户名
 * @param nickname 昵称
 */
@Immutable
@Serializable
data class ComposeRevisionCreator(
    @SerialName("username") val username: String = "",
    @SerialName("nickname") val nickname: String = "",
) {
    companion object {
        val Empty = ComposeRevisionCreator()
    }
}

/**
 * Wiki 修订历史摘要。
 *
 * @param id 修订 ID
 * @param creator 编辑者
 * @param type 修订类型
 * @param commitMessage 编辑说明
 * @param createdAt 创建时间，Unix 时间戳，单位为秒
 */
@Immutable
@Serializable
data class ComposeRevisionHistory(
    @SerialName("id") val id: Long = 0,
    @SerialName("creator") val creator: ComposeRevisionCreator = ComposeRevisionCreator.Empty,
    @SerialName("type") @RevisionType val type: Int = RevisionType.SUBJECT_EDIT,
    @SerialName("commitMessage") val commitMessage: String = "",
    @SerialName("createdAt") val createdAt: Long = 0,
) {
    companion object {
        val Empty = ComposeRevisionHistory()
    }
}

/**
 * 最近更新的 Wiki 对象。
 *
 * @param id 对象 ID
 * @param createdAt 创建时间，Unix 时间戳，单位为秒
 */
@Immutable
@Serializable
data class ComposeRecentWiki(
    @SerialName("id") val id: Long = 0,
    @SerialName("createdAt") val createdAt: Long = 0,
) {
    companion object {
        val Empty = ComposeRecentWiki()
    }
}
