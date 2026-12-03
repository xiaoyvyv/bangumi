package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 创建目录的请求。
 *
 * @param title 目录标题，长度为 1 至 80
 * @param desc 目录描述
 * @param isPrivate 是否仅自己可见
 */
@Immutable
@Serializable
data class CreateIndexParam(
    @SerialName("title") val title: String,
    @SerialName("desc") val desc: String,
    @SerialName("private") val isPrivate: Boolean? = null,
) {
    companion object {
        val Empty = CreateIndexParam(
            title = "",
            desc = "",
        )
    }
}

/**
 * 更新目录的请求。
 *
 * @param title 目录标题，长度为 1 至 80
 * @param desc 目录描述
 * @param isPrivate 是否仅自己可见
 */
@Immutable
@Serializable
data class UpdateIndexParam(
    @SerialName("title") val title: String? = null,
    @SerialName("desc") val desc: String? = null,
    @SerialName("private") val isPrivate: Boolean? = null,
) {
    companion object {
        val Empty = UpdateIndexParam()
    }
}
