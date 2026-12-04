package com.xiaoyv.bangumi.shared.data.model.response.bgm.subject

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.CollectionType
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 好友的条目收藏动态。
 *
 * @param user 好友
 * @param subject 收藏的条目
 * @param collectionType 收藏状态
 * @param updatedAt 收藏最后修改时间，Unix 时间戳，单位为秒
 */
@Immutable
@Serializable
data class ComposeFriendSubjectCollectionActivity(
    @SerialName("user") val user: ComposeUser = ComposeUser.Empty,
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("collectionType") @CollectionType val collectionType: Int = CollectionType.UNKNOWN,
    @SerialName("updatedAt") val updatedAt: Long = 0,
) {
    companion object {
        val Empty = ComposeFriendSubjectCollectionActivity()
    }
}
