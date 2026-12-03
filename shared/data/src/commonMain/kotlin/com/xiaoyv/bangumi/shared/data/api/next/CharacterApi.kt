package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.core.types.MonoCastType
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateContent
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeCharacterRelation
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoPhoto
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeStatus
import com.xiaoyv.bangumi.shared.data.model.response.bgm.index.ComposeIndex
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUserDisplay
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.PUT
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query
import io.ktor.client.statement.HttpResponse

@AppJsonApiDsl
interface CharacterApi {
    /**
     * 获取角色关联的角色。
     *
     * @param characterID 角色 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/characters/{characterID}/relations")
    suspend fun getCharacterRelations(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeCharacterRelation>

    /**
     * 创建角色的吐槽
     *
     * @param characterID 角色 ID
     * @param param 请求参数
     */
    @POST("p1/characters/{characterID}/comments")
    suspend fun createCharacterComment(
        @Path("characterID") characterID: Long,
        @Body param: CreateCommentParam,
    ): ComposeId

    /**
     * 删除角色的吐槽
     *
     * @param commentID 评论 ID
     */
    @DELETE("p1/characters/-/comments/{commentID}")
    suspend fun deleteCharacterComment(@Path("commentID") commentID: Long): HttpResponse

    /**
     * 获取角色
     *
     * @param characterID 角色 ID
     */
    @GET("p1/characters/{characterID}")
    suspend fun getCharacter(@Path("characterID") characterID: Long): ComposeMono

    /**
     * 获取角色出演作品
     *
     * @param characterID 角色 ID
     * @param subjectType  (optional)
     * @param type 角色出场类型: 主角，配角，客串 (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/characters/{characterID}/casts")
    suspend fun getCharacterCasts(
        @Path("characterID") characterID: Long,
        @Query("subjectType") @SubjectType subjectType: Int? = null,
        @Query("type") @MonoCastType type: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMonoInfo>

    /**
     * 获取角色的收藏用户
     *
     * @param characterID 角色 ID
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/characters/{characterID}/collects")
    suspend fun getCharacterCollects(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUserDisplay>

    /**
     * 获取角色关联的目录
     *
     * @param characterID 角色 ID
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/characters/{characterID}/indexes")
    suspend fun getCharacterIndexes(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0
    ): ComposePage<ComposeIndex>


    /**
     * 获取角色的吐槽箱
     *
     * @param characterID 角色 ID
     */
    @GET("p1/characters/{characterID}/comments")
    suspend fun getCharacterComments(@Path("characterID") characterID: Long): List<ComposeReply>

    /**
     * 编辑角色的吐槽
     *
     * @param commentID 评论 ID
     * @param updateContent 更新后的内容
     */
    @PUT("p1/characters/-/comments/{commentID}")
    suspend fun updateCharacterComment(@Path("commentID") commentID: Long, @Body updateContent: UpdateContent): ComposeStatus

    /**
     * 获取角色相册预览。
     *
     * @param characterID 角色 ID
     * @param limit 返回数量，最大为 20
     */
    @GET("p1/characters/{characterID}/photos/preview")
    suspend fun getCharacterPhotoPreview(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 6,
    ): ComposePage<ComposeMonoPhoto>

    /**
     * 获取角色相册列表。
     *
     * @param characterID 角色 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/characters/{characterID}/photos")
    suspend fun getCharacterPhotos(
        @Path("characterID") characterID: Long,
        @Query("limit") limit: Int? = 24,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMonoPhoto>

    /**
     * 获取角色相册照片。
     *
     * @param characterID 角色 ID
     * @param photoID 照片 ID
     */
    @GET("p1/characters/{characterID}/photos/{photoID}")
    suspend fun getCharacterPhoto(
        @Path("characterID") characterID: Long,
        @Path("photoID") photoID: Long,
    ): ComposeMonoPhoto

    /**
     * 获取角色相册照片的评论。
     *
     * @param characterID 角色 ID
     * @param photoID 照片 ID
     */
    @GET("p1/characters/{characterID}/photos/{photoID}/comments")
    suspend fun getCharacterPhotoComments(
        @Path("characterID") characterID: Long,
        @Path("photoID") photoID: Long,
    ): List<ComposeReply>

    /**
     * 创建角色相册照片的评论。
     *
     * @param characterID 角色 ID
     * @param photoID 照片 ID
     * @param param 评论内容和验证令牌
     */
    @POST("p1/characters/{characterID}/photos/{photoID}/comments")
    suspend fun createCharacterPhotoComment(
        @Path("characterID") characterID: Long,
        @Path("photoID") photoID: Long,
        @Body param: CreateCommentParam,
    ): ComposeId
}
