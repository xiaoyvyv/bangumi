package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 更新目录关联内容的请求。
 *
 * @param order 排序
 * @param comment 说明
 */
@Immutable
@Serializable
data class UpdateIndexRelatedParam(
    @SerialName(value = "order")
    val order: Int,
    @SerialName(value = "comment")
    val comment: String
)