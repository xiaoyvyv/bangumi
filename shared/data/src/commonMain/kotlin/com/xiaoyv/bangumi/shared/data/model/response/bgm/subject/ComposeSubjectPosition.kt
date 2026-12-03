package com.xiaoyv.bangumi.shared.data.model.response.bgm.subject

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePersonPersonType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 职位下的制作人员。
 *
 * @param person 人物信息
 * @param summary 说明
 * @param appearEps 出场章节
 */
@Immutable
@Serializable
data class ComposeSubjectPositionStaff(
    @SerialName("person") val person: ComposeMono = ComposeMono.Empty,
    @SerialName("summary") val summary: String = "",
    @SerialName("appearEps") val appearEps: String = "",
) {
    companion object {
        val Empty = ComposeSubjectPositionStaff()
    }
}

/**
 * 条目的制作职位和人员。
 *
 * @param position 职位信息
 * @param staffs 此职位对应的人员
 */
@Immutable
@Serializable
data class ComposeSubjectPosition(
    @SerialName("position") val position: ComposePersonPersonType = ComposePersonPersonType.Empty,
    @SerialName("staffs") val staffs: List<ComposeSubjectPositionStaff> = emptyList(),
) {
    companion object {
        val Empty = ComposeSubjectPosition()
    }
}
