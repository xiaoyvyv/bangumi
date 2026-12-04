package com.xiaoyv.bangumi.shared.data.model.response.bgm.user

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.utils.serialization.SerializeList
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeCollectionInfo
import kotlinx.collections.immutable.persistentListOf
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement

@Immutable
@Serializable
data class ComposeUserStats(
    @SerialName("blog") val blog: Int = 0,
    @SerialName("friend") val friend: Int = 0,
    @SerialName("group") val group: Int = 0,
    @SerialName("index") val index: Index = Index.Empty,
    @SerialName("mono") val mono: Mono = Mono.Empty,
    @SerialName("subject") val subject: Subject = Subject.Empty,
    @SerialName("rating") val rating: Rating = Rating.Empty,
) {
    @Immutable
    @Serializable
    data class Index(
        @SerialName("collect") val collect: Int = 0,
        @SerialName("create") val create: Int = 0,
    ) {
        companion object {
            val Empty = Index()
        }
    }

    @Immutable
    @Serializable
    data class Mono(
        @SerialName("character") val character: Int = 0,
        @SerialName("person") val person: Int = 0,
    ) {
        companion object {
            val Empty = Mono()
        }
    }

    /**
     * 用户按条目类型分组的收藏统计。
     *
     * @param book 书籍统计
     * @param anime 动画统计
     * @param music 音乐统计
     * @param game 游戏统计
     * @param real 三次元统计
     * @param additionalCategories 其他服务端返回的条目类型及统计
     */
    @Immutable
    @Serializable(with = ComposeUserSubjectStatsSerializer::class)
    data class Subject(
        @SerialName("1") val book: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
        @SerialName("2") val anime: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
        @SerialName("3") val music: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
        @SerialName("4") val game: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
        @SerialName("6") val real: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
        val additionalCategories: Map<String, ComposeCollectionInfo> = emptyMap(),
    ) {
        val all: ComposeCollectionInfo
            get() {
                val categories = listOf(book, anime, music, game, real)
                val otherCounts = mutableMapOf<String, Int>()
                categories.forEach { category ->
                    category.additionalCounts.forEach { (key, count) ->
                        otherCounts[key] = (otherCounts[key] ?: 0) + count
                    }
                }
                return ComposeCollectionInfo(
                    wish = categories.sumOf { it.wish },
                    collect = categories.sumOf { it.collect },
                    doing = categories.sumOf { it.doing },
                    onHold = categories.sumOf { it.onHold },
                    dropped = categories.sumOf { it.dropped },
                    additionalCounts = otherCounts,
                )
            }

        val done: Int
            get() = book.collect + anime.collect + music.collect + game.collect + real.collect

        companion object {
            val Empty = Subject()
        }
    }

    companion object {
        val Empty = ComposeUserStats()
    }

    @Immutable
    @Serializable
    data class Rating(
        @SerialName("all") val all: RatingInfo = RatingInfo.Empty,
        @SerialName("book") val book: RatingInfo = RatingInfo.Empty,
        @SerialName("anime") val anime: RatingInfo = RatingInfo.Empty,
        @SerialName("game") val game: RatingInfo = RatingInfo.Empty,
        @SerialName("music") val music: RatingInfo = RatingInfo.Empty,
        @SerialName("real") val real: RatingInfo = RatingInfo.Empty,
    ) {
        companion object {
            val Empty = Rating()
        }
    }

    @Immutable
    @Serializable
    data class RatingInfo(
        @SerialName("averageScore") val averageScore: Float = 0f,
        @SerialName("standardDeviation") val standardDeviation: Float = 0f,
        @SerialName("ratingCount") val ratingCount: Int = 0,
        @SerialName("infos") val infos: SerializeList<RatingItem> = persistentListOf(),
    ) {
        companion object {
            val Empty = RatingInfo()
        }
    }

    @Immutable
    @Serializable
    data class RatingItem(
        @SerialName("label") val label: Int = 1,
        @SerialName("count") val count: Int = 0,
        @SerialName("percent") val percent: Float = 0f,
    )
}

/**
 * 序列化用户条目收藏统计，保留服务端返回的其他条目类型。
 */
object ComposeUserSubjectStatsSerializer : KSerializer<ComposeUserStats.Subject> {
    override val descriptor: SerialDescriptor = UserSubjectStatsFields.serializer().descriptor

    override fun serialize(encoder: Encoder, value: ComposeUserStats.Subject) {
        if (encoder !is JsonEncoder) {
            encoder.encodeSerializableValue(UserSubjectStatsFields.serializer(), UserSubjectStatsFields.from(value))
            return
        }
        val known = mapOf(
            "1" to value.book,
            "2" to value.anime,
            "3" to value.music,
            "4" to value.game,
            "6" to value.real,
        )
        encoder.encodeJsonElement(buildJsonObject {
            value.additionalCategories.forEach { (key, stats) ->
                if (key !in known) put(key, encoder.json.encodeToJsonElement(stats))
            }
            known.forEach { (key, stats) ->
                if (encoder.json.configuration.encodeDefaults || stats != ComposeCollectionInfo.Empty) {
                    put(key, encoder.json.encodeToJsonElement(stats))
                }
            }
        })
    }

    override fun deserialize(decoder: Decoder): ComposeUserStats.Subject {
        if (decoder !is JsonDecoder) {
            return decoder.decodeSerializableValue(UserSubjectStatsFields.serializer()).toModel()
        }
        val fields = decoder.decodeJsonElement() as JsonObject
        val known = setOf("1", "2", "3", "4", "6")
        fun category(key: String): ComposeCollectionInfo = fields[key]?.let {
            decoder.json.decodeFromJsonElement<ComposeCollectionInfo>(it)
        } ?: ComposeCollectionInfo.Empty
        return ComposeUserStats.Subject(
            book = category("1"),
            anime = category("2"),
            music = category("3"),
            game = category("4"),
            real = category("6"),
            additionalCategories = fields.filterKeys { it !in known }
                .mapValues { (_, stats) -> decoder.json.decodeFromJsonElement<ComposeCollectionInfo>(stats) },
        )
    }
}

/**
 * 用户条目收藏统计的非 JSON 序列化字段。
 *
 * @param book 书籍统计
 * @param anime 动画统计
 * @param music 音乐统计
 * @param game 游戏统计
 * @param real 三次元统计
 * @param legacyAll 兼容旧缓存的汇总统计
 * @param additionalCategories 其他条目类型及统计
 */
@Immutable
@Serializable
private data class UserSubjectStatsFields(
    @SerialName("1") val book: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
    @SerialName("2") val anime: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
    @SerialName("3") val music: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
    @SerialName("4") val game: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
    @SerialName("6") val real: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
    @SerialName("all") val legacyAll: ComposeCollectionInfo = ComposeCollectionInfo.Empty,
    @SerialName("additionalCategories") val additionalCategories: Map<String, ComposeCollectionInfo> = emptyMap(),
) {
    fun toModel(): ComposeUserStats.Subject = ComposeUserStats.Subject(
        book = book,
        anime = anime,
        music = music,
        game = game,
        real = real,
        additionalCategories = additionalCategories,
    )

    companion object {
        val Empty = UserSubjectStatsFields()

        fun from(value: ComposeUserStats.Subject): UserSubjectStatsFields = UserSubjectStatsFields(
            book = value.book,
            anime = value.anime,
            music = value.music,
            game = value.game,
            real = value.real,
            legacyAll = value.all,
            additionalCategories = value.additionalCategories,
        )
    }
}
