package com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.EpisodeType
import com.xiaoyv.bangumi.shared.core.types.PersonType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Wiki 条目平台。
 *
 * @param id 平台 ID
 * @param text 平台名称
 * @param wikiTpl Wiki 模板
 */
@Immutable
@Serializable
data class ComposeWikiPlatform(
    @SerialName("id") val id: Long = 0,
    @SerialName("text") val text: String = "",
    @SerialName("wiki_tpl") val wikiTpl: String = "",
) {
    companion object {
        val Empty = ComposeWikiPlatform()
    }
}

/**
 * 人物职业标记。
 *
 * @param producer 制作人
 * @param mangaka 漫画家
 * @param artist 艺术家
 * @param seiyu 声优
 * @param writer 作家
 * @param illustrator 插画师
 * @param actor 演员
 */
@Immutable
@Serializable
data class ComposeWikiProfession(
    @SerialName("producer") val producer: Boolean = false,
    @SerialName("mangaka") val mangaka: Boolean = false,
    @SerialName("artist") val artist: Boolean = false,
    @SerialName("seiyu") val seiyu: Boolean = false,
    @SerialName("writer") val writer: Boolean = false,
    @SerialName("illustrator") val illustrator: Boolean = false,
    @SerialName("actor") val actor: Boolean = false,
) {
    companion object {
        val Empty = ComposeWikiProfession()
    }
}

/**
 * Wiki 修订附加信息。
 *
 * @param img 图片文件名
 */
@Immutable
@Serializable
data class ComposeWikiRevisionExtra(
    @SerialName("img") val img: String = "",
) {
    companion object {
        val Empty = ComposeWikiRevisionExtra()
    }
}

/**
 * 条目的 Wiki 信息。
 *
 * @param id 条目 ID
 * @param name 名称
 * @param typeID 条目类型
 * @param infobox 信息框源文本
 * @param locked 是否锁定
 * @param redirect 重定向条目 ID
 * @param platform 平台 ID
 * @param availablePlatform 可选平台
 * @param metaTags 元标签
 * @param summary 简介
 * @param series 是否为系列
 * @param nsfw 是否为成人内容
 */
@Immutable
@Serializable
data class ComposeSubjectWikiInfo(
    @SerialName("id") val id: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("typeID") @SubjectType val typeID: Int = SubjectType.UNKNOWN,
    @SerialName("infobox") val infobox: String = "",
    @SerialName("locked") val locked: Boolean = false,
    @SerialName("redirect") val redirect: Long = 0,
    @SerialName("platform") val platform: Int = 0,
    @SerialName("availablePlatform") val availablePlatform: List<ComposeWikiPlatform> = emptyList(),
    @SerialName("metaTags") val metaTags: List<String> = emptyList(),
    @SerialName("summary") val summary: String = "",
    @SerialName("series") val series: Boolean = false,
    @SerialName("nsfw") val nsfw: Boolean = false,
) {
    companion object {
        val Empty = ComposeSubjectWikiInfo()
    }
}

/**
 * 角色的 Wiki 信息。
 *
 * @param id 角色 ID
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param locked 是否锁定
 * @param redirect 重定向角色 ID
 */
@Immutable
@Serializable
data class ComposeCharacterWikiInfo(
    @SerialName("id") val id: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("infobox") val infobox: String = "",
    @SerialName("summary") val summary: String = "",
    @SerialName("locked") val locked: Boolean = false,
    @SerialName("redirect") val redirect: Long = 0,
) {
    companion object {
        val Empty = ComposeCharacterWikiInfo()
    }
}

/**
 * 人物的 Wiki 信息。
 *
 * @param id 人物 ID
 * @param name 名称
 * @param typeID 人物类型
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param locked 是否锁定
 * @param redirect 重定向人物 ID
 * @param profession 职业标记
 */
@Immutable
@Serializable
data class ComposePersonWikiInfo(
    @SerialName("id") val id: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("typeID") @PersonType val typeID: Int = PersonType.UNKNOWN,
    @SerialName("infobox") val infobox: String = "",
    @SerialName("summary") val summary: String = "",
    @SerialName("locked") val locked: Boolean = false,
    @SerialName("redirect") val redirect: Long = 0,
    @SerialName("profession") val profession: ComposeWikiProfession = ComposeWikiProfession.Empty,
) {
    companion object {
        val Empty = ComposePersonWikiInfo()
    }
}

/**
 * 章节的 Wiki 信息。
 *
 * @param id 章节 ID
 * @param subjectID 条目 ID
 * @param name 名称
 * @param nameCN 中文名称
 * @param type 章节类型
 * @param ep 章节编号
 * @param disc 光盘编号
 * @param duration 时长
 * @param date 日期，格式为 YYYY-MM-DD
 * @param summary 简介
 */
@Immutable
@Serializable
data class ComposeEpisodeWikiInfo(
    @SerialName("id") val id: Long = 0,
    @SerialName("subjectID") val subjectID: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("nameCN") val nameCN: String = "",
    @SerialName("type") @EpisodeType val type: Int = EpisodeType.TYPE_MAIN,
    @SerialName("ep") val ep: Double = 0.0,
    @SerialName("disc") val disc: Double = 0.0,
    @SerialName("duration") val duration: String = "",
    @SerialName("date") val date: String = "",
    @SerialName("summary") val summary: String = "",
) {
    companion object {
        val Empty = ComposeEpisodeWikiInfo()
    }
}

/**
 * 条目的 Wiki 修订内容。
 *
 * @param id 条目 ID
 * @param name 名称
 * @param infobox 信息框源文本
 * @param metaTags 元标签
 * @param summary 简介
 */
@Immutable
@Serializable
data class ComposeSubjectRevisionWikiInfo(
    @SerialName("id") val id: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("infobox") val infobox: String = "",
    @SerialName("metaTags") val metaTags: List<String> = emptyList(),
    @SerialName("summary") val summary: String = "",
) {
    companion object {
        val Empty = ComposeSubjectRevisionWikiInfo()
    }
}

/**
 * 角色的 Wiki 修订内容。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param extra 附加信息
 */
@Immutable
@Serializable
data class ComposeCharacterRevisionWikiInfo(
    @SerialName("name") val name: String = "",
    @SerialName("infobox") val infobox: String = "",
    @SerialName("summary") val summary: String = "",
    @SerialName("extra") val extra: ComposeWikiRevisionExtra = ComposeWikiRevisionExtra.Empty,
) {
    companion object {
        val Empty = ComposeCharacterRevisionWikiInfo()
    }
}

/**
 * 人物的 Wiki 修订内容。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param profession 职业标记
 * @param extra 附加信息
 */
@Immutable
@Serializable
data class ComposePersonRevisionWikiInfo(
    @SerialName("name") val name: String = "",
    @SerialName("infobox") val infobox: String = "",
    @SerialName("summary") val summary: String = "",
    @SerialName("profession") val profession: ComposeWikiProfession = ComposeWikiProfession.Empty,
    @SerialName("extra") val extra: ComposeWikiRevisionExtra = ComposeWikiRevisionExtra.Empty,
) {
    companion object {
        val Empty = ComposePersonRevisionWikiInfo()
    }
}
