package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 日志相册照片。
 *
 * @param id 照片 ID
 * @param target 照片目标地址
 * @param icon 缩略图地址
 * @param vote 投票数量
 * @param createdAt 创建时间
 */
@Immutable
@Serializable
data class ComposeBlogPhoto(
    @SerialName("id") val id: Long = 0,
    @SerialName("target") val target: String = "",
    @SerialName("icon") val icon: String = "",
    @SerialName("vote") val vote: Int = 0,
    @SerialName("createdAt") val createdAt: Long = 0,
) {
    companion object {
        val Empty = ComposeBlogPhoto()
    }
}
