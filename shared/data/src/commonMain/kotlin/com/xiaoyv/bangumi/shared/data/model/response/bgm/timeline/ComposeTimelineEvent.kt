package com.xiaoyv.bangumi.shared.data.model.response.bgm.timeline

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 时间线服务端事件的数据。
 *
 * @param event 事件类型，例如 connected 或 timeline
 * @param timeline 时间线数据；连接事件不包含时使用空实例
 */
@Immutable
@Serializable
data class ComposeTimelineEvent(
    @SerialName("event") val event: String = "",
    @SerialName("timeline") val timeline: ComposeTimeline = ComposeTimeline.Empty,
) {
    companion object {
        val Empty = ComposeTimelineEvent()
    }
}
