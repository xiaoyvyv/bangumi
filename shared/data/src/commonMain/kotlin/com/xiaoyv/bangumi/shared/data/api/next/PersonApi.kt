package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.core.types.PersonType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.core.types.MonoCastType
import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdateContent
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePersonRelation
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoPhoto
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeStatus
import com.xiaoyv.bangumi.shared.data.model.response.bgm.index.ComposeIndex
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectRelation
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
interface PersonApi {
    /**
     * 获取人物关联的人物。
     *
     * @param personID 人物 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/persons/{personID}/relations")
    suspend fun getPersonRelations(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposePersonRelation>

    /**
     * 创建人物的吐槽
     *
     * @param personID 人物 ID
     * @param param 请求参数
     */
    @POST("p1/persons/{personID}/comments")
    suspend fun createPersonComment(
        @Path("personID") personID: Long,
        @Body param: CreateCommentParam,
    ): ComposeId

    /**
     * 删除人物的吐槽
     *
     * @param commentID 评论 ID
     */
    @DELETE("p1/persons/-/comments/{commentID}")
    suspend fun deletePersonComment(@Path("commentID") commentID: Long): HttpResponse

    /**
     * 获取人物
     *
     * @param personID 人物 ID
     */
    @GET("p1/persons/{personID}")
    suspend fun getPerson(@Path("personID") personID: Long): ComposeMono

    /**
     * 获取人物的出演角色
     *
     * @param personID 人物 ID
     * @param subjectType  (optional)
     * @param type 角色出场类型: 主角，配角，客串 (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/persons/{personID}/casts")
    suspend fun getPersonCasts(
        @Path("personID") personID: Long,
        @Query("subjectType") @SubjectType subjectType: Int? = null,
        @Query("type") @MonoCastType type: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMonoInfo>

    /**
     * 获取人物的收藏用户
     *
     * @param personID 人物 ID
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/persons/{personID}/collects")
    suspend fun getPersonCollects(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeUserDisplay>


    /**
     * 获取人物关联的目录
     *
     * @param personID 人物 ID
     * @param limit 返回数量
     * @param offset 起始位置
     */
    @GET("p1/persons/{personID}/indexes")
    suspend fun getPersonIndexes(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0
    ): ComposePage<ComposeIndex>


    /**
     * 获取人物的吐槽箱
     *
     * @param personID 人物 ID
     */
    @GET("p1/persons/{personID}/comments")
    suspend fun getPersonComments(@Path("personID") personID: Long): List<ComposeReply>

    /**
     * 获取人物的参与作品
     *
     * @param personID 人物 ID
     * @param subjectType  (optional)
     * @param position 职位 (optional)
     * @param limit max 100 (optional, default to 20)
     * @param offset min 0 (optional, default to 0)
     */
    @GET("p1/persons/{personID}/works")
    suspend fun getPersonWorks(
        @Path("personID") personID: Long,
        @Query("subjectType") @SubjectType subjectType: Int? = null,
        @Query("position") @PersonType position: Int? = null,
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeSubjectRelation>

    /**
     * 编辑人物的吐槽
     *
     * @param commentID 评论 ID
     * @param updateContent 更新后的内容
     */
    @PUT("p1/persons/-/comments/{commentID}")
    suspend fun updatePersonComment(@Path("commentID") commentID: Long, @Body updateContent: UpdateContent): ComposeStatus


    /**
     * 获取人物相册预览。
     *
     * @param personID 人物 ID
     * @param limit 返回数量，最大为 20
     */
    @GET("p1/persons/{personID}/photos/preview")
    suspend fun getPersonPhotoPreview(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 6,
    ): ComposePage<ComposeMonoPhoto>

    /**
     * 获取人物相册列表。
     *
     * @param personID 人物 ID
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     */
    @GET("p1/persons/{personID}/photos")
    suspend fun getPersonPhotos(
        @Path("personID") personID: Long,
        @Query("limit") limit: Int? = 24,
        @Query("offset") offset: Int? = 0,
    ): ComposePage<ComposeMonoPhoto>

    /**
     * 获取人物相册照片。
     *
     * @param personID 人物 ID
     * @param photoID 照片 ID
     */
    @GET("p1/persons/{personID}/photos/{photoID}")
    suspend fun getPersonPhoto(
        @Path("personID") personID: Long,
        @Path("photoID") photoID: Long,
    ): ComposeMonoPhoto

    /**
     * 获取人物相册照片的评论。
     *
     * @param personID 人物 ID
     * @param photoID 照片 ID
     */
    @GET("p1/persons/{personID}/photos/{photoID}/comments")
    suspend fun getPersonPhotoComments(
        @Path("personID") personID: Long,
        @Path("photoID") photoID: Long,
    ): List<ComposeReply>

    /**
     * 创建人物相册照片的评论。
     *
     * @param personID 人物 ID
     * @param photoID 照片 ID
     * @param param 评论内容和验证令牌
     */
    @POST("p1/persons/{personID}/photos/{photoID}/comments")
    suspend fun createPersonPhotoComment(
        @Path("personID") personID: Long,
        @Path("photoID") photoID: Long,
        @Body param: CreateCommentParam,
    ): ComposeId
}
