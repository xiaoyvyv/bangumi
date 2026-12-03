package com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.CharacterType
import com.xiaoyv.bangumi.shared.core.types.EpisodeType
import com.xiaoyv.bangumi.shared.core.types.PersonType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 人物职业的可选编辑字段。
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
data class WikiPersonProfession(
    @SerialName("producer") val producer: Boolean? = null,
    @SerialName("mangaka") val mangaka: Boolean? = null,
    @SerialName("artist") val artist: Boolean? = null,
    @SerialName("seiyu") val seiyu: Boolean? = null,
    @SerialName("writer") val writer: Boolean? = null,
    @SerialName("illustrator") val illustrator: Boolean? = null,
    @SerialName("actor") val actor: Boolean? = null,
) {
    companion object {
        val Empty = WikiPersonProfession()
    }
}

/**
 * 角色或人物的基本编辑字段。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 */
@Immutable
@Serializable
data class WikiMonoEdit(
    @SerialName("name") val name: String? = null,
    @SerialName("infobox") val infobox: String? = null,
    @SerialName("summary") val summary: String? = null,
) {
    companion object {
        val Empty = WikiMonoEdit()
    }
}

/**
 * 人物的编辑字段。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param profession 职业标记
 */
@Immutable
@Serializable
data class WikiPersonEdit(
    @SerialName("name") val name: String? = null,
    @SerialName("infobox") val infobox: String? = null,
    @SerialName("summary") val summary: String? = null,
    @SerialName("profession") val profession: WikiPersonProfession? = null,
) {
    companion object {
        val Empty = WikiPersonEdit()
    }
}

/**
 * 编辑角色的请求。
 *
 * @param commitMessage 编辑说明
 * @param expectedRevision 预期的旧版本字段
 * @param character 需要更新的角色字段
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class PatchCharacterWikiParam(
    @SerialName("commitMessage") val commitMessage: String,
    @SerialName("expectedRevision") val expectedRevision: WikiMonoEdit,
    @SerialName("character") val character: WikiMonoEdit,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = PatchCharacterWikiParam(
            commitMessage = "",
            expectedRevision = WikiMonoEdit.Empty,
            character = WikiMonoEdit.Empty,
        )
    }
}

/**
 * 编辑人物的请求。
 *
 * @param commitMessage 编辑说明
 * @param expectedRevision 预期的旧版本字段
 * @param person 需要更新的人物字段
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class PatchPersonWikiParam(
    @SerialName("commitMessage") val commitMessage: String,
    @SerialName("expectedRevision") val expectedRevision: WikiMonoEdit,
    @SerialName("person") val person: WikiPersonEdit,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = PatchPersonWikiParam(
            commitMessage = "",
            expectedRevision = WikiMonoEdit.Empty,
            person = WikiPersonEdit.Empty,
        )
    }
}

/**
 * 创建角色的信息。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param type 角色类型
 * @param img 图片原始数据的 Base64 编码，解码后最大 4 MB
 */
@Immutable
@Serializable
data class WikiCharacterCreate(
    @SerialName("name") val name: String,
    @SerialName("infobox") val infobox: String,
    @SerialName("summary") val summary: String,
    @SerialName("type") @CharacterType val type: Int,
    @SerialName("img") val img: String? = null,
) {
    companion object {
        val Empty = WikiCharacterCreate(
            name = "",
            infobox = "",
            summary = "",
            type = CharacterType.CHARACTER,
        )
    }
}

/**
 * 创建人物的信息。
 *
 * @param name 名称
 * @param infobox 信息框源文本
 * @param summary 简介
 * @param type 人物类型
 * @param profession 职业标记
 * @param img 图片原始数据的 Base64 编码，解码后最大 4 MB
 */
@Immutable
@Serializable
data class WikiPersonCreate(
    @SerialName("name") val name: String,
    @SerialName("infobox") val infobox: String,
    @SerialName("summary") val summary: String,
    @SerialName("type") @PersonType val type: Int,
    @SerialName("profession") val profession: WikiPersonProfession? = null,
    @SerialName("img") val img: String? = null,
) {
    companion object {
        val Empty = WikiPersonCreate(
            name = "",
            infobox = "",
            summary = "",
            type = PersonType.MAIN,
        )
    }
}

/**
 * 创建角色的请求。
 *
 * @param character 角色信息
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class CreateWikiCharacterParam(
    @SerialName("character") val character: WikiCharacterCreate,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = CreateWikiCharacterParam(
            character = WikiCharacterCreate.Empty,
        )
    }
}

/**
 * 创建人物的请求。
 *
 * @param person 人物信息
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class CreateWikiPersonParam(
    @SerialName("person") val person: WikiPersonCreate,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = CreateWikiPersonParam(
            person = WikiPersonCreate.Empty,
        )
    }
}

/**
 * 上传角色或人物肖像的请求。
 *
 * @param img 图片原始数据的 Base64 编码，解码后最大 4 MB
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class UploadWikiPortraitParam(
    @SerialName("img") val img: String,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = UploadWikiPortraitParam(
            img = "",
        )
    }
}

/**
 * 章节的编辑字段。
 *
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
data class WikiEpisodeEdit(
    @SerialName("subjectID") val subjectID: Long? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("nameCN") val nameCN: String? = null,
    @SerialName("type") @EpisodeType val type: Int? = null,
    @SerialName("ep") val ep: Double? = null,
    @SerialName("disc") val disc: Double? = null,
    @SerialName("duration") val duration: String? = null,
    @SerialName("date") val date: String? = null,
    @SerialName("summary") val summary: String? = null,
) {
    companion object {
        val Empty = WikiEpisodeEdit()
    }
}

/**
 * 章节编辑时用于校验的旧版本字段。
 *
 * @param name 名称
 * @param nameCN 中文名称
 * @param duration 时长
 * @param date 日期，格式为 YYYY-MM-DD
 * @param summary 简介
 */
@Immutable
@Serializable
data class WikiEpisodeExpectedRevision(
    @SerialName("name") val name: String? = null,
    @SerialName("nameCN") val nameCN: String? = null,
    @SerialName("duration") val duration: String? = null,
    @SerialName("date") val date: String? = null,
    @SerialName("summary") val summary: String? = null,
) {
    companion object {
        val Empty = WikiEpisodeExpectedRevision()
    }
}

/**
 * 编辑章节的请求。
 *
 * @param commitMessage 编辑说明
 * @param episode 需要更新的章节字段
 * @param expectedRevision 预期的旧版本字段
 * @param authorID 管理员令牌指定的作者 ID
 */
@Immutable
@Serializable
data class PatchEpisodeWikiParam(
    @SerialName("commitMessage") val commitMessage: String,
    @SerialName("episode") val episode: WikiEpisodeEdit,
    @SerialName("expectedRevision") val expectedRevision: WikiEpisodeExpectedRevision? = null,
    @SerialName("authorID") val authorID: Long? = null,
) {
    companion object {
        val Empty = PatchEpisodeWikiParam(
            commitMessage = "",
            episode = WikiEpisodeEdit.Empty,
        )
    }
}
