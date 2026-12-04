package com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.EpisodeType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.core.types.WikiSubjectRevisionKey
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonPrimitive

/**
 * 条目编辑时用于校验的旧版本字段。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param platform 平台 ID
 * @param summary 简介
 * @param metaTags 元标签
 * @param explicitNullFields 需要明确以 JSON null 校验的字段，取值见 [WikiSubjectRevisionKey]；
 *   当同一字段同时提供非空值时，优先使用非空值
 */
@Immutable
@Serializable(with = WikiSubjectExpectedRevisionSerializer::class)
data class WikiSubjectExpectedRevision(
    @SerialName("name") val name: String? = null,
    @SerialName("infobox") val infobox: String? = null,
    @SerialName("platform") val platform: Int? = null,
    @SerialName("summary") val summary: String? = null,
    @SerialName("metaTags") val metaTags: List<String>? = null,
    val explicitNullFields: Set<String> = emptySet(),
) {
    companion object {
        val Empty = WikiSubjectExpectedRevision()
    }
}

/**
 * 序列化条目的旧版本条件，区分省略字段和显式 null。
 */
object WikiSubjectExpectedRevisionSerializer : KSerializer<WikiSubjectExpectedRevision> {
    override val descriptor: SerialDescriptor = JsonObject.serializer().descriptor

    override fun serialize(encoder: Encoder, value: WikiSubjectExpectedRevision) {
        val jsonEncoder = encoder as? JsonEncoder ?: error("条目旧版本条件仅支持 JSON")
        val json = buildJsonObject {
            fun putNullable(key: String, field: kotlinx.serialization.json.JsonElement?) {
                if (field != null) {
                    put(key, field)
                } else if (key in value.explicitNullFields) {
                    put(key, JsonNull)
                }
            }
            putNullable(WikiSubjectRevisionKey.NAME, value.name?.let(::JsonPrimitive))
            putNullable(WikiSubjectRevisionKey.INFOBOX, value.infobox?.let(::JsonPrimitive))
            putNullable(WikiSubjectRevisionKey.PLATFORM, value.platform?.let(::JsonPrimitive))
            putNullable(WikiSubjectRevisionKey.SUMMARY, value.summary?.let(::JsonPrimitive))
            putNullable(WikiSubjectRevisionKey.META_TAGS, value.metaTags?.let { tags ->
                JsonArray(tags.map(::JsonPrimitive))
            })
        }
        jsonEncoder.encodeJsonElement(json)
    }

    override fun deserialize(decoder: Decoder): WikiSubjectExpectedRevision {
        val jsonDecoder = decoder as? JsonDecoder ?: error("条目旧版本条件仅支持 JSON")
        val json = jsonDecoder.decodeJsonElement() as JsonObject
        val allowedKeys = setOf(
            WikiSubjectRevisionKey.NAME,
            WikiSubjectRevisionKey.INFOBOX,
            WikiSubjectRevisionKey.PLATFORM,
            WikiSubjectRevisionKey.SUMMARY,
            WikiSubjectRevisionKey.META_TAGS,
        )
        return WikiSubjectExpectedRevision(
            name = json[WikiSubjectRevisionKey.NAME]?.jsonPrimitive?.contentOrNull,
            infobox = json[WikiSubjectRevisionKey.INFOBOX]?.jsonPrimitive?.contentOrNull,
            platform = json[WikiSubjectRevisionKey.PLATFORM]?.jsonPrimitive?.intOrNull,
            summary = json[WikiSubjectRevisionKey.SUMMARY]?.jsonPrimitive?.contentOrNull,
            metaTags = (json[WikiSubjectRevisionKey.META_TAGS] as? JsonArray)
                ?.map { it.jsonPrimitive.content },
            explicitNullFields = json.filter { (key, field) -> key in allowedKeys && field is JsonNull }.keys,
        )
    }
}

/**
 * 条目的完整编辑字段。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param platform 平台 ID
 * @param nsfw 是否为成人内容
 * @param metaTags 元标签
 * @param summary 简介
 * @param series 是否为系列
 * @param date 日期，格式为 YYYY-MM-DD
 */
@Immutable
@Serializable
data class WikiSubjectEdit(
    @SerialName("name") val name: String,
    @SerialName("infobox") val infobox: String,
    @SerialName("platform") val platform: Int,
    @SerialName("nsfw") val nsfw: Boolean,
    @SerialName("metaTags") val metaTags: List<String>,
    @SerialName("summary") val summary: String,
    @SerialName("series") val series: Boolean? = null,
    @SerialName("date") val date: String? = null,
) {
    companion object {
        val Empty = WikiSubjectEdit(
            name = "",
            infobox = "",
            platform = 0,
            nsfw = false,
            metaTags = emptyList(),
            summary = "",
        )
    }
}

/**
 * 条目的部分编辑字段。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param platform 平台 ID
 * @param series 是否为系列
 * @param nsfw 是否为成人内容
 * @param date 日期，格式为 YYYY-MM-DD
 * @param metaTags 元标签
 * @param summary 简介
 */
@Immutable
@Serializable
data class WikiSubjectPatch(
    @SerialName("name") val name: String? = null,
    @SerialName("infobox") val infobox: String? = null,
    @SerialName("platform") val platform: Int? = null,
    @SerialName("series") val series: Boolean? = null,
    @SerialName("nsfw") val nsfw: Boolean? = null,
    @SerialName("date") val date: String? = null,
    @SerialName("metaTags") val metaTags: List<String>? = null,
    @SerialName("summary") val summary: String? = null,
) {
    companion object {
        val Empty = WikiSubjectPatch()
    }
}

/**
 * 完整更新条目的请求。
 *
 * @param commitMessage 编辑说明
 * @param subject 完整条目信息
 * @param expectedRevision 预期的旧版本字段
 */
@Immutable
@Serializable
data class PutSubjectWikiParam(
    @SerialName("commitMessage") val commitMessage: String,
    @SerialName("subject") val subject: WikiSubjectEdit,
    @SerialName("expectedRevision") val expectedRevision: WikiSubjectExpectedRevision? = null,
) {
    companion object {
        val Empty = PutSubjectWikiParam(
            commitMessage = "",
            subject = WikiSubjectEdit.Empty,
        )
    }
}

/**
 * 部分更新条目的请求。
 *
 * @param commitMessage 编辑说明
 * @param subject 需要更新的条目字段
 * @param expectedRevision 预期的旧版本字段
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class PatchSubjectWikiParam(
    @SerialName("commitMessage") val commitMessage: String,
    @SerialName("subject") val subject: WikiSubjectPatch,
    @SerialName("expectedRevision") val expectedRevision: WikiSubjectExpectedRevision? = null,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = PatchSubjectWikiParam(
            commitMessage = "",
            subject = WikiSubjectPatch.Empty,
        )
    }
}

/**
 * 创建条目的请求。
 *
 * @param name 名称
 * @param type 条目类型
 * @param platform 平台 ID
 * @param infobox 信息框源文本
 * @param nsfw 是否为成人内容
 * @param metaTags 元标签
 * @param summary 简介
 * @param series 是否为系列
 * @param date 日期，格式为 YYYY-MM-DD
 */
@Immutable
@Serializable
data class CreateSubjectWikiParam(
    @SerialName("name") val name: String,
    @SerialName("type") @SubjectType val type: Int,
    @SerialName("platform") val platform: Int,
    @SerialName("infobox") val infobox: String,
    @SerialName("nsfw") val nsfw: Boolean,
    @SerialName("metaTags") val metaTags: List<String>,
    @SerialName("summary") val summary: String,
    @SerialName("series") val series: Boolean? = null,
    @SerialName("date") val date: String? = null,
) {
    companion object {
        val Empty = CreateSubjectWikiParam(
            name = "",
            type = SubjectType.UNKNOWN,
            platform = 0,
            infobox = "",
            nsfw = false,
            metaTags = emptyList(),
            summary = "",
        )
    }
}

/**
 * 批量创建章节的信息。
 *
 * @param ep 章节编号
 * @param name 名称
 * @param nameCN 中文名称
 * @param type 章节类型
 * @param disc 光盘编号
 * @param duration 时长
 * @param date 日期，格式为 YYYY-MM-DD
 * @param summary 简介
 */
@Immutable
@Serializable
data class WikiEpisodeCreate(
    @SerialName("ep") val ep: Double,
    @SerialName("name") val name: String? = null,
    @SerialName("nameCN") val nameCN: String? = null,
    @SerialName("type") @EpisodeType val type: Int? = null,
    @SerialName("disc") val disc: Double? = null,
    @SerialName("duration") val duration: String? = null,
    @SerialName("date") val date: String? = null,
    @SerialName("summary") val summary: String? = null,
) {
    companion object {
        val Empty = WikiEpisodeCreate(
            ep = 0.0,
        )
    }
}

/**
 * 批量创建章节的请求。
 *
 * @param episodes 章节列表
 */
@Immutable
@Serializable
data class CreateWikiEpisodesParam(
    @SerialName("episodes") val episodes: List<WikiEpisodeCreate>,
) {
    companion object {
        val Empty = CreateWikiEpisodesParam(
            episodes = emptyList(),
        )
    }
}

/**
 * 批量更新章节的信息。
 *
 * @param id 章节 ID
 * @param ep 章节编号
 * @param name 名称
 * @param nameCN 中文名称
 * @param type 章节类型
 * @param disc 光盘编号
 * @param duration 时长
 * @param date 日期，格式为 YYYY-MM-DD
 * @param summary 简介
 */
@Immutable
@Serializable
data class WikiEpisodeBatchEdit(
    @SerialName("id") val id: Long,
    @SerialName("ep") val ep: Double? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("nameCN") val nameCN: String? = null,
    @SerialName("type") @EpisodeType val type: Int? = null,
    @SerialName("disc") val disc: Double? = null,
    @SerialName("duration") val duration: String? = null,
    @SerialName("date") val date: String? = null,
    @SerialName("summary") val summary: String? = null,
) {
    companion object {
        val Empty = WikiEpisodeBatchEdit(
            id = 0L,
        )
    }
}

/**
 * 批量更新章节的请求。
 *
 * @param commitMessage 编辑说明
 * @param episodes 需要更新的章节
 * @param expectedRevision 预期的旧版本字段
 */
@Immutable
@Serializable
data class PatchWikiEpisodesParam(
    @SerialName("commitMessage") val commitMessage: String,
    @SerialName("episodes") val episodes: List<WikiEpisodeBatchEdit>,
    @SerialName("expectedRevision") val expectedRevision: List<WikiEpisodeExpectedRevision>? = null,
) {
    companion object {
        val Empty = PatchWikiEpisodesParam(
            commitMessage = "",
            episodes = emptyList(),
        )
    }
}
