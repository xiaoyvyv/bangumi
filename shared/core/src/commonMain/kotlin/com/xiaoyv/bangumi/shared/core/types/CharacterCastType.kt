package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.IntDef

/**
 * 角色出演中的人物关系类型。
 */
@IntDef(
    CharacterCastType.CV,
    CharacterCastType.DUB,
    CharacterCastType.ACTOR,
    CharacterCastType.CHINESE_DUB,
    CharacterCastType.JAPANESE_DUB,
    CharacterCastType.ENGLISH_DUB,
    CharacterCastType.KOREAN_DUB,
)
@Retention(AnnotationRetention.SOURCE)
annotation class CharacterCastType {
    companion object {
        const val CV = 0
        const val DUB = 1
        const val ACTOR = 2
        const val CHINESE_DUB = 3
        const val JAPANESE_DUB = 4
        const val ENGLISH_DUB = 5
        const val KOREAN_DUB = 6
    }
}
