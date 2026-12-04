package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


/**
 * 条目的平台信息。
 *
 * @param alias 平台别名
 * @param enableHeader 是否启用分类标题
 * @param id 平台 ID
 * @param order 排序
 * @param type 平台类型
 * @param typeCN 平台中文名称
 * @param wikiTpl Wiki 模板
 * @param searchString 搜索用的平台字符串
 * @param sortKeys 排序键
 */
@Immutable
@Serializable
data class ComposePlatform(
    @SerialName("alias") val alias: String = "",
    @SerialName("enableHeader") val enableHeader: Boolean = false,
    @SerialName("id") val id: Long = 0,
    @SerialName("order") val order: Int = 0,
    @SerialName("type") val type: String = "",
    @SerialName("typeCN") val typeCN: String = "",
    @SerialName("wikiTpl") val wikiTpl: String = "",
    @SerialName("searchString") val searchString: String = "",
    @SerialName("sortKeys") val sortKeys: List<String> = emptyList(),
) {
    companion object {
        fun fromString(platform: String): ComposePlatform {
            return ComposePlatform(
                typeCN = platform,
                type = platform,
                alias = platform,
            )
        }

        val Empty = ComposePlatform()
    }
}