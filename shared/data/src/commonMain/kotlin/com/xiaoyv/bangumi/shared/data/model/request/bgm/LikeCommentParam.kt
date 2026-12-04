package com.xiaoyv.bangumi.shared.data.model.request.bgm


import kotlinx.serialization.Required
import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 添加贴贴的请求。
 *
 * @param value 贴贴表情的 ID
 */
@Immutable
@Serializable
data class LikeCommentParam(
    @SerialName(value = "value") @Required val `value`: Int,
)
