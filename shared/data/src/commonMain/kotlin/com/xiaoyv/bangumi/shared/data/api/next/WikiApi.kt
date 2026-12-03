package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.CreateSubjectWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.CreateWikiCharacterParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.CreateWikiEpisodesParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.CreateWikiPersonParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PatchCharacterWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PatchEpisodeWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PatchPersonWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PatchSubjectWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PatchWikiEpisodesParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PutSubjectWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.SubjectLockParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.UploadSubjectCoverParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.UploadWikiPortraitParam
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeCharacterRevisionWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeCharacterWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeEpisodeWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposePersonRevisionWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposePersonWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeRecentWiki
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeRevisionHistory
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeSubjectCovers
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeSubjectRevisionWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeSubjectWikiInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeUserCharacterContribution
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeUserPersonContribution
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeUserSubjectContribution
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiCharacterCastRevision
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiCharacterId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiCharacterRelationRevision
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiEpisodeIds
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiPersonCastRevision
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiPersonId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiPersonPositionRevision
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiPortrait
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiSubjectId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiSubjectPositionRevision
import com.xiaoyv.bangumi.shared.data.model.response.bgm.wiki.ComposeWikiSubjectRelationRevision
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse
import kotlinx.serialization.json.JsonObject

/**
 * Bangumi Wiki 接口。
 */
@AppJsonApiDsl
interface WikiApi {
    /**
     * 获取条目 wiki 历史编辑摘要。
     *
     * @param subjectID 条目 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/subjects/{subjectID}/history-summary")
    suspend fun subjectEditHistorySummary(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取条目关联 wiki 历史编辑摘要。
     *
     * @param subjectID 条目 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/subjects/{subjectID}/relations/history-summary")
    suspend fun subjectRelationHistorySummary(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取条目-角色关联 wiki 历史编辑摘要。
     *
     * @param subjectID 条目 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/subjects/{subjectID}/characters/history-summary")
    suspend fun subjectCharacterHistorySummary(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取条目-人物关联 wiki 历史编辑摘要。
     *
     * @param subjectID 条目 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/subjects/{subjectID}/persons/history-summary")
    suspend fun subjectPersonHistorySummary(
        @Path("subjectID") subjectID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取角色 wiki 历史编辑摘要。
     *
     * @param characterID 角色 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/characters/{characterID}/history-summary")
    suspend fun characterEditHistorySummary(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取角色-条目关联 wiki 历史编辑摘要。
     *
     * @param characterID 角色 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/characters/{characterID}/subjects/history-summary")
    suspend fun characterSubjectHistorySummary(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取角色-人物关联 wiki 历史编辑摘要。
     *
     * @param characterID 角色 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/characters/{characterID}/casts/history-summary")
    suspend fun characterCastHistorySummary(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取人物 wiki 历史编辑摘要。
     *
     * @param personID 人物 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/persons/{personID}/history-summary")
    suspend fun personEditHistorySummary(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取人物-条目关联 wiki 历史编辑摘要。
     *
     * @param personID 人物 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/persons/{personID}/subjects/history-summary")
    suspend fun personSubjectHistorySummary(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取人物-角色关联 wiki 历史编辑摘要。
     *
     * @param personID 人物 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/persons/{personID}/casts/history-summary")
    suspend fun personCastHistorySummary(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeRevisionHistory>

    /**
     * 获取最近更新的条目 Wiki 记录。
     *
     * @param since 起始 Unix 时间戳，单位为秒，仅支持最近两天
     */
    @GET("p1/wiki/recent/subjects")
    suspend fun getRecentSubjectWiki(
        @Query("since") since: Long? = 0,
    ): List<ComposeRecentWiki>

    /**
     * 获取最近更新的人物 Wiki 记录。
     *
     * @param since 起始 Unix 时间戳，单位为秒，仅支持最近两天
     */
    @GET("p1/wiki/recent/persons")
    suspend fun getRecentPersonWiki(
        @Query("since") since: Long? = 0,
    ): List<ComposeRecentWiki>

    /**
     * 获取最近更新的角色 Wiki 记录。
     *
     * @param since 起始 Unix 时间戳，单位为秒，仅支持最近两天
     */
    @GET("p1/wiki/recent/characters")
    suspend fun getRecentCharacterWiki(
        @Query("since") since: Long? = 0,
    ): List<ComposeRecentWiki>

    /**
     * 获取最近更新的章节 Wiki 记录。
     *
     * @param since 起始 Unix 时间戳，单位为秒，仅支持最近两天
     */
    @GET("p1/wiki/recent/episodes")
    suspend fun getRecentEpisodeWiki(
        @Query("since") since: Long? = 0,
    ): List<ComposeRecentWiki>


    /**
     * 获取条目的当前封面和候选封面。
     *
     * @param subjectID 条目 ID
     */
    @GET("p1/wiki/subjects/{subjectID}/covers")
    suspend fun listSubjectCovers(@Path("subjectID") subjectID: Long): ComposeSubjectCovers

    /**
     * 上传条目候选封面。
     *
     * @param subjectID 条目 ID
     * @param param 图片内容
     */
    @POST("p1/wiki/subjects/{subjectID}/covers")
    suspend fun uploadSubjectCover(
        @Path("subjectID") subjectID: Long,
        @Body param: UploadSubjectCoverParam,
    ): JsonObject

    /**
     * 为条目候选封面投票。
     *
     * @param subjectID 条目 ID
     * @param imageID 封面图片 ID
     */
    @POST("p1/wiki/subjects/{subjectID}/covers/{imageID}/vote")
    suspend fun voteSubjectCover(
        @Path("subjectID") subjectID: Long,
        @Path("imageID") imageID: Long,
    ): JsonObject

    /**
     * 取消条目候选封面的投票。
     *
     * @param subjectID 条目 ID
     * @param imageID 封面图片 ID
     */
    @DELETE("p1/wiki/subjects/{subjectID}/covers/{imageID}/vote")
    suspend fun unvoteSubjectCover(
        @Path("subjectID") subjectID: Long,
        @Path("imageID") imageID: Long,
    ): JsonObject

    /**
     * 锁定条目。
     *
     * @param param 条目 ID 和锁定原因
     */
    @POST("p1/wiki/lock/subjects")
    suspend fun lockSubject(@Body param: SubjectLockParam): JsonObject

    /**
     * 解锁条目。
     *
     * @param param 条目 ID 和解锁原因
     */
    @POST("p1/wiki/unlock/subjects")
    suspend fun unlockSubject(@Body param: SubjectLockParam): JsonObject
    /**
     * 获取条目的 Wiki 信息。
     *
     * @param subjectID 条目 ID
     */
    @GET("p1/wiki/subjects/{subjectID}")
    suspend fun subjectInfo(@Path("subjectID") subjectID: Long): ComposeSubjectWikiInfo

    /**
     * 获取角色的 Wiki 信息。
     *
     * @param characterID 角色 ID
     */
    @GET("p1/wiki/characters/{characterID}")
    suspend fun getCharacterWikiInfo(@Path("characterID") characterID: Long): ComposeCharacterWikiInfo

    /**
     * 获取人物的 Wiki 信息。
     *
     * @param personID 人物 ID
     */
    @GET("p1/wiki/persons/{personID}")
    suspend fun getPersonWikiInfo(@Path("personID") personID: Long): ComposePersonWikiInfo

    /**
     * 获取章节的 Wiki 信息。
     *
     * @param episodeID 章节 ID
     */
    @GET("p1/wiki/ep/{episodeID}")
    suspend fun getEpisodeWikiInfo(@Path("episodeID") episodeID: Long): ComposeEpisodeWikiInfo

    /**
     * 获取条目的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/subjects/-/revisions/{revisionID}")
    suspend fun getSubjectRevisionInfo(@Path("revisionID") revisionID: Long): ComposeSubjectRevisionWikiInfo

    /**
     * 获取角色的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/characters/-/revisions/{revisionID}")
    suspend fun getCharacterRevisionInfo(@Path("revisionID") revisionID: Long): ComposeCharacterRevisionWikiInfo

    /**
     * 获取人物的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/persons/-/revisions/{revisionID}")
    suspend fun getPersonRevisionInfo(@Path("revisionID") revisionID: Long): ComposePersonRevisionWikiInfo

    /**
     * 获取条目关联条目的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/subjects/-/relations/revisions/{revisionID}")
    suspend fun getSubjectRelationRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiSubjectRelationRevision>

    /**
     * 获取条目关联角色的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/subjects/-/characters/revisions/{revisionID}")
    suspend fun getSubjectCharacterRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiCharacterRelationRevision>

    /**
     * 获取条目关联人物的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/subjects/-/persons/revisions/{revisionID}")
    suspend fun getSubjectPersonRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiPersonPositionRevision>

    /**
     * 获取角色关联条目的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/characters/-/subjects/revisions/{revisionID}")
    suspend fun getCharacterSubjectRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiSubjectRelationRevision>

    /**
     * 获取角色出演的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/characters/-/casts/revisions/{revisionID}")
    suspend fun getCharacterCastRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiCharacterCastRevision>

    /**
     * 获取人物关联条目的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/persons/-/subjects/revisions/{revisionID}")
    suspend fun getPersonSubjectRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiSubjectPositionRevision>

    /**
     * 获取人物出演的 Wiki 修订内容。
     *
     * @param revisionID 修订 ID
     */
    @GET("p1/wiki/persons/-/casts/revisions/{revisionID}")
    suspend fun getPersonCastRevisionInfo(@Path("revisionID") revisionID: Long): List<ComposeWikiPersonCastRevision>

    /**
     * 获取用户的条目 Wiki 贡献记录。
     *
     * @param username 用户名
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/users/{username}/contributions/subjects")
    suspend fun getUserContributedSubjects(
        @Path("username") username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUserSubjectContribution>

    /**
     * 获取用户的角色 Wiki 贡献记录。
     *
     * @param username 用户名
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/users/{username}/contributions/characters")
    suspend fun getUserContributedCharacters(
        @Path("username") username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUserCharacterContribution>

    /**
     * 获取用户的人物 Wiki 贡献记录。
     *
     * @param username 用户名
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/wiki/users/{username}/contributions/persons")
    suspend fun getUserContributedPersons(
        @Path("username") username: String,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUserPersonContribution>

    /**
     * 编辑角色。
     *
     * @param characterID 角色 ID
     * @param param 请求内容
     */
    @PATCH("p1/wiki/characters/{characterID}")
    suspend fun patchCharacterInfo(
        @Path("characterID") characterID: Long,
        @Body param: PatchCharacterWikiParam,
    ): JsonObject

    /**
     * 编辑人物。
     *
     * @param personID 人物 ID
     * @param param 请求内容
     */
    @PATCH("p1/wiki/persons/{personID}")
    suspend fun patchPersonInfo(
        @Path("personID") personID: Long,
        @Body param: PatchPersonWikiParam,
    ): JsonObject

    /**
     * 创建角色。
     *
     * @param param 请求内容
     */
    @POST("p1/wiki/characters")
    suspend fun postCharacterInfo(
        @Body param: CreateWikiCharacterParam,
    ): ComposeWikiCharacterId

    /**
     * 创建人物。
     *
     * @param param 请求内容
     */
    @POST("p1/wiki/persons")
    suspend fun postPersonInfo(
        @Body param: CreateWikiPersonParam,
    ): ComposeWikiPersonId

    /**
     * 上传角色肖像。
     *
     * @param characterID 角色 ID
     * @param param 请求内容
     */
    @POST("p1/wiki/characters/{characterID}/portraits")
    suspend fun uploadCharacterPortrait(
        @Path("characterID") characterID: Long,
        @Body param: UploadWikiPortraitParam,
    ): ComposeWikiPortrait

    /**
     * 上传人物肖像。
     *
     * @param personID 人物 ID
     * @param param 请求内容
     */
    @POST("p1/wiki/persons/{personID}/portraits")
    suspend fun uploadPersonPortrait(
        @Path("personID") personID: Long,
        @Body param: UploadWikiPortraitParam,
    ): ComposeWikiPortrait

    /**
     * 编辑章节。
     *
     * @param episodeID 章节 ID
     * @param param 请求内容
     */
    @PATCH("p1/wiki/ep/{episodeID}")
    suspend fun patchEpisodeWikiInfo(
        @Path("episodeID") episodeID: Long,
        @Body param: PatchEpisodeWikiParam,
    ): JsonObject

    /**
     * 完整更新条目。
     *
     * @param subjectID 条目 ID
     * @param param 请求内容
     */
    @PUT("p1/wiki/subjects/{subjectID}")
    suspend fun putSubjectInfo(
        @Path("subjectID") subjectID: Long,
        @Body param: PutSubjectWikiParam,
    ): HttpResponse

    /**
     * 部分更新条目。
     *
     * @param subjectID 条目 ID
     * @param param 请求内容
     */
    @PATCH("p1/wiki/subjects/{subjectID}")
    suspend fun patchSubjectInfo(
        @Path("subjectID") subjectID: Long,
        @Body param: PatchSubjectWikiParam,
    ): HttpResponse

    /**
     * 创建条目。
     *
     * @param param 请求内容
     */
    @POST("p1/wiki/subjects")
    suspend fun createNewSubject(
        @Body param: CreateSubjectWikiParam,
    ): ComposeWikiSubjectId

    /**
     * 批量创建章节。
     *
     * @param subjectID 条目 ID
     * @param param 请求内容
     */
    @POST("p1/wiki/subjects/{subjectID}/ep")
    suspend fun createEpisodes(
        @Path("subjectID") subjectID: Long,
        @Body param: CreateWikiEpisodesParam,
    ): ComposeWikiEpisodeIds

    /**
     * 批量更新章节。
     *
     * @param subjectID 条目 ID
     * @param param 请求内容
     */
    @PATCH("p1/wiki/subjects/{subjectID}/ep")
    suspend fun patchEpisodes(
        @Path("subjectID") subjectID: Long,
        @Body param: PatchWikiEpisodesParam,
    ): HttpResponse

}
