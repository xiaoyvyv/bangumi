package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.TimelineCat
import com.xiaoyv.bangumi.shared.core.types.ModeType
import com.xiaoyv.bangumi.shared.core.types.TimelineTarget
import com.xiaoyv.bangumi.shared.data.constant.WebConstant
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateTimelineSayRequest
import com.xiaoyv.bangumi.shared.data.model.request.bgm.LikeCommentParam
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.timeline.ComposeTimeline
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.HttpStatement

@AppJsonApiDsl
interface TimelineApi {
    /**
     * 创建时间线回复
     *
     * @param timelineID 时间线 ID
     * @param param 请求参数
     */
    @POST("p1/timeline/{timelineID}/replies")
    suspend fun createTimelineReply(
        @Path("timelineID") timelineID: Long,
        @Body param: CreateCommentParam,
    ): ComposeId

    /**
     * 发送时间线吐槽
     *
     * @param param 请求参数
     */
    @POST("p1/timeline")
    suspend fun createTimelineSay(@Body param: CreateTimelineSayRequest): ComposeId

    /**
     * 删除时间线
     *
     * @param timelineID 时间线 ID
     */
    @DELETE("p1/timeline/{timelineID}")
    suspend fun deleteTimeline(@Path("timelineID") timelineID: Long): HttpResponse

    /**
     * 获取时间线
     *
     * @param mode 登录时默认为 friends, 未登录或没有好友时始终为 all (optional)
     * @param limit min 1, max 20 (optional, default to 20)
     * @param until max timeline id to fetch from (optional)
     */
    @GET("p1/timeline")
    suspend fun getTimeline(
        @Query("mode") @ModeType mode: String? = null,
        @Query("limit") limit: Int? = 20,
        @Query("until") until: Long? = null,
    ): List<ComposeTimeline>

    /**
     * 获取时间线 - Web 解析版本
     *
     * @param type 网页版本的时间线对应的类型
     * @param mode 登录时默认为 friends, 未登录或没有好友时始终为 all (optional)
     */
    @GET("${WebConstant.URL_BGM_PROXY}p1/timeline")
    suspend fun getTimelineWebApi(
        @Query("mode") @TimelineTarget mode: String,
        @Query("type") type: String? = null,
        @Query("username") username: String? = null,
        @Query("page") page: Int = 1,
    ): List<ComposeTimeline>

    /**
     * 获取时间线回复
     *
     * @param timelineID 时间线 ID
     */
    @GET("p1/timeline/{timelineID}/replies")
    suspend fun getTimelineReplies(@Path("timelineID") timelineID: Long): List<ComposeReply>


    /**
     * 给时间线吐槽点赞
     *
     * @param timelineID 时间线 ID
     * @param param 请求参数
     */
    @PUT("p1/timeline/{timelineID}/like")
    suspend fun likeTimeline(@Path("timelineID") timelineID: Long, @Body param: LikeCommentParam): HttpResponse

    /**
     * 取消时间线吐槽点赞
     *
     * @param timelineID 时间线 ID
     */
    @DELETE("p1/timeline/{timelineID}/like")
    suspend fun unlikeTimeline(@Path("timelineID") timelineID: Long): HttpResponse

    /**
     * 准备时间线服务端事件请求。
     *
     * 调用 [HttpStatement.execute] 并在回调内读取事件流。
     *
     * @param cat 时间线分类
     * @param mode 内容范围
     */
    @GET("p1/timeline/-/events")
    suspend fun getTimelineEvents(
        @Query("cat") @TimelineCat cat: Int? = null,
        @Query("mode") @ModeType mode: String? = null,
    ): HttpStatement
}
