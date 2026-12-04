package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 更新条目阅读进度的请求。
 *
 * @param epStatus 书籍条目的章节进度
 * @param volStatus 书籍条目的卷数进度
 */
@Immutable
@Serializable
data class CollectionSubjectProgressParam(

    /**
     * 书籍条目章节进度
     */
    @SerialName(value = "epStatus") val epStatus: Int? = null,

    /**
     * 书籍条目卷数进度
     */
    @SerialName(value = "volStatus") val volStatus: Int? = null,
)

