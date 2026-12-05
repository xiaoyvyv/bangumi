package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.CollectionType
import com.xiaoyv.bangumi.shared.core.types.EpisodeType
import com.xiaoyv.bangumi.shared.core.types.ModeType
import com.xiaoyv.bangumi.shared.core.types.MonoCastType
import com.xiaoyv.bangumi.shared.core.types.SubjectSortBrowserType
import com.xiaoyv.bangumi.shared.core.types.SubjectTagsCategory
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateGroupTopicRequest
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateSubjectCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.LikeCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateSubjectCommentParam
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeBlogDisplay
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeEpisode
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeHomeSection
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeStatus
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeTag
import com.xiaoyv.bangumi.shared.data.model.response.bgm.index.ComposeIndex
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectHome
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectPosition
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectRecommendation
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectRelation
import com.xiaoyv.bangumi.shared.data.model.response.bgm.topic.ComposeTopicDetail
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUserDisplay
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import kotlin.jvm.JvmSuppressWildcards
import kotlinx.serialization.json.JsonObject

@AppJsonApiDsl
interface SubjectApi {
    /**
     * 日历
     */
    @GET("p1/calendar")
    suspend fun getCalendar(): Map<String, List<ComposeHomeSection>>

    /**
     * 获取热门条目
     *
     * @param type 筛选类型
     * @param offset 起始位置
     * @param limit 返回数量
     */
    @GET("p1/trending/subjects")
    suspend fun getTrends(
        @Query("type") @SubjectType type: Int,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 20,
    ): ComposePage<ComposeHomeSection>

    /**
     * 创建条目讨论
     *
     * @param subjectID 条目 ID
     * @param createGroupTopicRequest 话题标题、内容和验证令牌
     */
    @POST("p1/subjects/{subjectID}/topics")
    suspend fun createSubjectTopic(
        @Path("subjectID") subjectID: Long,
        @Body createGroupTopicRequest: CreateGroupTopicRequest,
    ): ComposeId

    /**
     * 获取最新的条目讨论
     *
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/-/topics")
    suspend fun getRecentSubjectTopics(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeTopicDetail>

    /**
     * 获取条目
     *
     * @param subjectID 条目 ID
     */
    @GET("p1/subjects/{subjectID}")
    suspend fun getSubject(@Path("subjectID") subjectID: Long): ComposeSubject

    /**
     * 获取条目的角色
     *
     * @param subjectID 条目 ID
     * @param type 角色出场类型: 主角，配角，客串 (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/characters")
    suspend fun getSubjectCharacters(
        @Path("subjectID") subjectID: Long,
        @Query("type") @MonoCastType type: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMonoInfo>

    /**
     * 获取条目的收藏用户
     *
     * @param subjectID 条目 ID
     * @param type  (optional)
     * @param mode 默认为 all, 未登录或没有好友时始终为 all (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/collects")
    suspend fun getSubjectCollects(
        @Path("subjectID") subjectID: Long,
        @Query("type") @CollectionType type: Int? = null,
        @Query("mode") @ModeType mode: String? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUserDisplay>

    /**
     * 获取条目的吐槽箱
     *
     * @param subjectID 条目 ID
     * @param type  (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/comments")
    suspend fun getSubjectComments(
        @Path("subjectID") subjectID: Long,
        @Query("type") @CollectionType type: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeReply>

    /**
     * 获取条目的剧集
     *
     * @param subjectID 条目 ID
     * @param type  (optional)
     * @param limit max 1000 (optional, default to 100)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/episodes")
    suspend fun getSubjectEpisodes(
        @Path("subjectID") subjectID: Long,
        @Query("type") @EpisodeType type: Int? = null,
        @Query("limit") limit: Int? = 100,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeEpisode>

    /**
     * 获取条目的推荐
     *
     * @param subjectID 条目 ID
     * @param limit max 10 (optional, default to 10)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/recs")
    suspend fun getSubjectRecs(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 10,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeSubjectRecommendation>

    /**
     * 获取条目的关联条目
     *
     * @param subjectID 条目 ID
     * @param type  (optional)
     * @param offprint 是否单行本 (optional, default to false)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/relations")
    suspend fun getSubjectRelations(
        @Path("subjectID") subjectID: Long,
        @Query("type") @SubjectType type: Int? = null,
        @Query("offprint") offprint: Boolean? = false,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeSubjectRelation>

    /**
     * 获取条目关联的目录
     *
     * @param subjectID 条目 ID
     * @param limit 返回数量
     * @param offset 起始位置
     */
    @GET("p1/subjects/{subjectID}/indexes")
    suspend fun getSubjectIndexes(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0
    ): ComposePage<ComposeIndex>

    /**
     * 获取条目的评论
     *
     * @param subjectID 条目 ID
     * @param limit max 20 (optional, default to 5)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/reviews")
    suspend fun getSubjectReviews(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 5,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeBlogDisplay>

    /**
     * 获取条目的制作人员
     *
     * @param subjectID 条目 ID
     * @param position 人物职位: 监督，原案，脚本,.. (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/staffs/persons")
    suspend fun getSubjectStaffPersons(
        @Path("subjectID") subjectID: Long,
        @Query("position") position: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMonoInfo>

    /**
     * 获取条目的制作人员职位
     *
     * @param subjectID 条目 ID
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/staffs/positions")
    suspend fun getSubjectStaffPositions(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeSubjectPosition>

    /**
     * 获取条目讨论版
     *
     * @param subjectID 条目 ID
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/subjects/{subjectID}/topics")
    suspend fun getSubjectTopics(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeTopicDetail>

    /**
     * 获取条目列表
     *
     * @param type 筛选类型
     * @param sort  (default to rank)
     * @param page min 1 (optional, default to 1)
     * @param cat 每种条目类型分类不同，具体参考 https://github.com/bangumi/common 的 subject_platforms.yaml (optional)
     * @param series 是否为系列，仅对书籍类型的条目有效 (optional)
     * @param year 年份 (optional)
     * @param month 月份 (optional)
     * @param tags 筛选标签
     * @param tagsCat 标签来源，未提供时使用 Wiki 标签
     */
    @GET("p1/subjects")
    suspend fun getSubjects(
        @Query("type") @SubjectType type: Int,
        @Query("sort") @SubjectSortBrowserType sort: String = SubjectSortBrowserType.RANK,
        @Query("page") page: Int? = 1,
        @Query("cat") cat: Int? = null,
        @Query("series") series: Boolean? = null,
        @Query("year") year: Int? = null,
        @Query("month") month: Int? = null,
        @Query("tags") tags: @JvmSuppressWildcards List<String>? = null,
        @Query("tagsCat") @SubjectTagsCategory tagsCat: String? = null,
    ): ComposePage<ComposeSubject>

    /**
     * 给条目收藏点赞
     *
     * @param collectID 收藏 ID
     * @param param 请求参数
     */
    @PUT("p1/subjects/-/collects/{collectID}/like")
    suspend fun likeSubjectCollect(
        @Path("collectID") collectID: Long,
        @Body param: LikeCommentParam,
    ): ComposeStatus

    /**
     * 取消条目收藏点赞
     *
     * @param collectID 收藏 ID
     */
    @DELETE("p1/subjects/-/collects/{collectID}/like")
    suspend fun unlikeSubjectCollect(@Path("collectID") collectID: Long): ComposeStatus

    /**
     * 创建条目吐槽。
     *
     * @param subjectID 条目 ID
     * @param param 吐槽内容和验证令牌
     */
    @POST("p1/subjects/{subjectID}/comments")
    suspend fun createSubjectComment(
        @Path("subjectID") subjectID: Long,
        @Body param: CreateSubjectCommentParam,
    ): ComposeId

    /**
     * 更新条目吐槽。
     *
     * @param commentID 吐槽 ID
     * @param param 更新后的内容
     */
    @PUT("p1/subjects/-/comments/{commentID}")
    suspend fun updateSubjectComment(
        @Path("commentID") commentID: Long,
        @Body param: UpdateSubjectCommentParam,
    ): JsonObject

    /**
     * 删除条目吐槽。
     *
     * @param commentID 吐槽 ID
     */
    @DELETE("p1/subjects/-/comments/{commentID}")
    suspend fun deleteSubjectComment(@Path("commentID") commentID: Long): JsonObject

    /**
     * 获取频道标签。
     *
     * @param type 条目类型
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/channels/{type}/tags")
    suspend fun getChannelTags(
        @Path("type") @SubjectType type: Int,
        @Query("limit") limit: Int? = 50,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeTag>

    /**
     * 获取条目首页聚合数据。
     *
     * @param subjectID 条目 ID
     */
    @GET("p1/subjects/{subjectID}/home")
    suspend fun getSubjectHome(@Path("subjectID") subjectID: Long): ComposeSubjectHome
}
