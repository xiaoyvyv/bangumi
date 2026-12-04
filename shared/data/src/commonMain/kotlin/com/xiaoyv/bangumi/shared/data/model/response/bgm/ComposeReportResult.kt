package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 举报提交结果。
 *
 * @param message 服务端返回的结果说明
 */
@Immutable
@Serializable
data class ComposeReportResult(
    @SerialName("message") val message: String = "",
) {
    companion object {
        val Empty = ComposeReportResult()
    }
}
