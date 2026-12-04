package com.xiaoyv.bangumi.shared.data.model.response.bgm.subject

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeBlogDisplay
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeEpisode
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.index.ComposeIndex
import com.xiaoyv.bangumi.shared.data.model.response.bgm.topic.ComposeTopicDetail
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 条目推荐。
 *
 * @param subject 推荐的条目
 * @param sim 相似度
 * @param count 推荐数量
 */
@Immutable
@Serializable
data class ComposeSubjectRecommendation(
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("sim") val sim: Double = 0.0,
    @SerialName("count") val count: Int = 0,
) {
    companion object {
        val Empty = ComposeSubjectRecommendation()
    }
}

/**
 * 条目首页聚合数据。
 *
 * @param subject 条目信息
 * @param episodes 章节
 * @param characters 角色及出演信息
 * @param staff 制作人员
 * @param relations 关联条目
 * @param recs 推荐条目
 * @param comments 吐槽
 * @param reviews 评论日志
 * @param indexes 收录目录
 * @param topics 讨论
 */
@Immutable
@Serializable
data class ComposeSubjectHome(
    @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
    @SerialName("episodes") val episodes: List<ComposeEpisode> = emptyList(),
    @SerialName("characters") val characters: List<ComposeMonoInfo> = emptyList(),
    @SerialName("staff") val staff: List<ComposeMonoInfo> = emptyList(),
    @SerialName("relations") val relations: List<ComposeSubjectRelation> = emptyList(),
    @SerialName("recs") val recs: List<ComposeSubjectRecommendation> = emptyList(),
    @SerialName("comments") val comments: List<ComposeReply> = emptyList(),
    @SerialName("reviews") val reviews: List<ComposeBlogDisplay> = emptyList(),
    @SerialName("indexes") val indexes: List<ComposeIndex> = emptyList(),
    @SerialName("topics") val topics: List<ComposeTopicDetail> = emptyList(),
) {
    companion object {
        val Empty = ComposeSubjectHome()
    }
}
