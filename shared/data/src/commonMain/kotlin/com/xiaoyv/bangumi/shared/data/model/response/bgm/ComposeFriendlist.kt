package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 当前用户的好友 ID 列表。
 *
 * @param friendlist 用户 ID 列表
 */
@Immutable
@Serializable
data class ComposeFriendlist(
    @SerialName("friendlist") val friendlist: List<Long> = emptyList(),
) {
    companion object {
        val Empty = ComposeFriendlist()
    }
}
