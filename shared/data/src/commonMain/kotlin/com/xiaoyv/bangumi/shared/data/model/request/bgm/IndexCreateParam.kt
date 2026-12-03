package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.IndexCatType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

/**
 * 向目录添加关联内容的请求。
 *
 * @param cat 关联内容的类型
 * @param sid 关联内容的 ID
 * @param order 排序
 * @param comment 说明
 * @param award 奖项说明
 * @param displayName 本地显示名称，不参与请求序列化
 */
@Serializable
@Immutable
data class IndexCreateParam(
    @SerialName(value = "cat") @IndexCatType val cat: Int,
    @SerialName(value = "sid") val sid: Long,
    @SerialName(value = "order") val order: Int? = null,
    @SerialName(value = "comment") val comment: String? = null,
    @SerialName(value = "award") val award: String? = null,

    /**
     * Local fields
     */
    @Transient val displayName: String = "",
) {
    val uniqueKey = "$cat-$sid"
}