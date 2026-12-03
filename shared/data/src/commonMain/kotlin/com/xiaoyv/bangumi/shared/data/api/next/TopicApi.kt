package com.xiaoyv.bangumi.shared.data.api.next

import androidx.annotation.IntRange
import com.xiaoyv.bangumi.shared.core.types.RakuenType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.LikeCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateContent
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateSubjectTopicRequest
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateTopic
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.rakuen.ComposeRakuenTopic
import com.xiaoyv.bangumi.shared.data.model.response.bgm.topic.ComposeChannelSubjectTopic
import com.xiaoyv.bangumi.shared.data.model.response.bgm.topic.ComposeTopicDetail
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse

@AppJsonApiDsl
interface TopicApi {

    /**
     * 创建小组话题回复
     *
     * @param topicID 话题 ID
     * @param param 请求参数
     */
    @POST("p1/groups/-/topics/{topicID}/replies")
    suspend fun createGroupReply(
        @Path("topicID") topicID: Long,
        @Body param: CreateCommentParam
    ): ComposeId

    /**
     * 创建条目讨论回复
     *
     * @param topicID 话题 ID
     * @param param 请求参数
     */
    @POST("p1/subjects/-/topics/{topicID}/replies")
    suspend fun createSubjectReply(
        @Path("topicID") topicID: Long,
        @Body param: CreateCommentParam
    ): ComposeId

    /**
     * 删除小组话题回复
     *
     * @param postID 帖子 ID
     */
    @DELETE("p1/groups/-/posts/{postID}")
    suspend fun deleteGroupPost(@Path("postID") postID: Long): HttpResponse

    /**
     * 删除条目讨论回复
     *
     * @param postID 帖子 ID
     */
    @DELETE("p1/subjects/-/posts/{postID}")
    suspend fun deleteSubjectPost(@Path("postID") postID: Long): HttpResponse

    /**
     * 编辑小组话题回复
     *
     * @param postID 帖子 ID
     * @param updateContent 更新后的内容
     */
    @PUT("p1/groups/-/posts/{postID}")
    suspend fun editGroupPost(
        @Path("postID") postID: Long,
        @Body updateContent: UpdateContent
    ): HttpResponse

    /**
     * 编辑小组话题
     *
     * @param topicID 话题 ID
     * @param updateTopic 更新后的话题内容
     */
    @PUT("p1/groups/-/topics/{topicID}")
    suspend fun editGroupTopic(
        @Path("topicID") topicID: Long,
        @Body updateTopic: UpdateTopic
    ): HttpResponse

    /**
     * 编辑条目讨论回复
     *
     * @param postID 帖子 ID
     * @param updateContent 更新后的内容
     */
    @PUT("p1/subjects/-/posts/{postID}")
    suspend fun editSubjectPost(
        @Path("postID") postID: Long,
        @Body updateContent: UpdateContent
    ): HttpResponse

    /**
     * 获取小组话题回复详情
     *
     * @param postID 帖子 ID
     */
    @GET("p1/groups/-/posts/{postID}")
    suspend fun getGroupPost(@Path("postID") postID: Long): ComposeReply

    /**
     * 获取小组话题详情
     *
     * @param topicID 话题 ID
     */
    @GET("p1/groups/-/topics/{topicID}")
    suspend fun getGroupTopic(@Path("topicID") topicID: Long): ComposeTopicDetail

    /**
     * 获取条目讨论回复详情
     *
     * @param postID 帖子 ID
     */
    @GET("p1/subjects/-/posts/{postID}")
    suspend fun getSubjectPost(@Path("postID") postID: Long): ComposeReply

    /**
     * 获取条目讨论详情
     *
     * @param topicID 话题 ID
     */
    @GET("p1/subjects/-/topics/{topicID}")
    suspend fun getSubjectTopic(@Path("topicID") topicID: Long): ComposeTopicDetail

    /**
     * 给小组话题回复点赞
     *
     * @param postID 帖子 ID
     * @param param 请求参数
     */
    @PUT("p1/groups/-/posts/{postID}/like")
    suspend fun likeGroupPost(
        @Path("postID") postID: Long,
        @Body param: LikeCommentParam
    ): HttpResponse

    /**
     * 给条目讨论回复点赞
     *
     * @param postID 帖子 ID
     * @param param 请求参数
     */
    @PUT("p1/subjects/-/posts/{postID}/like")
    suspend fun likeSubjectPost(
        @Path("postID") postID: Long,
        @Body param: LikeCommentParam
    ): HttpResponse

    /**
     * 给条目的吐槽点赞
     *
     * @param commentID 评论 ID
     * @param param 请求参数
     */
    @PUT("p1/subjects/-/comments/{commentID}/like")
    suspend fun likeSubjectComment(
        @Path("commentID") commentID: Long,
        @Body param: LikeCommentParam
    ): HttpResponse


    /**
     * 取消小组话题回复点赞
     *
     * @param postID 帖子 ID
     */
    @DELETE("p1/groups/-/posts/{postID}/like")
    suspend fun unlikeGroupPost(@Path("postID") postID: Long): HttpResponse

    /**
     * 取消条目讨论回复点赞
     *
     * @param postID 帖子 ID
     */
    @DELETE("p1/subjects/-/posts/{postID}/like")
    suspend fun unlikeSubjectPost(@Path("postID") postID: Long): HttpResponse

    /**
     * 取消条目的吐槽点赞
     *
     * @param commentID 评论 ID
     */
    @DELETE("p1/subjects/-/comments/{commentID}/like")
    suspend fun unlikeSubjectComment(@Path("commentID") commentID: Long): HttpResponse

    /**
     * 编辑自己创建的条目讨论
     *
     * @param topicID 话题 ID
     * @param updateSubjectTopicRequest 更新后的条目话题内容
     */
    @PUT("p1/subjects/-/topics/{topicID}")
    suspend fun updateSubjectTopic(
        @Path("topicID") topicID: Long,
        @Body updateSubjectTopicRequest: UpdateSubjectTopicRequest
    ): HttpResponse

    /**
     * 获取超展开聚合
     *
     * @param type 筛选类型，未提供时使用服务端默认值
     * @param limit 返回数量，范围为 1 至 200，默认为 50
     */
    @GET("p1/rakuen/topics")
    suspend fun getRakuenTopicList(
        @Query("type") @RakuenType type: String? = null,
        @Query("limit") @IntRange(from = 1, to = 200) limit: Int = 50,
    ): ComposePage<ComposeRakuenTopic>

    /**
     * 获取频道中的条目讨论。
     *
     * @param type 条目类型
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/channels/{type}/topics")
    suspend fun getChannelSubjectTopics(
        @Path("type") @SubjectType type: Int,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeChannelSubjectTopic>

    /**
     * 获取热门条目讨论。
     *
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/trending/subjects/topics")
    suspend fun getTrendingSubjectTopics(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeTopicDetail>
}
