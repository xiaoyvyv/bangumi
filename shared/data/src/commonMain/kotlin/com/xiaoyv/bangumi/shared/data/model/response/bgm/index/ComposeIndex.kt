package com.xiaoyv.bangumi.shared.data.model.response.bgm.index

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import com.xiaoyv.bangumi.shared.core.types.IndexType
import com.xiaoyv.bangumi.shared.core.utils.addUrl
import com.xiaoyv.bangumi.shared.core.utils.serialization.SerializeDateLong
import com.xiaoyv.bangumi.shared.data.constant.WebConstant
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import com.xiaoyv.bangumi.shared.ui.components.MaterialTheme
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Immutable
@Serializable
data class ComposeIndex(
    @SerialName("award") val award: Int = 0,
    @SerialName("collects") val collects: Int = 0,
    @SerialName("createdAt") val createdAt: SerializeDateLong = 0,
    @SerialName("updatedAt") val updatedAt: SerializeDateLong = 0,
    @SerialName("collectedAt") val collectedAt: SerializeDateLong = 0,
    @SerialName("desc") val desc: String = "",
    @SerialName("id") val id: Long = 0,
    @SerialName("private") val `private`: Boolean = false,
    @SerialName("replies") val replies: Int = 0,
    @SerialName("stats") val stats: ComposeIndexStats = ComposeIndexStats.Empty,
    @SerialName("title") val title: String = "",
    @SerialName("total") val total: Int = 0,
    @SerialName("type") @IndexType val type: Int = IndexType.USER,
    @SerialName("uid") val uid: Long = 0,
    @SerialName("user") val creator: ComposeUser = ComposeUser.Empty,
) {
    val isBookmarked get() = collectedAt > 0

    val shareUrl: String get() = WebConstant.URL_BASE_WEB + "index/" + id

    @Composable
    fun rememberTimelineTitle(
        highlightColor: Color = MaterialTheme.colorScheme.primary,
        descStyle: SpanStyle = SpanStyle(
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = MaterialTheme.typography.bodySmall.fontSize,
        ),
        onIndexClickListener: (ComposeIndex) -> Unit = {},
    ): AnnotatedString = remember(this, highlightColor, onIndexClickListener) {
        buildAnnotatedString {
            append("收藏了目录 ")
            addUrl(
                text = title,
                style = SpanStyle(
                    color = highlightColor,
                    textDecoration = TextDecoration.Underline
                ),
                listener = { onIndexClickListener(this@ComposeIndex) }
            )

            if (desc.isNotEmpty()) {
                appendLine()
                withStyle(descStyle) {
                    append(desc)
                }
            }
        }
    }

    companion object {
        val Empty = ComposeIndex()
    }
}

