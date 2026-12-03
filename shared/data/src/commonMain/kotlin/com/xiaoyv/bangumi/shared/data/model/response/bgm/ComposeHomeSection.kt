package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Immutable
@Serializable
data class ComposeHomeSection(
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("watchers") val watchers: Int = 0,
    @SerialName("count") val count: Int = 0,
) {
    companion object {
        val Empty = ComposeHomeSection()
    }
}


