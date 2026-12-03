package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 发送时间线吐槽的请求。
 *
 * @param content 吐槽内容
 * @param turnstileToken [Turnstile](https://developers.cloudflare.com/turnstile/get-started/client-side-rendering/) 验证令牌。
 *   `next.bgm.tv` 的 site-key 为 `0x4AAAAAAABkMYinukE8nzYS`，
 *   `dev.bgm38.tv` 使用测试 site-key `1x00000000000000000000AA`。
 */
@Immutable
@Serializable
data class CreateTimelineSayRequest(
    @SerialName("content") val content: String,
    @SerialName("turnstileToken") val turnstileToken: String,
) {
    companion object {
        val Empty = CreateTimelineSayRequest(content = "", turnstileToken = "")
    }
}
