@file:OptIn(ExperimentalSerializationApi::class)

package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.decodeFromJsonElement

/**
 * 条目收藏状态的统计数量。
 *
 * @param wish 想看数量
 * @param collect 已完成数量
 * @param doing 进行中数量
 * @param onHold 搁置数量
 * @param dropped 抛弃数量
 * @param additionalCounts 其他服务端返回的收藏状态及数量
 */
@Immutable
@Serializable(with = ComposeCollectionInfoSerializer::class)
data class ComposeCollectionInfo(
    @SerialName("wish") val wish: Int = 0,
    @SerialName("collect") val collect: Int = 0,
    @SerialName("doing") val doing: Int = 0,
    @SerialName("on_hold") val onHold: Int = 0,
    @SerialName("dropped") val dropped: Int = 0,
    val additionalCounts: Map<String, Int> = emptyMap(),
) {
    /**
     * 五种已知收藏状态的数量之和。
     */
    val total: Int
        get() = wish + collect + doing + onHold + dropped

    companion object {
        val Empty = ComposeCollectionInfo()
    }
}

/**
 * 兼容数字键和旧版名称键，并保留未识别的收藏状态。
 */
object ComposeCollectionInfoSerializer : KSerializer<ComposeCollectionInfo> {
    override val descriptor: SerialDescriptor = CollectionInfoFields.serializer().descriptor

    override fun serialize(encoder: Encoder, value: ComposeCollectionInfo) {
        if (encoder !is JsonEncoder) {
            encoder.encodeSerializableValue(CollectionInfoFields.serializer(), CollectionInfoFields.from(value))
            return
        }
        val known = listOf(
            "wish" to value.wish,
            "collect" to value.collect,
            "doing" to value.doing,
            "on_hold" to value.onHold,
            "dropped" to value.dropped,
        )
        encoder.encodeJsonElement(buildJsonObject {
            value.additionalCounts.forEach { (key, count) ->
                if (key !in knownKeys) put(key, JsonPrimitive(count))
            }
            known.forEach { (key, count) ->
                if (encoder.json.configuration.encodeDefaults || count != 0) put(key, JsonPrimitive(count))
            }
        })
    }

    override fun deserialize(decoder: Decoder): ComposeCollectionInfo {
        if (decoder !is JsonDecoder) {
            return decoder.decodeSerializableValue(CollectionInfoFields.serializer()).toModel()
        }
        val fields = decoder.decodeJsonElement() as JsonObject
        fun count(vararg keys: String): Int {
            val element = keys.firstNotNullOfOrNull { fields[it] } ?: return 0
            if (element is JsonNull && decoder.json.configuration.coerceInputValues) return 0
            return decoder.json.decodeFromJsonElement(element)
        }
        return ComposeCollectionInfo(
            wish = count("wish", "1"),
            collect = count("collect", "2"),
            doing = count("doing", "3"),
            onHold = count("on_hold", "4"),
            dropped = count("dropped", "5"),
            additionalCounts = fields.filterKeys { it !in knownKeys }
                .mapValues { (_, element) -> decoder.json.decodeFromJsonElement<Int>(element) },
        )
    }

    private val knownKeys = setOf("wish", "collect", "doing", "on_hold", "dropped", "1", "2", "3", "4", "5")
}

/**
 * 收藏统计的非 JSON 序列化字段。
 *
 * @param wish 想看数量
 * @param collect 已完成数量
 * @param doing 进行中数量
 * @param onHold 搁置数量
 * @param dropped 抛弃数量
 * @param additionalCounts 其他收藏状态及数量
 */
@Immutable
@Serializable
private data class CollectionInfoFields(
    @SerialName("wish") val wish: Int = 0,
    @SerialName("collect") val collect: Int = 0,
    @SerialName("doing") val doing: Int = 0,
    @SerialName("on_hold") val onHold: Int = 0,
    @SerialName("dropped") val dropped: Int = 0,
    @SerialName("additionalCounts") val additionalCounts: Map<String, Int> = emptyMap(),
) {
    fun toModel(): ComposeCollectionInfo = ComposeCollectionInfo(
        wish = wish,
        collect = collect,
        doing = doing,
        onHold = onHold,
        dropped = dropped,
        additionalCounts = additionalCounts,
    )

    companion object {
        val Empty = CollectionInfoFields()

        fun from(value: ComposeCollectionInfo): CollectionInfoFields = CollectionInfoFields(
            wish = value.wish,
            collect = value.collect,
            doing = value.doing,
            onHold = value.onHold,
            dropped = value.dropped,
            additionalCounts = value.additionalCounts,
        )
    }
}
