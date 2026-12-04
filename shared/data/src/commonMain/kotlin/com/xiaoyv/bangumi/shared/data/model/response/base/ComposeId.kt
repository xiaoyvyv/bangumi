package com.xiaoyv.bangumi.shared.data.model.response.base

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 创建操作返回的对象 ID。
 *
 * @param id 新对象 ID
 */
@Immutable
@Serializable
data class ComposeId(
    @SerialName("id") val id: Long = 0,
) {
    companion object {
        val Empty = ComposeId()
    }
}