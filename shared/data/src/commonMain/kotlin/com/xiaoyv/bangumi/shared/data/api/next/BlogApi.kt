package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.data.constant.WebConstant
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateBlogEntryRequest
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateContent
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateBlogParam
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeBlogEntry
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeBlogPhoto
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse
import kotlinx.serialization.json.JsonObject

@AppJsonApiDsl
interface BlogApi {

    /**
     * 获取频道日志
     *
     * @param type 筛选类型
     * @param limit max 100 (optional, default to 6)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/channels/{type}/blogs")
    suspend fun getChannelBlogs(
        @Path("type") @SubjectType type: Int,
        @Query("limit") limit: Int? = 6,
        @Query("offset") offset: Int? = 0
    ): ComposePage<ComposeBlogEntry>

    /**
     * 创建日志的吐槽
     *
     * @param entryID 日志 ID
     * @param param 请求参数
     */
    @POST("p1/blogs/{entryID}/comments")
    suspend fun createBlogComment(
        @Path("entryID") entryID: Long,
        @Body param: CreateCommentParam
    ): ComposeId

    /**
     * 发布日志
     *
     * @param param 请求参数
     */
    @POST("p1/blogs")
    suspend fun createBlogEntry(@Body param: CreateBlogEntryRequest): ComposeId

    /**
     * 发布日志代理，官方私有API暂未生效
     */
    @POST("${WebConstant.URL_BGM_PROXY}p1/blogs")
    suspend fun createBlogEntryByProxy(@Body param: CreateBlogEntryRequest): ComposeId

    /**
     * 删除日志的吐槽
     *
     * @param commentID 评论 ID
     */
    @DELETE("p1/blogs/-/comments/{commentID}")
    suspend fun deleteBlogComment(@Path("commentID") commentID: Long): HttpResponse

    /**
     * 获取日志的吐槽箱
     *
     * @param entryID 日志 ID
     */
    @GET("p1/blogs/{entryID}/comments")
    suspend fun getBlogComments(@Path("entryID") entryID: Long): List<ComposeReply>

    /**
     * 获取日志详情
     *
     * @param entryID 日志 ID
     */
    @GET("p1/blogs/{entryID}")
    suspend fun getBlogEntry(@Path("entryID") entryID: Long): ComposeBlogEntry

    /**
     * 获取日志的图片
     *
     * @param entryID 日志 ID
     * @param limit 返回数量
     * @param offset 起始位置
     */
    @GET("p1/blogs/{entryID}/photos")
    suspend fun getBlogPhotos(
        @Path("entryID") entryID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0
    ): ComposePage<ComposeBlogPhoto>

    /**
     * 获取日志的关联条目
     *
     * @param entryID 日志 ID
     */
    @GET("p1/blogs/{entryID}/subjects")
    suspend fun getBlogRelatedSubjects(@Path("entryID") entryID: Long): List<ComposeSubject>

    /**
     * 编辑日志的吐槽
     *
     * @param commentID 评论 ID
     * @param updateContent 更新后的内容
     */
    @PUT("p1/blogs/-/comments/{commentID}")
    suspend fun updateBlogComment(
        @Path("commentID") commentID: Long,
        @Body updateContent: UpdateContent
    ): HttpResponse

    /**
     * 编辑自己的日志。
     *
     * @param entryID 日志 ID
     * @param param 需要更新的字段，至少提供一项
     */
    @PATCH("p1/blogs/{entryID}")
    suspend fun updateBlogEntry(
        @Path("entryID") entryID: Long,
        @Body param: UpdateBlogParam,
    ): JsonObject
}
