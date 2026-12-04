package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.CollectionType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CollectionSubjectParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CollectionSubjectProgressParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateEpisodeProgress
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.index.ComposeIndex
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeFriendSubjectCollectionActivity
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse

@AppJsonApiDsl
interface CollectionApi {
    /**
     * 新增角色收藏
     *
     * @param characterID 角色 ID
     */
    @PUT("p1/collections/characters/{characterID}")
    suspend fun addCharacterCollection(
        @Path("characterID") characterID: Long,
    ): HttpResponse

    /**
     * 新增目录收藏
     *
     * @param indexID 目录 ID
     */
    @PUT("p1/collections/indexes/{indexID}")
    suspend fun addIndexCollection(@Path("indexID") indexID: Long): HttpResponse

    /**
     * 新增人物收藏
     *
     * @param personID 人物 ID
     */
    @PUT("p1/collections/persons/{personID}")
    suspend fun addPersonCollection(
        @Path("personID") personID: Long,
    ): HttpResponse

    /**
     * 删除角色收藏
     *
     * @param characterID 角色 ID
     */
    @DELETE("p1/collections/characters/{characterID}")
    suspend fun deleteCharacterCollection(
        @Path("characterID") characterID: Long,
    ): HttpResponse

    /**
     * 删除目录收藏
     *
     * @param indexID 目录 ID
     */
    @DELETE("p1/collections/indexes/{indexID}")
    suspend fun deleteIndexCollection(@Path("indexID") indexID: Long): HttpResponse

    /**
     * 删除人物收藏
     *
     * @param personID 人物 ID
     */
    @DELETE("p1/collections/persons/{personID}")
    suspend fun deletePersonCollection(
        @Path("personID") personID: Long,
    ): HttpResponse

    /**
     * 获取当前用户的角色收藏
     *
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/collections/characters")
    suspend fun getMyCharacterCollections(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMono>

    /**
     * 获取当前用户的目录收藏
     *
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/collections/indexes")
    suspend fun getMyIndexCollections(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeIndex>

    /**
     * 获取当前用户的人物收藏
     *
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/collections/persons")
    suspend fun getMyPersonCollections(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMono>

    /**
     * 获取当前用户的条目收藏
     *
     * @param subjectType  (optional)
     * @param type  (optional)
     * @param since 起始时间戳 (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/collections/subjects")
    suspend fun getMySubjectCollections(
        @Query("subjectType") @SubjectType subjectType: Int? = null,
        @Query("type") @CollectionType type: Int? = null,
        @Query("since") since: Long? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeSubject>

    /**
     * 更新章节进度
     *
     * @param episodeID 章节 ID
     * @param param 参数
     */
    @PATCH("p1/collections/episodes/{episodeID}")
    suspend fun updateEpisodeProgress(
        @Path("episodeID") episodeID: Long,
        @Body param: UpdateEpisodeProgress,
    ): HttpResponse

    /**
     * 新增或修改条目收藏
     *
     * @param subjectID 条目 ID
     * @param param  参数
     */
    @PUT("p1/collections/subjects/{subjectID}")
    suspend fun updateSubjectCollection(
        @Path("subjectID") subjectID: Long,
        @Body param: CollectionSubjectParam,
    ): HttpResponse

    /**
     * 更新条目进度
     *
     * @param subjectID 条目 ID
     * @param param 参数
     */
    @PATCH("p1/collections/subjects/{subjectID}")
    suspend fun updateSubjectProgress(
        @Path("subjectID") subjectID: Long,
        @Body param: CollectionSubjectProgressParam,
    ): HttpResponse

    /**
     * 获取好友的条目收藏动态。
     *
     * @param subjectType 条目类型
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/me/friends/subject-collections")
    suspend fun getFriendsSubjectCollections(
        @Query("subjectType") @SubjectType subjectType: Int,
        @Query("limit") limit: Int? = 10,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeFriendSubjectCollectionActivity>
}
