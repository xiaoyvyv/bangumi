package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 更新条目话题的请求。
 *
 * @param content BBCode 格式的正文
 * @param title 话题标题
 */
@Immutable
@Serializable
data class UpdateSubjectTopicRequest(
    @SerialName("content") val content: String,
    @SerialName("title") val title: String,
) {
    companion object {
        val Empty = UpdateSubjectTopicRequest(content = "", title = "")
    }
}
