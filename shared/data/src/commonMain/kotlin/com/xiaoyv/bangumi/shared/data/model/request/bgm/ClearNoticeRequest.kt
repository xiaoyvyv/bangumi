package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.utils.serialization.SerializeList
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 标记通知为已读的请求。
 *
 * @param id 通知 ID 列表；未提供时清空所有未读通知
 */
@Serializable
@Immutable
data class ClearNoticeRequest(
    @SerialName(value = "id")
    val id: SerializeList<Long>? = null
)