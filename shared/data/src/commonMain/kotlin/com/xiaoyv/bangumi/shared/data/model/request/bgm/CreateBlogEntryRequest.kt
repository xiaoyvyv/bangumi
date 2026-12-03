package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 创建日志的请求。
 *
 * @param title 日志标题
 * @param content BBCode 格式的日志正文
 * @param turnstileToken [Turnstile](https://developers.cloudflare.com/turnstile/get-started/client-side-rendering/) 验证令牌。
 *   `next.bgm.tv` 的 site-key 为 `0x4AAAAAAABkMYinukE8nzYS`，
 *   `dev.bgm38.tv` 使用测试 site-key `1x00000000000000000000AA`。
 * @param tags 标签
 * @param public 是否公开，false 表示仅好友可见
 * @param subjectIDs 关联条目 ID，最多 5 个
 */
@Immutable
@Serializable
data class CreateBlogEntryRequest(
    @SerialName("title")
    val title: String,

    @SerialName("content")
    val content: String,

    @SerialName("turnstileToken")
    val turnstileToken: String,

    @SerialName("tags")
    val tags: List<String>? = null,

    @SerialName("public")
    val public: Boolean? = null,

    @SerialName("subjectIDs")
    val subjectIDs: List<Long>? = null
)
