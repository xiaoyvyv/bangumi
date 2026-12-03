package com.xiaoyv.bangumi.shared.data.model.request.bgm

import androidx.compose.runtime.Immutable
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 使用邮箱和密码登录的请求。
 *
 * @param email 登录邮箱
 * @param password 登录密码
 * @param turnstileToken Turnstile 验证令牌
 */
@Immutable
@Serializable
data class NextWebLoginParam(
    @SerialName("email") val email: String,
    @SerialName("password") val password: String,
    @SerialName("turnstileToken") val turnstileToken: String
)