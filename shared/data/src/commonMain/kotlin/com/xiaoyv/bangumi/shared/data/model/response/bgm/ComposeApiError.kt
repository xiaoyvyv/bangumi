package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Bangumi API 返回的错误信息。
 *
 * @param code 服务端错误代码
 * @param error 错误类型
 * @param message 错误说明
 * @param statusCode HTTP 状态码
 */
@Immutable
@Serializable
data class ComposeApiError(
    @SerialName("code") val code: String = "",
    @SerialName("error") val error: String = "",
    @SerialName("message") val message: String = "",
    @SerialName("statusCode") val statusCode: Int = 0,
) {
    companion object {
        val Empty = ComposeApiError()
    }
}
