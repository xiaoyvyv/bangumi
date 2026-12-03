package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.StringDef

/**
 * WebAuthn 凭据类型。
 */
@StringDef(PasskeyCredentialType.PUBLIC_KEY)
@Retention(AnnotationRetention.SOURCE)
annotation class PasskeyCredentialType {
    companion object {
        const val PUBLIC_KEY = "public-key"
    }
}
