package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 编辑日志的请求，至少提供一个字段。
 *
 * @param title 日志标题，长度为 1 至 80
 * @param content BBCode 格式的日志正文
 * @param tags 标签
 * @param isPublic 是否公开，为 false 时仅好友可见
 * @param subjectIDs 关联条目 ID，最多 5 个
 */
@Immutable
@Serializable
data class UpdateBlogParam(
    @SerialName("title") val title: String? = null,
    @SerialName("content") val content: String? = null,
    @SerialName("tags") val tags: List<String>? = null,
    @SerialName("public") val isPublic: Boolean? = null,
    @SerialName("subjectIDs") val subjectIDs: List<Long>? = null,
) {
    companion object {
        val Empty = UpdateBlogParam()
    }
}
