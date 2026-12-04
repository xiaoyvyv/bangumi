package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.CollectionType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.core.types.TurnstileTheme
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.ClearNoticeRequest
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateReportParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.NextWebLoginParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdatePrivacyParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.PasskeyLoginOptionsParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.PasskeyLoginVerifyParam
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeBlogEntry
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeGroup
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReportResult
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.index.ComposeIndex
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import com.xiaoyv.bangumi.shared.data.model.response.bgm.timeline.ComposeTimeline
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeNotice
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposePasskeyLoginOptions
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUserPrivacy
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.HttpStatement
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject

@AppJsonApiDsl
interface UserApi {

    /**
     * Next 站点登录
     *
     * 需要 [turnstile](https://developers.cloudflare.com/turnstile/get-started/client-side-rendering/)  next.bgm.tv 域名对应的 site-key 为 &#x60;0x4AAAAAAABkMYinukE8nzYS&#x60;  dev.bgm38.tv 域名使用测试用的 site-key &#x60;1x00000000000000000000AA&#x60;
     *
     * @param loginRequestBody 登录凭据和验证令牌
     */
    @POST("p1/login")
    suspend fun login(@Body loginRequestBody: NextWebLoginParam): ComposeUser

    /**
     * 获取自己信息
     */
    @GET("p1/me")
    suspend fun getMe(): ComposeUser


    /**
     * 标记通知为已读
     * 标记通知为已读  不传id时会清空所有未读通知
     *
     * @param param 请求参数
     */
    @POST("p1/clear-notify")
    suspend fun clearNotice(@Body param: ClearNoticeRequest): HttpResponse


    /**
     * 获取用户信息
     *
     * @param username 用户名
     */
    @GET("p1/users/{username}")
    suspend fun getUser(@Path("username", encoded = true) username: String): ComposeUser

    /**
     * 获取用户创建的日志
     *
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/blogs")
    suspend fun getUserBlogs(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeBlogEntry>

    /**
     * 获取用户角色收藏
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/collections/characters")
    suspend fun getUserCharacterCollections(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMono>

    /**
     * 获取用户的关注者列表
     *
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/followers")
    suspend fun getUserFollowers(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUser>

    /**
     * 获取用户的好友列表
     *
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/friends")
    suspend fun getUserFriends(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUser>

    /**
     * 获取用户加入的小组
     *
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     * @param username 用户名
     */
    @GET("p1/users/{username}/groups")
    suspend fun getUserGroups(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeGroup>

    /**
     * 获取用户目录收藏
     *
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/collections/indexes")
    suspend fun getUserIndexCollections(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeIndex>

    /**
     * 获取用户创建的目录
     *
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/indexes")
    suspend fun getUserIndexes(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeIndex>

    /**
     * 获取用户人物收藏
     *
     * @param username 用户名
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/collections/persons")
    suspend fun getUserPersonCollections(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMono>

    /**
     * 获取用户条目收藏
     *
     * @param username 用户名
     * @param subjectType  (optional)
     * @param type  (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/users/{username}/collections/subjects")
    suspend fun getUserSubjectCollections(
        @Path("username", encoded = true) username: String,
        @Query("subjectType") @SubjectType subjectType: Int? = null,
        @Query("type") @CollectionType type: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeSubject>

    /**
     * 获取用户时间胶囊
     *
     * @param username 用户名
     * @param limit min 1, max 20 (optional, default to 20)
     * @param until max timeline id to fetch from (optional)
     */
    @GET("p1/users/{username}/timeline")
    suspend fun getUserTimeline(
        @Path("username", encoded = true) username: String,
        @Query("limit") limit: Int? = 20,
        @Query("until") until: Long? = null,
    ): List<ComposeTimeline>

    /**
     * 报告疑虑
     *
     * @param param 请求参数
     */
    @POST("p1/report")
    suspend fun createReport(@Body param: CreateReportParam): ComposeReportResult

    /**
     * 获取当前用户的隐私设置。
     */
    @GET("p1/privacy")
    suspend fun getPrivacy(): ComposeUserPrivacy

    /**
     * 更新当前用户的隐私设置。
     *
     * @param param 请求参数
     */
    @PATCH("p1/privacy")
    suspend fun patchPrivacy(@Body param: UpdatePrivacyParam): ComposeUserPrivacy

    /**
     * 获取未读通知
     *
     * @param unread 是否只返回未读通知
     * @param limit 返回数量，最大为 40
     */
    @GET("p1/notify")
    suspend fun listNotice(
        @Query("unread") unread: Boolean? = null,
        @Query("limit") limit: Int = 20,
    ): ComposePage<ComposeNotice>

    /**
     * 登出当前会话。
     *
     * @param body 空请求体
     */
    @POST("p1/logout")
    suspend fun logout(@Body body: JsonObject = JsonObject(emptyMap())): JsonElement

    /**
     * 打开 Turnstile 验证页面；回调地址需要在服务端白名单中。
     *
     * @param redirectUri 验证完成后的回调地址
     * @param theme 页面主题
     */
    @GET("p1/turnstile")
    suspend fun getTurnstileToken(
        @Query("redirect_uri") redirectUri: String,
        @Query("theme") @TurnstileTheme theme: String? = null,
    ): HttpResponse

    /**
     * 准备未读通知数的服务端事件请求。
     *
     * 调用 [HttpStatement.execute] 并在回调内读取事件流。
     */
    @GET("p1/notify/events")
    suspend fun getNotifyEvents(): HttpStatement

    /**
     * 获取服务端调试数据。
     */
    @GET("p1/debug")
    suspend fun debug(): JsonElement

    /**
     * 获取 Passkey 登录选项。
     *
     * @param param 可选的凭据列表
     */
    @POST("p1/passkey/login/options")
    suspend fun passkeyLoginOptions(@Body param: PasskeyLoginOptionsParam): ComposePasskeyLoginOptions

    /**
     * 验证 Passkey 登录并建立会话。
     *
     * @param param challenge 和 WebAuthn 凭据
     */
    @POST("p1/passkey/login/verify")
    suspend fun passkeyLoginVerify(@Body param: PasskeyLoginVerifyParam): JsonElement
}
