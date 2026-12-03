package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.PrivacyAudience
import com.xiaoyv.bangumi.shared.core.types.PrivacyBinaryAudience
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 更新隐私设置的请求。
 *
 * @param settings 需要更新的隐私选项
 * @param preferences 需要更新的偏好设置
 */
@Immutable
@Serializable
data class UpdatePrivacyParam(
    @SerialName("settings") val settings: UpdatePrivacySettings? = null,
    @SerialName("preferences") val preferences: UpdatePrivacyPreferences? = null,
) {
    companion object {
        val Empty = UpdatePrivacyParam()
    }
}

/**
 * 隐私设置中允许修改的选项。
 *
 * @param privateMessage 允许发送私信的用户范围
 * @param timelineReply 允许回复时间线的用户范围
 * @param timelineCollectReply 允许回复收藏动态的用户范围
 * @param follow 允许关注的用户范围
 * @param mentionNotification 接收提及通知的用户范围
 * @param commentNotification 接收评论通知的用户范围
 * @param friendNotification 接收好友通知的用户范围
 */
@Immutable
@Serializable
data class UpdatePrivacySettings(
    @SerialName("privateMessage") @PrivacyAudience val privateMessage: String? = null,
    @SerialName("timelineReply") @PrivacyAudience val timelineReply: String? = null,
    @SerialName("timelineCollectReply") @PrivacyAudience val timelineCollectReply: String? = null,
    @SerialName("follow") @PrivacyBinaryAudience val follow: String? = null,
    @SerialName("mentionNotification") @PrivacyAudience val mentionNotification: String? = null,
    @SerialName("commentNotification") @PrivacyAudience val commentNotification: String? = null,
    @SerialName("friendNotification") @PrivacyBinaryAudience val friendNotification: String? = null,
) {
    companion object {
        val Empty = UpdatePrivacySettings()
    }
}

/**
 * 偏好设置中允许修改的选项。
 *
 * @param showNsfwSubject 是否显示成人条目
 */
@Immutable
@Serializable
data class UpdatePrivacyPreferences(
    @SerialName("showNsfwSubject") val showNsfwSubject: Boolean? = null,
) {
    companion object {
        val Empty = UpdatePrivacyPreferences()
    }
}
