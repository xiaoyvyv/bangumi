package com.xiaoyv.bangumi.shared.data.model.response.bgm.user

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull

/**
 * Passkey 登录选项。
 *
 * @param options WebAuthn 验证选项
 * @param challenge 验证挑战值
 * @param rpId 依赖方 ID
 */
@Immutable
@Serializable
data class ComposePasskeyLoginOptions(
    @SerialName("options") val options: JsonElement = JsonNull,
    @SerialName("challenge") val challenge: String = "",
    @SerialName("rpId") val rpId: String = "",
) {
    companion object {
        val Empty = ComposePasskeyLoginOptions()
    }
}
