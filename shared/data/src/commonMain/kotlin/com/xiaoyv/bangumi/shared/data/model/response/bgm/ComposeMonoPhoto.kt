package com.xiaoyv.bangumi.shared.data.model.response.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 角色或人物相册中的照片。
 *
 * @param id 照片 ID
 * @param type 照片类型
 * @param mainID 关联的角色或人物 ID
 * @param creatorID 上传者 ID
 * @param user 上传者信息，接口未提供时为空实例
 * @param target 照片所属对象
 * @param images 各尺寸的照片地址
 * @param title 标题
 * @param comment 说明
 * @param tags 标签
 * @param spoiler 是否包含剧透
 * @param createdAt 创建时间
 * @param updatedAt 更新时间
 * @param lastPost 最后回复时间
 */
@Immutable
@Serializable
data class ComposeMonoPhoto(
    @SerialName("id") val id: Long = 0,
    @SerialName("type") val type: Int = 0,
    @SerialName("mainID") val mainID: Long = 0,
    @SerialName("creatorID") val creatorID: Long = 0,
    @SerialName("user") val user: ComposeUser = ComposeUser.Empty,
    @SerialName("target") val target: String = "",
    @SerialName("images") val images: ComposeImages = ComposeImages.Empty,
    @SerialName("title") val title: String = "",
    @SerialName("comment") val comment: String = "",
    @SerialName("tags") val tags: List<String> = emptyList(),
    @SerialName("spoiler") val spoiler: Boolean = false,
    @SerialName("createdAt") val createdAt: Long = 0,
    @SerialName("updatedAt") val updatedAt: Long = 0,
    @SerialName("lastPost") val lastPost: Long = 0,
) {
    companion object {
        val Empty = ComposeMonoPhoto()
    }
}
