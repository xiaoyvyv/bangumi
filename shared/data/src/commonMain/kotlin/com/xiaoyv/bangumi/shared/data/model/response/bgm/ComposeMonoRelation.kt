package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 角色或人物之间的关联类型。
 *
 * @param id 关联类型 ID
 * @param cn 中文名称
 * @param desc 说明
 * @param viceVersaTo 反向关联类型 ID
 * @param skipViceVersa 是否跳过反向关联
 * @param primary 是否为主要关联
 */
@Immutable
@Serializable
data class ComposeMonoRelationType(
    @SerialName("id") val id: Int = 0,
    @SerialName("cn") val cn: String = "",
    @SerialName("desc") val desc: String = "",
    @SerialName("viceVersaTo") val viceVersaTo: Int = 0,
    @SerialName("skipViceVersa") val skipViceVersa: Boolean = false,
    @SerialName("primary") val primary: Boolean = false,
) {
    companion object {
        val Empty = ComposeMonoRelationType()
    }
}

/**
 * 角色关联的角色。
 *
 * @param character 关联角色
 * @param relation 关联类型
 * @param spoiler 是否包含剧透
 * @param ended 关联是否已结束
 * @param comment 关联说明
 */
@Immutable
@Serializable
data class ComposeCharacterRelation(
    @SerialName("character") val character: ComposeMono = ComposeMono.Empty,
    @SerialName("relation") val relation: ComposeMonoRelationType = ComposeMonoRelationType.Empty,
    @SerialName("spoiler") val spoiler: Boolean = false,
    @SerialName("ended") val ended: Boolean = false,
    @SerialName("comment") val comment: String = "",
) {
    companion object {
        val Empty = ComposeCharacterRelation()
    }
}

/**
 * 人物关联的人物。
 *
 * @param person 关联人物
 * @param relation 关联类型
 * @param spoiler 是否包含剧透
 * @param ended 关联是否已结束
 * @param comment 关联说明
 */
@Immutable
@Serializable
data class ComposePersonRelation(
    @SerialName("person") val person: ComposeMono = ComposeMono.Empty,
    @SerialName("relation") val relation: ComposeMonoRelationType = ComposeMonoRelationType.Empty,
    @SerialName("spoiler") val spoiler: Boolean = false,
    @SerialName("ended") val ended: Boolean = false,
    @SerialName("comment") val comment: String = "",
) {
    companion object {
        val Empty = ComposePersonRelation()
    }
}
