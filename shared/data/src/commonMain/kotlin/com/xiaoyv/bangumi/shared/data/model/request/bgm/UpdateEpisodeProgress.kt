package com.xiaoyv.bangumi.shared.data.model.request.bgm

import com.xiaoyv.bangumi.shared.core.types.CollectionEpisodeType
import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 更新章节收藏进度的请求。
 *
 * @param batch 是否批量更新；批量更新时 type 无效
 * @param type 章节收藏状态
 */
@Immutable
@Serializable
data class UpdateEpisodeProgress(
    /**
     * 是否批量更新(看到当前章节), 批量更新时 type 无效
     */
    @SerialName(value = "batch") val batch: Boolean? = null,
    @SerialName(value = "type") @field:CollectionEpisodeType val type: Int? = null,
)

