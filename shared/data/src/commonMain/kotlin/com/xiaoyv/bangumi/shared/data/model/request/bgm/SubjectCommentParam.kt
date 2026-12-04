package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.CollectionType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 创建条目吐槽的请求。
 *
 * @param comment 吐槽内容
 * @param turnstileToken [Turnstile](https://developers.cloudflare.com/turnstile/get-started/client-side-rendering/) 验证令牌。
 *   `next.bgm.tv` 的 site-key 为 `0x4AAAAAAABkMYinukE8nzYS`，
 *   `dev.bgm38.tv` 使用测试 site-key `1x00000000000000000000AA`。
 * @param type 收藏状态
 * @param rate 评分，0 表示删除评分
 */
@Immutable
@Serializable
data class CreateSubjectCommentParam(
    @SerialName("comment") val comment: String,
    @SerialName("turnstileToken") val turnstileToken: String,
    @SerialName("type") @CollectionType val type: Int? = null,
    @SerialName("rate") val rate: Int? = null,
) {
    companion object {
        val Empty = CreateSubjectCommentParam(
            comment = "",
            turnstileToken = "",
        )
    }
}

/**
 * 更新条目吐槽的请求。
 *
 * @param comment 吐槽内容
 */
@Immutable
@Serializable
data class UpdateSubjectCommentParam(
    @SerialName("comment") val comment: String,
) {
    companion object {
        val Empty = UpdateSubjectCommentParam(
            comment = "",
        )
    }
}
