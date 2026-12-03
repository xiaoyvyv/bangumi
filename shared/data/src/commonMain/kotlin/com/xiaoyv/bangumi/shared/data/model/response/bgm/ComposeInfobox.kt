@file:OptIn(ExperimentalSerializationApi::class)

package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.utils.serialization.JsonElementSerializer
import com.xiaoyv.bangumi.shared.core.utils.withChinese
import kotlinx.collections.immutable.toImmutableList
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNames
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive

/**
 * 条目信息框中的字段。
 *
 * @param key 字段名称
 * @param value 字段原始值；兼容数组、字符串等历史格式
 */
@Immutable
@Serializable
data class ComposeInfobox(
    @SerialName("key") val key: String = "",
    @SerialName("value") @JsonNames("values", "value") @Serializable(JsonElementSerializer::class) val value: JsonElement = JsonNull,
) {
    companion object {
        val Empty = ComposeInfobox()
    }

    /**
     * 按最新 API 的信息框值结构读取字段内容。
     */
    val values: List<ComposeInfoboxValue>
        get() = when (value) {
            is JsonArray -> value.mapNotNull { entry ->
                when (entry) {
                    is JsonObject -> ComposeInfoboxValue(
                        key = (entry["k"] as? JsonPrimitive)?.contentOrNull.orEmpty(),
                        value = (entry["v"] as? JsonPrimitive)?.contentOrNull.orEmpty(),
                    )
                    is JsonPrimitive -> entry.contentOrNull?.let { ComposeInfoboxValue(value = it) }
                    else -> null
                }
            }
            is JsonPrimitive -> value.contentOrNull?.let { listOf(ComposeInfoboxValue(value = it)) }.orEmpty()
            else -> emptyList()
        }

    val displayInfo: String
        get() = "$key：$displayValue"

    private val displayValue: String
        get() = when (value) {
            is JsonPrimitive -> value.contentOrNull.orEmpty()
            is JsonArray -> value.joinToString("、") {
                when (it) {
                    is JsonPrimitive -> it.contentOrNull.orEmpty()
                    is JsonArray -> it.joinToString("、") { sub -> sub.toString() }
                    is JsonObject -> it["v"]?.jsonPrimitive?.contentOrNull.orEmpty()
                }
            }

            else -> value.toString()
        }
}

/**
 * 信息框字段中的单个值。
 *
 * @param key 子字段名称
 * @param value 子字段内容
 */
@Immutable
@Serializable
data class ComposeInfoboxValue(
    @SerialName("k") val key: String = "",
    @SerialName("v") val value: String = "",
) {
    companion object {
        val Empty = ComposeInfoboxValue()
    }
}

/**
 * 获取全部名称
 */
fun List<ComposeInfobox>.chineseNames(nameCn: String): List<String> {
    val names = arrayListOf<String>()
    val nameInfo = find { it.key == "别名" }?.value
    if (nameInfo !is JsonArray) {
        val string = nameInfo?.jsonPrimitive?.contentOrNull.orEmpty()
        if (string.isNotBlank()) names.add(string)
    } else {
        names.addAll(nameInfo.mapNotNull { (it as? JsonObject)?.getValue("v")?.jsonPrimitive?.contentOrNull })
    }

    val aliasName = names
        .filter { it.isNotBlank() }
        .distinct()
        .withChinese()
        .toMutableList()
    if (nameCn.isNotBlank()) aliasName.add(nameCn)
    return aliasName.toImmutableList()
}
