package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.IntDef

/**
 * 角色类型。
 */
@IntDef(CharacterType.UNKNOWN, CharacterType.CHARACTER, CharacterType.MECHA, CharacterType.VESSEL, CharacterType.ORGANIZATION)
@Retention(AnnotationRetention.SOURCE)
annotation class CharacterType {
    companion object {
        const val UNKNOWN = 0
        const val CHARACTER = 1
        const val MECHA = 2
        const val VESSEL = 3
        const val ORGANIZATION = 4
    }
}
