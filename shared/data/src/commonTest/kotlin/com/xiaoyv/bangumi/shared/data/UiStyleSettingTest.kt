package com.xiaoyv.bangumi.shared.data

import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.xiaoyv.bangumi.shared.core.types.settings.SettingUiStyle
import com.xiaoyv.bangumi.shared.data.constant.SpKey
import com.xiaoyv.bangumi.shared.data.model.response.bgm.ComposeSetting
import com.xiaoyv.bangumi.shared.data.repository.CacheRepository
import com.xiaoyv.bangumi.shared.data.repository.serializable
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class UiStyleSettingTest {
    @Test
    fun preferenceDelegateRestoresStyleAndOtherSettingsAfterRecreation() {
        val cache = MemoryCacheRepository()
        val original = SettingsPreference(cache)
        original.settings = original.settings.copy(
            ui = original.settings.ui.copy(uiStyle = SettingUiStyle.MIUIX, trackingDesc = true),
            live2d = original.settings.live2d.copy(enable = true),
        )

        val restored = SettingsPreference(cache).settings

        assertEquals(SettingUiStyle.MIUIX, restored.ui.uiStyle)
        assertEquals(true, restored.ui.trackingDesc)
        assertEquals(true, restored.live2d.enable)
    }

    @Test
    fun preferenceDelegateReadsSettingsSavedBeforeUiStyleExisted() {
        val cache = MemoryCacheRepository()
        cache.putString(SpKey.KEY_SETTING, """{"ui":{"trackingDesc":true},"live2d":{"enable":true}}""")

        val settings = SettingsPreference(cache).settings

        assertEquals(SettingUiStyle.MATERIAL, settings.ui.uiStyle)
        assertEquals(true, settings.ui.trackingDesc)
        assertEquals(true, settings.live2d.enable)
    }

    @Test
    fun existingSettingsDefaultToMaterial() {
        val settings = Json.decodeFromString<ComposeSetting.UIConfig>("{}")

        assertEquals(SettingUiStyle.MATERIAL, settings.uiStyle)
    }

    @Test
    fun uiStyleSurvivesSerialization() {
        val settings = ComposeSetting.UIConfig(uiStyle = SettingUiStyle.MIUIX)
        val restored = Json.decodeFromString<ComposeSetting.UIConfig>(Json.encodeToString(settings))

        assertEquals(SettingUiStyle.MIUIX, restored.uiStyle)
    }

    @Test
    fun switchingStylePreservesExistingSettingsAcrossSerialization() {
        val oldSettings = Json.decodeFromString<ComposeSetting>(
            """{"ui":{"trackingDesc":true,"trackingGridLineLimit":7},"live2d":{"enable":true}}""",
        )
        val updated = oldSettings.copy(ui = oldSettings.ui.copy(uiStyle = SettingUiStyle.MIUIX))
        val restored = Json.decodeFromString<ComposeSetting>(Json.encodeToString(updated))
        val reset = restored.copy(ui = restored.ui.copy(uiStyle = SettingUiStyle.MATERIAL))
        val restoredReset = Json.decodeFromString<ComposeSetting>(Json.encodeToString(reset))

        assertEquals(SettingUiStyle.MATERIAL, oldSettings.ui.uiStyle)
        assertEquals(SettingUiStyle.MIUIX, restored.ui.uiStyle)
        assertEquals(true, restored.ui.trackingDesc)
        assertEquals(7, restored.ui.trackingGridLineLimit)
        assertEquals(true, restored.live2d.enable)
        assertEquals(SettingUiStyle.MATERIAL, restoredReset.ui.uiStyle)
        assertEquals(true, restoredReset.ui.trackingDesc)
        assertEquals(7, restoredReset.ui.trackingGridLineLimit)
        assertEquals(true, restoredReset.live2d.enable)
    }
}

private class SettingsPreference(cache: CacheRepository) {
    var settings by cache.serializable(SpKey.KEY_SETTING, ComposeSetting.Default)
}

private class MemoryCacheRepository : CacheRepository {
    private val values = mutableMapOf<Preferences.Key<*>, Any>()

    @Suppress("UNCHECKED_CAST")
    override fun <T : Any> readSync(key: Preferences.Key<T>): T? = values[key] as T?

    override fun <T : Any> readSync(key: Preferences.Key<T>, default: T): T = readSync(key) ?: default

    override suspend fun <T : Any> read(key: Preferences.Key<T>): T? = readSync(key)

    override suspend fun <T : Any> write(key: Preferences.Key<T>, value: T): Result<Unit> {
        values[key] = value
        return Result.success(Unit)
    }

    fun putString(key: String, value: String) {
        values[stringPreferencesKey(key)] = value
    }
}
