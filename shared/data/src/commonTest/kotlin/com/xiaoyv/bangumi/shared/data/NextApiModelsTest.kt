package com.xiaoyv.bangumi.shared.data

import com.xiaoyv.bangumi.shared.core.types.CharacterCastType
import com.xiaoyv.bangumi.shared.core.types.EpisodeType
import com.xiaoyv.bangumi.shared.core.types.WikiSubjectRevisionKey
import com.xiaoyv.bangumi.shared.core.utils.defaultJson
import com.xiaoyv.bangumi.shared.core.utils.defaultProtoBuf
import com.xiaoyv.bangumi.shared.data.model.request.bgm.CreateGroupTopicRequest
import com.xiaoyv.bangumi.shared.data.model.request.bgm.PasskeyCredential
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchCharacterFilter
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchCharacterParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchPersonFilter
import com.xiaoyv.bangumi.shared.data.model.request.bgm.SearchPersonParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdatePrivacyParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.UpdatePrivacyPreferences
import com.xiaoyv.bangumi.shared.data.model.request.bgm.toPrivacyUpdate
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.PatchPersonWikiParam
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.WikiMonoEdit
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.WikiPersonEdit
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.WikiPersonProfession
import com.xiaoyv.bangumi.shared.data.model.request.bgm.wiki.WikiSubjectExpectedRevision
import com.xiaoyv.bangumi.shared.data.model.request.list.subject.SubjectSearchBody
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeApiError
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeEpisode
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeFriendlist
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeInfobox
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMono
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoCast
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeMonoPhoto
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePage
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposePlatform
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeReply
import com.xiaoyv.bangumi.shared.data.model.response.bgm.grouped
import com.xiaoyv.bangumi.shared.data.model.response.bgm.home.ComposeHome
import com.xiaoyv.bangumi.shared.data.model.response.bgm.home.ComposeHomeProgress
import com.xiaoyv.bangumi.shared.data.model.response.bgm.reaction.ComposeReaction
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubject
import com.xiaoyv.bangumi.shared.data.model.response.bgm.subject.ComposeSubjectHome
import com.xiaoyv.bangumi.shared.data.model.response.bgm.timeline.ComposeTimelineSubject
import com.xiaoyv.bangumi.shared.data.model.response.bgm.transform
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUser
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUserDisplay
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUserPrivacy
import com.xiaoyv.bangumi.shared.data.model.response.bgm.user.ComposeUserStats
import kotlinx.collections.immutable.persistentListOf
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.protobuf.ProtoBuf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue


class NextApiModelsTest {
    @Test
    fun encodeTopicWithTurnstileToken() {
        val request = CreateGroupTopicRequest(content = "正文", title = "标题", turnstileToken = "token")
        val json = defaultJson.parseToJsonElement(defaultJson.encodeToString(request)).jsonObject
        assertEquals("\"正文\"", json.getValue("content").toString())
        assertEquals("\"token\"", json.getValue("turnstileToken").toString())
    }

    @Test
    fun encodePrivacyUpdateWithoutReadOnlyFields() {
        val update = UpdatePrivacyParam(preferences = UpdatePrivacyPreferences(showNsfwSubject = false))
        val json = defaultJson.parseToJsonElement(defaultJson.encodeToString(update)).jsonObject
        assertFalse("settings" in json)
        val preferences = json.getValue("preferences").jsonObject
        assertEquals(setOf("showNsfwSubject"), preferences.keys)
        assertEquals("false", preferences.getValue("showNsfwSubject").toString())
    }

    @Test
    fun privacyUpdateContainsOnlyChangedWritableFields() {
        val previous = ComposeUserPrivacy.Empty
        val updated = previous.copy(
            settings = previous.settings.copy(
                follow = ComposeUserPrivacy.ComposeUserPrivacySettings.PrivacyFollow.NONE,
            )
        )
        val json = defaultJson.parseToJsonElement(
            defaultJson.encodeToString(
                updated.toPrivacyUpdate(previous)!!
            )
        ).jsonObject
        assertEquals(setOf("settings"), json.keys)
        assertEquals(setOf("follow"), json.getValue("settings").jsonObject.keys)
        assertEquals("\"none\"", json.getValue("settings").jsonObject.getValue("follow").toString())

        val restricted =
            previous.copy(preferences = previous.preferences.copy(canSetNsfwSubject = false))
        val changed = restricted.copy(
            preferences = restricted.preferences.copy(
                showNsfwSubject = true,
                allowNsfw = true
            )
        )
        assertEquals(null, changed.toPrivacyUpdate(restricted))
        assertEquals(null, previous.toPrivacyUpdate(previous))

        val allowed = previous.copy(preferences = previous.preferences.copy(showNsfwSubject = true))
        val preferenceJson = defaultJson.parseToJsonElement(
            defaultJson.encodeToString(
                allowed.toPrivacyUpdate(previous)!!
            )
        ).jsonObject
        assertEquals(setOf("preferences"), preferenceJson.keys)
        assertEquals(
            "true",
            preferenceJson.getValue("preferences").jsonObject.getValue("showNsfwSubject").toString()
        )
    }

    @Test
    fun preservePasskeyPlatformFields() {
        val input = """{"id":"id","rawId":"raw","type":"public-key","response":{"clientDataJSON":"client","authenticatorData":"auth","signature":"sig","futureResponse":"extra"},"clientExtensionResults":{"example":true},"authenticatorAttachment":"platform"}"""
        val credential = Json.decodeFromString<PasskeyCredential>(input)
        val output = Json.parseToJsonElement(Json.encodeToString(credential)).jsonObject
        assertEquals("\"platform\"", output.getValue("authenticatorAttachment").toString())
        assertEquals("true", output.getValue("clientExtensionResults").jsonObject.getValue("example").toString())
        assertEquals("\"client\"", output.getValue("response").jsonObject.getValue("clientDataJSON").toString())
        assertEquals("\"extra\"", output.getValue("response").jsonObject.getValue("futureResponse").toString())
    }

    @Test
    fun encodeSearchFiltersUsingCurrentApiFields() {
        val subject = SubjectSearchBody(
            keyword = "动画",
            filter = SubjectSearchBody.SubjectSearchFilter(
                date = persistentListOf(">=2020-01-01"),
                metaTags = persistentListOf("科幻"),
            ),
        )
        val subjectFilter = defaultJson.parseToJsonElement(defaultJson.encodeToString(subject))
            .jsonObject.getValue("filter").jsonObject
        assertTrue("date" in subjectFilter)
        assertTrue("metaTags" in subjectFilter)
        assertFalse("air_date" in subjectFilter)
        assertFalse("meta_tags" in subjectFilter)
        val character = SearchCharacterParam("角色", SearchCharacterFilter(nsfw = false))
        val person = SearchPersonParam("人物", SearchPersonFilter(career = listOf("seiyu")))
        val characterFilter = defaultJson.parseToJsonElement(defaultJson.encodeToString(character))
            .jsonObject.getValue("filter").jsonObject
        val personFilter = defaultJson.parseToJsonElement(defaultJson.encodeToString(person))
            .jsonObject.getValue("filter").jsonObject
        assertEquals(setOf("nsfw"), characterFilter.keys)
        assertEquals(setOf("career"), personFilter.keys)
    }

    @Test
    fun transformPagePreservesPaginationMetadata() {
        val page = ComposePage(result = listOf(2), limit = 10, offset = 20, total = 37)
        val transformed = page.transform { it.toString() }
        assertEquals(listOf("2"), transformed.result)
        assertEquals(10, transformed.limit)
        assertEquals(20, transformed.offset)
        assertEquals(37, transformed.total)
    }

    @Test
    fun decodeInfoboxValuesAndPlatformMetadata() {
        val infobox = defaultJson.decodeFromString<ComposeInfobox>(
            """{"key":"别名","values":[{"k":"中文","v":"名称"},{"v":"其他名称"}]}"""
        )
        assertEquals("中文", infobox.values[0].key)
        assertEquals("名称", infobox.values[0].value)
        assertEquals("其他名称", infobox.values[1].value)
        val platform = defaultJson.decodeFromString<ComposePlatform>(
            """{"id":1,"type":"TV","typeCN":"电视","alias":"tv","searchString":"电视","sortKeys":["a","b"]}"""
        )
        assertEquals("电视", platform.searchString)
        assertEquals(listOf("a", "b"), platform.sortKeys)
    }

    @Test
    fun decodeApiErrorDetails() {
        val error = defaultJson.decodeFromString<ComposeApiError>(
            """{"code":"NOT_FOUND","error":"Not Found","message":"未找到","statusCode":404}"""
        )
        assertEquals("NOT_FOUND", error.code)
        assertEquals("未找到", error.message)
        assertEquals(404, error.statusCode)
    }

    @Test
    fun decodeFriendIdList() {
        val result = defaultJson.decodeFromString<ComposeFriendlist>("""{"friendlist":[2,4294967296]}""")
        assertEquals(listOf(2L, 4294967296L), result.friendlist)
    }

    @Test
    fun preserveExplicitNullInExpectedSubjectRevision() {
        val revision = WikiSubjectExpectedRevision(
            name = "旧名称",
            explicitNullFields = setOf(WikiSubjectRevisionKey.INFOBOX),
        )
        val encoded = defaultJson.encodeToString(revision)
        val json = defaultJson.parseToJsonElement(encoded).jsonObject
        assertEquals("null", json.getValue("infobox").toString())
        assertFalse("platform" in json)
        val decoded = defaultJson.decodeFromString<WikiSubjectExpectedRevision>(encoded)
        assertEquals(revision, decoded)
    }

    @Test
    fun decodeCharacterCastRelationAsInteger() {
        val cast = defaultJson.decodeFromString<ComposeMonoCast>(
            """{"person":{"id":10,"name":"演员"},"relation":2,"summary":"出演"}"""
        )
        assertEquals(CharacterCastType.ACTOR, cast.relation)
        assertEquals(10L, cast.person.id)
        val binary = defaultProtoBuf.encodeToByteArray(ComposeMonoCast.serializer(), cast)
        assertEquals(cast, defaultProtoBuf.decodeFromByteArray(ComposeMonoCast.serializer(), binary))
    }

    @Test
    fun decodeCharacterCastFromExistingBinaryCache() {
        val legacy = LegacyMonoCast(relation = "2", summary = "出演")
        val bytes = defaultProtoBuf.encodeToByteArray(LegacyMonoCast.serializer(), legacy)
        val cast = defaultProtoBuf.decodeFromByteArray(ComposeMonoCast.serializer(), bytes)
        assertEquals(CharacterCastType.ACTOR, cast.relation)
        assertEquals("出演", cast.summary)
    }

    @Test
    fun decodeNumericReactionValue() {
        val reaction = defaultJson.decodeFromString<ComposeReaction>("""{"value":23,"users":[]}""")
        assertEquals("23", reaction.value)
    }

    @Test
    fun decodePhotoAndSubjectCollect() {
        val photos = defaultJson.decodeFromString<ComposePage<ComposeMonoPhoto>>(
            """{"data":[{"id":2,"images":{"large":"photo"},"tags":["海报"]}],"total":1}"""
        )
        assertEquals("photo", photos.result.single().images.large)
        assertEquals(listOf("海报"), photos.result.single().tags)
        val collect = defaultJson.decodeFromString<ComposeUserDisplay>(
            """{"user":{"id":3},"interest":{"id":4,"type":2,"rate":8,"comment":"好","tags":[],"updatedAt":0}}"""
        )
        assertEquals(4L, collect.interest.id)
        assertEquals(8, collect.interest.rate)
    }

    @Test
    fun encodePartialWikiEditWithoutUnspecifiedProfessionFields() {
        val request = PatchPersonWikiParam(
            commitMessage = "更新职业",
            expectedRevision = WikiMonoEdit.Empty,
            person = WikiPersonEdit(profession = WikiPersonProfession(seiyu = false)),
        )
        val profession = defaultJson.parseToJsonElement(defaultJson.encodeToString(request))
            .jsonObject.getValue("person").jsonObject.getValue("profession").jsonObject
        assertEquals("false", profession.getValue("seiyu").toString())
        assertFalse("actor" in profession)
        assertFalse("writer" in profession)
    }

    @Test
    fun decodeCalendarWithDynamicDayKeys() {
        val home = defaultJson.decodeFromString<ComposeHome>(
            """{"calendar":{"monday":[{"subject":{"id":42},"watchers":7}],"special-day":[]}}"""
        )
        assertEquals(42L, home.calendar.getValue("monday").single().subject.id)
        assertEquals(7, home.calendar.getValue("monday").single().watchers)
        assertTrue(home.calendar.getValue("special-day").isEmpty())
    }

    @Test
    fun decodeHomeProgressWithNoUnwatchedEpisode() {
        val progress = defaultJson.decodeFromString<ComposeHomeProgress>(
            """{"subject":{"id":1},"interest":{},"percent":0.0,"todayOnAir":false,"lastUnwatchedEp":null,"eps":[]}"""
        )
        assertEquals(0L, progress.lastUnwatchedEp.id)
    }

    @Test
    fun episodeGroupingKeepsSeparatorsDistinctFromEpisodes() {
        val episodes = listOf(
            ComposeEpisode(id = 1, episodeType = EpisodeType.TYPE_MAIN),
            ComposeEpisode(id = 2, episodeType = EpisodeType.TYPE_SP),
        ).grouped()
        assertEquals(3, episodes.size)
        assertTrue(episodes[0].splitter.isEmpty())
        assertTrue(episodes[1].splitter.isNotEmpty())
        assertTrue(episodes[2].splitter.isEmpty())
    }

    @Test
    fun decodeFractionalTimelineRating() {
        val subject = defaultJson.decodeFromString<ComposeTimelineSubject>(
            """{"subject":{"id":1},"comment":"评价","rate":7.5}"""
        )
        assertEquals(7.5, subject.rate)
        val binary = defaultProtoBuf.encodeToByteArray(ComposeTimelineSubject.serializer(), subject)
        assertEquals(7.5, defaultProtoBuf.decodeFromByteArray(ComposeTimelineSubject.serializer(), binary).rate)
    }

    @Test
    fun decodeTimelineRatingFromExistingBinaryCache() {
        val legacy = LegacyTimelineSubject(rate = 7, collectID = 42)
        val bytes = defaultProtoBuf.encodeToByteArray(LegacyTimelineSubject.serializer(), legacy)
        val subject = defaultProtoBuf.decodeFromByteArray(ComposeTimelineSubject.serializer(), bytes)
        assertEquals(7.0, subject.rate)
        assertEquals(42L, subject.collectID)
    }

    @Test
    fun decodePostWithTopic() {
        val reply = defaultJson.decodeFromString<ComposeReply>(
            """{"id":7,"content":"正文","topic":{"id":9,"title":"话题"}}"""
        )
        assertEquals(9L, reply.topic.id)
        assertEquals("话题", reply.topic.title)
    }

    @Test
    fun decodeUserCollectionStatistics() {
        val user = defaultJson.decodeFromString<ComposeUser>(
            """{"id":1,"username":"test","stats":{"subject":{"2":{"1":3,"2":8,"3":4}},"mono":{"character":2,"person":1},"index":{"create":5,"collect":6}}}"""
        )
        assertEquals(3, user.stats.subject.anime.wish)
        assertEquals(8, user.stats.subject.anime.collect)
        assertEquals(4, user.stats.subject.anime.doing)
        assertEquals(2, user.stats.mono.character)
        assertEquals(6, user.stats.index.collect)
    }

    @Test
    fun preserveAdditionalCollectionStatistics() {
        val stats = defaultJson.decodeFromString<ComposeUserStats.Subject>(
            """{"2":{"1":3,"2":8,"9":4},"7":{"2":5,"10":6}}"""
        )
        assertEquals(4, stats.anime.additionalCounts["9"])
        assertEquals(5, stats.additionalCategories.getValue("7").collect)
        assertEquals(6, stats.additionalCategories.getValue("7").additionalCounts["10"])
        assertEquals(11, stats.all.total)
        val encoded = defaultJson.encodeToString(stats)
        val decoded = defaultJson.decodeFromString<ComposeUserStats.Subject>(encoded)
        assertEquals(stats, decoded)
        val binary = defaultProtoBuf.encodeToByteArray(ComposeUserStats.Subject.serializer(), stats)
        assertEquals(stats, defaultProtoBuf.decodeFromByteArray(ComposeUserStats.Subject.serializer(), binary))
    }

    @Test
    fun decodeCollectionStatisticsFromExistingBinaryCache() {
        val legacy = LegacySubjectStats(anime = LegacyCollectionInfo(wish = 3, collect = 8))
        assertEquals(6, LegacySubjectStats.serializer().descriptor.elementsCount)
        val bytes = defaultProtoBuf.encodeToByteArray(LegacySubjectStats.serializer(), legacy)
        val decoded = defaultProtoBuf.decodeFromByteArray(ComposeUserStats.Subject.serializer(), bytes)
        assertEquals(3, decoded.anime.wish)
        assertEquals(8, decoded.anime.collect)
        assertTrue(decoded.additionalCategories.isEmpty())
        val withDefaults = ProtoBuf { encodeDefaults = true }
        val fullBytes = withDefaults.encodeToByteArray(LegacySubjectStats.serializer(), legacy)
        val fullDecoded = withDefaults.decodeFromByteArray(ComposeUserStats.Subject.serializer(), fullBytes)
        assertEquals(8, fullDecoded.anime.collect)
    }

    @Test
    fun decodeSubjectRatingCounts() {
        val subject = defaultJson.decodeFromString<ComposeSubject>(
            """{"id":12,"rating":{"rank":8,"score":7.5,"total":3,"count":[0,1,2]}}"""
        )
        assertEquals(7.5, subject.rating.score)
        assertEquals(listOf(0, 1, 2), subject.rating.count)
    }

    @Test
    fun decodeSubjectHomeRecommendation() {
        val home = defaultJson.decodeFromString<ComposeSubjectHome>(
            """{"subject":{"id":1},"recs":[{"subject":{"id":2},"sim":0.75,"count":5}]}"""
        )
        assertEquals(2L, home.recs.single().subject.id)
        assertEquals(0.75, home.recs.single().sim)
        assertTrue(home.episodes.isEmpty())
    }
    @Serializable
    private data class LegacyCollectionInfo(
        @SerialName("wish") val wish: Int = 0,
        @SerialName("collect") val collect: Int = 0,
        @SerialName("doing") val doing: Int = 0,
        @SerialName("on_hold") val onHold: Int = 0,
        @SerialName("dropped") val dropped: Int = 0,
    )

    @Serializable
    private data class LegacySubjectStats(
        @SerialName("1") val book: LegacyCollectionInfo = LegacyCollectionInfo(),
        @SerialName("2") val anime: LegacyCollectionInfo = LegacyCollectionInfo(),
        @SerialName("3") val music: LegacyCollectionInfo = LegacyCollectionInfo(),
        @SerialName("4") val game: LegacyCollectionInfo = LegacyCollectionInfo(),
        @SerialName("6") val real: LegacyCollectionInfo = LegacyCollectionInfo(),
    ) {
        val all = LegacyCollectionInfo(
            wish = book.wish + anime.wish + music.wish + game.wish + real.wish,
            collect = book.collect + anime.collect + music.collect + game.collect + real.collect,
            doing = book.doing + anime.doing + music.doing + game.doing + real.doing,
            onHold = book.onHold + anime.onHold + music.onHold + game.onHold + real.onHold,
            dropped = book.dropped + anime.dropped + music.dropped + game.dropped + real.dropped,
        )
    }
    @Serializable
    private data class LegacyTimelineSubject(
        @SerialName("subject") val subject: ComposeSubject = ComposeSubject.Empty,
        @SerialName("comment") val comment: String = "",
        @SerialName("rate") val rate: Int = 0,
        @SerialName("collectID") val collectID: Long = 0,
    )
    @Serializable
    private data class LegacyMonoCast(
        @SerialName("person") val person: ComposeMono = ComposeMono.Empty,
        @SerialName("relation") val relation: String = "",
        @SerialName("summary") val summary: String = "",
    )
}
