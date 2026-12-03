package com.xiaoyv.bangumi.shared.data.model.request.bgm


import kotlinx.serialization.Required
import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 创建评论或回复的请求。
 *
 * @param content 评论内容
 * @param turnstileToken [Turnstile](https://developers.cloudflare.com/turnstile/get-started/client-side-rendering/) 验证令牌。
 *   `next.bgm.tv` 的 site-key 为 `0x4AAAAAAABkMYinukE8nzYS`，
 *   `dev.bgm38.tv` 使用测试 site-key `1x00000000000000000000AA`。
 * @param replyTo 被回复的评论 ID，0 表示顶层评论
 */
@Immutable
@Serializable
data class CreateCommentParam(
    @SerialName(value = "content") @Required val content: String,
    @SerialName(value = "turnstileToken") @Required val turnstileToken: String,
    @SerialName(value = "replyTo") val replyTo: Long? = null
)
