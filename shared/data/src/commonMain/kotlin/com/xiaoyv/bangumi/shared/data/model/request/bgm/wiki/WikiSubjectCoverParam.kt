package com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 上传条目封面的请求。
 *
 * @param content 图片原始数据的 Base64 编码，解码后最大为 4 MB
 */
@Immutable
@Serializable
data class UploadSubjectCoverParam(
    @SerialName("content") val content: String,
) {
    companion object {
        val Empty = UploadSubjectCoverParam(
            content = "",
        )
    }
}

/**
 * 锁定或解锁条目的请求。
 *
 * @param subjectID 条目 ID
 * @param reason 操作原因
 */
@Immutable
@Serializable
data class SubjectLockParam(
    @SerialName("subjectID") val subjectID: Long,
    @SerialName("reason") val reason: String,
) {
    companion object {
        val Empty = SubjectLockParam(
            subjectID = 0L,
            reason = "",
        )
    }
}
