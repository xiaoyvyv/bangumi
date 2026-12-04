package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.CharacterCastType
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder

/**
 * 角色出演中的人物信息。
 *
 * @param person 出演人物
 * @param relation 出演关系类型
 * @param summary 说明
 */
@Immutable
@Serializable(with = ComposeMonoCastSerializer::class)
data class ComposeMonoCast(
    @SerialName("person") val person: ComposeMono = ComposeMono.Empty,
    @SerialName("relation") @CharacterCastType val relation: Int = CharacterCastType.CV,
    @SerialName("summary") val summary: String = "",
) {
    companion object {
        val Empty = ComposeMonoCast()
    }
}

/**
 * 兼容旧缓存中的字符串关系类型和 API 中的数字关系类型。
 */
object ComposeMonoCastSerializer : KSerializer<ComposeMonoCast> {
    override val descriptor: SerialDescriptor = MonoCastBinaryFields.serializer().descriptor

    override fun serialize(encoder: Encoder, value: ComposeMonoCast) {
        if (encoder is JsonEncoder) {
            encoder.encodeSerializableValue(
                MonoCastJsonFields.serializer(),
                MonoCastJsonFields(value.person, value.relation, value.summary),
            )
        } else {
            encoder.encodeSerializableValue(
                MonoCastBinaryFields.serializer(),
                MonoCastBinaryFields(value.person, value.relation.toString(), value.summary),
            )
        }
    }

    override fun deserialize(decoder: Decoder): ComposeMonoCast {
        if (decoder is JsonDecoder) {
            val fields = decoder.decodeSerializableValue(MonoCastJsonFields.serializer())
            return ComposeMonoCast(fields.person, fields.relation, fields.summary)
        }
        val fields = decoder.decodeSerializableValue(MonoCastBinaryFields.serializer())
        return ComposeMonoCast(
            person = fields.person,
            relation = fields.relation.toIntOrNull() ?: CharacterCastType.CV,
            summary = fields.summary,
        )
    }
}

/**
 * 出演信息的 JSON 字段。
 *
 * @param person 出演人物
 * @param relation 出演关系类型
 * @param summary 说明
 */
@Immutable
@Serializable
private data class MonoCastJsonFields(
    @SerialName("person") val person: ComposeMono = ComposeMono.Empty,
    @SerialName("relation") @CharacterCastType val relation: Int = CharacterCastType.CV,
    @SerialName("summary") val summary: String = "",
) {
    companion object {
        val Empty = MonoCastJsonFields()
    }
}

/**
 * 出演信息的二进制缓存字段。
 *
 * @param person 出演人物
 * @param relation 兼容旧缓存的字符串关系类型
 * @param summary 说明
 */
@Immutable
@Serializable
private data class MonoCastBinaryFields(
    @SerialName("person") val person: ComposeMono = ComposeMono.Empty,
    @SerialName("relation") val relation: String = "",
    @SerialName("summary") val summary: String = "",
) {
    companion object {
        val Empty = MonoCastBinaryFields()
    }
}
