package com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.RevisionType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 用户的条目 Wiki 贡献记录。
 *
 * @param id 修订 ID
 * @param type 修订类型
 * @param subjectID 条目 ID
 * @param name 条目名称
 * @param commitMessage 编辑说明
 * @param createdAt 创建时间，Unix 时间戳，单位为秒
 */
@Immutable
@Serializable
data class ComposeUserSubjectContribution(
    @SerialName("id") val id: Long = 0,
    @SerialName("type") @RevisionType val type: Int = RevisionType.SUBJECT_EDIT,
    @SerialName("subjectID") val subjectID: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("commitMessage") val commitMessage: String = "",
    @SerialName("createdAt") val createdAt: Long = 0,
) {
    companion object {
        val Empty = ComposeUserSubjectContribution()
    }
}

/**
 * 用户的角色 Wiki 贡献记录。
 *
 * @param id 修订 ID
 * @param type 修订类型
 * @param characterID 角色 ID
 * @param name 角色名称
 * @param commitMessage 编辑说明
 * @param createdAt 创建时间，Unix 时间戳，单位为秒
 */
@Immutable
@Serializable
data class ComposeUserCharacterContribution(
    @SerialName("id") val id: Long = 0,
    @SerialName("type") @RevisionType val type: Int = RevisionType.CHARACTER_EDIT,
    @SerialName("characterID") val characterID: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("commitMessage") val commitMessage: String = "",
    @SerialName("createdAt") val createdAt: Long = 0,
) {
    companion object {
        val Empty = ComposeUserCharacterContribution()
    }
}

/**
 * 用户的人物 Wiki 贡献记录。
 *
 * @param id 修订 ID
 * @param type 修订类型
 * @param personID 人物 ID
 * @param name 人物名称
 * @param commitMessage 编辑说明
 * @param createdAt 创建时间，Unix 时间戳，单位为秒
 */
@Immutable
@Serializable
data class ComposeUserPersonContribution(
    @SerialName("id") val id: Long = 0,
    @SerialName("type") @RevisionType val type: Int = RevisionType.PERSON_EDIT,
    @SerialName("personID") val personID: Long = 0,
    @SerialName("name") val name: String = "",
    @SerialName("commitMessage") val commitMessage: String = "",
    @SerialName("createdAt") val createdAt: Long = 0,
) {
    companion object {
        val Empty = ComposeUserPersonContribution()
    }
}
