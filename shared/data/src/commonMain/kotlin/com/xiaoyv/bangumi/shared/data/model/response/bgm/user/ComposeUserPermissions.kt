package com.xiaoyv.bangumi.shared.data.model.response.bgm.user

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 当前用户的权限。
 *
 * @param subjectWikiEdit 是否可以编辑条目 Wiki
 */
@Immutable
@Serializable
data class ComposeUserPermissions(
    @SerialName("subjectWikiEdit") val subjectWikiEdit: Boolean = false,
) {
    companion object {
        val Empty = ComposeUserPermissions()
    }
}
