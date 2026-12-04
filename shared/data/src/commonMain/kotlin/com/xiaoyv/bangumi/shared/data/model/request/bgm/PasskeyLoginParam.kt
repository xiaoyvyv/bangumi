package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import com.xiaoyv.bangumi.shared.core.types.PasskeyCredentialType
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.encodeToJsonElement
import kotlinx.serialization.json.jsonObject

/**
 * 可用于 Passkey 登录的凭据。
 *
 * @param credentialId 凭据 ID
 * @param transports 验证器支持的传输方式
 */
@Immutable
@Serializable
data class PasskeyCredentialDescriptor(
    @SerialName("credentialId") val credentialId: String,
    @SerialName("transports") val transports: List<String>? = null,
) {
    companion object {
        val Empty = PasskeyCredentialDescriptor(credentialId = "")
    }
}

/**
 * 获取 Passkey 登录选项的请求。
 *
 * @param credentials 可用凭据；未提供时使用无用户名模式
 */
@Immutable
@Serializable
data class PasskeyLoginOptionsParam(
    @SerialName("credentials") val credentials: List<PasskeyCredentialDescriptor>? = null,
) {
    companion object {
        val Empty = PasskeyLoginOptionsParam()
    }
}

/**
 * 验证 Passkey 登录的请求。
 *
 * @param challenge 登录选项返回的 challenge
 * @param credential WebAuthn 返回的凭据对象
 */
@Immutable
@Serializable
data class PasskeyLoginVerifyParam(
    @SerialName("challenge") val challenge: String,
    @SerialName("credential") val credential: PasskeyCredential,
) {
    companion object {
        val Empty = PasskeyLoginVerifyParam(challenge = "", credential = PasskeyCredential.Empty)
    }
}

/**
 * WebAuthn 身份验证响应。
 *
 * @param clientDataJSON 客户端数据的 Base64URL 编码
 * @param authenticatorData 验证器数据的 Base64URL 编码
 * @param signature 签名的 Base64URL 编码
 * @param userHandle 用户句柄的 Base64URL 编码
 * @param additionalFields 验证器提供的其他响应字段
 */
@Immutable
@Serializable(with = PasskeyAssertionResponseSerializer::class)
data class PasskeyAssertionResponse(
    @SerialName("clientDataJSON") val clientDataJSON: String,
    @SerialName("authenticatorData") val authenticatorData: String,
    @SerialName("signature") val signature: String,
    @SerialName("userHandle") val userHandle: String? = null,
    val additionalFields: JsonObject = JsonObject(emptyMap()),
) {
    companion object {
        val Empty = PasskeyAssertionResponse(
            clientDataJSON = "",
            authenticatorData = "",
            signature = "",
        )
    }
}

/**
 * 保留验证器响应中未预定义的字段。
 */
object PasskeyAssertionResponseSerializer : KSerializer<PasskeyAssertionResponse> {
    override val descriptor: SerialDescriptor = PasskeyAssertionResponseFields.serializer().descriptor

    override fun serialize(encoder: Encoder, value: PasskeyAssertionResponse) {
        val jsonEncoder = encoder as? JsonEncoder ?: error("Passkey 验证器响应仅支持 JSON")
        val fields = jsonEncoder.json.encodeToJsonElement(
            PasskeyAssertionResponseFields(
                clientDataJSON = value.clientDataJSON,
                authenticatorData = value.authenticatorData,
                signature = value.signature,
                userHandle = value.userHandle,
            )
        ).jsonObject
        val knownFields = setOf("clientDataJSON", "authenticatorData", "signature", "userHandle")
        jsonEncoder.encodeJsonElement(buildJsonObject {
            value.additionalFields.forEach { (key, field) ->
                if (key !in knownFields) put(key, field)
            }
            fields.forEach { (key, field) -> put(key, field) }
        })
    }

    override fun deserialize(decoder: Decoder): PasskeyAssertionResponse {
        val jsonDecoder = decoder as? JsonDecoder ?: error("Passkey 验证器响应仅支持 JSON")
        val element = jsonDecoder.decodeJsonElement().jsonObject
        val knownFields = setOf("clientDataJSON", "authenticatorData", "signature", "userHandle")
        val fields = jsonDecoder.json.decodeFromJsonElement<PasskeyAssertionResponseFields>(
            JsonObject(element.filterKeys { it in knownFields })
        )
        return PasskeyAssertionResponse(
            clientDataJSON = fields.clientDataJSON,
            authenticatorData = fields.authenticatorData,
            signature = fields.signature,
            userHandle = fields.userHandle,
            additionalFields = JsonObject(element.filterKeys { it !in knownFields }),
        )
    }
}

/**
 * 验证器响应序列化时使用的固定字段。
 *
 * @param clientDataJSON 客户端数据
 * @param authenticatorData 验证器数据
 * @param signature 签名
 * @param userHandle 用户句柄
 */
@Immutable
@Serializable
private data class PasskeyAssertionResponseFields(
    @SerialName("clientDataJSON") val clientDataJSON: String,
    @SerialName("authenticatorData") val authenticatorData: String,
    @SerialName("signature") val signature: String,
    @SerialName("userHandle") val userHandle: String? = null,
) {
    companion object {
        val Empty = PasskeyAssertionResponseFields(
            clientDataJSON = "",
            authenticatorData = "",
            signature = "",
        )
    }
}

/**
 * WebAuthn 身份验证凭据。
 *
 * @param id 凭据 ID
 * @param rawId 原始凭据 ID 的 Base64URL 编码
 * @param type 凭据类型
 * @param response 验证器响应
 * @param clientExtensionResults 客户端扩展结果
 * @param additionalFields 平台提供的其他顶层字段
 */
@Immutable
@Serializable(with = PasskeyCredentialSerializer::class)
data class PasskeyCredential(
    val id: String,
    val rawId: String,
    @PasskeyCredentialType val type: String,
    val response: PasskeyAssertionResponse,
    val clientExtensionResults: JsonObject,
    val additionalFields: JsonObject = JsonObject(emptyMap()),
) {
    companion object {
        val Empty = PasskeyCredential(
            id = "",
            rawId = "",
            type = PasskeyCredentialType.PUBLIC_KEY,
            response = PasskeyAssertionResponse.Empty,
            clientExtensionResults = JsonObject(emptyMap()),
        )
    }
}

/**
 * 保留 WebAuthn 凭据中未预定义的顶层字段。
 */
object PasskeyCredentialSerializer : KSerializer<PasskeyCredential> {
    override val descriptor: SerialDescriptor = PasskeyCredentialFields.serializer().descriptor

    override fun serialize(encoder: Encoder, value: PasskeyCredential) {
        val jsonEncoder = encoder as? JsonEncoder ?: error("Passkey 凭据仅支持 JSON")
        val fields = jsonEncoder.json.encodeToJsonElement(
            PasskeyCredentialFields(
                id = value.id,
                rawId = value.rawId,
                type = value.type,
                response = value.response,
                clientExtensionResults = value.clientExtensionResults,
            )
        ).jsonObject
        val knownFields = setOf("id", "rawId", "type", "response", "clientExtensionResults")
        jsonEncoder.encodeJsonElement(buildJsonObject {
            value.additionalFields.forEach { (key, field) ->
                if (key !in knownFields) put(key, field)
            }
            fields.forEach { (key, field) -> put(key, field) }
        })
    }

    override fun deserialize(decoder: Decoder): PasskeyCredential {
        val jsonDecoder = decoder as? JsonDecoder ?: error("Passkey 凭据仅支持 JSON")
        val element = jsonDecoder.decodeJsonElement().jsonObject
        val knownFields = setOf("id", "rawId", "type", "response", "clientExtensionResults")
        val fields = jsonDecoder.json.decodeFromJsonElement<PasskeyCredentialFields>(
            JsonObject(element.filterKeys { it in knownFields })
        )
        return PasskeyCredential(
            id = fields.id,
            rawId = fields.rawId,
            type = fields.type,
            response = fields.response,
            clientExtensionResults = fields.clientExtensionResults,
            additionalFields = JsonObject(element.filterKeys { it !in knownFields }),
        )
    }
}

/**
 * 凭据序列化时使用的固定字段。
 *
 * @param id 凭据 ID
 * @param rawId 原始凭据 ID
 * @param type 凭据类型
 * @param response 验证器响应
 * @param clientExtensionResults 客户端扩展结果
 */
@Immutable
@Serializable
private data class PasskeyCredentialFields(
    @SerialName("id") val id: String,
    @SerialName("rawId") val rawId: String,
    @SerialName("type") val type: String,
    @SerialName("response") val response: PasskeyAssertionResponse,
    @SerialName("clientExtensionResults") val clientExtensionResults: JsonObject,
) {
    companion object {
        val Empty = PasskeyCredentialFields(
            id = "",
            rawId = "",
            type = PasskeyCredentialType.PUBLIC_KEY,
            response = PasskeyAssertionResponse.Empty,
            clientExtensionResults = JsonObject(emptyMap()),
        )
    }
}
