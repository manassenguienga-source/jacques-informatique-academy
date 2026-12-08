package com.example.core.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.jiaDataStore: DataStore<Preferences> by preferencesDataStore(name = "jia_prefs")

class UserPreferencesDataStore(context: Context) {
    private val dataStore = context.applicationContext.jiaDataStore

    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val USE_CUSTOM_THEME = booleanPreferencesKey("use_custom_theme")
        val LOCAL_AVATAR_URI = stringPreferencesKey("local_avatar_uri")
        val DAILY_GOAL_MINUTES = intPreferencesKey("daily_goal_minutes")
        val AI_LEARNER_LEVEL = stringPreferencesKey("ai_learner_level")
        val READ_CHAPTERS_MAP = stringPreferencesKey("read_chapters_map")
    }

    val isDarkModeOverride: Flow<Boolean?> = dataStore.data.map { prefs ->
        if (prefs[Keys.USE_CUSTOM_THEME] == true) {
            prefs[Keys.DARK_MODE] ?: true
        } else {
            null
        }
    }

    val localAvatarUri: Flow<String?> = dataStore.data.map { prefs ->
        prefs[Keys.LOCAL_AVATAR_URI]
    }

    val aiLearnerLevel: Flow<String> = dataStore.data.map { prefs ->
        prefs[Keys.AI_LEARNER_LEVEL] ?: "Intermédiaire (H4 / Tech)"
    }

    val readChaptersMap: Flow<Map<String, Set<Int>>> = dataStore.data.map { prefs ->
        decodeReadChapters(prefs[Keys.READ_CHAPTERS_MAP].orEmpty())
    }

    suspend fun setDarkMode(enabled: Boolean) {
        dataStore.edit { prefs ->
            prefs[Keys.USE_CUSTOM_THEME] = true
            prefs[Keys.DARK_MODE] = enabled
        }
    }

    suspend fun setLocalAvatarUri(uri: String?) {
        dataStore.edit { prefs ->
            if (uri.isNullOrBlank()) {
                prefs.remove(Keys.LOCAL_AVATAR_URI)
            } else {
                prefs[Keys.LOCAL_AVATAR_URI] = uri
            }
        }
    }

    suspend fun setAiLearnerLevel(level: String) {
        dataStore.edit { prefs ->
            prefs[Keys.AI_LEARNER_LEVEL] = level
        }
    }

    suspend fun toggleChapterRead(courseId: String, chapterNumber: Int) {
        dataStore.edit { prefs ->
            val current = decodeReadChapters(prefs[Keys.READ_CHAPTERS_MAP].orEmpty()).toMutableMap()
            val set = current[courseId]?.toMutableSet() ?: mutableSetOf()
            if (chapterNumber in set) {
                set.remove(chapterNumber)
            } else {
                set.add(chapterNumber)
            }
            if (set.isEmpty()) {
                current.remove(courseId)
            } else {
                current[courseId] = set
            }
            prefs[Keys.READ_CHAPTERS_MAP] = encodeReadChapters(current)
        }
    }

    private fun decodeReadChapters(raw: String): Map<String, Set<Int>> {
        if (raw.isBlank()) return emptyMap()
        val result = mutableMapOf<String, Set<Int>>()
        raw.split("|").forEach { entry ->
            val parts = entry.split(":", limit = 2)
            if (parts.size == 2 && parts[0].isNotBlank()) {
                val nums = parts[1].split(",").mapNotNull { it.toIntOrNull() }.toSet()
                if (nums.isNotEmpty()) {
                    result[parts[0]] = nums
                }
            }
        }
        return result
    }

    private fun encodeReadChapters(map: Map<String, Set<Int>>): String {
        return map.entries
            .filter { it.value.isNotEmpty() }
            .joinToString("|") { (id, nums) ->
                "$id:${nums.sorted().joinToString(",")}"
            }
    }
}
