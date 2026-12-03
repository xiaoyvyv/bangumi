package com.xiaoyv.bangumi.shared.core.types

import androidx.annotation.IntDef

/**
 * Wiki 修订类型。
 */
@IntDef(
    RevisionType.SUBJECT_EDIT,
    RevisionType.SUBJECT_LOCK,
    RevisionType.SUBJECT_UNLOCK,
    RevisionType.SUBJECT_MERGE,
    RevisionType.SUBJECT_ERASE,
    RevisionType.SUBJECT_RELATION,
    RevisionType.SUBJECT_CHARACTER_RELATION,
    RevisionType.SUBJECT_CAST_RELATION,
    RevisionType.SUBJECT_PERSON_RELATION,
    RevisionType.CHARACTER_EDIT,
    RevisionType.CHARACTER_MERGE,
    RevisionType.CHARACTER_ERASE,
    RevisionType.CHARACTER_SUBJECT_RELATION,
    RevisionType.CHARACTER_CAST_RELATION,
    RevisionType.PERSON_EDIT,
    RevisionType.PERSON_MERGE,
    RevisionType.PERSON_ERASE,
    RevisionType.PERSON_CAST_RELATION,
    RevisionType.PERSON_SUBJECT_RELATION,
    RevisionType.EPISODE_EDIT,
    RevisionType.EPISODE_MERGE,
    RevisionType.EPISODE_MOVE,
    RevisionType.EPISODE_LOCK,
    RevisionType.EPISODE_UNLOCK,
    RevisionType.EPISODE_ERASE,
)
@Retention(AnnotationRetention.SOURCE)
annotation class RevisionType {
    companion object {
        const val SUBJECT_EDIT = 1
        const val SUBJECT_LOCK = 103
        const val SUBJECT_UNLOCK = 104
        const val SUBJECT_MERGE = 11
        const val SUBJECT_ERASE = 12
        const val SUBJECT_RELATION = 17
        const val SUBJECT_CHARACTER_RELATION = 5
        const val SUBJECT_CAST_RELATION = 6
        const val SUBJECT_PERSON_RELATION = 10
        const val CHARACTER_EDIT = 2
        const val CHARACTER_MERGE = 13
        const val CHARACTER_ERASE = 14
        const val CHARACTER_SUBJECT_RELATION = 4
        const val CHARACTER_CAST_RELATION = 7
        const val PERSON_EDIT = 3
        const val PERSON_MERGE = 15
        const val PERSON_ERASE = 16
        const val PERSON_CAST_RELATION = 8
        const val PERSON_SUBJECT_RELATION = 9
        const val EPISODE_EDIT = 18
        const val EPISODE_MERGE = 181
        const val EPISODE_MOVE = 182
        const val EPISODE_LOCK = 183
        const val EPISODE_UNLOCK = 184
        const val EPISODE_ERASE = 185
    }
}
