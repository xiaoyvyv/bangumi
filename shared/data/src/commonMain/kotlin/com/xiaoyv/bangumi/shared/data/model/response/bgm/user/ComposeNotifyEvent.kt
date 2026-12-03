package com.xiaoyv.bangumi.shared.data.model.response.bgm.user

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 通知服务端事件的数据。
 *
 * @param count 未读通知数
 */
@Immutable
@Serializable
data class ComposeNotifyEvent(
    @SerialName("count") val count: Int = 0,
) {
    companion object {
        val Empty = ComposeNotifyEvent()
    }
}
