package com.xiaoyv.bangumi.shared.data.model.request.bgm


import androidx.compose.runtime.Immutable
import kotlinx.serialization.Required
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 更新内容的请求。
 *
 * @param content 更新后的内容
 */
@Immutable
@Serializable
data class UpdateContent(
    @SerialName(value = "content") @Required val content: String,
)

