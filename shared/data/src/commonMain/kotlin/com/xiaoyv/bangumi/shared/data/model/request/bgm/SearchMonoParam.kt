package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 搜索角色的请求。
 *
 * @param keyword 搜索关键词
 * @param filter 角色筛选条件
 */
@Immutable
@Serializable
data class SearchCharacterParam(
    @SerialName("keyword") val keyword: String,
    @SerialName("filter") val filter: SearchCharacterFilter? = null,
) {
    companion object {
        val Empty = SearchCharacterParam(keyword = "")
    }
}

/**
 * 角色搜索筛选条件。
 *
 * @param nsfw 是否包含成人内容；未提供时由服务端决定
 */
@Immutable
@Serializable
data class SearchCharacterFilter(
    @SerialName("nsfw") val nsfw: Boolean? = null,
) {
    companion object {
        val Empty = SearchCharacterFilter()
    }
}

/**
 * 搜索人物的请求。
 *
 * @param keyword 搜索关键词
 * @param filter 人物筛选条件
 */
@Immutable
@Serializable
data class SearchPersonParam(
    @SerialName("keyword") val keyword: String,
    @SerialName("filter") val filter: SearchPersonFilter? = null,
) {
    companion object {
        val Empty = SearchPersonParam(keyword = "")
    }
}

/**
 * 人物搜索筛选条件。
 *
 * @param career 职业列表；使用减号前缀可排除对应职业
 */
@Immutable
@Serializable
data class SearchPersonFilter(
    @SerialName("career") val career: List<String>? = null,
) {
    companion object {
        val Empty = SearchPersonFilter()
    }
}
