@file:OptIn(ExperimentalSerializationApi::class)

package com.xiaoyv.bangumi.shared.data.model.request.list.subject

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.SubjectSortSearchType
import com.xiaoyv.bangumi.shared.core.utils.serialization.SerializeList
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonNames

/**
 * 搜索条目的请求。
 *
 * @param keyword 搜索关键词
 * @param filter 条目筛选条件
 * @param sort 排序方式
 */
@Immutable
@Serializable
data class SubjectSearchBody(
    @SerialName("keyword") val keyword: String,
    @SerialName("filter") val filter: SubjectSearchFilter = SubjectSearchFilter.Empty,
    @SerialName("sort") @field:SubjectSortSearchType val sort: String = SubjectSortSearchType.MATCH,
) {

    /**
     * 条目搜索筛选条件。
     *
     * @param date 播出或发售日期条件
     * @param metaTags Wiki 标签条件
     * @param nsfw 是否包含成人内容
     * @param rank 排名条件
     * @param rating 评分条件
     * @param type 条目类型
     * @param tags 用户标签条件
     */
    @Immutable
    @Serializable
    data class SubjectSearchFilter(
        @SerialName("date") @JsonNames("air_date") val date: SerializeList<String>? = null,
        @SerialName("metaTags") @JsonNames("meta_tags") val metaTags: SerializeList<String>? = null,
        @SerialName("nsfw") val nsfw: Boolean = true,
        @SerialName("rank") val rank: SerializeList<String>? = null,
        @SerialName("rating") val rating: SerializeList<String>? = null,
        @SerialName("type") val type: SerializeList<Int>? = null,
        @SerialName("tags") val tags: SerializeList<String>? = null,
    ) {
        companion object Companion {
            val Empty = SubjectSearchFilter()
        }
    }

    companion object Companion {
        val Empty = SubjectSearchBody(keyword = "")
    }
}