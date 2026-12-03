package com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Wiki 关联条目的基本信息。
 *
 * @param id 条目 ID
 * @param typeID 条目类型
 * @param name 名称
 * @param nameCN 中文名称
 */
@Immutable
@Serializable
data class ComposeWikiRelatedSubject(
    @SerialName("id") val id: Long = 0,
    @SerialName("typeID") @SubjectType val typeID: Int = SubjectType.UNKNOWN,
    @SerialName("name") val name: String = "",
    @SerialName("nameCN") val nameCN: String = "",
) {
    companion object {
        val Empty = ComposeWikiRelatedSubject()
    }
}

/**
 * Wiki 关联角色或人物的基本信息。
 *
 * @param id 对象 ID
 * @param name 名称
 * @param nameCN 中文名称
 */
@Immutable
@Serializable
data class ComposeWikiRelatedMono(
    @SerialName("id") val id: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("nameCN") val nameCN: String = "",
) {
    companion object {
        val Empty = ComposeWikiRelatedMono()
    }
}

/**
 * 条目关联的修订记录。
 *
 * @param subject 关联条目
 * @param type 关联类型
 * @param order 排序
 */
@Immutable
@Serializable
data class ComposeWikiSubjectRelationRevision(
    @SerialName("subject") val subject: ComposeWikiRelatedSubject = ComposeWikiRelatedSubject.Empty,
    @SerialName("type") val type: Int = 0,
    @SerialName("order") val order: Int = 0,
) {
    companion object {
        val Empty = ComposeWikiSubjectRelationRevision()
    }
}

/**
 * 角色关联的修订记录。
 *
 * @param character 关联角色
 * @param type 关联类型
 * @param order 排序
 */
@Immutable
@Serializable
data class ComposeWikiCharacterRelationRevision(
    @SerialName("character") val character: ComposeWikiRelatedMono = ComposeWikiRelatedMono.Empty,
    @SerialName("type") val type: Int = 0,
    @SerialName("order") val order: Int = 0,
) {
    companion object {
        val Empty = ComposeWikiCharacterRelationRevision()
    }
}

/**
 * 条目关联人物的修订记录。
 *
 * @param person 关联人物
 * @param position 职位 ID
 */
@Immutable
@Serializable
data class ComposeWikiPersonPositionRevision(
    @SerialName("person") val person: ComposeWikiRelatedMono = ComposeWikiRelatedMono.Empty,
    @SerialName("position") val position: Int = 0,
) {
    companion object {
        val Empty = ComposeWikiPersonPositionRevision()
    }
}

/**
 * 人物关联条目的修订记录。
 *
 * @param subject 关联条目
 * @param position 职位 ID
 */
@Immutable
@Serializable
data class ComposeWikiSubjectPositionRevision(
    @SerialName("subject") val subject: ComposeWikiRelatedSubject = ComposeWikiRelatedSubject.Empty,
    @SerialName("position") val position: Int = 0,
) {
    companion object {
        val Empty = ComposeWikiSubjectPositionRevision()
    }
}

/**
 * 角色出演关联的修订记录。
 *
 * @param subject 关联条目
 * @param person 出演人物
 */
@Immutable
@Serializable
data class ComposeWikiCharacterCastRevision(
    @SerialName("subject") val subject: ComposeWikiRelatedSubject = ComposeWikiRelatedSubject.Empty,
    @SerialName("person") val person: ComposeWikiRelatedMono = ComposeWikiRelatedMono.Empty,
) {
    companion object {
        val Empty = ComposeWikiCharacterCastRevision()
    }
}

/**
 * 人物出演关联的修订记录。
 *
 * @param subject 关联条目
 * @param character 出演角色
 */
@Immutable
@Serializable
data class ComposeWikiPersonCastRevision(
    @SerialName("subject") val subject: ComposeWikiRelatedSubject = ComposeWikiRelatedSubject.Empty,
    @SerialName("character") val character: ComposeWikiRelatedMono = ComposeWikiRelatedMono.Empty,
) {
    companion object {
        val Empty = ComposeWikiPersonCastRevision()
    }
}
