package com.xiaoyv.bangumi.shared.data.model.response.bgm.topic

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 频道中的条目讨论。
 *
 * @param id 讨论 ID
 * @param title 标题
 * @param replyCount 回复数量
 * @param updatedAt 最后回复时间，Unix 时间戳，单位为秒
 * @param creator 创建者，接口未提供时为空实例
 * @param subject 关联条目
 */
@Immutable
@Serializable
data class ComposeChannelSubjectTopic(
    @SerialName("id") val id: Long = 0,
    @SerialName("title") val title: String = "",
    @SerialName("replyCount") val replyCount: Int = 0,
    @SerialName("updatedAt") val updatedAt: Long = 0,
    @SerialName("creator") val creator: ComposeUser = ComposeUser.Empty,
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
) {
    companion object {
        val Empty = ComposeChannelSubjectTopic()
    }
}
