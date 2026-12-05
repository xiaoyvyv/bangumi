package com.xiaoyv.bangumi.shared.data.model.response.bgm.timeline

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import com.xiaoyv.bangumi.shared.core.types.TimelineSubjectAction
import com.xiaoyv.bangumi.shared.core.utils.addUrl
import com.xiaoyv.bangumi.shared.core.utils.forEachWithSeparator
import com.xiaoyv.bangumi.shared.core.utils.serialization.SerializeList
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import com.xiaoyv.bangumi.shared.ui.components.MaterialTheme
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder

/**
 * 时间线中的条目收藏信息。
 *
 * @param subject 收藏的条目
 * @param comment 评价
 * @param rate 评分
 * @param collectID 收藏 ID
 */
@Immutable
@Serializable(with = ComposeTimelineSubjectSerializer::class)
data class ComposeTimelineSubject(
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("comment") val comment: String = "",
    @SerialName("rate") val rate: Double = 0.0,
    @SerialName("collectID") val collectID: Long = 0,
) {
    companion object {
        val Empty = ComposeTimelineSubject()
    }
}

/**
 * 兼容旧缓存中的整数评分，同时支持 API 返回的小数评分。
 */
object ComposeTimelineSubjectSerializer : KSerializer<ComposeTimelineSubject> {
    override val descriptor: SerialDescriptor = TimelineSubjectBinaryFields.serializer().descriptor

    override fun serialize(encoder: Encoder, value: ComposeTimelineSubject) {
        if (encoder is JsonEncoder) {
            encoder.encodeSerializableValue(
                TimelineSubjectJsonFields.serializer(),
                TimelineSubjectJsonFields(value.subject, value.comment, value.rate, value.collectID),
            )
        } else {
            encoder.encodeSerializableValue(
                TimelineSubjectBinaryFields.serializer(),
                TimelineSubjectBinaryFields(
                    subject = value.subject,
                    comment = value.comment,
                    rate = value.rate.toInt(),
                    collectID = value.collectID,
                    preciseRate = value.rate,
                ),
            )
        }
    }

    override fun deserialize(decoder: Decoder): ComposeTimelineSubject {
        if (decoder is JsonDecoder) {
            val fields = decoder.decodeSerializableValue(TimelineSubjectJsonFields.serializer())
            return ComposeTimelineSubject(fields.subject, fields.comment, fields.rate, fields.collectID)
        }
        val fields = decoder.decodeSerializableValue(TimelineSubjectBinaryFields.serializer())
        return ComposeTimelineSubject(
            subject = fields.subject,
            comment = fields.comment,
            rate = fields.preciseRate.takeUnless { it.isNaN() } ?: fields.rate.toDouble(),
            collectID = fields.collectID,
        )
    }
}

/**
 * 时间线条目的 JSON 字段。
 *
 * @param subject 收藏的条目
 * @param comment 评价
 * @param rate 评分
 * @param collectID 收藏 ID
 */
@Immutable
@Serializable
private data class TimelineSubjectJsonFields(
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("comment") val comment: String = "",
    @SerialName("rate") val rate: Double = 0.0,
    @SerialName("collectID") val collectID: Long = 0,
) {
    companion object {
        val Empty = TimelineSubjectJsonFields()
    }
}

/**
 * 时间线条目的二进制缓存字段。
 *
 * @param subject 收藏的条目
 * @param comment 评价
 * @param rate 兼容旧缓存的整数评分
 * @param collectID 收藏 ID
 * @param preciseRate 完整评分
 */
@Immutable
@Serializable
private data class TimelineSubjectBinaryFields(
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("comment") val comment: String = "",
    @SerialName("rate") val rate: Int = 0,
    @SerialName("collectID") val collectID: Long = 0,
    @SerialName("preciseRate") val preciseRate: Double = Double.NaN,
) {
    companion object {
        val Empty = TimelineSubjectBinaryFields()
    }
}

@Composable
fun SerializeList<ComposeTimelineSubject>.rememberTimelineTitle(
    @TimelineSubjectAction action: Int,
    batch: Boolean,
    highlightColor: Color = MaterialTheme.colorScheme.primary,
    onSubjectClickListener: (ComposeSubject) -> Unit = {},
): AnnotatedString = remember(this, action, batch, highlightColor, onSubjectClickListener) {
    buildAnnotatedString {
        if (batch) {
            forEachWithSeparator(
                onStart = {
                    when (action) {
                        TimelineSubjectAction.WISH_READ -> append("想读")
                        TimelineSubjectAction.WISH_WATCH -> append("想看")
                        TimelineSubjectAction.WISH_LISTEN -> append("想听")
                        TimelineSubjectAction.WISH_PLAY -> append("想玩")
                        TimelineSubjectAction.DONE_READ -> append("读过")
                        TimelineSubjectAction.DONE_WATCH -> append("看过")
                        TimelineSubjectAction.DONE_LISTEN -> append("听过")
                        TimelineSubjectAction.DONE_PLAY -> append("玩过")
                        TimelineSubjectAction.DOING_READ -> append("在读")
                        TimelineSubjectAction.DOING_WATCH -> append("在看")
                        TimelineSubjectAction.DOING_LISTEN -> append("在听")
                        TimelineSubjectAction.DOING_PLAY -> append("在玩")
                        TimelineSubjectAction.ON_HOLD -> append("搁置了")
                        TimelineSubjectAction.DROPPED -> append("抛弃了")
                        else -> append("收藏了")
                    }
                    append(" ")
                },
                onItem = { subject ->
                    addUrl(
                        text = subject.subject.displayName,
                        style = SpanStyle(
                            color = highlightColor,
                            textDecoration = TextDecoration.Underline
                        ),
                        listener = { onSubjectClickListener(subject.subject) }
                    )
                },
                onSeparator = { append("、") },
                onEnd = {
                    append(" 等$size")

                    when (action) {
                        TimelineSubjectAction.WISH_READ -> append("本书")
                        TimelineSubjectAction.DONE_READ -> append("本书")
                        TimelineSubjectAction.DOING_READ -> append("本书")

                        TimelineSubjectAction.WISH_LISTEN -> append("张音乐")
                        TimelineSubjectAction.DONE_LISTEN -> append("张音乐")
                        TimelineSubjectAction.DOING_LISTEN -> append("张音乐")

                        TimelineSubjectAction.WISH_WATCH -> append("部番组")
                        TimelineSubjectAction.DOING_WATCH -> append("部番组")
                        TimelineSubjectAction.DONE_WATCH -> append("部番组")

                        TimelineSubjectAction.WISH_PLAY -> append("部游戏")
                        TimelineSubjectAction.DOING_PLAY -> append("部游戏")
                        TimelineSubjectAction.DONE_PLAY -> append("部游戏")

                        else -> append("个条目")
                    }
                }
            )
        } else {
            forEachWithSeparator(
                onStart = {
                    when (action) {
                        TimelineSubjectAction.WISH_READ -> append("想读")
                        TimelineSubjectAction.WISH_WATCH -> append("想看")
                        TimelineSubjectAction.WISH_LISTEN -> append("想听")
                        TimelineSubjectAction.WISH_PLAY -> append("想玩")
                        TimelineSubjectAction.DONE_READ -> append("读过")
                        TimelineSubjectAction.DONE_WATCH -> append("看过")
                        TimelineSubjectAction.DONE_LISTEN -> append("听过")
                        TimelineSubjectAction.DONE_PLAY -> append("玩过")
                        TimelineSubjectAction.DOING_READ -> append("在读")
                        TimelineSubjectAction.DOING_WATCH -> append("在看")
                        TimelineSubjectAction.DOING_LISTEN -> append("在听")
                        TimelineSubjectAction.DOING_PLAY -> append("在玩")
                        TimelineSubjectAction.ON_HOLD -> append("搁置了")
                        TimelineSubjectAction.DROPPED -> append("抛弃了")
                        else -> append("收藏了")
                    }
                    append(" ")
                },
                onItem = { subject ->
                    addUrl(
                        text = subject.subject.displayName,
                        style = SpanStyle(
                            color = highlightColor,
                            textDecoration = TextDecoration.Underline
                        ),
                        listener = { onSubjectClickListener(subject.subject) }
                    )
                },
                onSeparator = { append("、") }
            )
        }
    }
}