package com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 创建角色的结果。
 *
 * @param characterID 角色 ID
 */
@Immutable
@Serializable
data class ComposeWikiCharacterId(
    @SerialName("characterID") val characterID: Long = 0,
) {
    companion object {
        val Empty = ComposeWikiCharacterId()
    }
}

/**
 * 创建人物的结果。
 *
 * @param personID 人物 ID
 */
@Immutable
@Serializable
data class ComposeWikiPersonId(
    @SerialName("personID") val personID: Long = 0,
) {
    companion object {
        val Empty = ComposeWikiPersonId()
    }
}

/**
 * 上传肖像的结果。
 *
 * @param img 图片文件名
 */
@Immutable
@Serializable
data class ComposeWikiPortrait(
    @SerialName("img") val img: String = "",
) {
    companion object {
        val Empty = ComposeWikiPortrait()
    }
}

/**
 * 创建条目的结果。
 *
 * @param subjectID 新条目 ID
 */
@Immutable
@Serializable
data class ComposeWikiSubjectId(
    @SerialName("subjectID") val subjectID: Double = 0.0,
) {
    companion object {
        val Empty = ComposeWikiSubjectId()
    }
}

/**
 * 批量创建章节的结果。
 *
 * @param episodeIDs 新章节 ID 列表
 */
@Immutable
@Serializable
data class ComposeWikiEpisodeIds(
    @SerialName("episodeIDs") val episodeIDs: List<Long> = emptyList(),
) {
    companion object {
        val Empty = ComposeWikiEpisodeIds()
    }
}
