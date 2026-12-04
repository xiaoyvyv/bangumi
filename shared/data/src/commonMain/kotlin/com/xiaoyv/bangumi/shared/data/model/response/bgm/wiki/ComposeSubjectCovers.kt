package com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 条目当前使用的封面。
 *
 * @param id 图片 ID
 * @param thumbnail 缩略图地址
 * @param raw 原图地址
 */
@Immutable
@Serializable
data class ComposeCurrentSubjectCover(
    @SerialName("id") val id: Long = 0,
    @SerialName("thumbnail") val thumbnail: String = "",
    @SerialName("raw") val raw: String = "",
) {
    companion object {
        val Empty = ComposeCurrentSubjectCover()
    }
}

/**
 * 候选条目封面。
 *
 * @param id 图片 ID
 * @param thumbnail 缩略图地址
 * @param raw 原图地址
 * @param creator 上传者
 * @param voted 当前用户是否已投票
 */
@Immutable
@Serializable
data class ComposeSubjectCover(
    @SerialName("id") val id: Long = 0,
    @SerialName("thumbnail") val thumbnail: String = "",
    @SerialName("raw") val raw: String = "",
    @SerialName("creator") val creator: ComposeUser = ComposeUser.Empty,
    @SerialName("voted") val voted: Boolean = false,
) {
    companion object {
        val Empty = ComposeSubjectCover()
    }
}

/**
 * 条目的当前封面和候选封面。
 *
 * @param current 当前封面，未设置时为空实例
 * @param covers 候选封面列表
 */
@Immutable
@Serializable
data class ComposeSubjectCovers(
    @SerialName("current") val current: ComposeCurrentSubjectCover = ComposeCurrentSubjectCover.Empty,
    @SerialName("covers") val covers: List<ComposeSubjectCover> = emptyList(),
) {
    companion object {
        val Empty = ComposeSubjectCovers()
    }
}
