package com.xiaoyv.bangumi.shared.data.api.next

import com.xiaoyv.bangumi.shared.data.marker.AppJsonApiDsl
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchCharacterParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchPersonParam
import com.xiaoyv.bangumi.shared.data.model.request.list.subject.SubjectSearchBody
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Query

@AppJsonApiDsl
interface SearchApi {
    /**
     * 搜索角色
     *
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     * @param searchCharacter 角色搜索关键词和筛选条件
     */
    @POST("p1/search/characters")
    suspend fun searchCharacters(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
        @Body searchCharacter: SearchCharacterParam,
    ): ComposePage<ComposeMono>

    /**
     * 搜索人物
     *
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     * @param searchPerson 人物搜索关键词和筛选条件
     */
    @POST("p1/search/persons")
    suspend fun searchPersons(
        @Query("limit") limit: Int? = 20,
        @Query("offset") offset: Int? = 0,
        @Body searchPerson: SearchPersonParam,
    ): ComposePage<ComposeMono>

    /**
     * 搜索条目
     *
     * @param limit 返回数量，最大为 100
     * @param offset 起始位置，最小为 0
     * @param body 条目搜索关键词和筛选条件
     */
    @POST("p1/search/subjects")
    suspend fun searchSubjects(
        @Body body: SubjectSearchBody,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 20,
    ): ComposePage<ComposeSubject>
}
