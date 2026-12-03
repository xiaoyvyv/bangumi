package com.xiaoyv.bangumi.shared.data.repository.impl

import androidx.paging.PagingConfig
import com.xiaoyv.bangumi.shared.core.types.MonoCastType
import com.xiaoyv.bangumi.shared.core.types.MonoType
import com.xiaoyv.bangumi.shared.core.types.SubjectType
import com.xiaoyv.bangumi.shared.core.types.list.ListMonoType
import com.xiaoyv.bangumi.shared.core.utils.fetchAllPages
import com.xiaoyv.bangumi.shared.core.utils.toApiPage
import com.xiaoyv.bangumi.shared.data.api.client.ApiClient
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateCommentParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchCharacterFilter
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchCharacterParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchPersonFilter
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchPersonParam
import com.xiaoyv.bangumi.shared.data.model.request.list.mono.ListMonoParam
import com.xiaoyv.bangumi.shared.data.model.request.list.mono.ListPersonCastParam
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeId
import com.xiaoyv.bangumi.shared.data.model.response.base.ComposeSection
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoDisplay
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoWebInfo
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePersonPosition
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.normalizedReplies
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectRelation
import com.xiaoyv.bangumi.shared.data.parser.bgm.MonoParser
import com.xiaoyv.bangumi.shared.data.repository.MonoRepository
import com.xiaoyv.bangumi.shared.data.repository.datasource.MemoryPagingController
import com.xiaoyv.bangumi.shared.data.repository.datasource.createMemoryOffsetLimitPagingController

/**
 * [MonoRepositoryImpl]
 *
 * @since 2025/5/18
 */
class MonoRepositoryImpl(
    private val client: ApiClient,
    private val pagingConfig: PagingConfig,
    private val monoParser: MonoParser,
) : MonoRepository {

    override fun fetchMonoListPager(param: ListMonoParam): MemoryPagingController<ComposeMonoDisplay, String> {
        return createMemoryOffsetLimitPagingController(
            pagingConfig = pagingConfig,
            idSelector = { it.key },
            onLoadData = {
                fetchMonoListByType(param, it, pagingConfig.pageSize).getOrThrow()
            }
        )
    }

    override suspend fun fetchPersonWorkPosition(monoId: Long): Result<List<ComposePersonPosition>> = client.requestWebApi {
        with(monoParser) {
            fetchPersonWorkPosition(monoId)
                .fetchPersonWorkPositionConverted()
        }
    }

    override fun fetchPersonCastPager(param: ListPersonCastParam): MemoryPagingController<ComposeMonoInfo, Long> {
        return createMemoryOffsetLimitPagingController(
            pagingConfig = pagingConfig,
            idSelector = { it.mono.id },
            onLoadData = {
                client.nextPersonApi.getPersonCasts(
                    personID = param.personId,
                    subjectType = param.subjectType.takeIf { type -> type != SubjectType.UNKNOWN },
                    type = param.voiceType.takeIf { type -> type != MonoCastType.UNKNOWN },
                    offset = it,
                    limit = pagingConfig.pageSize
                ).result
            }
        )
    }

    override suspend fun fetchPersonWorks(
        monoId: Long,
        limit: Int,
    ): Result<List<ComposeSubjectRelation>> = client.requestNextPersonApi {
        getPersonWorks(monoId, limit = limit).result
    }

    override suspend fun fetchCharacterCasts(monoId: Long): Result<List<ComposeMonoInfo>> = client.requestNextCharacterApi {
        fetchAllPages(100) { offset, limit ->
            getCharacterCasts(
                characterID = monoId,
                offset = offset,
                limit = limit
            ).result
        }
    }

    override suspend fun fetchPersonCast(
        monoId: Long,
        limit: Int,
    ): Result<List<ComposeMonoInfo>> = client.requestNextPersonApi {
        getPersonCasts(personID = monoId, limit = limit).result
    }


    override suspend fun fetchMonoListByType(
        param: ListMonoParam,
        offset: Int,
        limit: Int,
    ): Result<List<ComposeMonoDisplay>> {
        return when (param.type) {
            ListMonoType.SUBJECT_CHARACTER -> client.requestNextSubjectApi {
                getSubjectCharacters(
                    subjectID = param.subject.subjectId,
                    type = param.subject.monoVoiceType,
                    limit = limit,
                    offset = offset
                ).result
                    .asSequence()
                    .sortedByDescending { it.mono.comment }
                    .sortedByDescending { it.order }
                    .map { ComposeMonoDisplay(type = MonoType.CHARACTER, info = it) }
                    .toList()
            }

            ListMonoType.SUBJECT_PERSON -> client.requestNextSubjectApi {
                getSubjectStaffPersons(
                    subjectID = param.subject.subjectId,
                    position = param.subject.personPosition,
                    limit = limit,
                    offset = offset
                ).result
                    .asSequence()
                    .sortedByDescending { it.mono.comment }
                    .sortedByDescending { it.order }
                    .map { ComposeMonoDisplay(type = MonoType.PERSON, info = it) }
                    .toList()
            }

            // 人物浏览
            ListMonoType.BROWSER -> client.requestNextHomeApi {
                if (param.browser.monoType == MonoType.CHARACTER) {
                    getMonoCharacters(
                        page = offset.toApiPage(limit),
                        type = param.browser.mutexParam.type,
                        bloodtype = param.browser.mutexParam.bloodType,
                        gender = param.browser.mutexParam.gender,
                        month = param.browser.mutexParam.month,
                        day = param.browser.mutexParam.day,
                        sort = param.browser.orderBy
                    )
                } else {
                    getMonoPersons(
                        page = offset.toApiPage(limit),
                        type = param.browser.mutexParam.type,
                        bloodtype = param.browser.mutexParam.bloodType,
                        gender = param.browser.mutexParam.gender,
                        month = param.browser.mutexParam.month,
                        day = param.browser.mutexParam.day,
                        sort = param.browser.orderBy
                    )
                }
            }
            // 用户人物收藏
            ListMonoType.USER_COLLECTION -> client.requestNextUserApi {
                if (param.collection.monoType == MonoType.CHARACTER) {
                    getUserCharacterCollections(
                        username = param.collection.username,
                        offset = offset,
                        limit = limit
                    ).result.map {
                        ComposeMonoDisplay(
                            type = MonoType.CHARACTER,
                            info = ComposeMonoInfo(mono = it)
                        )
                    }
                } else {
                    getUserPersonCollections(
                        username = param.collection.username,
                        offset = offset,
                        limit = limit
                    ).result.map {
                        ComposeMonoDisplay(
                            type = MonoType.PERSON,
                            info = ComposeMonoInfo(mono = it)
                        )
                    }
                }
            }

            ListMonoType.SEARCH_CHARACTER -> client.requestNextSearchApi {
                searchCharacters(
                    searchCharacter = SearchCharacterParam(
                        keyword = param.search.keyword,
                        filter = SearchCharacterFilter(nsfw = param.search.filter.nsfw),
                    ),
                    offset = offset,
                    limit = limit
                ).result.map { ComposeMonoDisplay(type = MonoType.CHARACTER, info = ComposeMonoInfo(mono = it)) }
                    .toList()
            }

            ListMonoType.SEARCH_PERSON -> client.requestNextSearchApi {
                searchPersons(
                    searchPerson = SearchPersonParam(
                        keyword = param.search.keyword,
                        filter = SearchPersonFilter(career = param.search.filter.career),
                    ),
                    offset = offset,
                    limit = limit
                ).result.map { ComposeMonoDisplay(type = MonoType.PERSON, info = ComposeMonoInfo(mono = it)) }
                    .toList()
            }

            else -> error("不支持的类型: ${param.type}")
        }
    }

    override suspend fun fetchMonoDetail(monoId: Long, type: Int): Result<ComposeMono> =
        if (type == MonoType.CHARACTER) {
            client.requestNextCharacterApi { getCharacter(monoId).normalized() }
        } else {
            client.requestNextPersonApi { getPerson(monoId).normalized() }
        }

    override suspend fun fetchMonoDetailByWeb(monoId: Long, type: Int): Result<ComposeMonoWebInfo> = client.requestWebApi {
        with(monoParser) {
            if (type == MonoType.CHARACTER) {
                fetchCharacterDetail(monoId)
                    .fetchMonoDetailConverted()
            } else {
                fetchPersonDetail(monoId)
                    .fetchMonoDetailConverted()
            }
        }
    }

    override suspend fun fetchMonoComments(monoId: Long, @MonoType type: Int): Result<List<ComposeReply>> =
        if (type == MonoType.CHARACTER) {
            client.requestNextCharacterApi { getCharacterComments(monoId).normalizedReplies() }
        } else {
            client.requestNextPersonApi { getPersonComments(monoId).normalizedReplies() }
        }

    override suspend fun fetchMonoHomepage(): Result<List<ComposeSection<ComposeMonoDisplay>>> = client.requestNextHomeApi {
        getMonoHome()
    }

    override suspend fun submitMonoComment(
        type: Int,
        monoId: Long,
        content: String,
        turnstile: String,
        replyTo: Long?,
    ): Result<ComposeId> = if (type == MonoType.CHARACTER) {
        client.requestNextCharacterApi {
            createCharacterComment(
                characterID = monoId,
                param = CreateCommentParam(
                    content = content,
                    turnstileToken = turnstile,
                    replyTo = replyTo ?: 0
                )
            )
        }
    } else {
        client.requestNextPersonApi {
            createPersonComment(
                personID = monoId,
                param = CreateCommentParam(
                    content = content,
                    turnstileToken = turnstile,
                    replyTo = replyTo ?: 0
                )
            )
        }
    }


    /*
        override suspend fun fetchMonoListByType(
            param: ListMonoParam,
            page: Int,
            pageSize: Int,
        ): Result<List<ComposeMonoDisplay>> = client.requestWebApi {
            when (param.type) {

                else -> error("不支持的类型: ${param.type}")
            }
        }*/
}
